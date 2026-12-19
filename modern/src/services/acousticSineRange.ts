/**
 * ARMv5/ARMv7 acoustic sine angle reduction recovered from the
 * armeabi Thumb helper at 0x3790.
 *
 * The native routine uses signed 32-bit division by the fixed period,
 * normalizes a negative C/ARM remainder, folds to a signed half-turn,
 * then reflects the outer quadrants. This is only the angle-reduction
 * stage; it is not a complete or validated audio encoder.
 */
const ANGLE_PERIOD = 0x32440;
const HALF_TURN = 0x19220;
const POSITIVE_QUADRANT_LIMIT = 0xc911;
const NEGATIVE_QUADRANT_LIMIT = -0xc910;

/** ARM EABI signed division semantics: quotient truncates toward zero. */
function divideTowardZero(numerator: number, denominator: number): number {
  const quotient = numerator < 0
    ? -Math.floor(-numerator / denominator)
    : Math.floor(numerator / denominator);
  // Avoid JavaScript -0: ARM SDIV returns the integer zero bit pattern.
  return quotient === 0 ? 0 : quotient;
}

export interface AcousticSineRangeReduction {
  /** Signed central angle passed to the native polynomial. */
  angle: number;
  /** Native helper applies this sign after evaluating the polynomial. */
  negate: boolean;
  /** Quotient returned by the native signed 32-bit division helper. */
  turns: number;
}

/**
 * Mirrors the confirmed control flow in armeabi/libsound.so:
 *   turns = SDIV(inputAngle, 0x32440)
 *   remainder = inputAngle - turns * 0x32440
 *   if remainder < 0: remainder += 0x32440
 *   if remainder > 0x19220: remainder -= 0x32440
 *   reflect at +0xC911 / -0xC910 and record the sign.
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

  const turns = divideTowardZero(inputAngle, ANGLE_PERIOD);
  let remainder = inputAngle - turns * ANGLE_PERIOD;

  // ARM signed division returns a remainder with the dividend's sign.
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
