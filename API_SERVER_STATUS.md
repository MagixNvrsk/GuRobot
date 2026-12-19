# GuRobot legacy API — live connectivity check

Date: 2026-12-19

## Result

The legacy API host is live and accepts requests on recovered application routes.

- Origin: `https://api.en.gurobot.cn`
- Resolved/connected address from the runner: `47.236.62.225`
- Front end: nginx/1.18.0 + Express
- TLS handshake and certificate verification succeeded (`curl ssl_verify_result=0`).
- Root GET returned HTTP 200 and an HTML landing/redirect page.
- GET `/web_api/v1/` returned HTTP 404 (`Cannot GET`); this is not a valid API method and does not indicate that the API is offline.

## Read-only methods actually called

All requests used synthetic, nonexistent identifiers and did not include a real user, robot UUID, or the legacy static access token.

The original APK URL builder was recovered as:

`https://api.en.gurobot.cn/web_api/{v1|v2}{path}?access_token=...&version=1.0.1&regionCode=...`

The original method call sites establish these request bodies:

| Method | JSON body | Live result |
|---|---|---|
| POST `/device/app/version` | `{user_id, uuid, app_version, extra}` | HTTP 200, `{"errcode":0,"errmsg":"ok"}` |
| POST `/device/info/by_id` | `{user_id}` | HTTP 200, `{"errcode":0,"errmsg":"ok"}` |
| POST `/device/list` | `{user_id}` | HTTP 200, `{"errcode":0,"errmsg":"ok","data":[]}` |
| POST `/device/ota/new_version/by_uuid` | `{uuid}` | HTTP 200, `{"errcode":0,"errmsg":"ok","data":{"hasNew":false,"ota_url":"","version":""}}` |

The first malformed POST to `/device/app/version` returned HTTP 422 with `{"errcode":40000,"errmsg":"Missing parameters"}`. After sending the exact recovered body fields, it returned HTTP 200 / `errcode: 0`. This demonstrates that the route is implemented and validates its request body, not merely that the host is reachable.

## What this proves — and what it does not

Confirmed:
- The legacy host resolves and accepts TLS connections.
- The API router is active.
- Four read-only device endpoints accept the recovered POST shape.
- The list and OTA methods return structured JSON responses.

Not yet confirmed:
- Whether account registration/sign-in succeeds with valid credentials. Empty-payload validation is confirmed below, but no real account was used.
- Whether `/device/bind` or `/device/bind/by_uuid` still work. These are state-changing operations and were deliberately not called.
- Whether the old static `access_token` is still valid or required. The four read-only probes succeeded without sending it; do not infer that mutating methods are unauthenticated.
- Whether the MQTT broker `mqtt.aidoor.net` accepts connections or device sessions.
- Whether the legacy backend still has records for any specific physical robot.

## Authentication contract correction

The original bundle's API URL builder appends `access_token`, `version` and `regionCode` as URL query parameters. It does not use an HTTP Bearer Authorization header for the JSON API wrapper.

The modern client was corrected to match this wire format while still requiring a runtime-supplied token. The exposed static token from the original APK is not copied into modern source. A valid rotated/server-issued token must be supplied by an authenticated session before relying on authenticated or state-changing calls.

## Safety and next tests

- Do not test bind/unbind using real or fabricated account/device combinations.
- Next safe work: trace login/signup/signin request contracts, then test only a read-only public/version endpoint and unauthenticated error behavior.
- For real binding tests, use the owner's test account and a robot physically in hand, with explicit confirmation before each state-changing request.
- MQTT must be tested independently from the API host. Preserve the legacy unencrypted WebSocket transport for compatibility until firmware/broker support for TLS is demonstrated; do not send secrets or production commands in diagnostics.

## Reproducible workflow

- [Read-only method probe](https://github.com/MagixNvrsk/GuRobot/actions/runs/50472760134)
- [API origin and app-version probe](https://github.com/MagixNvrsk/GuRobot/actions/runs/50472727735)


## MQTT transport check

On 2026-12-19, a GitHub Actions runner resolved `mqtt.aidoor.net` to `47.104.230.220` and successfully opened a TCP connection to port `8083` (`/dev/tcp` returned exit code 0).

This confirms DNS and TCP listener availability only. It does not establish a successful MQTT WebSocket upgrade, MQTT CONNECT acceptance, authentication, subscription, or message exchange.

Recovered original client configuration from the bundled JavaScript:

- Paho MQTT JavaScript client, constructed as `new Paho.MQTT.Client("mqtt.aidoor.net", 8083, clientId)`.
- `clientId = "App_" + uuid + "_" + Math.floor(Date.now())`.
- `timeout: 5`, `keepAliveInterval: 60`, `useSSL: false`, `cleanSession: true`.
- No username or password is supplied in the visible `connect()` options.
- Successful connection subscribes to `storybox/<uuid>/app` at QoS 0.
- App publishes to `storybox/<uuid>/server` at QoS 2.
- Paho's WebSocket client is used; TCP port 8083 alone does not tell us the WebSocket path or broker authorization policy.

Security note: the original transport is unencrypted. Do not send credentials, private messages, or real device commands during diagnostic tests. A production replacement should use verified TLS (WSS) if the broker supports it; compatibility must be established separately.

Workflow: https://github.com/MagixNvrsk/GuRobot/actions/runs/50472846953


## Account-route empty-payload validation

Workflow run [50473036740](https://github.com/MagixNvrsk/GuRobot/actions/runs/50473036740) sent only an empty JSON object `{}` to the following routes, without account identifiers, passwords, UUIDs, or tokens:

| Method | Result |
|---|---|
| POST `/mobile/user/signin` | HTTP 422, `{"errcode":40000,"errmsg":"Missing parameters"}` |
| POST `/mobile/user/signup` | HTTP 422, `{"errcode":40000,"errmsg":"Missing parameters"}` |
| POST `/mobile/user/account/check` | HTTP 422, `{"errcode":40000,"errmsg":"Missing parameters"}` |

This confirms that all three routes are reachable and enforce required parameters. It does not prove successful authentication or registration. No account was created and no credentials were submitted.
