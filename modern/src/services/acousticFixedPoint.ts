/**
 * Integer angle scaling recovered from the original ARMv7 libsound.so.
 *
 * For the observed 32 kHz / 2048-sample configuration, all products remain
 * within JavaScript's exact-integer range. This module intentionally accepts
 * only safe integers and is a forensic reference, not a production encoder.
 *
 * Native call sites:
 *   positionAngle = (sampleIndex * 0x32440) / (sampleCount - 1)
 *   toneAngle     = (phaseAccumulator * 0x32440) / sampleRate
 *
 * The native signed 64-bit divide truncates toward zero.
 */

export const ACOUSTIC_ANGLE_SCALE = 0x32440;

function assertSafeInteger(value: number, name: string): void {
  if (!Number.isSafeInteger(value)) {
    throw new RangeError(name + ' must be a safe integer.');
  }
}

/** Mirrors the native signed division result for values exactly representable here. */
export function divideSignedIntegerTruncating(
  numerator: number,
  denominator: number,
): number {
  assertSafeInteger(numerator, 'numerator');
  assertSafeInteger(denominator, 'denominator');

  if (denominator === 0) {
    throw new RangeError('Native angle scaling divides by zero.');
  }

  const quotient = Math.trunc(numerator / denominator);
  assertSafeInteger(quotient, 'quotient');
  return quotient;
}

/** Angle used by the block-position window; valid indices are 0..sampleCount-1. */
export function calculateAcousticPositionAngle(
  sampleIndex: number,
  sampleCount: number,
): number {
  assertSafeInteger(sampleIndex, 'sampleIndex');
  assertSafeInteger(sampleCount, 'sampleCount');

  if (sampleCount < 2 || sampleIndex < 0 || sampleIndex >= sampleCount) {
    throw new RangeError('sampleIndex must be inside a block of at least two samples.');
  }

  const numerator = sampleIndex * ACOUSTIC_ANGLE_SCALE;
  assertSafeInteger(numerator, 'position numerator');
  return divideSignedIntegerTruncating(numerator, sampleCount - 1);
}

/** Angle used by the tone oscillator; phase is advanced by frequency per sample. */
export function calculateAcousticToneAngle(
  phaseAccumulator: number,
  sampleRate: number,
): number {
  assertSafeInteger(phaseAccumulator, 'phaseAccumulator');
  assertSafeInteger(sampleRate, 'sampleRate');

  if (sampleRate <= 0) {
    throw new RangeError('sampleRate must be positive.');
  }

  const numerator = phaseAccumulator * ACOUSTIC_ANGLE_SCALE;
  assertSafeInteger(numerator, 'tone numerator');
  return divideSignedIntegerTruncating(numerator, sampleRate);
}
