# GuRobot MQTT protocol — recovered contract

## Evidence and confidence

This document separates facts recovered from the original JavaScript bundle from network checks. The original APK is the primary source for client configuration. A TCP probe is not an MQTT/WebSocket protocol test.

## Broker and client settings recovered from the original app

| Field | Recovered value | Confidence |
|---|---|---|
| Host | `mqtt.aidoor.net` | High — bundle configuration |
| Port | `8083` | High — bundle configuration |
| Transport | MQTT over WebSocket | High — Paho MQTT JS client |
| TLS | Disabled (`useSSL: false`) | High — bundle configuration |
| Client ID | `App_<uuid>_<timestamp>` | High — bundle construction |
| Subscribe topic | `storybox/<uuid>/app` | High — bundle topic construction |
| Publish topic | `storybox/<uuid>/server` | High — bundle topic construction |
| Subscribe QoS | 0 | High — client options |
| Publish QoS | 2 | High — publish options |

The exact WebSocket path and any broker-side authentication/authorization requirements must be re-traced and tested. Do not infer them from the TCP port.

## Message identifiers found in the bundle

### Device-to-server identifiers

- `MQTT_D2S_SEND_HEART_BEAT`
- `MQTT_D2S_ONLINE_STATUS`
- `MQTT_D2S_ONLINE_ADDRESS`
- `MQTT_D2S_SET_VOLUME`
- `MQTT_D2S_SET_BODY_LOCK`
- `MQTT_D2S_SET_PLAY_STATUS`
- `MQTT_D2S_GET_PLAY_SONG`
- `MQTT_D2S_GET_SONG_LISTS`
- `MQTT_D2S_GET_UPGRADE`
- `MQTT_D2S_SEND_SLEEP_TIME`

### Server-to-device / app identifiers

- `MQTT_S2D_COMMAND`
- `MQTT_S2D_GET_VOLUME`
- `MQTT_S2D_GET_BODY_LOCK`
- `MQTT_S2D_GET_PLAY_STATUS`
- `MQTT_S2D_GET_LINE_STATUS`
- `MQTT_S2D_SET_PLAY_SONG`
- `MQTT_S2D_SET_SONG_LISTS`
- `MQTT_S2D_SET_UPGRADE`
- `MQTT_S2D_SEND_OFFLINE_VOICE_LIST`
- `MQTT_S2D_SEND_DEIVCE_DOWNLOAD` (original spelling)
- `MQTT_S2D_SERVER_DEVICE_ACK`
- `MQTT_S2A_PLAY_VOICE`
- `MQTT_S2A_REMOVE_FAMILY_CIRCLE_USER`

These identifiers are evidence of message categories, not a complete payload schema. Preserve original spelling and casing when implementing.

## Intended functional areas

The bundle associates MQTT with device heartbeat/online state, volume and body-lock state, playback status and song lists, device commands, firmware upgrade notifications, sleep timing, voice playback, family membership changes, offline voice lists and download notifications.

The exact JSON envelope, required fields, message acknowledgement rules, retained-message behavior, reconnect policy and directionality for each event must be traced at call sites before implementing device-control commands.

## Connectivity test status

The workflow `.github/workflows/gurobot-mqtt-connectivity.yml` only checks DNS resolution and TCP connection to `mqtt.aidoor.net:8083`. A successful TCP connection proves only that a TCP listener accepted the socket. It does **not** prove:

- WebSocket HTTP Upgrade succeeds;
- the correct WebSocket path is known;
- MQTT CONNECT is accepted;
- client ID authorization succeeds;
- topic SUBSCRIBE is accepted;
- PUBLISH reaches the broker or robot;
- payloads are accepted by robot firmware.

No claim of end-to-end MQTT interoperability should be made until these steps are tested with a controlled account and physical robot.

## Compatibility and security decisions

The user explicitly requires compatibility with the original robot firmware. Therefore, do not switch transport, port, topic names, QoS, message IDs or payload semantics without evidence that firmware supports the change. The legacy transport is plaintext MQTT-over-WebSocket; this is a compatibility constraint, not a security recommendation.

Never send Wi-Fi passwords, account passwords, access tokens or other secrets through MQTT. Do not log full MQTT payloads until each message type is classified and sensitive fields are redacted. Keep broker credentials (if later discovered) out of source control.

## Next verification steps

1. Recover the exact Paho connection options, WebSocket path and any username/password fields from the bundle call site.
2. Recover message serialization/deserialization and map each identifier to its JSON payload schema.
3. Test WebSocket Upgrade and MQTT CONNECT independently using a non-production test client.
4. With an authorized test account and physical robot, verify subscribe, receive, publish and acknowledgement behavior.
5. Record firmware version and packet captures with secrets removed.
