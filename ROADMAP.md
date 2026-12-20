# GuRobot modernization roadmap

Branch: `android-modernization`

## Product language policy — mandatory

The application ships in exactly two languages:
- **Russian (ru)** — default language on first launch.
- **English (en)** — selectable by the user at any time.

Chinese must not appear in the shipped user experience. Remove Chinese-language UI strings, labels, dialogs, notifications, onboarding instructions, help text, accessibility labels, validation errors, placeholders, settings descriptions, and user-facing assets. Do not expose a Chinese language option or silently fall back to Chinese.

The original APK and reverse-engineering archive may retain original-language evidence for engineering traceability, but none of that text may be displayed to users. Protocol constants, API paths, JSON keys, MQTT topics, device identifiers, and firmware payloads are not translated or altered.

## Localization architecture and acceptance criteria

- [x] Add a typed RU/EN translation catalog for the current modern-app scaffold.
- [x] Add an in-app RU / EN language selector.
- [x] Make Russian the initial language.
- [x] Localize the currently visible navigation, Wi-Fi scan, UDP discovery, status, and screen-inventory text.
- [x] Persist language selection across app restarts using Android SharedPreferences through a native React Native bridge.
- [ ] Replace all remaining hard-coded UI strings with translation keys.
- [ ] Translate every recovered screen and every newly implemented screen into both Russian and English.
- [x] Localize the Wi-Fi scan permission rationale and its Allow/Cancel actions in Russian and English.
- [ ] Translate remaining permission rationales, native Android dialogs, notification channels, background-service messages, accessibility labels, empty states, loading states, validation messages, and all error/retry states.
- [ ] Translate onboarding instructions for SoftAP, acoustic provisioning, voice-code binding, account registration/sign-in, and device recovery.
- [ ] Localize date/time/number formatting and plural forms; keep UUIDs, serials, MAC addresses, SSIDs, firmware identifiers, and protocol values unchanged.
- [ ] Add automated checks that detect unlocalized visible strings and prohibit Chinese characters in shipped app resources and user-facing source strings.
- [ ] Review both languages on narrow phones, tablets, and Android font scaling; avoid clipped or truncated Russian labels.
- [ ] Verify language switching immediately updates the current screen without losing form state or stopping active device discovery.
- [ ] Add a release checklist requiring complete RU and EN coverage before a feature is marked done.

## Workstreams

### 1. Device onboarding and Wi-Fi provisioning

- [x] Add a localized overview of the three recovered onboarding paths: Hotspot / Sound / Voice code (informational UI; transfer actions remain pending).
- [ ] Add interactive onboarding method selection and working transfer flows.
- [x] Add localized SoftAP guidance, an Android Wi-Fi settings shortcut, and a manual current-SSID check for `GuRobot_xxx` / `gurobot_` (physical-device verification pending).
- [ ] Implement legacy-compatible local HTTP transfer to `192.168.51.1`, with URL encoding, timeout, response validation, and strict credential redaction.
- [ ] Investigate the discrepancy between the hard-coded gateway and the gateway-derived address in the original app; do not silently change the legacy endpoint.
- [ ] Add explicit user guidance for Android's “stay connected without internet” prompts.
- [ ] Finish reverse engineering the acoustic encoder and WAV playback protocol before implementing sound provisioning.
- [ ] Implement the five-digit voice-code flow as account binding, not as Wi-Fi credential transfer.
- [ ] Validate all three paths on physical robot hardware.

### 2. Device identity and cloud binding

- [ ] Treat UUID as the canonical cloud/device identifier.
- [ ] Keep UUID, physical serial number, MAC address, and five-digit voice code distinct.
- [ ] Implement account sign-in/registration only after safe credential handling and backend validation.
- [ ] Implement UUID binding with explicit confirmation and clear already-bound/error states.
- [ ] Never create test accounts or bind unknown devices during diagnostics.

### 3. Cloud API

- [x] Recover legacy API routes and request contracts from the original APK.
- [x] Verify read-only version, device-info, device-list, and OTA routes with synthetic identifiers.
- [x] Verify account routes reject empty payloads without creating accounts.
- [x] Implement HTTPS API client with normal certificate validation and legacy query-parameter contract.
- [ ] Confirm authentication/token lifecycle using a dedicated test account outside source control.
- [ ] Implement typed account, profile, device-list, binding, and OTA services.
- [ ] Add safe retries, timeouts, redacted diagnostics, and localized error messages.

### 4. MQTT compatibility

- [x] Recover legacy broker host, port, Paho WebSocket client use, topic names, and QoS values.
- [x] Verify DNS and TCP reachability of port 8083.
- [x] Record compatibility decision: preserve legacy unencrypted MQTT-over-WebSocket until firmware/broker support for TLS is demonstrated.
- [ ] Determine the exact WebSocket path and whether the broker requires any implicit or explicit authentication.
- [ ] Verify CONNECT/SUBSCRIBE/PUBLISH behavior with a non-production test identity and no real device commands.
- [ ] Implement MQTT using the exact legacy transport, topics, payload formats, and QoS after the session contract is confirmed.
- [ ] Keep credentials and personal data out of MQTT payloads and logs unless the legacy protocol explicitly requires a field and its handling is understood.

### 5. UDP discovery and device information

- [x] Implement UDP listener on port 12476.
- [x] Expose sender IP/port and parsed UUID to the JS layer.
- [ ] Validate malformed datagrams, duplicate announcements, stale devices, and network changes.
- [ ] Add localized device detail and connection status screens.
- [ ] Keep discovery separate from account ownership/authentication.

### 6. Application feature reconstruction

- [ ] Rebuild Home, albums, story playback, audio collection, voice messages, family circle, alarms, child lock, profile, device settings, OTA, and region settings.
- [ ] Restore original business logic while modernizing layout and accessibility.
- [ ] Provide RU and EN copy for every feature, including explanatory hints and descriptions.
- [ ] Remove unfinished route inventory placeholders as each real screen is implemented.

### 7. Security, privacy, and reliability

- [x] Do not reuse the original APK's embedded static API token.
- [x] Use normal TLS certificate validation for HTTPS API calls.
- [x] Document the original MQTT transport as unencrypted and preserve it only for compatibility.
- [ ] Never log Wi-Fi passwords, account passwords, access tokens, or credential-bearing URLs.
- [ ] Avoid storing Wi-Fi credentials; clear temporary values immediately after provisioning.
- [ ] Validate all local HTTP responses and UDP input before use.
- [ ] Add privacy-safe diagnostics and crash reporting policy.
- [ ] Test app behavior on Wi-Fi networks without internet, captive portals, and Android's automatic network switching.

## Definition of done

A feature is complete only when:
1. It works against the recovered legacy contract or has a documented, tested reason for deviation.
2. It has complete Russian and English user-facing text.
3. No Chinese text is exposed in the shipped application.
4. It handles permission denial, timeout, malformed response, offline state, and retry paths.
5. TypeScript validation and Android debug build pass.
6. Hardware-dependent behavior is marked verified only after a real robot test.


## 8. Acoustic codec and sound provisioning — evidence-driven roadmap

The detailed technical findings, ABI-specific arithmetic notes, staged implementation plan, golden-PCM requirements, integration gates, and Build #83 artifact metadata are maintained in [`recovered/reports/ACOUSTIC_CODEC_ROADMAP.md`](recovered/reports/ACOUSTIC_CODEC_ROADMAP.md).

Current gate: ARM instruction-faithful emulation and native golden PCM comparison are not complete. The x86 reciprocal path is ABI-specific and must not be copied into ARM. Acoustic provisioning remains disabled until sample-exact validation and controlled physical-robot testing.
