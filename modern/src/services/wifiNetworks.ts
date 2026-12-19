import {NativeModules, PermissionsAndroid, Platform} from 'react-native';

export type WifiNetwork = {
  ssid: string;
  bssid: string;
  frequency: number;
  level: number;
  capabilities: string;
};

type WifiScanResult = {
  networks: WifiNetwork[];
  updated: boolean;
};

type WifiNativeModule = {
  scanNetworks(): Promise<WifiScanResult>;
  getConnectedSsid(): Promise<string>;
  openWifiSettings(): Promise<boolean>;
};

export type WifiPermissionCopy = {
  permissionTitle: string;
  locationPermission: string;
  allow: string;
  cancel: string;
};

const wifiNative = NativeModules.GuRobotWifi as WifiNativeModule | undefined;

export async function scanWifiNetworks(copy: WifiPermissionCopy): Promise<WifiScanResult> {
  if (Platform.OS !== 'android' || !wifiNative) {
    throw new Error('SCAN_UNAVAILABLE');
  }

  const permission = await PermissionsAndroid.request(
    PermissionsAndroid.PERMISSIONS.ACCESS_FINE_LOCATION,
    {
      title: copy.permissionTitle,
      message: copy.locationPermission,
      buttonPositive: copy.allow,
      buttonNegative: copy.cancel,
    },
  );

  if (permission !== PermissionsAndroid.RESULTS.GRANTED) {
    throw new Error('PERMISSION_DENIED');
  }

  return wifiNative.scanNetworks();
}

export async function getConnectedWifiSsid(copy: WifiPermissionCopy): Promise<string> {
  if (Platform.OS !== 'android' || !wifiNative?.getConnectedSsid) {
    throw new Error('WIFI_STATE_UNAVAILABLE');
  }
  const permission = await PermissionsAndroid.request(
    PermissionsAndroid.PERMISSIONS.ACCESS_FINE_LOCATION,
    {
      title: copy.permissionTitle,
      message: copy.locationPermission,
      buttonPositive: copy.allow,
      buttonNegative: copy.cancel,
    },
  );
  if (permission !== PermissionsAndroid.RESULTS.GRANTED) {
    throw new Error('PERMISSION_DENIED');
  }
  return wifiNative.getConnectedSsid();
}

export async function openAndroidWifiSettings(): Promise<void> {
  if (Platform.OS !== 'android' || !wifiNative?.openWifiSettings) {
    throw new Error('WIFI_SETTINGS_UNAVAILABLE');
  }
  await wifiNative.openWifiSettings();
}

export function isGuRobotHotspot(ssid: string): boolean {
  const normalized = ssid.trim().toLowerCase();
  return normalized.startsWith('gurobot_') || normalized.startsWith('gurobot');
}
