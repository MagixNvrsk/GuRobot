# Secure GuRobot API transport

The original APK uses `NativeHttp.postHttp` and its HTTP implementation
accepts arbitrary certificates through a permissive trust manager. The old
JavaScript bundle also contains a static API token. Both patterns are treated
as compromised legacy behavior and are intentionally not reproduced.

The modern app uses React Native's standard HTTPS `fetch` implementation,
which relies on Android's normal TLS trust and hostname verification. The
client in `modern/src/services/apiClient.ts`:

- accepts only relative API paths;
- fixes the API origin to the recovered HTTPS host;
- requires a caller-supplied access token;
- sends JSON POST requests;
- applies a request timeout;
- parses JSON responses and reports HTTP errors;
- contains no static credential.

Recovered endpoint identifiers include `/device/info/by_id`,
`/device/bind`, `/device/bind/by_uuid`, and `/device/list`. Their exact
payload and response contracts must be traced from the original JS call sites
and verified against the service before implementing account/device binding.
Do not invent request bodies or assume the legacy static token remains valid.


## Android session credential storage (2026-12-20)

The modern app now exposes a small native session vault through
`GuRobotPreferences`:

- AES-256-GCM encrypts the runtime-issued API access token.
- The AES key is generated and retained by Android Keystore under a
  non-exportable alias; it is not written to source control or preferences.
- SharedPreferences contains only Base64 ciphertext and the per-write IV.
- TypeScript callers use `modern/src/services/sessionVault.ts` to read,
  save, or clear the credential.
- Decryption failure is fail-closed: stored ciphertext is cleared and no
  plaintext fallback is attempted.
- Language preference remains in the separate non-secret settings store.

This storage layer does **not** solve token issuance. No valid replacement
for the exposed legacy static token, token exchange endpoint, or refresh
contract has been established. Do not populate the vault with the old token,
and do not enable account/API calls until a supported runtime credential
source is recovered. Login/signup UI remains blocked on that dependency.
