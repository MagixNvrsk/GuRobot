# GuRobot MQTT protocol — recovered contract

## Evidence and confidence

This document now includes call-site tracing from the formatted original Metro bundle, not just string enumeration. Primary evidence: `recovered/javascript/index.android.bundle`, modules 712–714 and 806–810 (module IDs are Metro bundle module identifiers, not source filenames).

- **APK-confirmed:** values and object shapes visible in original JS.
- **Partially confirmed:** client-side receive handler reads these fields; the device/server's complete schema is not known.
- **Not verified:** broker-side acceptance and physical robot behavior. No production MQTT commands were sent during this analysis.

## Broker and client settings recovered from original app

| Field | Value | Evidence |
|---|---|---|
| Host | `mqtt.aidoor.net` | module 670 |
| Port | `8083` | module 810 |
| Client | Paho MQTT JavaScript | module 810 |
| Transport | MQTT over WebSocket | Paho browser-style client constructor with host, port and client ID |
| TLS | `useSSL: false` | module 810 |
| Client ID | `App_<uuid>_<Math.floor(Date.now())>` | module 810 |
| Connection timeout | 5 seconds | module 810 |
| Keepalive | 60 seconds | module 810 |
| Clean session | `true` | module 810 |
| Subscribe | `storybox/<uuid>/app`, QoS 0 | module 810 |
| Publish | `storybox/<uuid>/server`, QoS 2 | module 810 |

The Paho client constructor shown in the bundle does not provide an explicit WebSocket path argument. The exact path therefore depends on the Paho library's default behavior and must be confirmed against the bundled Paho version / a packet capture. Do not invent a custom path.

No username/password fields are passed in the visible `connect(options)` object. This does not prove that the broker has no external authorization layer.

## Common outbound envelope

All outbound builders recovered in module 806 produce this general structure:

```json
{
  "cmd": "customer",
  "head": {
    "id": 33545,
    "sn": 1760000000000,
    "cmd": "command",
    "src": "app",
    "dst": "GuRobot_<uuid>"
  },
  "body": {
    "errno": 0,
    "error": ""
  }
}
```

This is an illustrative envelope: `sn` is generated at runtime as `Math.floor(Date.now())`; the UUID and ID/cmd vary by message. The example timestamp is not a captured packet.

### Common header fields

| Field | Meaning evidenced by client |
|---|---|
| `cmd` | Top-level protocol family, literal `customer` |
| `head.id` | Numeric message identifier |
| `head.sn` | Millisecond timestamp used as sequence-like value |
| `head.cmd` | String operation identifier |
| `head.src` | Literal `app` |
| `head.dst` | `GuRobot_<uuid>` |
| `body.errno` | Initialized to numeric zero in builders |
| `body.error` | Initialized to empty string in builders |

## Outbound message builders recovered exactly

### Play selected audio

Identifier: `33541`; `head.cmd = "setPlaySong"`.

Body:

```json
{
  "errno": 0,
  "error": "",
  "data": {
    "trackListId": "<audio.album_id>",
    "trackId": "<audio.audio_id>",
    "duration": "<audio.duration>",
    "url": "<audio.url>",
    "trackName": "<audio.name>",
    "type": "<category_id>"
  }
}
```

The values are copied from the selected audio object and category argument. The app also calls the HTTP play-record API after publishing.

### Generic device control

Identifier: `33545`; `head.cmd = "command"`.

Body:

```json
{
  "errno": 0,
  "error": "",
  "command": {
    "cmd": "<action>",
    "data": "<value>"
  }
}
```

The action is one of the following event strings from module 714:

| UI/event action | Wire `command.cmd` |
|---|---|
| Play | handled by dedicated `setPlaySong` builder, not generic action |
| Next | `forward` |
| Previous | `backward` |
| Resume | `resume` |
| Pause | `pause` |
| Volume | `volume` |
| Child/body lock | `bodylock` |
| Sleep time | `sleeptime` |

If the action's `value` is exactly `null`, the builder sends an empty string; otherwise it forwards the value unchanged. After these control actions, the app schedules a device-info refresh after 2 seconds.

### Query device state

These builders all use the common envelope with `body: {errno:0,error:""}`:

| Operation | Numeric ID | `head.cmd` |
|---|---:|---|
| Query online/line status | 33552 | `getLineStatus` |
| Query volume | 33538 | `getVolume` |
| Query playback status | 33539 | `getPlayStatus` |
| Query body lock | 33543 | `getBodyLock` |
| Query sleep/shutdown time | 36866 | `getShutdown` |

### Notify OTA upgrade

Identifier: `33282`; `head.cmd = "setUpgrade"`.

Body fields:

- `errno: 0`
- `error: ""`
- `versionName`: supplied new version
- `fullUrl`: supplied OTA URL
- `fullFirmwareSize: ""`
- `fullVersionDescription: ""`
- `fullVersionName: ""`

The existence of this builder is not proof that the OTA package is authenticated or safe. Do not trigger it on a real robot until firmware integrity, compatibility and rollback behavior are established.

### Notify device to download audio

Identifier: `36865`; `head.cmd = "setDownloadAudios"`.

Body: `{errno:0,error:"",data:{category:<category_id>}}`.

## Numeric message identifiers and operation strings

| Symbol | Decimal ID | `head.cmd` when builder is known |
|---|---:|---|
| `MQTT_D2S_SEND_HEART_BEAT` | 4865 | device-originated |
| `MQTT_D2S_SET_VOLUME` | 4866 | device-originated |
| `MQTT_D2S_SET_PLAY_STATUS` | 4867 | device-originated |
| `MQTT_D2S_GET_PLAY_SONG` | 4869 | device-originated |
| `MQTT_D2S_ONLINE_STATUS` | 4880 | device-originated |
| `MQTT_D2S_ONLINE_ADDRESS` | 4100 | device-originated |
| `MQTT_D2S_GET_UPGRADE` | 4610 | device-originated |
| `MQTT_D2S_GET_SONG_LISTS` | 4615 | device-originated |
| `MQTT_D2S_SET_BODY_LOCK` | 4871 | device-originated |
| `MQTT_S2D_SET_UPGRADE` | 33282 | `setUpgrade` |
| `MQTT_S2D_SET_SONG_LISTS` | 33287 | not traced to builder |
| `MQTT_S2D_GET_VOLUME` | 33538 | `getVolume` |
| `MQTT_S2D_GET_PLAY_STATUS` | 33539 | `getPlayStatus` |
| `MQTT_S2D_SET_PLAY_SONG` | 33541 | `setPlaySong` |
| `MQTT_S2D_GET_BODY_LOCK` | 33543 | `getBodyLock` |
| `MQTT_S2D_COMMAND` | 33545 | `command` |
| `MQTT_S2D_GET_LINE_STATUS` | 33552 | `getLineStatus` |
| `MQTT_S2D_SERVER_DEVICE_ACK` | 32768 | not traced to builder |
| `MQTT_S2D_SEND_OFFLINE_VOICE_LIST` | 36864 | not traced to builder |
| `MQTT_S2D_SEND_DEIVCE_DOWNLOAD` | 36865 | `setDownloadAudios` |
| `MQTT_S2D_SEND_SLEEP_TIME` | 36866 | `getShutdown` |
| `MQTT_S2A_PLAY_VOICE` | 4870 | app-level incoming event |
| `MQTT_S2A_REMOVE_FAMILY_CIRCLE_USER` | 36868 | app-level incoming event |
| `MQTT_D2S_SEND_SLEEP_TIME` | 39170 | device-originated |

The `D2S` / `S2D` names are the original app's symbol names. Do not assume every identifier's direction solely from the abbreviation; validate with firmware/broker traces.

## Incoming payload fields actually consumed by the app

The Home screen's MQTT callback switches on `head.id` and consumes these fields:

| Incoming ID symbol | Fields read | Effect |
|---|---|---|
| `MQTT_D2S_SEND_HEART_BEAT` (4865) | `body.boxInfo.electricity`, `body.boxInfo.firmwareVersion` | Marks device online; updates battery and version parsed after underscore |
| `MQTT_D2S_ONLINE_STATUS` (4880) | `body.onlineStatus`, `body.version` | Updates online status and version |
| `MQTT_D2S_SET_VOLUME` (4866) | `body.value` | Updates displayed volume |
| `MQTT_D2S_SET_BODY_LOCK` (4871) | `body.bodyLock` | Updates lock state |
| `MQTT_D2S_SET_PLAY_STATUS` (4867) | `body.data.playStatus/type/trackId/trackListId/playing_offset` | Updates current track, category, playback state and elapsed time |
| `MQTT_S2A_PLAY_VOICE` (4870) | `body.voice.from_user_id` plus remaining voice object | Emits chat/voice event |
| `MQTT_S2A_REMOVE_FAMILY_CIRCLE_USER` (36868) | `body.delUserId` | If it matches current account, clears local UUID and restarts MQTT |
| `MQTT_D2S_SEND_SLEEP_TIME` (39170) | Entire `body` is logged | No further processing in this handler |

Playback state normalization in the client:
- `resume` is displayed as `playing`.
- `stop` is displayed as `pause`.
- `playing_offset` is divided by 1000 to produce seconds.
- Duplicate playback updates for the same category/track/status within 3 seconds are ignored.

The original switch has no explicit `break` between the playback-status case and the voice case in the recovered bundle. This is a potential fall-through quirk; do not intentionally reproduce it without confirming actual packet behavior.

The identifiers for offline voice list, server/device ACK, song lists and some device download events are present in the constants but are not handled in this particular Home-screen switch. Their payload schemas remain unknown.

## Connection lifecycle

- On app focus, the app starts MQTT if a UUID is present.
- A successful MQTT connection subscribes to `storybox/<uuid>/app` at QoS 0 and calls the supplied connected callback, which triggers device-info refresh.
- Connection loss with a nonzero error code schedules reconnect after 5 seconds if the user remains logged in and has a UUID.
- Publishing serializes the whole message object as JSON, uses QoS 2 and sends to `storybox/<uuid>/server`.
- Screen destruction disconnects, unsubscribes and clears the reconnect timer.
- The original code logs complete outgoing JSON payloads. The modern app must not copy that behavior for sensitive data.

## Security and compatibility

The legacy transport is plaintext MQTT-over-WebSocket. Keep its host, port, topic names, QoS and payload semantics only as required for compatibility with the original firmware. This is not a security recommendation.

Never send Wi-Fi passwords, account passwords, access tokens or other secrets through MQTT. Redact payloads in logs. Do not reuse the original APK's embedded static API token. Do not disable HTTPS certificate verification for the cloud API.

## What remains unknown

1. Exact WebSocket path/default behavior for the bundled Paho client.
2. Broker authentication/authorization policy and whether it is IP/account/device based.
3. Full schema and direction of all enumerated message IDs.
4. Device-side interpretation of every command and acknowledgement behavior.
5. Whether QoS 2 is required by firmware or merely selected by the original app.
6. Reconnect edge cases and simultaneous-session policy.

## Safe verification plan

1. Recover exact Paho library version and inspect its default WebSocket path.
2. Test DNS, TCP, HTTP Upgrade and MQTT CONNECT as separate layers.
3. Use a user-authorized test account and a physically owned test robot.
4. Begin with passive subscription and redacted packet capture; do not publish commands.
5. Test harmless state queries before volume/playback controls.
6. Do not test OTA, unbind, family removal or other destructive actions without a separate approved test procedure.
