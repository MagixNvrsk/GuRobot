# GuRobot UDP device discovery

## Recovered legacy contract

The original Android application registers the native bridge method
`YxgUdpManager.createUDPServer(12476, callback)` and receives
`YxgReceiveUdpData` events. The recovered JavaScript bundle documents the
incoming payload as JSON with a `uuid` field. The UUID is then used by the
device-binding flow.

The available APK evidence confirms the listening port, event name and UUID
field. It does **not** yet establish whether every device sends periodic
broadcasts, whether the phone sends a discovery request first, or whether
additional fields are required. Those details must be validated against a
physical device and packet capture before declaring full protocol parity.

## Modern implementation

- Native Android module: `GuRobotUdpModule`.
- React Native package: `GuRobotUdpPackage`, registered manually in
  `MainApplication`.
- JS service: `modern/src/services/udpDiscovery.ts`.
- Default UDP listen port: `12476`.
- Event: `YxgReceiveUdpData`.
- Accepted payload: UTF-8 JSON object with a non-empty string `uuid`.
- Event fields: `uuid`, sender `address`, sender `port`, raw `data`,
  and local receive timestamp.

The socket binds to the wildcard local interface, uses a bounded receive
buffer and timeout, and is closed on explicit stop or native-module teardown.
Repeated announcements are expected; the UI/service layer should de-duplicate
by UUID and refresh the last-seen timestamp.

## Security and limitations

UDP is unauthenticated and can be spoofed by another host on the same network.
A discovery packet is only a hint that a device may be present. Never bind a
device, grant access, or accept sensitive commands solely because a packet
contains a UUID. Confirm the UUID through the authenticated HTTPS API and
existing account/device-binding rules.

The listener currently receives announcements; it does not transmit a
broadcast probe because the original request format and destination address
have not yet been recovered. Do not invent a probe packet until verified from
the APK call sites or a real device capture.

## Validation checklist

1. Confirm a physical GuRobot device emits a JSON packet containing `uuid`.
2. Verify whether discovery works only on the same Wi-Fi subnet.
3. Verify Android Wi-Fi permission/location requirements on supported OS versions.
4. Confirm stop/restart behavior while navigating away from and back to the screen.
5. Confirm duplicate announcements update one device row rather than creating duplicates.
6. Confirm binding still requires the authenticated backend response.


## Relationship to first-time Wi-Fi setup

UDP discovery is the LAN discovery stage, not the credential-transfer stage.
The recovered APK separately contains `YxgTools.initSound(ssid, password,
callback)` and the native sound encoder used by the `SoundBind` screen.
That acoustic flow can provision Wi-Fi credentials to a compatible device
before it joins the home network. After the device connects, UDP/12476 can
announce its UUID so the app can continue to server-side binding. See
`DEVICE_ONBOARDING_FLOW.md` and `SOUND_PROVISIONING.md`.
