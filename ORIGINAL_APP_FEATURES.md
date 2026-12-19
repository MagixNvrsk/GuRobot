# GuRobot original application — recovered feature inventory

## Evidence basis

This inventory is reconstructed from the original APK's formatted Metro JavaScript bundle, decompiled Android classes, manifest/resources and API/message identifiers. A route or string in a bundle proves that a screen/feature is present in the client package; it does not prove that the backend or a particular robot firmware still supports it.

## Main navigation

The bundle registers three main areas:

- **Home** — content discovery, albums and audio playback.
- **Voicemail** — voice-message and recording features.
- **Device** — robot connection, settings and management.

## Recovered screens and flows

| Screen / route | Recovered purpose | Status |
|---|---|---|
| `AlbumGroup` | Browse album/content groups | Screen route recovered |
| `AlbumDetail` | Album detail/list | Screen route recovered |
| `StoryPlayer` | Story/audio playback | Screen route recovered |
| `CollectAudio` | Saved/favourite audio | Screen route recovered |
| `DialogRecord` | Voice recording/dialog | Screen route recovered |
| `ChooseWiFi` | Choose home Wi-Fi | Screen route recovered |
| `WifiSettings` | Wi-Fi configuration | Screen route recovered |
| `ApBindDevice` | SoftAP provisioning and binding | Flow recovered; hardware validation pending |
| `SoundBind` | Acoustic Wi-Fi provisioning | JNI entry point and flow recovered; encoder parity pending |
| `VoiceCodeBind` | Bind by spoken numeric code | API contract partially recovered |
| `OtaUpgrade` | Firmware upgrade UI | Route/API identifiers recovered; safe OTA flow unverified |
| `DeviceInfo` | Device information | Route/API recovered |
| `DeviceSetting` | Device settings | Route recovered |
| `FamilyCircle` | Family members | Route/API identifiers recovered |
| `InviteMember` | Invite family member | Route/API identifiers recovered |
| `AlarmClock` | Alarm/reminder management | Route/API identifiers recovered |
| `ChildrenLock` | Child/body lock controls | Route/message identifiers recovered |
| `EditProfile` | Edit user profile | Route and name-update API recovered |
| `EmailAuth` | Email authentication | Route/API identifiers recovered |
| `MultipleLanguage` | Language selection | Route recovered |
| `RegionSelect` | Region selection | Route/API identifiers recovered |
| `MsgNofification` | Message notifications (original spelling) | Route recovered |

## Native and system capabilities

- Wi-Fi scanning through Android `WifiManager` and a scan-results broadcast receiver.
- Reading selected product flavor and persisting device UUID/preferences.
- UDP listener for device discovery on port 12476.
- Acoustic provisioning through `AudioSound.initSound(ssid,password,path)` and `libsound.so`.
- HTTP POST bridge used by the JavaScript API layer.
- Opening Android network and location settings.
- Firebase push notifications for invitations and voice-related messages.
- Local file access and audio playback/recording support.
- APK download/install helper used by legacy update code.

## Product/service features suggested by API inventory

The API surface includes methods for account management, region/banner/version information, album/audio browsing and search, favourites, playback records, voice uploads and chat lists, family-circle membership, device lists/info/binding/unbinding, reminders, AI voice lists, audio download state and OTA version lookup.

These are API capabilities exposed by the app's code. Availability, server response contracts and device-side behavior must be checked before promising that a feature works in a rebuilt client.

## Device onboarding paths — keep distinct

1. **SoftAP:** robot creates a `GuRobot_...` Wi-Fi network after the physical Wi-Fi button is held; app sends home-router credentials to a local HTTP service. Exact gateway/path/response need physical validation before enabling credential submission in the new app.
2. **Acoustic provisioning:** phone creates and plays a WAV derived from SSID/password; robot receives audio and later announces UUID over UDP. Full encoder recreation and hardware test remain pending.
3. **Voice-code binding:** spoken five-digit code is sent to cloud endpoint `/device/bind` with `user_id`; this binds a robot to an account and is not the Wi-Fi setup mechanism.

No evidence for BLE, QR or Wi-Fi Direct provisioning was found in the reviewed original APK. Absence from the reviewed client does not prove the hardware has no such capability.

## Modernization priority

1. Stable account/session and device identity.
2. Reliable Wi-Fi provisioning with explicit confirmation and no credential logging.
3. UUID discovery and account binding.
4. Device status/control over the original-compatible MQTT contract.
5. Media browsing/playback and voice messaging.
6. Family, alarms, child lock and settings.
7. OTA only after authenticity, compatibility, rollback and user-consent requirements are defined.

## Feature parity checklist

A feature is not complete merely because its screen exists. Track UI, API contract, native integration, backend availability and physical-device verification separately.
