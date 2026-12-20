# Secure GuRobot API transport

The original APK uses `NativeHttp.postHttp` and its HTTP implementation
accepts arbitrary certificates through a permissive trust manager. The old JavaScript bundle contains one shared app-level API token. The
modern client now carries that same legacy app credential for compatibility;
it is not a per-user session token. The original permissive certificate
trust manager is still intentionally not reproduced.

The modern app uses React Native's standard HTTPS `fetch` implementation,
which relies on Android's normal TLS trust and hostname verification. The
client in `modern/src/services/apiClient.ts`:

- accepts only relative API paths;
- fixes the API origin to the recovered HTTPS host;
- uses the recovered shared app-level token by default (with an optional override);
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

This storage layer is reserved for a future genuinely user-specific session
credential, if the service is shown to issue one. The original APK does not
obtain its `access_token` from login: it embeds one shared app-level value.
The modern API client now uses that recovered app token by default. User
identity returned by sign-in/sign-up (notably `user_id`) remains a separate
session datum and must not be confused with the app token.
