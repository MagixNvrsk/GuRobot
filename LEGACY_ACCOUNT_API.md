# GuRobot legacy account API contract

Source: recovered original APK JavaScript bundle, account API module and shared API wrapper.
Date: 2026-12-20.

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
| `/mobile/user/email/code` | `{email}` | Request mailbox verification value |
| `/mobile/user/email/auth` | `{email, code}` | Confirm mailbox verification |
| `/mobile/user/edit` | `{name}` | Edit profile name |

The original client treats `errcode` as the application-level result and `data` as the response payload. The sign-in and sign-up flows persist `data.user_id`, account and auth status in local app state.

## Email verification sequence recovered from original bundle

The original `getEmailAuthCode()` method reads the signed-in user's email from `userInfo.account` and posts `{email}` to `/mobile/user/email/code`.

On `errcode === 0`, the original verification screen receives `data` as the verification value. The original component parses this value as an integer, stores it locally, and offers a five-digit numeric input. The code is not just a generic “sent” response in the recovered client implementation.

When the user submits the input, the original client compares it with the stored server-returned value. If they match, it calls `authEmail(code)`, which posts `{email, code}` to `/mobile/user/email/auth`. The original client parses the input with `parseInt` before sending it, so the request's `code` field is numeric. On `errcode === 0`, it sets local `auth_status = 1`.

Compatibility note: the modern wrapper reproduces the numeric request contract, but never logs or persists the verification value. Leading zeroes are not preserved after integer parsing, matching the original bundle's behavior. This is a legacy protocol observation, not a recommendation for designing new verification systems.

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
- Verification email delivery and backend verification behavior remain untested.

## Modern client implementation status (2026-12-20)

`modern/src/services/account.ts` now exposes wrappers for sign-in, sign-up, account check, request verification code and confirm verification code. Validation matches recovered limits: email format, password length 8–32, account name length 3–16 and five numeric verification digits.

The request bodies are recovered from the original bundle and covered by Jest tests. All wrappers require a runtime access token through the HTTPS-only API client. They do not persist passwords or verification codes, and do not initiate registration or email requests automatically.

The original navigation stack contains `Login`, `RegEmail`, `RegName`, `RegPwd` and `EmailAuth`; WeChat registration is not part of this recovered email account path. A usable app login screen still requires a safe, supported runtime-token bootstrap. Do not embed the exposed static APK token. Backend signup and email delivery must be validated with explicit owner approval before claiming that new registration works.
