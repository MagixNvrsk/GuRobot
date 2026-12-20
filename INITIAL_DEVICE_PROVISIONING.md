# GuRobot initial device setup — recovered transport and binding paths

## Executive finding

The original APK contains **three distinct onboarding/binding paths**, not one:

1. **Hotspot / SoftAP provisioning** — explicitly documented in the app's own instructions and implemented by a local HTTP request to the robot.
2. **Acoustic Wi-Fi provisioning** — the phone plays a generated WAV containing the selected SSID/password; the app then waits for UDP discovery.
3. **Voice-code account binding** — the robot speaks a short numeric code which the user enters into the app; the app sends that code to the cloud. This is a binding/authentication path, not evidence that the code itself carries Wi-Fi credentials.

Bluetooth/BLE and QR/barcode provisioning are not evidenced in the recovered APK so far.

## 1. Hotspot / SoftAP path — confirmed in JavaScript

The original app's English instructions say:

- Power on the robot.
- Hold the robot's Wi-Fi button until it speaks that configuration mode is enabled.
- Open Android Wi-Fi settings and connect to a network named `GuRobot_xxx`.
- Return to the app.

The Chinese/English resources identify this mode as the hotspot network approach. The app screen that handles the phone's connection to this robot network checks the current SSID when Android returns to the foreground. If the SSID begins with `gurobot_` (case-insensitive) or `GuRobot`, it navigates to `ApBindDevice`.

The transfer mechanism is especially conclusive. The recovered JS helper `connectDeviceSocketServer(ssid, password, callback)` sends:

```http
GET http://192.168.51.1/ssid=<URL-escaped-SSID>&pwd=<URL-escaped-password>
```

It reads the HTTP response as text. The `ApBindDevice` screen passes the response to its state as the device UUID, trimming CR/LF. Thus the robot is expected to expose a local HTTP service at `192.168.51.1` while the phone is connected to its temporary Wi-Fi network. The robot receives the home-router credentials over this local link and returns an identifier.

The screen obtains the phone's local IP address and derives a gateway-like address by replacing the last IPv4 octet with `1`; however, the helper itself uses the hard-coded `192.168.51.1`. This discrepancy should be preserved as a legacy behavior finding and checked against actual firmware/network configuration.

**Practical implication:** the hotspot is not necessarily always visible. The instructions say it is enabled by holding the robot's Wi-Fi button until the spoken confirmation. If the robot was never put into this mode, the `GuRobot_xxx` network may not appear. This matches the user's observation that no temporary AP was visible during an ordinary power-on.

## 2. Acoustic Wi-Fi provisioning — confirmed separate path

The Wi-Fi selection screen has two actions: a hotspot route (`WifiSettings`) and a voice/sound route (`SoundBind`). Both receive the selected home SSID and password.

For `SoundBind`, the app calls `YxgTools.initSound(ssid, password, callback)`, loads the resulting audio file, and plays it five times in sequence. While playback is active, it listens on UDP port 12476. A datagram containing JSON with a non-empty `uuid` ends the sound sequence and displays that UUID. The user can then bind it using `/device/bind/by_uuid`.

This is a genuine alternative to joining the robot's temporary AP, but it requires the robot firmware to be listening for the proprietary acoustic protocol. The exact codec has not yet been fully reconstructed; the native library analysis is tracked in `SOUND_PROVISIONING.md`.

## 3. Voice-code binding — confirmed, separate from Wi-Fi setup

The app has a `VoiceCodeBind` screen. Its localized instruction says to hold the robot's directory/menu key for two seconds; the robot speaks a voice code, which the user enters into the app.

The input is numeric and limited to **5 digits**. The app sends this request to the cloud:

```json
{ "user_id": "<current account user_id>", "code": "<5-digit spoken code>" }
```

via POST `/web_api/v1/device/bind`. On success, the server response's `data.uuid` is saved into the user's login profile and into native preferences with `YxgTools.setDeviceUuid`. MQTT is then reset.

This path is best understood as **claiming/binding a device to an account using a code spoken by the robot**. The APK evidence does not show that the code configures Wi-Fi or transports the router password. It may be used when the robot is already online, or after network setup by another method; the exact firmware-side precondition remains to be verified.

## 4. Device identity: serial number, UUID and voice code

The recovered app uses several different identity concepts:

- **UUID** — the primary device identifier used by LAN discovery, the `/device/bind/by_uuid` API, MQTT and persisted account state.
- **5-digit voice code** — a temporary/user-entered binding code sent as the `code` field to `/device/bind`; the cloud returns the UUID.
- **Serial Number field in the app** — the Device Info screen labels a row “Serial Number” but fills its value from the screen's `uuid` state. Therefore the value displayed by the original app under “Serial Number” is the UUID. Whether a physical sticker/box serial is the same value is not established.

For the hotspot route, the local HTTP response is treated directly as a UUID. For the acoustic route, UDP JSON supplies `uuid`. For voice-code binding, the cloud response supplies `data.uuid`. In all three cases, the modern app should treat the backend/device UUID as canonical and not assume that a box label, MAC address, serial number and UUID are interchangeable.

## 5. Bluetooth, BLE, QR and other possibilities

A targeted review of the recovered JS bundle, native bridge inventory, and decoded manifest found:

- No Bluetooth/BLE setup screen or bridge method.
- No `BluetoothAdapter`, `BluetoothLeScanner`, GATT or BLE service references in the recovered JS bundle.
- No Bluetooth permissions in the decoded manifest.
- No QR/barcode scanning route or camera-based setup flow found in the recovered navigation/code.
- No Wi-Fi Direct setup path found in the traced setup screens.

This is strong evidence that the original APK's documented onboarding uses **SoftAP, acoustic provisioning, and voice-code account binding**, rather than Bluetooth. It is not a mathematical proof that no firmware-only or undocumented hardware mode exists.

## 6. Cloud binding and security notes

Two cloud binding APIs are recovered:

- `POST /device/bind` with `user_id` and `code` — voice-code binding.
- `POST /device/bind/by_uuid` with `user_id` and `uuid` — binding after the app has obtained a UUID from SoftAP/local HTTP or acoustic/UDP discovery.

The UDP packet is only a discovery hint. The authenticated cloud response must decide whether the device can be attached to the account.

**Legacy security issue:** the SoftAP helper constructs an HTTP URL containing the Wi-Fi password and logs that URL with `console.log`. The modern implementation must never log SSID/password, must avoid retaining credentials, and should use the device's supported protected local transport if firmware permits. The original protocol appears to use HTTP on the local setup network; do not silently change its wire format without firmware compatibility tests.

## 7. Recommended physical test sequence

1. Power on the robot normally and scan Wi-Fi networks. Record whether any `GuRobot_...` network is visible.
2. Hold the robot's Wi-Fi button until the spoken “configuration mode” confirmation; scan again. Record the exact SSID and whether the phone can join it.
3. While connected to the robot AP, inspect the phone's gateway address. Confirm whether it is `192.168.51.1`.
4. Test the original app's hotspot path and capture the local HTTP response shape. Do not share or log the Wi-Fi password.
5. Reset the robot and test the acoustic route independently: hold Wi-Fi button for the spoken configuration-mode prompt, then play the original sound sequence. Capture UDP/12476 and record the JSON UUID.
6. Test the voice-code path by holding the directory/menu key for two seconds and noting the spoken 5-digit code. Verify whether this works when the robot has no network, after SoftAP setup, or only after it is online.
7. Photograph/record the label on the robot and compare the printed serial with the UUID returned by local HTTP, UDP and cloud binding. Keep these values private.
8. Only after these checks, implement the complete onboarding UI and account binding in the modern app.

## 8. Modernization implementation order

- [ ] Add an explicit onboarding method selector: Hotspot / Sound / Voice code.
- [ ] Implement SoftAP connection guidance and foreground SSID detection without assuming the AP is always on.
- [ ] Implement the local setup HTTP request with strict input validation, timeouts, redacted logs and explicit response parsing.
- [ ] Finish reverse-engineering the acoustic encoder and playback protocol.
- [ ] Implement the five-digit voice-code screen and cloud request, but label it as account binding rather than Wi-Fi setup.
- [ ] Add UUID/serial display and a clearly explained distinction between them after physical validation.
- [ ] Implement cloud binding confirmation and recovery/retry handling.
- [ ] Validate all paths on the actual robot and its firmware before marking them complete.


## Additional call-site verification (2026-12-19)

The exact JavaScript call site confirms the following details:

- The SoftAP helper constructs the URL literally as `http://192.168.51.1/ssid=` + `escape(ssid)` + `&pwd=` + `escape(password)`, then performs GET and reads the response with `response.text()`. It logs both the complete credential-bearing URL and response text. The modern app must not reproduce either log.
- The helper itself does **not** derive the target IP from the phone's gateway. The screen may query the phone IP elsewhere, but the actual request helper uses the hard-coded `192.168.51.1`. Treat the fixed address as a recovered legacy behavior, not proof that every robot uses that address.
- Acoustic playback is chained into exactly five sequential play calls; after the fifth callback the sound object is released.
- UDP listener is created on port 12476. The listener accepts a payload only when it contains the substring `uuid`, parses JSON, and accepts a non-empty `uuid` only while the UI is in the active sound-playback state. It then stops/releases playback and advances to the bind confirmation screen.
- On acoustic bind, the app calls `/device/bind/by_uuid` with the signed-in `user_id` and discovered UUID. On success it saves the canonical `data.uuid` in the login profile, resets MQTT if the UUID changed, and writes the discovered UUID to native preferences.

This further supports the separation of acoustic discovery, cloud ownership binding and MQTT startup as three sequential operations.


## Physical device identification update (2026-12-20)

The owner's uploaded box photos identify the physical unit as a **KAQIMAO (卡奇猫) AI companion robot**. It is not V829. The box advertises AI chat, Wi-Fi synchronized learning and parent-portal content push. The sticker code `XG-SZA26/08` remains unresolved. The manual page inspected so far documents the Companion Cloud content catalogue, not provisioning. The owner's M4A audio recording is inventoried but not yet transcribed. See [KAQIMAO physical evidence report](recovered/reports/KAQIMAO_PHYSICAL_EVIDENCE.md). The three onboarding paths documented above are confirmed in the APK, but compatibility with this physical KAQIMAO unit remains to be demonstrated; do not infer it from the brand/appearance alone.


## Exact SoftAP HTTP request recovered from original JS bundle (2026-12-20)

The original bundle defines `connectDeviceSocketServer(ssid, password, callback)` as:

`GET http://192.168.51.1/ssid=<escape(ssid)>&pwd=<escape(password)>`

It sends headers:
- `Accept: application/json`
- `Content-Type: application/json;charset=UTF-8`

It reads the response as text and passes that text to the callback; on fetch failure it calls the callback with an empty string. This is a local device request, not the cloud API.

**Security correction:** the original bundle logs the full URL and response. The reconstructed app must never log this request URL because it contains the Wi-Fi password. Diagnostics may record only the target host, HTTP status, elapsed time and a redacted error category.

The original JS uses JavaScript `escape()`, not `encodeURIComponent()`. This distinction should be tested against the actual device firmware before reproducing unusual SSID/password characters. Do not silently change the escaping algorithm without compatibility tests.

## Important mismatch with the owner's physical unit

The original app's English instructions mention holding a dedicated Wi-Fi button for about two seconds and joining a `GuRobot_xxx` hotspot. The owner reports their KAQIMAO unit has no separate Wi-Fi button; pressing its left and right body buttons together causes LED blinking and a Chinese spoken prompt.

Therefore:
- The legacy SoftAP endpoint is confirmed as an APK capability, but SoftAP mode has not been observed on this unit.
- The legacy acoustic SoundBind flow is confirmed as an APK capability, but its activation gesture on this GU101 unit is not yet confirmed.
- Do not instruct the owner to search for a nonexistent dedicated Wi-Fi button.
- The left+right gesture is the current physical trigger to investigate. Its resulting mode must be identified by testing for a temporary SSID, UDP response, and/or acoustic acknowledgement.
