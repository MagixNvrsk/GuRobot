import {reduceAcousticSineAngle} from './acousticSineRange';

const U32_MASK = 0xffff_ffffn;
const Q15_ROUNDING_BIAS = 0x4000;
const SINE_CUBIC_COEFFICIENT = -0x1554; // -5460, literal at 0x389c
const SINE_QUINTIC_COEFFICIENT = 0x0111; // +273, materialized at 0x382a
const PCM_MIN = -0x8000;
const PCM_MAX = 0x7fff;

interface WordPair {
  low: number;
  high: number;
}

function u32(value: number): number {
  return value >>> 0;
}

function s32(value: number): number {
  return value | 0;
}

function signedPair(value: number): WordPair {
  const low = u32(value);
  return {low, high: value < 0 ? 0xffff_ffff : 0};
}

/** The ARM helper at 0x4a0c: low 64 bits of a 64x64-bit product. */
function multiplyLow64(left: WordPair, right: WordPair): WordPair {
  const leftBits = (BigInt(left.high) << 32n) | BigInt(left.low);
  const rightBits = (BigInt(right.high) << 32n) | BigInt(right.low);
  const product = BigInt.asUintN(64, leftBits * rightBits);
  return {
    low: Number(product & U32_MASK),
    high: Number((product >> 32n) & U32_MASK),
  };
}

/** ARM ADCS: add two words and the incoming carry, returning the new carry. */
function addWithCarry(left: number, right: number, carryIn: number): {
  value: number;
  carry: number;
} {
  const sum = BigInt(u32(left)) + BigInt(u32(right)) + BigInt(carryIn);
  return {
    value: Number(sum & U32_MASK),
    carry: sum > U32_MASK ? 1 : 0,
  };
}

/** ARM ASRS #31: sign-extend a word and expose bit 30 as the carry flag. */
function arithmeticShiftRight31(value: number): {value: number; carry: number} {
  const word = u32(value);
  return {value: s32(word) >> 31, carry: (word >>> 30) & 1};
}

/**
 * Executes the recovered Thumb sequence at 0x3790–0x3876.
 *
 * This deliberately models the native register/flag sequence rather than
 * replacing it with Math.sin() or a floating-point Taylor approximation.
 * The result is a signed Q15 sample, saturated exactly as the native helper.
 */
export function calculateAcousticSineQ15(inputAngle: number): number {
  const {angle, negate} = reduceAcousticSineAngle(inputAngle);
  const x = s32(angle);

  // 37b2–37be: Q15 rounding bias and signed-16 output bounds.
  const roundingBias = Q15_ROUNDING_BIAS;
  const outputMin = PCM_MIN;
  const outputMax = PCM_MAX;

  // 37e4–37f4: form the signed 64-bit value x * 2^17.
  const xWord = u32(x);
  const xShifted: WordPair = {
    low: u32(xWord << 17),
    high: u32(x >> 15),
  };
  let carry = (xWord >>> 15) & 1; // C from LSLS x, #17 at 37ec.

  // 37f6–3802: first low-64 multiply; retain its high word and ADC carry.
  const squareProduct = multiplyLow64(xShifted, signedPair(x));
  let adjustedSquare = addWithCarry(squareProduct.high, 0, carry);
  const squareSign = arithmeticShiftRight31(adjustedSquare.value);
  const squarePair: WordPair = {
    low: u32(adjustedSquare.value),
    high: u32(squareSign.value),
  };

  // 3804–3814: multiply x*2^17 by the adjusted square high word.
  const cubeProduct = multiplyLow64(xShifted, squarePair);
  adjustedSquare = addWithCarry(
    cubeProduct.high,
    0,
    squareSign.carry,
  );
  const cubeSign = arithmeticShiftRight31(adjustedSquare.value);
  const cubePair: WordPair = {
    low: u32(adjustedSquare.value),
    high: u32(cubeSign.value),
  };

  // 3816–3828: multiply adjusted square by adjusted cube, then shift Q15.
  const fifthProduct = multiplyLow64(squarePair, cubePair);
  const shiftedLow = u32(fifthProduct.low >>> 15);
  const shiftedHigh = u32(fifthProduct.high << 17);
  carry = (fifthProduct.high >>> 15) & 1;
  const shifted = addWithCarry(u32(shiftedLow | shiftedHigh), 0, carry);
  const shiftedSign = arithmeticShiftRight31(shifted.value);
  const fifthBase: WordPair = {
    low: shifted.value,
    high: u32(shiftedSign.value),
  };

  // 382a–383e: quintic term, coefficient +273, rounded right by 15.
  const quinticProduct = multiplyLow64(
    fifthBase,
    signedPair(SINE_QUINTIC_COEFFICIENT),
  );
  let rounded = addWithCarry(quinticProduct.low, roundingBias, 0);
  const roundedHigh = addWithCarry(quinticProduct.high, 0, rounded.carry);
  const quinticWord = u32(
    (rounded.value >>> 15) | (roundedHigh.value << 17),
  );

  // 3840–3856: cubic term, coefficient -5460, rounded right by 15.
  const cubicProduct = multiplyLow64(
    cubePair,
    signedPair(SINE_CUBIC_COEFFICIENT),
  );
  rounded = addWithCarry(cubicProduct.low, roundingBias, 0);
  const cubicHigh = addWithCarry(cubicProduct.high, 0, rounded.carry);
  const cubicWord = u32(
    (rounded.value >>> 15) | (cubicHigh.value << 17),
  );

  // 3858–3866: x + cubic + quintic, followed by the native sign selection.
  const polynomial = u32(u32(x) + cubicWord + quinticWord);
  let result = negate ? u32(-s32(polynomial)) : polynomial;

  // 3868–3876: signed saturation to [-32768, 32767].
  result = s32(result);
  if (result <= outputMin) result = outputMin;
  if (result >= outputMax) result = outputMax;
  return result;
}
