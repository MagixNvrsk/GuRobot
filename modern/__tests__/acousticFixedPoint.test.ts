import {
  ACOUSTIC_ANGLE_SCALE,
  calculateAcousticPositionAngle,
  calculateAcousticToneAngle,
  divideSignedIntegerTruncating,
} from '../src/services/acousticFixedPoint';

describe('recovered acoustic fixed-point angle scaling', () => {
  it('uses the native 0x32440 angle scale', () => {
    expect(ACOUSTIC_ANGLE_SCALE).toBe(205888);
  });

  it('maps the first and last sample of a block to the expected angle endpoints', () => {
    expect(calculateAcousticPositionAngle(0, 2048)).toBe(0);
    expect(calculateAcousticPositionAngle(2047, 2048)).toBe(205888);
  });

  it('matches signed division truncation for the position angle', () => {
    expect(calculateAcousticPositionAngle(1024, 2048)).toBe(
      Math.trunc((1024 * 205888) / 2047),
    );
  });

  it('scales the tone phase by the configured sample rate', () => {
    const phase = 2047 * 11500;
    expect(calculateAcousticToneAngle(phase, 32000)).toBe(
      Math.trunc((phase * 205888) / 32000),
    );
  });

  it('truncates negative signed quotients toward zero, like native signed division', () => {
    expect(divideSignedIntegerTruncating(-7, 3)).toBe(-2);
    expect(divideSignedIntegerTruncating(7, -3)).toBe(-2);
    expect(divideSignedIntegerTruncating(-7, -3)).toBe(2);
  });

  it('rejects zero divisors and values outside the exact JS integer range', () => {
    expect(() => divideSignedIntegerTruncating(1, 0)).toThrow(RangeError);
    expect(() => divideSignedIntegerTruncating(Number.MAX_SAFE_INTEGER + 1, 2))
      .toThrow(RangeError);
  });

  it('rejects invalid sample indices and non-positive sample rates', () => {
    expect(() => calculateAcousticPositionAngle(2048, 2048)).toThrow(RangeError);
    expect(() => calculateAcousticPositionAngle(0, 1)).toThrow(RangeError);
    expect(() => calculateAcousticToneAngle(10, 0)).toThrow(RangeError);
  });
});
