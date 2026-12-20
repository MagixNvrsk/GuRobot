import {NativeModules, Platform} from 'react-native';

type AudioNativeModule = {
  playWav(path: string): Promise<boolean>;
  stopPlayback(): Promise<boolean>;
  isPlaying(): Promise<boolean>;
};

const nativeAudio = NativeModules.GuRobotAudio as AudioNativeModule | undefined;

/**
 * Android playback adapter for WAV output from the recovered native-compatible
 * acoustic encoder. This does not create or validate credential audio.
 */
export function isAcousticAudioPlaybackAvailable(): boolean {
  return Platform.OS === 'android' && Boolean(nativeAudio);
}

export async function playAcousticWav(path: string): Promise<void> {
  if (Platform.OS !== 'android' || !nativeAudio) {
    throw new Error('ACOUSTIC_AUDIO_UNAVAILABLE');
  }
  if (!path || !path.trim()) {
    throw new Error('ACOUSTIC_WAV_PATH_REQUIRED');
  }
  await nativeAudio.playWav(path);
}

export async function stopAcousticAudio(): Promise<void> {
  if (Platform.OS !== 'android' || !nativeAudio) {
    return;
  }
  await nativeAudio.stopPlayback();
}

export async function isAcousticAudioPlaying(): Promise<boolean> {
  if (Platform.OS !== 'android' || !nativeAudio) {
    return false;
  }
  return nativeAudio.isPlaying();
}
