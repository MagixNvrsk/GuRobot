import {
  ACOUSTIC_PROVISIONING_PLAYBACK_COUNT,
  playAcousticProvisioningWavAndDiscover,
} from '../src/services/acousticProvisioningSession';
import * as audio from '../src/services/acousticAudio';
import * as udp from '../src/services/udpDiscovery';

jest.mock('../src/services/acousticAudio', () => ({
  isAcousticAudioPlaybackAvailable: jest.fn(),
  playAcousticWav: jest.fn(),
  stopAcousticAudio: jest.fn(),
}));
jest.mock('../src/services/udpDiscovery', () => ({
  isUdpDiscoveryAvailable: jest.fn(),
  startUdpDiscovery: jest.fn(),
  stopUdpDiscovery: jest.fn(),
  subscribeToUdpDiscovery: jest.fn(),
}));

const audioMock = audio as jest.Mocked<typeof audio>;
const udpMock = udp as jest.Mocked<typeof udp>;

describe('playAcousticProvisioningWavAndDiscover', () => {
  beforeEach(() => {
    jest.clearAllMocks();
    audioMock.isAcousticAudioPlaybackAvailable.mockReturnValue(true);
    audioMock.playAcousticWav.mockResolvedValue(undefined);
    audioMock.stopAcousticAudio.mockResolvedValue(undefined);
    udpMock.isUdpDiscoveryAvailable.mockReturnValue(true);
    udpMock.startUdpDiscovery.mockResolvedValue(undefined);
    udpMock.stopUdpDiscovery.mockResolvedValue(undefined);
    udpMock.subscribeToUdpDiscovery.mockReturnValue({remove: jest.fn()});
  });

  it('starts listening before playing and repeats the signal five times', async () => {
    const device = {
      uuid: 'GU101-TEST',
      address: '192.168.1.20',
      port: 12476,
      data: 'GU101-TEST',
      receivedAt: 1,
    };
    let onDevice: ((value: typeof device) => void) | undefined;
    udpMock.subscribeToUdpDiscovery.mockImplementation(callback => {
      onDevice = callback;
      return {remove: jest.fn()};
    });
    audioMock.playAcousticWav.mockImplementation(async () => {
      if (audioMock.playAcousticWav.mock.calls.length === 2) {
        onDevice?.(device);
      }
    });

    await expect(playAcousticProvisioningWavAndDiscover('/tmp/reference.wav'))
      .resolves.toEqual(device);

    expect(udpMock.startUdpDiscovery).toHaveBeenCalledTimes(1);
    expect(audioMock.playAcousticWav).toHaveBeenCalledTimes(2);
    expect(audioMock.playAcousticWav).toHaveBeenCalledWith('/tmp/reference.wav');
    expect(udpMock.stopUdpDiscovery).toHaveBeenCalledTimes(1);
    expect(audioMock.stopAcousticAudio).toHaveBeenCalledTimes(1);
    expect(ACOUSTIC_PROVISIONING_PLAYBACK_COUNT).toBe(5);
  });

  it('rejects empty paths before touching native services', async () => {
    await expect(playAcousticProvisioningWavAndDiscover('  '))
      .rejects.toThrow('ACOUSTIC_WAV_PATH_REQUIRED');
    expect(udpMock.startUdpDiscovery).not.toHaveBeenCalled();
    expect(audioMock.playAcousticWav).not.toHaveBeenCalled();
  });

  it('rejects when either native capability is missing', async () => {
    audioMock.isAcousticAudioPlaybackAvailable.mockReturnValue(false);
    await expect(playAcousticProvisioningWavAndDiscover('/tmp/reference.wav'))
      .rejects.toThrow('ACOUSTIC_AUDIO_UNAVAILABLE');

    audioMock.isAcousticAudioPlaybackAvailable.mockReturnValue(true);
    udpMock.isUdpDiscoveryAvailable.mockReturnValue(false);
    await expect(playAcousticProvisioningWavAndDiscover('/tmp/reference.wav'))
      .rejects.toThrow('UDP_DISCOVERY_UNAVAILABLE');
  });
});
