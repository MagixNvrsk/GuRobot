/** Legacy SoftAP SSIDs are recognized by the original app's GuRobot prefix check. */
export function isGuRobotHotspot(ssid: string): boolean {
  const normalized = ssid.trim().toLowerCase();
  return normalized.startsWith('gurobot_') || normalized.startsWith('gurobot');
}
