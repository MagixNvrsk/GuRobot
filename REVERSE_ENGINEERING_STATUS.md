# GuRobot reverse-engineering status and evidence ledger

Last consolidated: 2026-12-19  
Source branch: `android-modernization`

## Purpose

This file is the handover ledger for future work. It records what was recovered from the original APK, what was tested against public services, what is implemented in the modern app, and what still requires physical-device validation.

## Evidence classes

- **APK-confirmed:** directly visible in recovered JavaScript, decompiled Java, manifest, resources or native symbols.
- **Server-probed:** request was made to the public API using synthetic/nonexistent identifiers; response was observed.
- **Implemented:** code exists in `modern/`; this does not imply successful build or hardware compatibility.
- **Hardware pending:** requires a real GuRobot and/or its firmware.
- **Unknown:** not yet established. Do not fill gaps by guessing.

## Recovered with high confidence

- Original package is `com.gurobot`, app version 1.0.1, version code 6, product flavor `yunxigu_gurobot`.
- Original client is React Native 0.56.0 / React 16.4.1; JS root component is `gurobot`.
- Original APK was decompiled with Apktool and JADX; outputs are retained under `recovered/`.
- Original app has Home, Voicemail and Device main areas and a route inventory in [ORIGINAL_APP_FEATURES.md](ORIGINAL_APP_FEATURES.md).
- Custom Android bridges include Wi-Fi scan, UDP discovery, local settings, HTTP POST, device preferences and acoustic provisioning.
- Original app uses UDP port 12476 and event `YxgReceiveUdpData`; payload handling expects a JSON `uuid` field.
- Three onboarding paths are present: SoftAP, acoustic provisioning and five-digit voice-code binding. They are distinct flows.
- Original MQTT configuration recovered: `mqtt.aidoor.net:8083`, MQTT over WebSocket, `useSSL:false`, client ID pattern `App_<uuid>_<timestamp>`, topics `storybox/<uuid>/app` and `storybox/<uuid>/server`, subscribe QoS 0 and publish QoS 2. See [MQTT_PROTOCOL.md](MQTT_PROTOCOL.md).
- Original API URL construction and endpoint path inventory are recorded in [API_ENDPOINTS.md](API_ENDPOINTS.md).

## Server probes observed

- HTTPS certificate verification to `api.en.gurobot.cn` succeeded.
- Read-only probes for device app version, device info, device list and OTA version routes returned HTTP 200 with application-level responses.
- Empty-body validation probes for sign-in, sign-up and account-check routes returned HTTP 422 Missing parameters.
- These tests did not create an account, bind a robot, alter a device or validate successful authentication.

## Modern application implementation present

See [modern/RECONSTRUCTION_STATUS.md](modern/RECONSTRUCTION_STATUS.md), [ROADMAP.md](ROADMAP.md) and source under `modern/`.

Current reconstructed modules include:
- React Native app scaffold and RU/EN language catalog with Russian default and persisted choice.
- Android Wi-Fi scan bridge and SoftAP SSID detection/instructions.
- UDP listener on port 12476.
- HTTPS API client with normal TLS validation and runtime-supplied token.
- Startup/JS diagnostics work in progress.
- CI checks for localization, tests, TypeScript and Android build.

The current app is a reconstruction scaffold, not yet feature-complete parity with the original.

## Open items — ordered

### P0 — safe physical onboarding

- [ ] Verify SoftAP activation procedure on the user's exact robot model.
- [ ] Confirm the phone's actual Wi-Fi gateway and robot local service address.
- [ ] Confirm exact HTTP request path, URL encoding, response body and UUID semantics before enabling credential transfer.
- [ ] Test whether UUID equals the physical printed serial or is a cloud identity.
- [ ] Reproduce acoustic encoder and test with physical robot/firmware.
- [ ] Verify UDP discovery packet sender, encoding, broadcast/unicast behavior, cadence and complete JSON schema.

### P0 — MQTT interoperability

- [ ] Recover exact WebSocket path and connection options.
- [ ] Determine whether broker auth is required and how the original client supplies it.
- [ ] Verify WebSocket Upgrade, MQTT CONNECT, SUBSCRIBE and PUBLISH, not only TCP reachability.
- [ ] Trace message payload schemas and acknowledgement/reconnect behavior.
- [ ] Verify with an authorized account and physical robot.

### P1 — backend contracts

- [ ] Recover request and response schemas for every endpoint in [API_ENDPOINTS.md](API_ENDPOINTS.md).
- [ ] Determine v1/v2 usage per endpoint.
- [ ] Test account and binding only with user-authorized test credentials and a real test robot.
- [ ] Confirm OTA signing, integrity, compatibility and rollback behavior before implementing updates.

### P1 — feature parity

- [ ] Recover per-screen state, UI actions and API dependencies.
- [ ] Implement media, voice messages, family, reminders, lock and device settings.
- [ ] Verify Firebase/push requirements with owned project credentials; do not reuse exposed secrets.
- [ ] Replace legacy 32-bit native dependencies and test ARM64 on current Android.

### P2 — cleanup and release readiness

- [ ] Complete diagnostic export to Downloads and verify on device.
- [ ] Verify reproducible ABI-split APK output and install on POCO X7 Pro.
- [ ] Add automated tests for protocol serialization, localization, permission denial and lifecycle.
- [ ] Document license/provenance constraints for redistributed original APK and recovered artifacts.

## Security rules

- Never commit the original static API access token or other embedded secrets into new code/docs.
- Never log Wi-Fi passwords, account passwords, access tokens, complete sensitive HTTP URLs or raw MQTT payloads without redaction.
- Do not use the legacy permissive TLS trust manager.
- Do not send Wi-Fi credentials over MQTT.
- Keep the original plaintext MQTT settings only for firmware compatibility; do not silently change the protocol.
- Do not perform destructive or mutating tests against a real account/device without explicit authorization.

## Handover

Start with [REVERSE_ENGINEERING_INDEX.md](REVERSE_ENGINEERING_INDEX.md), then read this status ledger, the relevant protocol document and the source files referenced there. Preserve the forensic `recovered/` snapshot as read-only evidence; implement changes under `modern/`.


## MQTT call-site trace update (2026-12-19)

The original bundle's MQTT builder module (Metro module 806) and connection class (module 810) have now been traced beyond identifier enumeration. The exact outbound envelope, play payload, generic control payload, state-query messages, OTA notification fields and audio-download notification fields are documented in [MQTT_PROTOCOL.md](MQTT_PROTOCOL.md).

Additional APK-confirmed details:
- Paho connect options: timeout 5 s, keepalive 60 s, clean session true, plaintext WebSocket, no explicit username/password in the visible options object.
- Client ID uses `App_<uuid>_<Math.floor(Date.now())>`.
- Reconnect delay is 5 seconds when the user remains logged in and a UUID exists.
- UI control event strings are `forward`, `backward`, `resume`, `pause`, `volume`, `bodylock`, and `sleeptime`.
- Incoming state handler reads battery/firmware, online status/version, volume, body-lock and playback fields. It also handles voice events and account removal notifications.
- Full schemas for offline voice list, ACK and song-list messages remain unknown.

This is still client-side evidence only. Broker CONNECT, subscription, physical robot command execution and acknowledgements have not been verified. See the safe test plan in [MQTT_PROTOCOL.md](MQTT_PROTOCOL.md).


## HTTP API call-site trace update (2026-12-19)

Additional request schemas are now recorded in [API_ENDPOINTS.md](API_ENDPOINTS.md): device reminders and AI voice list, family circle/invite/remove, push token registration, chat voice list, album/audio browse/search/detail, favourites/collections, playback history and device audio download. The media endpoint inventory now distinguishes API v1 and v2 per call site. These are recovered request contracts; successful response schemas and current backend behavior remain partially unknown.


## Acoustic codec trace update (2026-12-19, second pass)

A further review of the ARMv7 Thumb listing established that `checkSum8` is an additive modulo-256 byte sum, and confirmed a 30-byte internal destination-record stride in `encodessid`/`encodessid1`. The encoder state constructor allocates 0x4C bytes and branches on a mode field; `encoder_to_pcm` drains encoded output into PCM buffers. These findings are recorded in [ACOUSTIC_CODEC_FINDINGS.md](recovered/reports/ACOUSTIC_CODEC_FINDINGS.md) and [SOUND_PROVISIONING.md](SOUND_PROVISIONING.md).

These are static-analysis findings only. The 30-byte stride is **not** claimed to be an over-the-air frame size, and credential serialization, Reed–Solomon parameters, preamble, symbol duration and hardware compatibility remain unresolved. Acoustic transmission is not implemented in the modern app.


## Acoustic native call-chain update (2026-12-19)

The ARMv7 JNI-to-WAV call chain is now traced: JNI receives SSID/password/output path; `init_sound` calls the credential packer; each 30-byte-stride record is converted to PCM; PCM chunks are concatenated; and a mono 32-kHz/16-bit WAV is written. The packer processes 10-byte text chunks and computes a one's-complement byte sum for each generated record. The encoder wrapper uses configuration `[128,32000,1,13,0,0]`, which disables the optional Reed–Solomon stage. Exact serialized text remains unresolved. See [ACOUSTIC_CODEC_FINDINGS.md](recovered/reports/ACOUSTIC_CODEC_FINDINGS.md).

Security note: the original native library logs SSID and password. Modern diagnostics must never persist these values or encoded credential records.


## Acoustic tone generator update (2026-12-19)

The ARMv7 `encoder_getpcm` trace now confirms low-nibble-first 4-bit symbol extraction from the RS-coded byte stream, frequency lookup in `freq_point[mode*16 + symbol]`, and the active mode-1 second frequency bank. At 32 kHz, each generated tone block is 2048 signed 16-bit samples (4096 bytes), i.e. 64 ms. This materially narrows the codec, but sync/end framing, complete RS roots/padding, oscillator phase behavior and physical compatibility remain open. Details: [ACOUSTIC_CODEC_FINDINGS.md](recovered/reports/ACOUSTIC_CODEC_FINDINGS.md).


### Reed–Solomon applicability correction (2026-12-19)

The observed provisioning wrapper uses config `[128,32000,1,13,0,0]`. Because configuration word 4 is zero, `encoder_create` skips the conditional `init_rs_char` path and `encoder_getpcm` skips `encode_rs_char`. Reed–Solomon exists in the native library but is **not active in this traced provisioning mode**. Prior references to RS parameters describe the optional path only. This correction supersedes any implication that the standard acoustic provisioning call applies RS coding.


## Credential record serializer update (2026-12-19)

The read-only data section exposed the exact four packer format strings. The active serializer produces SSID-length-hex + SSID + password, adds a two-nibble header, then splits into 10-byte chunks. Each full output record is one hex index + 10 raw credential bytes + a two-digit one's-complement checksum (13 bytes); the records are stored at 30-byte offsets. The record text is now substantially reconstructed, but receiver semantics and real-device interoperability remain unverified. See [ACOUSTIC_CODEC_FINDINGS.md](recovered/reports/ACOUSTIC_CODEC_FINDINGS.md).


The encoder also emits a two-block fixed-frequency lead-in before the credential symbols. In mode 1 this uses freq_point[1] = 2213 Hz twice (about 128 ms total at 64 ms per block), then switches to the 16-tone mode-1 data bank. This likely serves synchronization, but the receiver-side meaning and any relationship to sync_word=0x0F0F remain unverified. Details: [ACOUSTIC_CODEC_FINDINGS.md](recovered/reports/ACOUSTIC_CODEC_FINDINGS.md).
