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
    GUROBOT_DISCOVERY_EVENT,
    (payload: string) => {
      try {
        const parsed = JSON.parse(payload) as Record<string, unknown>;
        const uuid = typeof parsed.uuid === 'string' ? parsed.uuid.trim() : '';
        if (!uuid) return;
        // The legacy Android bridge emitted the raw JSON string. Preserve that
        // contract and add the sender address supplied by the modern native module
        // in a later protocol-compatible envelope when it is available.
        onDevice({
          uuid,
          address: typeof parsed.address === 'string' ? parsed.address : '',
          port: typeof parsed.port === 'number' ? parsed.port : 0,
          data: payload,
          receivedAt: Date.now(),
        });
      } catch {
        // Ignore non-JSON discovery datagrams.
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
