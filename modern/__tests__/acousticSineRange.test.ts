import {reduceAcousticSineAngle} from '../src/services/acousticSineRange';

describe('ARM acoustic sine range reduction at 0x3790', () => {
  it('uses signed division and the recovered full-turn constant', () => {
    expect(reduceAcousticSineAngle(0)).toEqual({
      angle: 0,
      negate: false,
      turns: 0,
    });
    expect(reduceAcousticSineAngle(0x32440)).toEqual({
      angle: 0,
      negate: false,
      turns: 1,
    });
    expect(reduceAcousticSineAngle(-0x32440)).toEqual({
      angle: 0,
      negate: false,
      turns: -1,
    });
  });

  it('preserves the native quadrant thresholds', () => {
    expect(reduceAcousticSineAngle(0xc910)).toEqual({
      angle: 0xc910,
      negate: false,
      turns: 0,
    });
    expect(reduceAcousticSineAngle(0xc911)).toEqual({
      angle: 0xc911 - 0x19220,
      negate: true,
      turns: 0,
    });
    expect(reduceAcousticSineAngle(-0xc910)).toEqual({
      angle: -0xc910,
      negate: false,
      turns: 0,
    });
    expect(reduceAcousticSineAngle(-0xc911)).toEqual({
      angle: -0xc911 + 0x19220,
      negate: true,
      turns: 0,
    });
  });

  it('handles signed turns and large signed-32-bit inputs', () => {
    expect(reduceAcousticSineAngle(1_000_000)).toEqual({
      angle: -29440,
      negate: false,
      turns: 4,
    });
    expect(reduceAcousticSineAngle(-1_000_000)).toEqual({
      angle: 29440,
      negate: false,
      turns: -4,
    });
    expect(reduceAcousticSineAngle(0x7fffffff)).toEqual({
      angle: -31137,
      negate: true,
      turns: 10430,
    });
    expect(reduceAcousticSineAngle(-0x80000000)).toEqual({
      angle: 31136,
      negate: true,
      turns: -10430,
    });
  });

  it('rejects inputs outside the native signed 32-bit domain', () => {
    expect(() => reduceAcousticSineAngle(0x80000000)).toThrow(RangeError);
    expect(() => reduceAcousticSineAngle(-0x80000001)).toThrow(RangeError);
    expect(() => reduceAcousticSineAngle(1.5)).toThrow(RangeError);
  });
});
