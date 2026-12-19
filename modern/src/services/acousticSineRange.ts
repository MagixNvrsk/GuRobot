/**
 * Exact 32-bit range reduction recovered from ARMv7 helper 0x3706.
 *
 * This ports only the reciprocal-based quotient and quadrant folding.
 * It does not evaluate the native polynomial and is not an audio encoder.
 */
const RECIPROCAL_SIGNED = -0x5d069adb; // bit pattern 0xA2F96525
const ANGLE_PERIOD = 0x32440;
const HALF_TURN = 0x19220;
const POSITIVE_QUADRANT_LIMIT = 0xc911;
const NEGATIVE_QUADRANT_LIMIT = -0xc910;
const QUOTIENT_SHIFT = 17n;
const QUOTIENT_DIVISOR = 1n << QUOTIENT_SHIFT;

/** Divide an integer by a positive integer with ARM SDIV-style truncation. */
function divideTowardZero(numerator: bigint, denominator: bigint): bigint {
  return numerator < 0n
    ? -((-numerator) / denominator)
    : numerator / denominator;
}

export interface AcousticSineRangeReduction {
  /** Signed central angle passed to the native polynomial. */
  angle: number;
  /** Native helper applies this sign after evaluating the polynomial. */
  negate: boolean;
  /** Whole-turn quotient estimated by SMMLA and corrected by ASR/add. */
  turns: number;
}

/**
 * Mirrors:
 *   SMMLA(q, 0xA2F96525, angle, angle)
 *   q = truncTowardZero(q / 2^17)
 *   remainder = angle - q * 0x32440 (32-bit MLS)
 * followed by the native half-turn/quadrant folds.
 */
export function reduceAcousticSineAngle(
  inputAngle: number,
): AcousticSineRangeReduction {
  if (
    !Number.isInteger(inputAngle) ||
    inputAngle < -0x80000000 ||
    inputAngle > 0x7fffffff
  ) {
    throw new RangeError('inputAngle must be a signed 32-bit integer.');
  }

  const x = BigInt(inputAngle);
  const highSignedProduct = (BigInt(RECIPROCAL_SIGNED) * x) >> 32n;
  const reciprocalAccumulator = x + highSignedProduct;
  const turnsBig = divideTowardZero(
    reciprocalAccumulator,
    QUOTIENT_DIVISOR,
  );
  const turns = Number(turnsBig);

  // MLS writes a 32-bit register, so preserve its wraparound semantics.
  let remainder = Number(BigInt.asIntN(32, x - turnsBig * BigInt(ANGLE_PERIOD)));

  if (remainder < 0) {
    remainder += ANGLE_PERIOD;
  }
  if (remainder > HALF_TURN) {
    remainder -= ANGLE_PERIOD;
  }

  let negate = false;
  if (remainder >= POSITIVE_QUADRANT_LIMIT) {
    remainder -= HALF_TURN;
    negate = true;
  } else if (remainder < NEGATIVE_QUADRANT_LIMIT) {
    remainder += HALF_TURN;
    negate = true;
  }

  return {angle: remainder, negate, turns};
}
