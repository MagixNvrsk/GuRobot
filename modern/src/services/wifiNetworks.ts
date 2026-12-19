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
};

const wifiNative = NativeModules.GuRobotWifi as WifiNativeModule | undefined;

export async function scanWifiNetworks(): Promise<WifiScanResult> {
  if (Platform.OS !== 'android' || !wifiNative) {
    throw new Error('Wi-Fi scanning is only available in the Android app');
  }

  const permission = await PermissionsAndroid.request(
    PermissionsAndroid.PERMISSIONS.ACCESS_FINE_LOCATION,
    {
      title: 'Nearby Wi-Fi networks',
      message: 'GuRobot needs location permission because Android requires it to scan nearby Wi-Fi networks.',
      buttonPositive: 'Allow',
      buttonNegative: 'Cancel',
    },
  );

  if (permission !== PermissionsAndroid.RESULTS.GRANTED) {
    throw new Error('Location permission was not granted');
  }

  return wifiNative.scanNetworks();
}
