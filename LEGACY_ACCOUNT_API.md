# GuRobot legacy account API contract

Source: recovered original APK JavaScript bundle, module 808 and shared API wrapper module 707.
Date: 2026-12-19.

## API URL construction

The original API wrapper builds requests under:

`https://api.en.gurobot.cn/web_api/{v1|v2}/{path}?access_token=...&version=1.0.1&regionCode=en-US`

The original APK contains a static access token. It is intentionally not reproduced here and must not be copied into the modern application. Treat it as compromised because it is embedded in a distributable APK.

## Account methods recovered from the APK

All are POST requests with JSON bodies:

| Path | Request body | Purpose |
|---|---|---|
| `/mobile/user/signin` | `{account, password}` | Sign in |
| `/mobile/user/signup` | `{account, password, name}` | Create account |
| `/mobile/user/account/check` | `{account}` | Check account availability |
| `/mobile/user/edit` | `{name}` | Edit profile name |

The original client treats `errcode` as the application-level result and `data` as the response payload. The sign-in and sign-up flows persist `data.user_id`, account and auth status in local app state.

## Device binding methods

Recovered methods include:

- `/device/bind` — request body includes `user_id` and five-digit voice code.
- `/device/bind/by_uuid` — binds an already-discovered UUID to a user; exact body fields must be taken from its call site before use.
- `/device/info/by_id` — read-only device info query.
- `/device/list` — read-only device list query.

The two bind routes are state-changing. They have not been called in live tests. Do not send dummy or fabricated values: backend behavior could create orphan bindings or consume a one-time code.

## Test status

- Host and TLS: live.
- Read-only device routes: tested successfully with synthetic identifiers.
- Account routes: contract recovered, not called.
- Device binding: contract partially recovered, not called.
- No real account password or real robot UUID was used in any connectivity test.

## Next safe validation

1. Ask the owner to use a dedicated test account (not their primary account) if account authentication must be tested.
2. Do not ask the user to paste a password into a public issue or commit. Prefer local on-device testing or a temporary secret managed through GitHub Actions Secrets.
3. Before testing sign-up, explicitly confirm that creating a new account is acceptable; it is not a read-only operation.
4. Before binding, use the actual robot UUID and dedicated test account, and get explicit confirmation because this changes server state.
5. Keep API credentials out of source, logs, workflow output, and committed reports.
