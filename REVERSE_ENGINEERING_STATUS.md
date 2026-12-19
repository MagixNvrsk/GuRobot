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
