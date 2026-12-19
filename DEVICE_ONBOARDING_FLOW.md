# GuRobot new-device onboarding

## Recovered setup mechanisms

The APK contains two distinct stages that should not be confused:

1. **Credential provisioning before the device joins the home Wi-Fi.** The
   original JS-to-native bridge exposes
   `YxgTools.initSound(ssid, password, callback)`; the native implementation
   calls `AudioSound.initSound(ssid, password, outputPath)` to generate an
   audio file. The APK includes a `SoundBind` screen and `libsound.so`.
   This is evidence of acoustic Wi-Fi provisioning for compatible devices.
2. **LAN discovery after the device joins a network.** The app listens for UDP
   datagrams on port 12476 using `YxgUdpManager.createUDPServer`. The legacy
   native bridge forwards the raw datagram string through
   `YxgReceiveUdpData`; the recovered JS expects JSON containing `uuid`.

Thus a new device can be provisioned without already being on the home Wi-Fi,
provided it supports the original sound-provisioning protocol, is in setup
mode, and can hear the phone's speaker. UDP is not the mechanism that carries
the Wi-Fi password in this flow.

## Intended user journey

1. Ask the user to power on the device and put it into its documented setup
   mode.
2. Scan nearby Wi-Fi networks and let the user select the home SSID.
3. Enter the Wi-Fi password securely; do not log or persist it unnecessarily.
4. Recreate the original acoustic encoder from the legacy native library and
   generate the compatible WAV signal.
5. Play the signal and show clear placement/volume guidance.
6. Wait for the device to connect to the router.
7. Listen for its UDP announcement on port 12476.
8. Verify the discovered UUID using the authenticated HTTPS API.
9. Complete account binding only after server confirmation.

## Alternate setup paths

If a particular model/firmware does not support acoustic provisioning, a
separate protocol may be required, such as a device SoftAP, BLE or Wi-Fi
Direct. The current APK evidence documents the sound-provisioning route; it
does not by itself prove that those alternate paths exist. Do not add them as
working features without model/firmware evidence.

## Implementation status

- Wi-Fi scanning UI and Android native bridge: implemented, build/device test
  pending.
- UDP listener and event bridge: implemented, physical packet validation
  pending.
- Acoustic encoder and playback: not yet reconstructed; `libsound.so` needs
  reverse engineering or replacement with a protocol-compatible implementation.
- Credential form, acoustic playback UI, device binding API: not yet
  implemented.
- Device discovery is not authentication; the server must confirm ownership
  and binding.

## Acceptance tests

- Scan results list SSID and signal strength on supported Android versions.
- Password never appears in logs or analytics.
- The generated sound is accepted by a factory-reset supported GuRobot device.
- The device obtains an IP address from the home router.
- UDP discovers exactly one entry per UUID and updates its last-seen time.
- A spoofed UUID cannot be bound without authenticated server confirmation.
- Failure and retry paths explain whether Wi-Fi scanning, audio provisioning,
  LAN discovery or server binding failed.
