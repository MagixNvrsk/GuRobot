import React, {useEffect, useRef, useState} from 'react';
import {
  NativeModules,
  PermissionsAndroid,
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
import {getConnectedWifiSsid, isGuRobotHotspot, openAndroidWifiSettings, scanWifiNetworks} from './src/services/wifiNetworks';
import type {WifiNetwork} from './src/services/wifiNetworks';
import {getTranslations, type AppLanguage} from './src/i18n';

type TabName = 'Home' | 'Voicemail' | 'Device';

const screens: Record<TabName, string[]> = {
  Home: ['AlbumGroup', 'AlbumDetail', 'StoryPlayer', 'CollectAudio'],
  Voicemail: ['DialogRecord', 'InviteMember', 'MsgNofification'],
  Device: [
    'DeviceInfo', 'ChooseWiFi', 'WifiSettings', 'ApBindDevice',
    'VoiceCodeBind', 'SoundBind', 'OtaUpgrade', 'FamilyCircle',
    'AlarmClock', 'ChildrenLock', 'EmailAuth', 'MultipleLanguage',
    'RegionSelect', 'DeviceSetting', 'EditProfile',
  ],
};

export default function App() {
  const [tab, setTab] = useState<TabName>('Home');
  const [language, setLanguage] = useState<AppLanguage>('ru');
  const [languageLoaded, setLanguageLoaded] = useState(false);
  const t = getTranslations(language);

  useEffect(() => {
    const errorUtils = (globalThis as any).ErrorUtils;
    const previousHandler = errorUtils?.getGlobalHandler?.();
    if (errorUtils?.setGlobalHandler) {
      errorUtils.setGlobalHandler((error: Error, isFatal?: boolean) => {
        const details = error?.stack || error?.message || String(error);
        NativeModules.GuRobotDiagnostics?.log(
          `${isFatal ? 'FATAL' : 'ERROR'} ${details}`,
          isFatal ? 'fatal' : 'error',
        )?.catch(() => undefined);
        previousHandler?.(error, isFatal);
      });
    }
    return () => {
      if (previousHandler && errorUtils?.setGlobalHandler) {
        errorUtils.setGlobalHandler(previousHandler);
      }
    };
  }, []);

  useEffect(() => {
    let mounted = true;
    const preferences = NativeModules.GuRobotPreferences;
    if (!preferences?.getLanguage) {
      setLanguageLoaded(true);
      return () => { mounted = false; };
    }
    preferences.getLanguage()
      .then((stored: string) => {
        if (mounted && (stored === 'ru' || stored === 'en')) {
          setLanguage(stored);
        }
      })
      .catch(() => undefined)
      .finally(() => {
        if (mounted) setLanguageLoaded(true);
      });
    return () => { mounted = false; };
  }, []);

  const changeLanguage = (next: AppLanguage) => {
    setLanguage(next);
    const preferences = NativeModules.GuRobotPreferences;
    if (preferences?.setLanguage) {
      preferences.setLanguage(next).catch(() => undefined);
    }
  };

  const tabLabels: Record<TabName, string> = {
    Home: t.tabHome,
    Voicemail: t.tabVoicemail,
    Device: t.tabDevice,
  };

  return (
    <View style={styles.root}>
      <StatusBar barStyle="dark-content" />
      <View style={styles.header}>
        <Text style={styles.eyebrow}>{t.appEyebrow}</Text>
        <Text style={styles.title}>{t.appTitle}</Text>
        <Text style={styles.subtitle}>{t.appSubtitle}</Text>
        <View style={styles.languageRow}>
          <Text style={styles.languageLabel}>{t.language}</Text>
          <View style={styles.languageSwitch}>
            <Pressable
              accessibilityRole="button"
              disabled={!languageLoaded}
              accessibilityState={{selected: language === 'ru'}}
              onPress={() => changeLanguage('ru')}
              style={[styles.languageOption, language === 'ru' && styles.languageOptionActive]}>
              <Text style={[styles.languageText, language === 'ru' && styles.languageTextActive]}>RU</Text>
            </Pressable>
            <Pressable
              accessibilityRole="button"
              disabled={!languageLoaded}
              accessibilityState={{selected: language === 'en'}}
              onPress={() => changeLanguage('en')}
              style={[styles.languageOption, language === 'en' && styles.languageOptionActive]}>
              <Text style={[styles.languageText, language === 'en' && styles.languageTextActive]}>EN</Text>
            </Pressable>
          </View>
        </View>
      </View>

      <View style={styles.tabs}>
        {(['Home', 'Voicemail', 'Device'] as TabName[]).map(item => (
          <Pressable
            key={item}
            onPress={() => setTab(item)}
            style={[styles.tab, tab === item && styles.tabActive]}>
            <Text style={[styles.tabText, tab === item && styles.tabTextActive]}>
              {tabLabels[item]}
            </Text>
          </Pressable>
        ))}
      </View>

      <ScrollView contentContainerStyle={styles.content}>
        <Text style={styles.sectionTitle}>{tabLabels[tab]}</Text>
        <Text style={styles.description}>{t.recoveredRoutes}</Text>
        {tab === 'Device' && (
          <>
            <DiagnosticsPanel t={t} />
            <WifiScanPanel t={t} />
            <SoftApConnectionPanel t={t} />
            <ProvisioningMethodsPanel t={t} />
            <DeviceDiscoveryPanel t={t} />
          </>
        )}
        {screens[tab].map((screen, index) => (
          <View key={screen} style={styles.screenRow}>
            <View style={styles.number}>
              <Text style={styles.numberText}>{String(index + 1).padStart(2, '0')}</Text>
            </View>
            <Text style={styles.screenName}>{t.screens[screen as keyof typeof t.screens]}</Text>
            <Text style={styles.status}>{t.pending}</Text>
          </View>
        ))}
      </ScrollView>

      <View style={styles.footer}>
        <Text style={styles.footerText}>{t.footer}</Text>
      </View>
    </View>
  );
}

type Translations = ReturnType<typeof getTranslations>;

function DiagnosticsPanel({t}: {t: Translations}) {
  const [status, setStatus] = useState('');
  const [busy, setBusy] = useState(false);

  const exportLogs = async () => {
    setBusy(true);
    setStatus('');
    try {
      if (Number(String(NativeModules.PlatformConstants?.Version || 0)) < 29) {
        const permission = await PermissionsAndroid.request(
          PermissionsAndroid.PERMISSIONS.WRITE_EXTERNAL_STORAGE,
        );
        if (permission !== PermissionsAndroid.RESULTS.GRANTED) {
          throw new Error('LOG_PERMISSION_DENIED');
        }
      }
      const path = await NativeModules.GuRobotDiagnostics.exportLogs();
      setStatus(`${t.diagnosticsSaved}: ${path}`);
    } catch (error) {
      const message = error instanceof Error ? error.message : String(error);
      setStatus(message === 'LOG_PERMISSION_DENIED' ? t.diagnosticsPermission : t.diagnosticsError);
    } finally {
      setBusy(false);
    }
  };

  return (
    <View style={styles.discoveryCard}>
      <Text style={styles.discoveryTitle}>{t.diagnosticsTitle}</Text>
      <Text style={styles.discoveryDescription}>{t.diagnosticsDescription}</Text>
      <Pressable
        accessibilityRole="button"
        onPress={exportLogs}
        disabled={busy || !NativeModules.GuRobotDiagnostics?.exportLogs}
        style={[styles.discoveryButton, busy && styles.discoveryButtonDisabled]}>
        <Text style={styles.discoveryButtonText}>{busy ? t.diagnosticsWorking : t.diagnosticsExport}</Text>
      </Pressable>
      {status ? <Text style={styles.discoveryCount}>{status}</Text> : null}
    </View>
  );
}

function WifiScanPanel({t}: {t: Translations}) {
  const [networks, setNetworks] = useState<WifiNetwork[]>([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');
  const [scanUpdated, setScanUpdated] = useState<boolean | null>(null);

  const scan = async () => {
    setLoading(true);
    setError('');
    try {
      const result = await scanWifiNetworks(t);
      setNetworks(result.networks);
      setScanUpdated(result.updated);
    } catch (reason) {
      setError(reason instanceof Error && reason.message === 'PERMISSION_DENIED' ? t.permissionDenied : t.scanError);
    } finally {
      setLoading(false);
    }
  };

  return (
    <View style={styles.discoveryCard}>
      <Text style={styles.discoveryTitle}>{t.wifiSetup}</Text>
      <Text style={styles.discoveryDescription}>{t.wifiDescription}</Text>
      <Pressable
        accessibilityRole="button"
        onPress={scan}
        disabled={loading}
        style={[styles.discoveryButton, loading && styles.discoveryButtonDisabled]}>
        <Text style={styles.discoveryButtonText}>{loading ? t.scanning : t.scanWifi}</Text>
      </Pressable>
      {error ? <Text style={styles.discoveryError}>{error}</Text> : null}
      {scanUpdated === false ? <Text style={styles.discoveryFootnote}>{t.cachedResults}</Text> : null}
      <Text style={styles.discoveryCount}>{t.networksFound}: {networks.length}</Text>
      {networks.map(network => (
        <View key={network.bssid || network.ssid} style={styles.deviceResult}>
          <View style={styles.deviceResultText}>
            <Text style={styles.deviceUuid}>{network.ssid}</Text>
            <Text style={styles.deviceAddress}>
              {network.capabilities || t.securityNotReported} · {t.signal} {network.level} {t.dbm}
            </Text>
          </View>
        </View>
      ))}
      <Text style={styles.discoveryFootnote}>{t.wifiNext}</Text>
    </View>
  );
}



function SoftApConnectionPanel({t}: {t: Translations}) {
  const [ssid, setSsid] = useState('');
  const [checking, setChecking] = useState(false);
  const [error, setError] = useState('');

  const checkConnection = async () => {
    setChecking(true);
    setError('');
    try {
      const current = await getConnectedWifiSsid(t);
      setSsid(current);
    } catch {
      setError(t.softApWaiting);
    } finally {
      setChecking(false);
    }
  };

  const openSettings = async () => {
    setError('');
    try {
      await openAndroidWifiSettings();
    } catch {
      setError(t.softApSettingsError);
    }
  };

  const isRobotNetwork = ssid.length > 0 && isGuRobotHotspot(ssid);

  return (
    <View style={styles.discoveryCard}>
      <Text style={styles.discoveryTitle}>{t.softApTitle}</Text>
      <Text style={styles.discoveryDescription}>{t.softApDescription}</Text>
      <Pressable accessibilityRole="button" onPress={openSettings} style={styles.discoveryButton}>
        <Text style={styles.discoveryButtonText}>{t.softApConnectSettings}</Text>
      </Pressable>
      <Pressable
        accessibilityRole="button"
        onPress={checkConnection}
        disabled={checking}
        style={[styles.discoveryButton, styles.secondaryButton, checking && styles.discoveryButtonDisabled]}>
        <Text style={[styles.discoveryButtonText, styles.secondaryButtonText]}>
          {checking ? t.scanning : t.softApCheck}
        </Text>
      </Pressable>
      {ssid ? (
        <Text style={isRobotNetwork ? styles.softApSuccess : styles.discoveryFootnote}>
          {isRobotNetwork ? t.softApDetected : t.softApWrongNetwork}{ssid}
        </Text>
      ) : (
        <Text style={styles.discoveryFootnote}>{t.softApNoNetwork}</Text>
      )}
      {error ? <Text style={styles.discoveryError}>{error}</Text> : null}
      {isRobotNetwork ? <Text style={styles.discoveryFootnote}>{t.softApTransferPending}</Text> : null}
    </View>
  );
}

function ProvisioningMethodsPanel({t}: {t: Translations}) {
  const methods = [
    {title: t.softApTitle, description: t.softApDescription, status: t.softApStatus},
    {title: t.acousticTitle, description: t.acousticDescription, status: t.acousticStatus},
    {title: t.voiceCodeTitle, description: t.voiceCodeDescription, status: t.voiceCodeStatus},
  ];

  return (
    <View style={styles.discoveryCard}>
      <Text style={styles.discoveryTitle}>{t.provisioningMethods}</Text>
      {methods.map(method => (
        <View key={method.title} style={styles.methodBlock}>
          <Text style={styles.methodTitle}>{method.title}</Text>
          <Text style={styles.methodDescription}>{method.description}</Text>
          <Text style={styles.methodStatus}>{method.status}</Text>
        </View>
      ))}
    </View>
  );
}

function DeviceDiscoveryPanel({t}: {t: Translations}) {
  const [active, setActive] = useState(false);
  const [devices, setDevices] = useState<DiscoveredDevice[]>([]);
  const [error, setError] = useState('');
  const discoveryErrorRef = useRef(t.discoveryError);

  useEffect(() => {
    discoveryErrorRef.current = t.discoveryError;
  }, [t.discoveryError]);

  useEffect(() => {
    const subscription = subscribeToUdpDiscovery(
      device => {
        setDevices(current => {
          const next = new Map(current.map(item => [item.uuid, item]));
          next.set(device.uuid, device);
          return Array.from(next.values()).sort((a, b) => b.receivedAt - a.receivedAt);
        });
      },
      () => setError(discoveryErrorRef.current),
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
      setError(t.discoveryError);
      setActive(false);
    }
  };

  return (
    <View style={styles.discoveryCard}>
      <Text style={styles.discoveryTitle}>{t.localDiscovery}</Text>
      <Text style={styles.discoveryDescription}>{t.localDiscoveryDescription}</Text>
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
            ? t.nativeUnavailable
            : active ? t.stopDiscovery : t.searchDevices}
        </Text>
      </Pressable>
      {error ? <Text style={styles.discoveryError}>{error}</Text> : null}
      <Text style={styles.discoveryCount}>
        {active ? t.listening : t.searchDevices} · {t.devicesFound}: {devices.length}
      </Text>
      {devices.map(device => (
        <View key={device.uuid} style={styles.deviceResult}>
          <View style={styles.deviceResultText}>
            <Text style={styles.deviceUuid}>{device.uuid}</Text>
            <Text style={styles.deviceAddress}>{device.address}:{device.port}</Text>
          </View>
          <Text style={styles.deviceFound}>{t.found}</Text>
        </View>
      ))}
      <Text style={styles.discoveryFootnote}>{t.discoveryNotAuth}</Text>
    </View>
  );
}

const styles = StyleSheet.create({
  root: {flex: 1, backgroundColor: '#F4F6FA'},
  header: {paddingHorizontal: 24, paddingTop: 28, paddingBottom: 16},
  eyebrow: {fontSize: 11, letterSpacing: 1.6, fontWeight: '700', color: '#66758A'},
  title: {fontSize: 32, fontWeight: '800', color: '#17243A', marginTop: 8},
  subtitle: {fontSize: 13, color: '#66758A', marginTop: 5},
  languageRow: {flexDirection: 'row', alignItems: 'center', justifyContent: 'space-between', marginTop: 16},
  languageLabel: {fontSize: 13, fontWeight: '600', color: '#53657D'},
  languageSwitch: {flexDirection: 'row', padding: 3, borderRadius: 10, backgroundColor: '#E8EDF5'},
  languageOption: {minWidth: 48, paddingVertical: 7, alignItems: 'center', borderRadius: 8},
  languageOptionActive: {backgroundColor: '#FFFFFF'},
  languageText: {fontSize: 12, fontWeight: '700', color: '#66758A'},
  languageTextActive: {color: '#1C4E9A'},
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
  secondaryButton: {backgroundColor: '#E8EDF5', marginTop: 8},
  secondaryButtonText: {color: '#1C4E9A'},
  softApSuccess: {fontSize: 12, fontWeight: '700', color: '#26734D', marginTop: 12},
  methodBlock: {paddingTop: 13, marginTop: 13, borderTopWidth: StyleSheet.hairlineWidth, borderTopColor: '#E5EAF1'},
  methodTitle: {fontSize: 13, fontWeight: '700', color: '#25344A'},
  methodDescription: {fontSize: 12, lineHeight: 18, color: '#66758A', marginTop: 5},
  methodStatus: {fontSize: 10, lineHeight: 15, color: '#8B96A6', marginTop: 6},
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
