# GuRobot — recovered JavaScript application map

## Bundle status

- Original Metro bundle: `recovered/apktool/assets/index.android.bundle` (1,934,240 bytes).
- Readable/Prettier-formatted bundle: `recovered/javascript/index.android.bundle` (3,598,234 bytes).
- The formatted file passes Node's JavaScript syntax check.
- This is beautified bundled code, not original project source: module wrappers and minified identifiers remain, and no source map was found in the APK.
- Bundle root registers the React Native component `gurobot`.

## Runtime and product clues

- The bundle embeds `reactNativeVersion = { major: 0, minor: 56, patch: 0 }`, confirming React Native `0.56.0`. The React runtime reports React `16.4.1`, which is consistent with that release.
- App version: `1.0.1`; app-store build flag is enabled.
- Default product: `yunxigu_gurobot`; another product flavor supported by the bundle is `loobot`.
- Default locale: `en-US`; bundle includes English and Chinese locale resources and a language-selection screen.
- Backend services referenced by the bundle: HTTP API host `api.en.gurobot.cn`, MQTT host `mqtt.aidoor.net`. Keep these as configurable endpoints in the reconstruction rather than scattering literals through UI code.

## Navigation structure recovered from the bundle

### Main tabs

- `Home` — audio/content discovery and playback.
- `Voicemail` — voice-message area.
- `Device` — device management and settings.

### Registered screens

- `AlbumGroup`, `AlbumDetail`, `StoryPlayer`
- `CollectAudio`, `DialogRecord`
- `ChooseWiFi`, `WifiSettings`
- `ApBindDevice`, `VoiceCodeBind`, `SoundBind`
- `OtaUpgrade`, `DeviceInfo`, `DeviceSetting`
- `FamilyCircle`, `InviteMember`
- `AlarmClock`, `ChildrenLock`
- `EditProfile`, `EmailAuth`
- `MultipleLanguage`, `RegionSelect`
- `MsgNofification` (original spelling in route registry)

This gives a concrete screen inventory for rebuilding navigation and checking feature parity.

## Recovered JS-to-native bridge contracts

| JS module/method | Recovered behavior |
|---|---|
| `YxgTools.getProduct` | Reads selected product flavor during app startup. |
| `YxgTools.setDeviceUuid` | Persists the currently bound device UUID in native preferences. |
| `YxgTools.initSound(ssid, password, callback)` | Generates the sound-provisioning WAV file through JNI. |
| `YxgTools.installApk(path)` | Starts installation of a downloaded app package. |
| `YxgOpenSettings.openNetworkSettings` | Opens Android network/system settings. |
| `YxgOpenSettings.openLocationSettings` | Opens Android location settings. |
| `YxgOpenSettings.openLocServiceEnable` | Checks GPS/network location-provider state. |
| `YxgWifiList.registerReceiver` / `getWifiList` | Scans Wi-Fi networks and returns serialized scan results. |
| `YxgUdpManager.createUDPServer(12476, callback)` | Starts UDP discovery on port 12476; emits `YxgReceiveUdpData`. |
| `NativeHttp.postHttp(url, json, callback)` | Sends JSON POST requests and returns response/error through callback. |
| Native event `YxgMessage` | Delivers Firebase invitation data (UUID, sender ID, sender name) to JS. |

## API and device behavior recovered

- HTTP requests are built below `/web_api/{version}`, with app version and region-code query parameters.
- Confirmed API paths include `v1/device/info/by_id` and `v1/device/app/version`. Other API calls still need to be catalogued before replacing the backend client.
- The home/device flow loads the stored login profile, synchronizes its UUID to native preferences, queries device information, and starts MQTT messaging.
- MQTT actions include device discovery/state synchronization and OTA-related notifications.
- Wi-Fi onboarding checks location permission and location services before registering for scan-result broadcasts.
- Sound binding passes the selected SSID/password into the native sound generator; the resulting WAV file is used by the acoustic provisioning flow.
- UDP discovery expects JSON packets containing a `uuid` field and uses them during device binding.
- Firebase invitation messages are forwarded to JS while the app is in the foreground; voice notifications are displayed when the app is in the background.

## Security and modernization constraints

1. The JS bundle contains a static API access token in the URL builder. It is intentionally not copied into this document or any new source. Treat it as exposed: rotate/revoke it with the service owner and replace it with server-issued, short-lived credentials.
2. The old native HTTP bridge disables certificate-chain validation. Rebuild it with standard TLS trust and hostname verification.
3. Do not copy Firebase/Google API configuration values from the decoded resource XML into new files without verifying ownership and restrictions.
4. Keep API and MQTT endpoints configurable and use TLS where supported; document any legacy plaintext UDP discovery separately.
5. The OTA flow must verify package authenticity, version policy, and installation consent using modern Android package-install APIs.

## Next implementation order

1. Confirm exact React Native version and dependency versions from the original build fingerprints.
2. Recover a readable screen-by-screen map from the formatted bundle and extract reusable assets.
3. Create a fresh Gradle/RN project with a modern supported RN version and a reproducible wrapper/CI.
4. Reimplement native modules with modern APIs and tests, beginning with Wi-Fi discovery, UDP, secure HTTP, sound provisioning, and push messages.
5. Connect each recovered screen to the new services, then validate the three main tabs and the binding/OTA flows against the original APK.

## HTTP API surface enumerated from the bundle

The following path strings are present in the recovered JS bundle (the API wrapper prepends `/web_api/{v1|v2}`):

- Collections: `/collect/album/add`, `/collect/album/remove`, `/collect/audio/add`, `/collect/audio/count`, `/collect/audio/list`, `/collect/audio/remove`
- Device: `/device/aivoice/list`, `/device/app/version`, `/device/audio/download/add`, `/device/audio/download/status`, `/device/bind`, `/device/bind/by_uuid`, `/device/info/by_id`, `/device/list`, `/device/ota/new_version/by_uuid`, `/device/reminder/list`, `/device/reminder/remove`, `/device/unbind`
- Media: `/mobile/album/detail`, `/mobile/album/grouplist`, `/mobile/album/list`, `/mobile/album/search`, `/mobile/audio/collect/remove/list`, `/mobile/audio/detail`, `/mobile/audio/list`, `/mobile/audio/play/record`, `/mobile/audio/search`, `/mobile/group/album/list`
- Messaging/family: `/mobile/chat/voice/list`, `/mobile/familycircle/user/info`, `/mobile/familycircle/user/invite`, `/mobile/familycircle/user/list`, `/mobile/familycircle/user/remove`, `/mobile/message/count`, `/mobile/message/list`, `/mobile/message/remove`, `/mobile/message/update`
- Account/configuration: `/mobile/region/list`, `/mobile/user/account/check`, `/mobile/user/edit`, `/mobile/user/email/auth`, `/mobile/user/email/code`, `/mobile/user/push_token/add`, `/mobile/user/signin`, `/mobile/user/signup`, `/mobile/version/check`, `/mobile/voice/upload`, `/mobile/banner/list`

## MQTT message identifiers enumerated from the bundle

The bundle includes message IDs for heartbeat, online status/address, device volume, body lock, playback status/song lists, device commands, firmware upgrade, voice playback, family-member removal, offline voice lists, and device download notifications. Exact identifiers recovered include:

- Device-to-server: `MQTT_D2S_SEND_HEART_BEAT`, `MQTT_D2S_ONLINE_STATUS`, `MQTT_D2S_ONLINE_ADDRESS`, `MQTT_D2S_SET_VOLUME`, `MQTT_D2S_SET_BODY_LOCK`, `MQTT_D2S_SET_PLAY_STATUS`, `MQTT_D2S_GET_PLAY_SONG`, `MQTT_D2S_GET_SONG_LISTS`, `MQTT_D2S_GET_UPGRADE`, `MQTT_D2S_SEND_SLEEP_TIME`.
- Server-to-device/app: `MQTT_S2D_COMMAND`, `MQTT_S2D_GET_VOLUME`, `MQTT_S2D_GET_BODY_LOCK`, `MQTT_S2D_GET_PLAY_STATUS`, `MQTT_S2D_GET_LINE_STATUS`, `MQTT_S2D_SET_PLAY_SONG`, `MQTT_S2D_SET_SONG_LISTS`, `MQTT_S2D_SET_UPGRADE`, `MQTT_S2D_SEND_OFFLINE_VOICE_LIST`, `MQTT_S2D_SEND_DEIVCE_DOWNLOAD`, `MQTT_S2D_SERVER_DEVICE_ACK`, `MQTT_S2A_PLAY_VOICE`, `MQTT_S2A_REMOVE_FAMILY_CIRCLE_USER`.

This endpoint/message inventory is a starting point for API contract tests; request/response payloads, MQTT topics, authentication, and QoS still need to be traced from the surrounding call sites and verified against the service.


## Initial device provisioning — deeper recovered evidence

A separate report, `INITIAL_DEVICE_PROVISIONING.md`, documents three distinct paths discovered by tracing the formatted original JS bundle:

- Hotspot/SoftAP: the device's Wi-Fi button enables a `GuRobot_xxx` network; the app detects that SSID on resume and sends credentials to `http://192.168.51.1/ssid=...&pwd=...`. The response body is treated as UUID.
- Acoustic: `SoundBind` encodes SSID/password into a WAV, plays it five times and waits for UDP/12476 JSON containing UUID.
- Voice-code binding: hold the directory/menu key for two seconds, enter the spoken five-digit code, then POST `user_id` + `code` to `/device/bind`; the server returns the canonical UUID.

The voice code is not a serial number or Wi-Fi credential. The Device Info screen's “Serial Number” row is populated from the UUID state, so the app itself displays the UUID under that label; a printed physical serial may differ. No Bluetooth/BLE permissions or provisioning bridge, QR scanner route, or Wi-Fi Direct flow were found in the recovered APK review.

Security note: the original SoftAP helper sends credentials in a local HTTP GET URL and logs that URL. The modern client must never log this request or retain the password unnecessarily.


## MQTT call-site trace — exact builders

The formatted bundle contains a dedicated message builder module (Metro module 806), command string constants (module 807), and MQTT connection implementation (module 810). Full recovered structures and numeric IDs are maintained in [MQTT_PROTOCOL.md](MQTT_PROTOCOL.md).

Confirmed outbound shapes:
- Audio playback: `head.id=33541`, `head.cmd="setPlaySong"`, body data includes `trackListId`, `trackId`, `duration`, `url`, `trackName`, `type`.
- Generic control: `head.id=33545`, `head.cmd="command"`, body `command:{cmd,data}`; supported action strings include `forward`, `backward`, `resume`, `pause`, `volume`, `bodylock`, `sleeptime`.
- State queries: `getLineStatus` (33552), `getVolume` (33538), `getPlayStatus` (33539), `getBodyLock` (33543), `getShutdown` (36866).
- OTA notification: `setUpgrade` (33282); audio download notification: `setDownloadAudios` (36865).

Connection options and incoming body fields are documented in [MQTT_PROTOCOL.md](MQTT_PROTOCOL.md). These are recovered client contracts, not proof of broker or firmware acceptance.
