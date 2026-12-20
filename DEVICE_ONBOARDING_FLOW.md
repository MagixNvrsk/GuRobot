# GuRobot new-device onboarding

The original APK exposes three separate onboarding/binding paths. They must not be conflated.

## 1. Hotspot / SoftAP provisioning (confirmed in recovered application flow)

1. Power on the robot.
2. Hold its Wi-Fi button until it speaks that configuration mode is enabled.
3. In Android Wi-Fi settings, connect to the robot network named `GuRobot_xxx`.
4. Return to the app. The original app checks the current SSID and routes to `ApBindDevice` when it starts with `gurobot_` or `GuRobot`.
5. The app sends the selected home-router credentials to the robot's local service using GET `http://192.168.51.1/ssid=<escaped-SSID>&pwd=<escaped-password>`.
6. The local HTTP response body is treated as the robot UUID.
7. The app binds the UUID to the account using POST `/device/bind/by_uuid` with `user_id` and `uuid`.

This explains why the temporary AP may not be visible during normal power-on: the documented procedure explicitly requires holding the Wi-Fi button to enter configuration mode. The robot's SoftAP is not described as permanently active.

## 2. Acoustic Wi-Fi provisioning (confirmed separate path)

1. Scan/select the home Wi-Fi network and enter its password.
2. Put the robot into configuration mode as instructed by its voice prompt.
3. The app calls `YxgTools.initSound(ssid, password, callback)`, loads the generated WAV, and plays it five times.
4. During playback the app listens for UDP/12476.
5. A JSON datagram containing `uuid` stops the sound sequence and provides the UUID.
6. Bind the UUID using POST `/device/bind/by_uuid`.

This can provision a compatible robot before it joins the home Wi-Fi, but the proprietary codec is not yet fully reconstructed and must be validated on hardware. See `SOUND_PROVISIONING.md`.

## 3. Voice-code account binding (confirmed separate path)

1. On the robot, hold the directory/menu key for two seconds.
2. The robot speaks a numeric code.
3. Enter the code in the app. The input is numeric and capped at five digits.
4. The app sends POST `/device/bind` with `user_id` and `code`.
5. On success, the server returns `data.uuid`; the app stores it in the account profile and native preferences and resets MQTT.

This is a cloud account-binding method. The APK does not show the spoken code carrying Wi-Fi credentials. Whether this route requires the robot to be online already remains a hardware/backend question.

## Device identity model

- UUID is the canonical identifier used by UDP discovery, account binding, MQTT and local app storage.
- The five-digit voice code is a temporary binding credential; the cloud resolves it to a UUID.
- The Device Info screen labels a row “Serial Number” but fills it directly from its UUID state. Thus the app displays the UUID under that label; a physical sticker/box serial may be different.
- Do not assume serial, UUID, MAC address and voice code are interchangeable.

## Other transports

A targeted review of the recovered JS bundle, native bridge inventory and decoded manifest found no Bluetooth/BLE setup bridge or permissions, no QR/barcode scanning route, and no Wi-Fi Direct setup flow. This supports SoftAP + acoustic provisioning + voice-code binding as the original app's paths, without proving that undocumented firmware modes cannot exist.

## Security

The original SoftAP helper places the SSID and password in a local HTTP GET URL and logs that URL. The modern app must redact credentials, never log the URL, validate the response, use timeouts and avoid persisting passwords. UDP UUID announcements are unauthenticated hints; cloud binding must confirm ownership.

## Modern implementation status

- [x] Wi-Fi scan bridge and UI scaffold.
- [x] UDP listener on port 12476 and UUID extraction.
- [ ] SoftAP setup flow and SSID-based transition.
- [ ] Local HTTP credential transfer (legacy-compatible, with redacted logs).
- [ ] Complete acoustic encoder and playback.
- [ ] Five-digit voice-code binding UI/API.
- [ ] UUID/serial distinction after physical inspection.
- [ ] Cloud binding response validation and full retry/error states.
- [ ] Physical-device acceptance tests for each path.

See `INITIAL_DEVICE_PROVISIONING.md` for the detailed reverse-engineering evidence and test plan.


## MQTT compatibility decision

The original application uses Paho MQTT over an unencrypted WebSocket connection to `mqtt.aidoor.net:8083` (`useSSL: false`). This is a separate, post-provisioning communication channel; it does not carry the initial Wi-Fi credentials in the recovered onboarding flows.

For the modern app, retain the legacy transport and protocol exactly for device compatibility unless a physical robot and broker are verified to support a secure alternative. Do not silently switch to TLS/WSS, change the WebSocket path/port, alter topics or QoS, or add authentication fields not present in the recovered contract. Treat the legacy channel as untrusted: do not log or publish Wi-Fi passwords, account passwords, access tokens, or other secrets through it. MQTT connectivity and full session behavior remain unverified; the current evidence proves only that TCP port 8083 accepts connections.


## Call-site details verified in the original bundle

- The SoftAP request helper itself uses the literal address `192.168.51.1`; it does not calculate the target from the phone gateway. It performs GET with escaped SSID/password and reads response text. The modern implementation must suppress all credential-bearing logs.
- The acoustic screen makes five sequential playback calls, then releases the sound resource. It accepts a non-empty JSON `uuid` from UDP/12476 only while the sound flow is active, then stops playback and offers cloud binding.
- After acoustic binding succeeds, the app persists the canonical server-returned `data.uuid`, updates native UUID storage and restarts MQTT if the bound UUID changed.


## Physical-unit identification update (2026-12-20)

The owner's uploaded packaging photographs identify the unit as a **KAQIMAO (卡奇猫) AI companion robot**, not V829. The box advertises AI chat, Wi-Fi synchronized learning content and parent-portal content push. The sticker marking `XG-SZA26/08` remains unidentified. The manual photo currently readable is a Companion Cloud/content page, not a network setup page. See [KAQIMAO physical evidence report](recovered/reports/KAQIMAO_PHYSICAL_EVIDENCE.md) for the photo inventory, translations, audio-file status and next tests. Do not apply V829 button instructions or assume that every path recovered from the GuRobot APK is supported by this unit until matched against its own manual/firmware.
