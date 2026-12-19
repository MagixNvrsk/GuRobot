# Modern app services

- `udpDiscovery.ts` — local UDP discovery listener (port 12476).
- `wifiNetworks.ts` — Android Wi-Fi scan bridge.
- `apiClient.ts` — HTTPS-only API transport. It deliberately does not embed the legacy static token or disable TLS certificate validation.

The API endpoint names are recovered from the original JavaScript bundle, but
request/response schemas and current server authentication behavior have not
yet been validated. Do not call binding endpoints with guessed payloads.

- `acousticCredentialRecords.ts` — isolated forensic reference serializer reconstructed from the original native library. It returns sensitive Wi-Fi credential bytes and is deliberately not wired to a provisioning screen or logger. Hardware compatibility is unverified.
