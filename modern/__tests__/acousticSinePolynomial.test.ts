import {calculateAcousticSineQ15} from '../src/services/acousticSinePolynomial';

describe('instruction-faithful acoustic sine helper at 0x3790', () => {
  it('returns exact zero and preserves small signed inputs', () => {
    expect(calculateAcousticSineQ15(0)).toBe(0);
    expect(calculateAcousticSineQ15(1)).toBe(1);
    expect(calculateAcousticSineQ15(-1)).toBe(-1);
    expect(calculateAcousticSineQ15(100)).toBe(100);
    expect(calculateAcousticSineQ15(-100)).toBe(-100);
  });

  it('matches deterministic Q15 vectors from the recovered integer sequence', () => {
    expect(calculateAcousticSineQ15(8192)).toBe(8107);
    expect(calculateAcousticSineQ15(16384)).toBe(15711);
    expect(calculateAcousticSineQ15(23170)).toBe(21288);
    expect(calculateAcousticSineQ15(25736)).toBe(23173);
    expect(calculateAcousticSineQ15(32768)).toBe(27581);
    expect(calculateAcousticSineQ15(-32768)).toBe(-27581);
  });

  it('applies the native quadrant fold and signed-16 saturation', () => {
    expect(calculateAcousticSineQ15(0xc910)).toBe(32767);
    expect(calculateAcousticSineQ15(0xc911)).toBe(32767);
    expect(calculateAcousticSineQ15(-0xc910)).toBe(-32768);
    expect(calculateAcousticSineQ15(-0xc911)).toBe(-32768);
  });

  it('rejects values outside the native signed 32-bit input domain', () => {
    expect(() => calculateAcousticSineQ15(0x80000000)).toThrow(RangeError);
    expect(() => calculateAcousticSineQ15(-0x80000001)).toThrow(RangeError);
    expect(() => calculateAcousticSineQ15(1.5)).toThrow(RangeError);
  });
});
