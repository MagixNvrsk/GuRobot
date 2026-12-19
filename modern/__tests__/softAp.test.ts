import {isGuRobotHotspot} from '../src/services/softAp';

describe('isGuRobotHotspot', () => {
  it('recognizes the legacy GuRobot prefix regardless of case', () => {
    expect(isGuRobotHotspot('GuRobot_123')).toBe(true);
    expect(isGuRobotHotspot('gurobot_abc')).toBe(true);
    expect(isGuRobotHotspot('GUROBOT-SETUP')).toBe(true);
  });

  it('ignores surrounding whitespace', () => {
    expect(isGuRobotHotspot('  GuRobot_123  ')).toBe(true);
  });

  it('does not classify ordinary Wi-Fi networks as robot hotspots', () => {
    expect(isGuRobotHotspot('Home_WiFi')).toBe(false);
    expect(isGuRobotHotspot('')).toBe(false);
  });
});
