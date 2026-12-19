import React, {useEffect, useState} from 'react';
import {
  Pressable,
  ScrollView,
  StatusBar,
  StyleSheet,
  Text,
  View,
} from 'react-native';
import {
  isUdpDiscoveryAvailable,
  startUdpDiscovery,
  stopUdpDiscovery,
  subscribeToUdpDiscovery,
} from './src/services/udpDiscovery';
import type {DiscoveredDevice} from './src/services/udpDiscovery';
import {scanWifiNetworks} from './src/services/wifiNetworks';
import type {WifiNetwork} from './src/services/wifiNetworks';

type TabName = 'Home' | 'Voicemail' | 'Device';

const screens: Record<TabName, string[]> = {
  Home: ['AlbumGroup', 'AlbumDetail', 'StoryPlayer', 'CollectAudio'],
  Voicemail: ['DialogRecord', 'InviteMember', 'MsgNofification'],
  Device: [
    'DeviceInfo',
    'ChooseWiFi',
    'WifiSettings',
    'ApBindDevice',
    'VoiceCodeBind',
    'SoundBind',
    'OtaUpgrade',
    'FamilyCircle',
    'AlarmClock',
    'ChildrenLock',
    'EmailAuth',
    'MultipleLanguage',
    'RegionSelect',
    'DeviceSetting',
    'EditProfile',
  ],
};

export default function App() {
  const [tab, setTab] = useState<TabName>('Home');

  return (
    <View style={styles.root}>
      <StatusBar barStyle="dark-content" backgroundColor="#F4F6FA" />
      <View style={styles.header}>
        <Text style={styles.eyebrow}>RECOVERED APPLICATION</Text>
        <Text style={styles.title}>GuRobot</Text>
        <Text style={styles.subtitle}>Modern Android reconstruction · RN 0.89.1</Text>
      </View>

      <View style={styles.tabs}>
        {(['Home', 'Voicemail', 'Device'] as TabName[]).map(item => (
          <Pressable
            key={item}
            onPress={() => setTab(item)}
            style={[styles.tab, tab === item && styles.tabActive]}>
            <Text style={[styles.tabText, tab === item && styles.tabTextActive]}>
              {item}
            </Text>
          </Pressable>
        ))}
      </View>

      <ScrollView contentContainerStyle={styles.content}>
        <Text style={styles.sectionTitle}>{tab}</Text>
        <Text style={styles.description}>
          Recovered route inventory. Screen behavior and backend integration are being
          rebuilt from the original APK.
        </Text>
        {tab === 'Device' && (
          <>
            <WifiScanPanel />
            <DeviceDiscoveryPanel />
          </>
        )}
        {screens[tab].map((screen, index) => (
          <View key={screen} style={styles.screenRow}>
            <View style={styles.number}>
              <Text style={styles.numberText}>{String(index + 1).padStart(2, '0')}</Text>
            </View>
            <Text style={styles.screenName}>{screen}</Text>
            <Text style={styles.status}>PENDING</Text>
          </View>
        ))}
      </ScrollView>

      <View style={styles.footer}>
        <Text style={styles.footerText}>Original APK: 1.0.1 · Package: com.gurobot</Text>
      </View>
    </View>
  );
}



function WifiScanPanel() {
  const [networks, setNetworks] = useState<WifiNetwork[]>([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');
  const [scanUpdated, setScanUpdated] = useState<boolean | null>(null);

  const scan = async () => {
    setLoading(true);
    setError('');
    try {
      const result = await scanWifiNetworks();
      setNetworks(result.networks);
      setScanUpdated(result.updated);
    } catch (reason) {
      setError(reason instanceof Error ? reason.message : 'Wi-Fi scan failed');
    } finally {
      setLoading(false);
    }
  };

  return (
    <View style={styles.discoveryCard}>
      <Text style={styles.discoveryTitle}>Wi-Fi setup</Text>
      <Text style={styles.discoveryDescription}>
        Scan nearby networks before sending the selected network credentials to a new device.
      </Text>
      <Pressable
        accessibilityRole="button"
        onPress={scan}
        disabled={loading}
        style={[styles.discoveryButton, loading && styles.discoveryButtonDisabled]}>
        <Text style={styles.discoveryButtonText}>
          {loading ? 'Scanning…' : 'Scan Wi-Fi networks'}
        </Text>
      </Pressable>
      {error ? <Text style={styles.discoveryError}>{error}</Text> : null}
      {scanUpdated === false ? (
        <Text style={styles.discoveryFootnote}>Android returned cached scan results; try again in a moment for a fresh scan.</Text>
      ) : null}
      <Text style={styles.discoveryCount}>{networks.length} network(s) found</Text>
      {networks.map(network => (
        <View key={network.bssid || network.ssid} style={styles.deviceResult}>
          <View style={styles.deviceResultText}>
            <Text style={styles.deviceUuid}>{network.ssid}</Text>
            <Text style={styles.deviceAddress}>
              {network.capabilities || 'Security not reported'} · Signal {network.level} dBm
            </Text>
          </View>
        </View>
      ))}
      <Text style={styles.discoveryFootnote}>
        Network scanning is implemented. Credential entry and acoustic provisioning are the next steps.
      </Text>
    </View>
  );
}

function DeviceDiscoveryPanel() {
  const [active, setActive] = useState(false);
  const [devices, setDevices] = useState<DiscoveredDevice[]>([]);
  const [error, setError] = useState('');

  useEffect(() => {
    const subscription = subscribeToUdpDiscovery(
      device => {
        setDevices(current => {
          const next = new Map(current.map(item => [item.uuid, item]));
          next.set(device.uuid, device);
          return Array.from(next.values()).sort((a, b) => b.receivedAt - a.receivedAt);
        });
      },
      message => setError(message),
    );
    return () => {
      subscription.remove();
      stopUdpDiscovery().catch(() => undefined);
    };
  }, []);

  const toggleDiscovery = async () => {
    setError('');
    try {
      if (active) {
        await stopUdpDiscovery();
        setActive(false);
      } else {
        await startUdpDiscovery();
        setActive(true);
      }
    } catch (reason) {
      setError(reason instanceof Error ? reason.message : 'Unable to start UDP discovery');
      setActive(false);
    }
  };

  return (
    <View style={styles.discoveryCard}>
      <Text style={styles.discoveryTitle}>Local device discovery</Text>
      <Text style={styles.discoveryDescription}>
        Listens for GuRobot devices on UDP port 12476. Devices must be on the same local network.
      </Text>
      <Pressable
        accessibilityRole="button"
        onPress={toggleDiscovery}
        disabled={!isUdpDiscoveryAvailable()}
        style={[
          styles.discoveryButton,
          active && styles.discoveryButtonActive,
          !isUdpDiscoveryAvailable() && styles.discoveryButtonDisabled,
        ]}>
        <Text style={styles.discoveryButtonText}>
          {!isUdpDiscoveryAvailable()
            ? 'Android native module unavailable'
            : active
              ? 'Stop discovery'
              : 'Search for devices'}
        </Text>
      </Pressable>
      {error ? <Text style={styles.discoveryError}>{error}</Text> : null}
      <Text style={styles.discoveryCount}>
        {active ? 'Listening' : 'Not searching'} · {devices.length} device(s) found
      </Text>
      {devices.map(device => (
        <View key={device.uuid} style={styles.deviceResult}>
          <View style={styles.deviceResultText}>
            <Text style={styles.deviceUuid}>{device.uuid}</Text>
            <Text style={styles.deviceAddress}>{device.address}:{device.port}</Text>
          </View>
          <Text style={styles.deviceFound}>FOUND</Text>
        </View>
      ))}
      <Text style={styles.discoveryFootnote}>
        Discovery is not authentication. Device binding will be confirmed by the secure account API.
      </Text>
    </View>
  );
}

const styles = StyleSheet.create({
  root: {flex: 1, backgroundColor: '#F4F6FA'},
  header: {paddingHorizontal: 24, paddingTop: 28, paddingBottom: 20},
  eyebrow: {fontSize: 11, letterSpacing: 1.6, fontWeight: '700', color: '#66758A'},
  title: {fontSize: 32, fontWeight: '800', color: '#17243A', marginTop: 8},
  subtitle: {fontSize: 13, color: '#66758A', marginTop: 5},
  tabs: {flexDirection: 'row', marginHorizontal: 20, padding: 5, borderRadius: 14, backgroundColor: '#E8EDF5'},
  tab: {flex: 1, alignItems: 'center', paddingVertical: 11, borderRadius: 10},
  tabActive: {backgroundColor: '#FFFFFF'},
  tabText: {fontSize: 14, fontWeight: '600', color: '#66758A'},
  tabTextActive: {color: '#1C4E9A'},
  content: {padding: 20, paddingBottom: 32},
  sectionTitle: {fontSize: 21, fontWeight: '700', color: '#17243A', marginBottom: 6},
  description: {fontSize: 13, lineHeight: 19, color: '#66758A', marginBottom: 18},
  screenRow: {flexDirection: 'row', alignItems: 'center', backgroundColor: '#FFFFFF', borderRadius: 12, padding: 13, marginBottom: 9},
  number: {width: 34, height: 34, borderRadius: 9, backgroundColor: '#EEF3FB', alignItems: 'center', justifyContent: 'center'},
  numberText: {fontSize: 11, fontWeight: '700', color: '#3768A8'},
  screenName: {flex: 1, marginLeft: 12, fontSize: 14, fontWeight: '600', color: '#25344A'},
  status: {fontSize: 9, fontWeight: '700', letterSpacing: 0.5, color: '#8B96A6'},
  footer: {padding: 14, alignItems: 'center', borderTopWidth: StyleSheet.hairlineWidth, borderTopColor: '#DDE3EC'},
  footerText: {fontSize: 11, color: '#8390A2'},
  discoveryCard: {backgroundColor: '#FFFFFF', borderRadius: 16, padding: 16, marginBottom: 20, borderWidth: 1, borderColor: '#DDE6F2'},
  discoveryTitle: {fontSize: 16, fontWeight: '700', color: '#17243A'},
  discoveryDescription: {fontSize: 12, lineHeight: 18, color: '#66758A', marginTop: 6},
  discoveryButton: {backgroundColor: '#1C4E9A', borderRadius: 10, paddingVertical: 12, alignItems: 'center', marginTop: 14},
  discoveryButtonActive: {backgroundColor: '#8B3F36'},
  discoveryButtonDisabled: {backgroundColor: '#9AA5B4'},
  discoveryButtonText: {fontSize: 13, fontWeight: '700', color: '#FFFFFF'},
  discoveryCount: {fontSize: 12, color: '#53657D', marginTop: 12},
  discoveryError: {fontSize: 12, color: '#B42318', marginTop: 8},
  deviceResult: {flexDirection: 'row', alignItems: 'center', paddingVertical: 10, borderTopWidth: StyleSheet.hairlineWidth, borderTopColor: '#E5EAF1', marginTop: 8},
  deviceResultText: {flex: 1},
  deviceUuid: {fontSize: 13, fontWeight: '600', color: '#25344A'},
  deviceAddress: {fontSize: 11, color: '#66758A', marginTop: 3},
  deviceFound: {fontSize: 9, fontWeight: '800', letterSpacing: 0.6, color: '#26734D'},
  discoveryFootnote: {fontSize: 10, lineHeight: 15, color: '#8390A2', marginTop: 12},
});
