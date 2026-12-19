import {NativeEventEmitter, NativeModules, Platform} from 'react-native';

export const GUROBOT_DISCOVERY_PORT = 12476;
export const GUROBOT_DISCOVERY_EVENT = 'YxgReceiveUdpData';

export type DiscoveredDevice = {
  uuid: string;
  address: string;
  port: number;
  data: string;
  receivedAt: number;
};

type UdpNativeModule = {
  startServer(port: number): Promise<boolean>;
  stopServer(): Promise<boolean>;
};

const nativeModule = NativeModules.GuRobotUdp as UdpNativeModule | undefined;
const emitter = nativeModule ? new NativeEventEmitter(NativeModules.GuRobotUdp) : null;

export function isUdpDiscoveryAvailable(): boolean {
  return Platform.OS === 'android' && Boolean(nativeModule && emitter);
}

export async function startUdpDiscovery(): Promise<void> {
  if (!nativeModule) {
    throw new Error('UDP discovery native module is not installed');
  }
  await nativeModule.startServer(GUROBOT_DISCOVERY_PORT);
}

export async function stopUdpDiscovery(): Promise<void> {
  if (nativeModule) {
    await nativeModule.stopServer();
  }
}

export function subscribeToUdpDiscovery(
  onDevice: (device: DiscoveredDevice) => void,
  onError?: (message: string) => void,
): {remove: () => void} {
  if (!emitter) {
    return {remove: () => undefined};
  }

  const deviceSubscription = emitter.addListener(
    'GuRobotUdpDevice',
    (rawEvent: Object) => {
      const event = rawEvent as unknown as DiscoveredDevice;
      if (
        typeof event.uuid === 'string' &&
        event.uuid.trim().length > 0 &&
        typeof event.address === 'string'
      ) {
        onDevice(event);
      }
    },
  );
  const errorSubscription = onError
    ? emitter.addListener('GuRobotUdpError', (event: {message?: string}) => {
        onError(event?.message || 'UDP discovery error');
      })
    : null;

  return {
    remove: () => {
      deviceSubscription.remove();
      errorSubscription?.remove();
    },
  };
}
