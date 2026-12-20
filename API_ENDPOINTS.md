# GuRobot HTTP API endpoint catalogue

## Base URL and request construction

The original bundle constructs URLs under:

- Origin: `https://api.en.gurobot.cn`
- Path prefix: `/web_api/v1/` or `/web_api/v2/`
- Query parameters: `access_token`, `version=1.0.1`, `regionCode`

The original APK contains one shared app-level access token. The same 36-character value is used in two places: as the `access_token` query parameter for API requests and as the `token` HTTP header for `/mobile/voice/upload`. These are duplicate uses of one credential, not two independent tokens. The modern app carries this legacy app token in `modern/src/config/legacyAppCredentials.ts`. It is not returned by user login and is not a user session token. Because it is embedded in the distributed APK, it must be treated as public/exposed; do not log it or mistake it for a user identity.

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


## Additional request contracts recovered from call sites

The following request bodies and API versions were read directly from the original bundle (device API module 706; messaging/family module 808; family module 809). These are stronger evidence than path enumeration alone.

### Device endpoints

| Path | API version | JSON body |
|---|---|---|
| `/device/bind` | v1 | `{user_id, code}` |
| `/device/bind/by_uuid` | v1 | `{user_id, uuid}` |
| `/device/unbind` | v1 | `{user_id}` |
| `/device/list` | v1 | `{user_id}` |
| `/device/ota/new_version/by_uuid` | v1 | `{uuid}` |
| `/device/aivoice/list` | v1 | `{uuid, create_at, type, page_size:20}` |
| `/device/reminder/list` | v1 | `{uuid, latest_id, page_size:20}` |
| `/device/reminder/remove` | v1 | `{uuid, reminder_id}` |
| `/device/info/by_id` | v1 | `{user_id}` |
| `/device/app/version` | v1 | `{user_id, uuid, app_version, extra}` |

### Account endpoints

| Path | API version | JSON body |
|---|---|---|
| `/mobile/user/signin` | v1 | `{account, password}` |
| `/mobile/user/signup` | v1 | `{account, password, name}` |
| `/mobile/user/account/check` | v1 | `{account}` |
| `/mobile/user/edit` | v1 | `{name}` |

The original profile-edit helper references a `callback` identifier not defined in its visible function arguments. Treat this as a possible legacy defect; the intended body `{name}` is clear, but successful callback behavior needs validation.

### Voice and messaging endpoints

| Path | API version | JSON body |
|---|---|---|
| `/mobile/chat/voice/list` | v1 | `{uuid, voice_id, page_size, user_id}` |
| `/mobile/message/count` | v2 | `{user_id}` |
| `/mobile/familycircle/user/list` | v1 | `{uuid}` |
| `/mobile/familycircle/user/remove` | v1 | `{uuid, user_id}` |
| `/mobile/familycircle/user/invite` | v2 | `{from_user_id, to_user_id, from_nick_name, uuid}` |
| `/mobile/user/push_token/add` | v1 | `{user_id, platform, push_token}` |

The family invitation helper obtains `from_user_id`, `nickName` and `uuid` from the locally stored signed-in user and takes `to_user_id` as its argument. The family removal helper uses the robot UUID plus the target member's user ID.

### Upload endpoint (multipart, not JSON)

The original `uploadVoice` helper builds a `FormData` body with a file part named `file` and sets request headers `uuid` and `userid`. It posts to `/mobile/voice/upload` using v1. The source also passes a local audio URI and filename. Exact server-side accepted media types, size limits and response schema are not yet established. Do not copy personal voice recordings into test fixtures.

## API version usage established so far

- Device binding, device info/list, OTA lookup, reminders and AI voice list use v1.
- Account sign-in/sign-up/check/profile update use v1.
- Family list/remove use v1; family invitation uses v2.
- Message count uses v2.
- Voice-message list and upload use v1.
- Album group/list APIs include v2 while album detail uses v1 (see the media API call sites).

## Important implementation notes

- The original wrapper sends POST JSON for the contracts above; voice upload is multipart with identity in headers.
- A function name is not a guarantee of correct legacy behavior. In particular, inspect the original `unbindDevice` response mapping and profile-edit callback before porting them verbatim.
- These schemas are client-side recovered contracts. They do not establish that the current server accepts the request, that the account is authorized, or that a real robot will react.


## Media, search, favourites and download contracts

These bodies were traced from the original media API modules. They are client-side request contracts; response object fields still require representative successful server responses.

### Albums

| Path | Version | JSON body |
|---|---|---|
| `/mobile/album/grouplist` | v2 | `{}` |
| `/mobile/album/list` | v2 | `{category_id, latest_id, page_size}` |
| `/mobile/album/detail` | v1 | `{album_id}` |
| `/mobile/album/search` | v2 | `{words, latest_id, page_size:20}` |
| `/mobile/group/album/list` | v2 | `{region_album_group_id, last_id}` |

### Audio

| Path | Version | JSON body |
|---|---|---|
| `/mobile/audio/list` | v1 | `{uuid, album_id, latest_id, page_size, total_count}` |
| `/mobile/audio/detail` | v1 | `{audio_id}` |
| `/mobile/audio/search` | v2 | `{words, latest_id, page_size:20}` |
| `/mobile/audio/play/record` | v1 | `{uuid, app_version, album_id, audio_id}` |

The playback-record helper converts `album_id` and `audio_id` to integers using bitwise integer coercion before posting. The app also calls this after sending the MQTT play command.

### Favourites / collections

| Path | Version | JSON body |
|---|---|---|
| `/collect/audio/add` | v1 | `{uuid, category_id, audio_id}` |
| `/collect/audio/remove` | v1 | `{uuid, category_id, audio_id}` |
| `/collect/audio/list` | v1 | `{uuid, category_id, latest_id}` |
| `/collect/audio/count` | v1 | `{uuid}` |
| `/collect/album/add` | v1 | `{uuid, category_id, album_id}` |
| `/collect/album/remove` | v1 | `{uuid, category_id, album_id}` |
| `/mobile/audio/collect/remove/list` | v2 | `{uuid, checked, category_id, audio_id_list}` |

For bulk removal, the app maps selected audio objects to their `id` values and sends that array as `audio_id_list`. The `uuid` comes from the locally stored account/device profile.

### Device audio download

| Path | Version | JSON body |
|---|---|---|
| `/device/audio/download/add` | v1 | `{uuid, category_id, audio_id}` |
| `/device/audio/download/status` | v1 | `{uuid, category_id, audio_id}` |

These endpoints are separate from the MQTT notification `setDownloadAudios` (ID 36865), which sends a category notification to the robot. The API request queues/queries download state; MQTT notifies the device. Exact sequencing and response status values should be traced further before implementing offline downloads.

## Message list contract

The original `getMessages(last_id)` helper posts to `/mobile/message/list` (v2) with:

```json
{
  "user_id": "<current signed-in user id>",
  "last_id": "<pagination cursor>",
  "limit": 20
}
```

This is distinct from `/mobile/chat/voice/list`, which uses UUID, voice cursor, page size and user ID.

## Remaining response-schema work

The current recovered evidence is substantially stronger for request bodies than for response bodies. For media APIs, capture sanitized success responses from a controlled account and document:
- album/category fields and pagination cursor semantics;
- audio item ID, URL, duration, album/category references and download flags;
- collection count/list response shape;
- download status transitions and terminal error states;
- message pagination and voice-message metadata.

Do not fabricate these response schemas from UI variable names.
