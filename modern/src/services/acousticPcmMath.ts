/**
 * Q15 multiply/window stages recovered from ARMv7 encoder_getpcm.
 *
 * The sine approximation itself is implemented separately; these helpers
 * preserve the native SMLAL + 0x4000 + arithmetic-shift-by-15 order.
 * This module is forensic reference code only and performs no audio I/O.
 */

const Q15_ONE = 0x8000;
const Q15_ROUNDING_BIAS = 0x4000;
const Q15_MIN = -0x8000;
const Q15_MAX = 0x7fff;
const WINDOW_BASE = 0x451f;
const WINDOW_DEPTH = 0x3ae1;

function assertQ15(value: number, name: string): void {
  if (!Number.isInteger(value) || value < Q15_MIN || value > Q15_MAX) {
    throw new RangeError(name + ' must be a signed Q15 integer.');
  }
}

/**
 * Mirrors signed SMLAL(product, 0x4000) followed by arithmetic >> 15.
 * For signed Q15 operands the intermediate is safely exact in JS Number.
 */
export function multiplyQ15Rounded(left: number, right: number): number {
  assertQ15(left, 'left');
  // The recovered window can equal 0x8000 (unity), which is the
  // representable positive endpoint for this unsigned-magnitude factor.
  if (!Number.isInteger(right) || right < Q15_MIN || right > Q15_ONE) {
    throw new RangeError('right must be a Q15 factor in the supported range.');
  }
  return Math.floor((left * right + Q15_ROUNDING_BIAS) / Q15_ONE);
}

/** windowScale = 0x451f - roundQ15(cosineQ15 * 0x3ae1). */
export function calculateAcousticWindowScaleQ15(
  cosineQ15: number,
): number {
  assertQ15(cosineQ15, 'cosineQ15');
  return WINDOW_BASE - multiplyQ15Rounded(cosineQ15, WINDOW_DEPTH);
}

/** Applies the recovered window multiplier to one signed Q15 tone sample. */
export function applyAcousticWindowQ15(
  toneQ15: number,
  windowScaleQ15: number,
): number {
  assertQ15(toneQ15, 'toneQ15');
  if (!Number.isInteger(windowScaleQ15) || windowScaleQ15 < 0 || windowScaleQ15 > Q15_ONE) {
    throw new RangeError('windowScaleQ15 must be between 0 and 32768.');
  }
  return multiplyQ15Rounded(toneQ15, windowScaleQ15);
}

/** Clamp a computed sample to the signed 16-bit range before PCM storage. */
export function saturateAcousticPcm16(sample: number): number {
  if (!Number.isFinite(sample)) {
    throw new RangeError('PCM sample must be finite.');
  }
  return Math.max(Q15_MIN, Math.min(Q15_MAX, Math.trunc(sample)));
}
