# GuRobot — reverse-engineering and reconstruction documentation

This is the documentation entry point for the GuRobot Android modernization project. Work on branch `android-modernization`; do not use `main` for reconstruction changes.

## Start here

1. [REVERSE_ENGINEERING_STATUS.md](REVERSE_ENGINEERING_STATUS.md) — current findings, confidence levels, open questions and handover checklist.
2. [RECONSTRUCTION_NOTES.md](RECONSTRUCTION_NOTES.md) — original APK metadata, architecture, native modules and modernization risks.
3. [APP_RECONSTRUCTION_MAP.md](APP_RECONSTRUCTION_MAP.md) — JavaScript bundle, navigation, bridge contracts, API paths and MQTT message IDs.
4. [ORIGINAL_APP_FEATURES.md](ORIGINAL_APP_FEATURES.md) — recovered user-facing feature inventory.

## Protocol and backend references

- [INITIAL_DEVICE_PROVISIONING.md](INITIAL_DEVICE_PROVISIONING.md) — SoftAP, acoustic provisioning and voice-code binding.
- [DEVICE_ONBOARDING_FLOW.md](DEVICE_ONBOARDING_FLOW.md) — original onboarding flow details.
- [SOUND_PROVISIONING.md](SOUND_PROVISIONING.md) — acoustic provisioning evidence and algorithm investigation.
- [UDP_DISCOVERY.md](UDP_DISCOVERY.md) — UDP listener and device UUID discovery.
- [MQTT_PROTOCOL.md](MQTT_PROTOCOL.md) — broker settings, topics, QoS and recovered message identifiers.
- [API_ENDPOINTS.md](API_ENDPOINTS.md) — endpoint catalogue, known request bodies and live probe results.
- [LEGACY_ACCOUNT_API.md](LEGACY_ACCOUNT_API.md) — account and binding API call contracts.
- [API_SERVER_STATUS.md](API_SERVER_STATUS.md) — observed server connectivity and read-only probes.
- [SECURE_API_CLIENT.md](SECURE_API_CLIENT.md) — modern HTTPS client security decisions.

## APK and native analysis

- [APK_INVENTORY.md](APK_INVENTORY.md) — APK structure, DEX, resources and ABI inventory.
- [ANDROID_PORTING.md](ANDROID_PORTING.md) — porting strategy and Android compatibility.
- [NATIVE_LIBRARIES.md](NATIVE_LIBRARIES.md) — native library and JNI inventory.
- [SOUND_LIBRARY_DISASSEMBLY.md](recovered/reports/SOUND_LIBRARY_DISASSEMBLY.md) — detailed disassembly report for `libsound.so`.
- [recovered/README.md](recovered/README.md) — decompilation inventory.
- `recovered/apktool/` — decoded manifest, resources, assets, smali and original native libraries.
- `recovered/jadx/` — decompiled Java sources and resources.
- `recovered/javascript/index.android.bundle` — formatted original JS bundle (not original source project).

## Modern app

- [ROADMAP.md](ROADMAP.md) — implementation roadmap.
- [modern/RECONSTRUCTION_STATUS.md](modern/RECONSTRUCTION_STATUS.md) — current modern app status.
- `modern/src/` — app services, localization and native bridge wrappers.
- `.github/workflows/` — reproducible analysis, validation and build workflows.

## Evidence conventions

- APK route/screen presence is not proof that the server still supports it.
- Endpoint path enumeration is not a complete request/response contract.
- TCP connectivity is not proof of WebSocket or MQTT protocol success.
- A successful read-only API probe with synthetic identifiers is not proof of account/device functionality.
- A source implementation is not proof of physical-device interoperability.
- Unknown values are left explicitly unknown rather than inferred.

## Important safety constraints

- The original APK embeds a static API token; never reproduce it.
- Original HTTP code disables TLS certificate validation; modern code must not.
- Original MQTT uses plaintext WebSocket; retain only where required for firmware compatibility and never send account/Wi-Fi secrets over it.
- Keep Wi-Fi credentials and account secrets out of logs and CI artifacts.
- Treat `recovered/` as forensic reference material; build maintainable replacements under `modern/`.


## Latest deep-trace updates

- [MQTT_PROTOCOL.md](MQTT_PROTOCOL.md) now includes recovered command envelopes, numeric IDs, outgoing play/control/query/OTA/download payloads, consumed incoming fields and connection lifecycle.
- [API_ENDPOINTS.md](API_ENDPOINTS.md) now includes per-endpoint API versions and request bodies for device, account, family, voice, media, collections, playback records and download operations.
- [INITIAL_DEVICE_PROVISIONING.md](INITIAL_DEVICE_PROVISIONING.md) and [SOUND_PROVISIONING.md](SOUND_PROVISIONING.md) include exact SoftAP URL construction, five-play acoustic sequence and UDP UUID acceptance conditions.

- [ACOUSTIC_CODEC_FINDINGS.md](recovered/reports/ACOUSTIC_CODEC_FINDINGS.md) — second-pass findings on additive checksum, 30-byte internal record stride, encoder configuration and PCM draining; remaining protocol unknowns.
