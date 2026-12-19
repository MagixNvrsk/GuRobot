# GuRobot HTTP API endpoint catalogue

## Base URL and request construction

The original bundle constructs URLs under:

- Origin: `https://api.en.gurobot.cn`
- Path prefix: `/web_api/v1/` or `/web_api/v2/`
- Query parameters: `access_token`, `version=1.0.1`, `regionCode`

The original APK contains a static access token. It is intentionally not copied into this repository's documentation or modern code. Treat it as exposed and do not reuse it.

The modern client uses HTTPS with normal certificate and hostname verification. Do not copy the original permissive trust manager.

## Endpoint paths recovered from the JavaScript bundle

The following path strings were enumerated from the formatted bundle. The wrapper supplies the API version prefix. Listing a path does not mean its payload schema or live behavior is verified.

### Device

- `/device/aivoice/list`
- `/device/app/version`
- `/device/audio/download/add`
- `/device/audio/download/status`
- `/device/bind`
- `/device/bind/by_uuid`
- `/device/info/by_id`
- `/device/list`
- `/device/ota/new_version/by_uuid`
- `/device/reminder/list`
- `/device/reminder/remove`
- `/device/unbind`

### Media and collections

- `/collect/album/add`
- `/collect/album/remove`
- `/collect/audio/add`
- `/collect/audio/count`
- `/collect/audio/list`
- `/collect/audio/remove`
- `/mobile/album/detail`
- `/mobile/album/grouplist`
- `/mobile/album/list`
- `/mobile/album/search`
- `/mobile/audio/collect/remove/list`
- `/mobile/audio/detail`
- `/mobile/audio/list`
- `/mobile/audio/play/record`
- `/mobile/audio/search`
- `/mobile/group/album/list`

### Messaging and family

- `/mobile/chat/voice/list`
- `/mobile/familycircle/user/info`
- `/mobile/familycircle/user/invite`
- `/mobile/familycircle/user/list`
- `/mobile/familycircle/user/remove`
- `/mobile/message/count`
- `/mobile/message/list`
- `/mobile/message/remove`
- `/mobile/message/update`

### Account and configuration

- `/mobile/region/list`
- `/mobile/user/account/check`
- `/mobile/user/edit`
- `/mobile/user/email/auth`
- `/mobile/user/email/code`
- `/mobile/user/push_token/add`
- `/mobile/user/signin`
- `/mobile/user/signup`
- `/mobile/version/check`
- `/mobile/voice/upload`
- `/mobile/banner/list`

## Request contracts traced from original call sites

All methods below are POST requests with JSON bodies unless noted otherwise.

| Path | Recovered body | Purpose / confidence |
|---|---|---|
| `/mobile/user/signin` | `{account,password}` | Sign in; call-site recovered |
| `/mobile/user/signup` | `{account,password,name}` | Sign up; call-site recovered |
| `/mobile/user/account/check` | `{account}` | Account availability; call-site recovered |
| `/mobile/user/edit` | `{name}` | Profile name update; call-site recovered |
| `/device/bind` | `{user_id,code}` | Bind with five-digit spoken code; call-site recovered |
| `/device/bind/by_uuid` | `{user_id,uuid}` | Bind discovered UUID; call-site recovered |
| `/device/info/by_id` | `{user_id}` | Device information lookup; call-site and read-only probe |
| `/device/list` | `{user_id}` | Device list; call-site and read-only probe |
| `/device/app/version` | `{user_id,uuid,app_version,extra}` | App/device version check; call-site and read-only probe |
| `/device/ota/new_version/by_uuid` | `{uuid}` | OTA version lookup; call-site and read-only probe |

For every other endpoint, recover request keys, response shape, API version and side effects from the original call sites before implementation. Do not guess payloads based on endpoint names.

## Live validation already performed

The following read-only requests used synthetic/nonexistent identifiers:

- `/device/app/version` with `{user_id,uuid,app_version,extra}` returned HTTP 200 and `{"errcode":0,"errmsg":"ok"}`.
- `/device/info/by_id` with `{user_id}` returned HTTP 200 and `{"errcode":0,"errmsg":"ok"}`.
- `/device/list` with `{user_id}` returned HTTP 200, `{"errcode":0,"errmsg":"ok","data":[]}`.
- `/device/ota/new_version/by_uuid` with `{uuid}` returned HTTP 200 and `hasNew:false`.
- Empty-body validation probes to `/mobile/user/signin`, `/mobile/user/signup` and `/mobile/user/account/check` returned HTTP 422 Missing parameters.

These tests prove route reachability and validation behavior only. They do not prove successful authentication, account creation, device binding, OTA download or firmware compatibility. No real account or robot UUID was used in these probes.

## Account and binding notes

- The original client stores `data.user_id` after successful sign-in/sign-up.
- The five-digit spoken code is an account-binding code; it is not established as the robot's printed serial and is not Wi-Fi provisioning data.
- UUID discovery and account binding are separate steps.
- Never run signup, unbind, bind or other mutating methods against a real account/device without explicit user authorization and a controlled test plan.

## Required contract work

For each endpoint, eventually record: API version, method, query parameters, JSON request keys/types, success response, application-level error codes, side effects, auth requirement, and whether it has been tested against a controlled account. Keep credentials and personal data out of examples and CI logs.
