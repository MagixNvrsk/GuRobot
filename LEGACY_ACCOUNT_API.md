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
- `/device/bind/by_uuid` — exact body is `{user_id, uuid}`; binds an already-discovered UUID to a user.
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


## Email-based account flow confirmed in original bundle (2026-12-20)

The original navigation stack explicitly includes `Login`, `RegEmail`, `RegName`, `RegPwd` and `EmailAuth` screens. Its English localization includes:
- "Please enter a valid email address";
- password length validation of 8–32 characters;
- account name validation of 3–16 characters;
- "Your account hasn't been verified yet. Please verify your mailbox";
- "Waiting for validation, Please click verify";
- a "Get Code" action.

The original JS account module calls:
- `/mobile/user/signin` with `{account, password}`;
- `/mobile/user/signup` with `{account, password, name}`;
- `/mobile/user/account/check` with `{account}`.

This is direct evidence of a native email/account registration and login path in the GuRobot app. WeChat registration is not part of the recovered account API contract and should not be made a prerequisite for the restored client. However, the signup/verification flow's current backend availability and email-delivery behavior have not been tested; do not promise that new registration will succeed until validated.

The reconstructed app should restore the email login/registration screens and verification-code flow. Keep account creation behind an explicit user action; do not create an account or send verification mail during passive diagnostics.


## Modern client implementation status (2026-12-20)

Added `modern/src/services/account.ts` with typed wrappers for the three recovered email endpoints and client-side validation matching the original bundle:
- email format validation;
- password length 8–32;
- account name length 3–16;
- request bodies remain exactly `{account}`, `{account,password}`, and `{account,password,name}`.

The wrappers require a runtime access token through the existing HTTPS-only API client. They do not persist passwords, create accounts automatically, or send verification requests. The backend's `errcode` semantics and verification-code endpoint are intentionally not guessed. The original bundle exposes a “Get Code” action, but the exact endpoint and payload still need to be recovered before implementing mailbox verification.
