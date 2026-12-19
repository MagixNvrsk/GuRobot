import {
  applyAcousticWindowQ15,
  calculateAcousticWindowScaleQ15,
  multiplyQ15Rounded,
  saturateAcousticPcm16,
} from '../src/services/acousticPcmMath';

describe('recovered acoustic Q15 PCM stages', () => {
  it('uses native signed rounding after adding 0x4000', () => {
    expect(multiplyQ15Rounded(16384, 16384)).toBe(8192);
    expect(multiplyQ15Rounded(-16384, 16384)).toBe(-8192);
    expect(multiplyQ15Rounded(-1, 16384)).toBe(0);
  });

  it('reconstructs the non-zero-edge raised-cosine window coefficients', () => {
    expect(calculateAcousticWindowScaleQ15(32767)).toBe(2622);
    expect(calculateAcousticWindowScaleQ15(0)).toBe(17695);
    expect(calculateAcousticWindowScaleQ15(-32768)).toBe(32768);
  });

  it('applies the window using the native Q15 multiply order', () => {
    expect(applyAcousticWindowQ15(16384, 32768)).toBe(16384);
    expect(applyAcousticWindowQ15(16384, 2623)).toBe(
      Math.floor((16384 * 2623 + 0x4000) / 0x8000),
    );
  });

  it('saturates PCM output to signed 16-bit range', () => {
    expect(saturateAcousticPcm16(40000)).toBe(32767);
    expect(saturateAcousticPcm16(-40000)).toBe(-32768);
    expect(saturateAcousticPcm16(123.9)).toBe(123);
  });

  it('rejects values outside the supported Q15 domain', () => {
    expect(() => multiplyQ15Rounded(32768, 1)).toThrow(RangeError);
    expect(() => applyAcousticWindowQ15(1, 32769)).toThrow(RangeError);
    expect(() => saturateAcousticPcm16(Number.NaN)).toThrow(RangeError);
  });
});
