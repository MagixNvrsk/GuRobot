import {
  isAcousticAudioPlaybackAvailable,
  playAcousticWav,
  stopAcousticAudio,
} from './acousticAudio';
import {
  isUdpDiscoveryAvailable,
  startUdpDiscovery,
  stopUdpDiscovery,
  subscribeToUdpDiscovery,
} from './udpDiscovery';
import type {DiscoveredDevice} from './udpDiscovery';

export const ACOUSTIC_PROVISIONING_PLAYBACK_COUNT = 5;
export const ACOUSTIC_PROVISIONING_DISCOVERY_TIMEOUT_MS = 15000;

export type AcousticProvisioningProgress =
  | {stage: 'listening'; playback: 0; totalPlaybacks: 5}
  | {stage: 'playing'; playback: number; totalPlaybacks: 5}
  | {stage: 'device-found'; playback: number; totalPlaybacks: 5};

export type AcousticProvisioningOptions = {
  timeoutMs?: number;
  onProgress?: (progress: AcousticProvisioningProgress) => void;
};

type DiscoveryOutcome =
  | {kind: 'found'; device: DiscoveredDevice}
  | {kind: 'timeout'}
  | {kind: 'error'; message: string};

/**
 * Runs the legacy app's recovered discovery order for an already-generated
 * WAV: listen on UDP/12476, play the same signal up to five times, then wait
 * for the robot UUID. This function deliberately does not generate credentials
 * or create a WAV. Keep it out of the UI until the PCM encoder is validated
 * against the original libsound.so and a physical GU101.
 */
export async function playAcousticProvisioningWavAndDiscover(
  wavPath: string,
  options: AcousticProvisioningOptions = {},
): Promise<DiscoveredDevice> {
  const timeoutMs = options.timeoutMs ?? ACOUSTIC_PROVISIONING_DISCOVERY_TIMEOUT_MS;
  if (!wavPath || !wavPath.trim()) {
    throw new Error('ACOUSTIC_WAV_PATH_REQUIRED');
  }
  if (!Number.isInteger(timeoutMs) || timeoutMs <= 0) {
    throw new RangeError('Discovery timeout must be a positive integer.');
  }
  if (!isAcousticAudioPlaybackAvailable()) {
    throw new Error('ACOUSTIC_AUDIO_UNAVAILABLE');
  }
  if (!isUdpDiscoveryAvailable()) {
    throw new Error('UDP_DISCOVERY_UNAVAILABLE');
  }

  let timeoutHandle: ReturnType<typeof setTimeout> | undefined;
  let playbackCount = 0;
  let resolveOutcome: (outcome: DiscoveryOutcome) => void = () => undefined;
  const outcome = new Promise<DiscoveryOutcome>(resolve => {
    resolveOutcome = resolve;
  });
  const subscription = subscribeToUdpDiscovery(
    device => resolveOutcome({kind: 'found', device}),
    message => resolveOutcome({kind: 'error', message}),
  );

  const report = (stage: AcousticProvisioningProgress['stage']) => {
    options.onProgress?.({
      stage,
      playback: playbackCount,
      totalPlaybacks: ACOUSTIC_PROVISIONING_PLAYBACK_COUNT,
    } as AcousticProvisioningProgress);
  };

  try {
    timeoutHandle = setTimeout(
      () => resolveOutcome({kind: 'timeout'}),
      timeoutMs,
    );
    await startUdpDiscovery();
    report('listening');

    for (
      let attempt = 1;
      attempt <= ACOUSTIC_PROVISIONING_PLAYBACK_COUNT;
      attempt += 1
    ) {
      playbackCount = attempt;
      report('playing');

      const playback = playAcousticWav(wavPath).then(
        () => ({kind: 'played'} as const),
        error => ({kind: 'playback-error', error} as const),
      );
      const result = await Promise.race([playback, outcome]);

      if (result.kind === 'found') {
        report('device-found');
        return result.device;
      }
      if (result.kind === 'timeout') {
        throw new Error('GUROBOT_DISCOVERY_TIMEOUT');
      }
      if (result.kind === 'error') {
        throw new Error(result.message || 'GUROBOT_DISCOVERY_ERROR');
      }
      if (result.kind === 'playback-error') {
        throw result.error;
      }
    }

    const result = await outcome;
    if (result.kind === 'found') {
      report('device-found');
      return result.device;
    }
    if (result.kind === 'timeout') {
      throw new Error('GUROBOT_DISCOVERY_TIMEOUT');
    }
    throw new Error(result.kind === 'error' ? result.message : 'GUROBOT_DISCOVERY_ERROR');
  } finally {
    if (timeoutHandle !== undefined) clearTimeout(timeoutHandle);
    subscription.remove();
    await Promise.all([
      stopUdpDiscovery().catch(() => undefined),
      stopAcousticAudio().catch(() => undefined),
    ]);
  }
}
