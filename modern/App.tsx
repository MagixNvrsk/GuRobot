import React, {useState} from 'react';
import {
  Pressable,
  ScrollView,
  StatusBar,
  StyleSheet,
  Text,
  View,
} from 'react-native';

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
});
