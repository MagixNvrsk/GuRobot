# V829 Wi-Fi Provisioning: Voice and Hotspot Modes

**Status:** documentary evidence recovered; hardware behavior still requires confirmation.
**Repository branch:** `android-modernization`
**Primary source:** GuRobot V829 User Guide, FCC filing 2ARW6-V829:
https://fcc.report/FCC-ID/2ARW6-V829/4140348.pdf

## Confirmed by the V829 user guide

The guide explicitly describes **two different Wi-Fi provisioning methods**:

1. **Voice configuration (recommended)**
   - In the app, open Device → WiFi setting.
   - Select the home Wi-Fi network and enter its password.
   - Choose **Voice (recommend)**.
   - Hold the robot's network-configuration button for about 2 seconds. The guide says the robot should announce that configuration mode is on.
   - Continue in the app. The app plays audio; turn the phone volume up and place it close to the robot.
   - The robot should connect to Wi-Fi in less than a minute.
   - The app then offers **Bind the device**.

2. **Hotspot configuration**
   - Hold the robot's network-configuration button until it announces configuration mode.
   - In the phone's Wi-Fi settings, connect to a network named `GuRobot_xxx`.
   - Return to the GuRobot app and wait for the connection to complete.

Therefore, absence of a visible `GuRobot_xxx` access point does **not** rule out successful entry into setup mode: that SSID belongs to the separate hotspot method. In Voice mode the phone emits the provisioning audio and the robot listens; it is not expected to expose its own access point.

## Device binding is a separate step

The guide says that if no device is bound, the user can hold the robot's **directory** button for about 2 seconds. The robot speaks a number; enter that number in the app's Bind Device screen.

The guide also says a device configured through Wi-Fi is already bound, so a second manual binding is not required in that flow. Do not confuse the directory-button spoken number with the Wi-Fi audio provisioning payload.

## Relating this to the observed robot behavior

The user reports that pressing the left and right body buttons together causes the LEDs to blink and the robot to speak:

> 欢乐儿歌，等待网络加载中。
> “Happy children's songs; waiting for network content to load.”

This observation is compatible with a setup/waiting state, but it does not by itself prove that the robot has entered the V829 guide's Wi-Fi configuration mode. The exact button combination must be checked against the physical button layout and the network-configuration button shown in the guide.

The phrase about waiting for network content may be a normal content-loading prompt rather than the explicit setup-mode announcement described in the guide. Record the exact spoken prompt immediately after entering setup mode and distinguish it from the subsequent audio-receive state.

## Safe verification procedure

1. Keep the robot powered and close to the phone.
2. In the app, open Device → WiFi setting and select a 2.4 GHz Wi-Fi network; the guide says 5 GHz is unsupported.
3. Choose **Voice**, not Hotspot.
4. Put the robot into the network-configuration mode using the button identified by the V829 guide; note the exact voice prompt and LED pattern.
5. Press Continue in the app, set phone media volume high, disable silent/do-not-disturb restrictions on media playback, and place the phone speaker close to the robot microphone.
6. Wait up to about one minute for the robot to connect. Note any acknowledgement, LED change, or app status.
7. If Voice fails, exit the mode and test **Hotspot** separately; only then look for `GuRobot_xxx`.
8. Do not repeatedly factory-reset the device or publish its serial/UUID, Wi-Fi password, or account credentials.

## Reverse-engineering implications

- Inspect the original app's Wi-Fi setup screen and identify the code path behind the Voice and Hotspot buttons.
- Recover the audio payload generation/playback path, including framing, modulation/codec, timing, and retry behavior.
- Inspect Android audio playback requirements and permissions; the provisioning sound must be emitted by the phone speaker.
- Inspect the robot-side acoustic receiver/decoder in the original firmware or libraries. Existing recovered acoustic codec findings are a lead, not proof that the same codec is used for Wi-Fi provisioning.
- Keep Wi-Fi provisioning disabled in the reconstructed app until payload generation and a controlled hardware test are validated.
- Treat device UUID/serial capture and binding as a distinct protocol stage after network setup.

## Evidence and limitations

The FCC-hosted guide identifies the model as **V829** and shows the Voice and Hotspot flows on pages 5–6 of the PDF (PDF page index/printed content around the Wi-Fi setup section). It is strong model-specific documentation, but the observed two-button gesture and Chinese spoken phrase have not yet been matched conclusively to the guide's network button or setup announcement.

No successful acoustic provisioning of the user's physical unit has yet been demonstrated. This document records the guide's instructions and a test plan, not a claim that pairing has already succeeded.


## New physical-device observation (2026-12-20)

The user confirms that when they press the **left and right buttons together**, the phone does not react or play any sound. The reconstructed app currently has no Voice configuration flow.

This means the user's current gesture has not yet demonstrated that the documented acoustic provisioning sequence has started. The V829 guide does **not** instruct the user to press left+right together: its diagram circles a single Wi-Fi/network-configuration button on the right side of the triangular control panel. The prescribed action is to hold that Wi-Fi button for about 2 seconds and wait for the spoken announcement “configuration mode is turned on”. Only after that does the user press Continue in the app, which plays the provisioning audio. See the guide's Wi-Fi setup section (PDF page 5; source lines 41–50):
https://fcc.report/FCC-ID/2ARW6-V829/4140348.pdf

### Corrected next hardware test

- Do not assume left+right is the documented Wi-Fi setup gesture.
- Identify the Wi-Fi-marked button on the user's physical panel by matching its icon/position to the V829 diagram.
- With the robot powered on, hold that single Wi-Fi button for approximately 2 seconds.
- Listen for the explicit configuration-mode announcement, then stop and report the exact phrase/LED behavior.
- Only after the app's Voice flow is implemented should Continue play the encoded setup audio.
- Do not keep testing undocumented multi-button combinations; they may invoke another function.

### Reconstructed-app implementation requirement: Voice Wi-Fi setup

The app currently lacks the documented Voice setup flow. Implement it as a distinct end-to-end path:

1. Wi-Fi selection screen: enumerate available 2.4 GHz networks, allow password entry, and explain that 5 GHz is unsupported by the V829 guide.
2. Method selection: **Voice (recommended)** and **Hotspot**; do not conflate the two.
3. Voice instructions screen: robot power-on, hold the Wi-Fi button, wait for spoken setup-mode confirmation, raise phone media volume, position phone speaker close to robot.
4. Continue action: generate and play the correct provisioning audio payload using the recovered/original protocol. The button must not be a placeholder or play generic speech.
5. Playback lifecycle: audio focus, media volume guidance, stop/cancel, retry, playback completion, and clear user feedback. Avoid sending Wi-Fi credentials to logs or analytics.
6. Connection wait: observe the app/backend/device status for up to the documented interval, show progress and actionable timeout/retry guidance.
7. Success: display the device UUID/serial returned by the protocol and continue to the documented bind step only when required.
8. Hotspot path: separately guide the user to join `GuRobot_xxx` and return to the app.
9. Tests: verify payload generation against original app behavior or known-good fixtures; test playback on Android hardware and successful provisioning on the physical robot before declaring support.

Security: never log Wi-Fi passwords, raw provisioning payloads, device UUIDs, account tokens, or SSIDs in diagnostic exports. Mask or omit them.

### Sticker code XG-SZA26/08 — unresolved

The user reports the marking `XG-SZA26/08` on a sticker on the robot. Exact-string public web searches did not find a reliable match. It is **not currently identified** as the V829 model number, FCC ID, serial number, Wi-Fi SSID, or binding code. Do not infer its meaning from the syntax alone.

Next evidence needed: a clear photo of the entire sticker, including nearby Chinese/English labels, barcodes/QR codes, logos, and any separate model/FCC/CE/serial markings. The code may be a factory, batch, supplier, hardware revision, or internal part marking; these remain possibilities, not findings. Keep any QR payload, serial, UUID, MAC address, and account identifiers private when sharing the image.


## Critical model-scope correction (2026-12-20)

The owner has clarified that their physical robot is **not V829** and has no dedicated Wi-Fi button. Therefore, the V829 manual and its single-button instructions are reference material for a different model only. They must NOT be used as operating instructions, button mapping, or protocol specification for the owner's unit.

Owner-confirmed observations for their unit:
- No dedicated Wi-Fi button.
- Holding the left and right body buttons together makes the robot blink.
- The robot speaks: `小主人你好呀，我是小虎聪明宝宝，我们一起学习成长吧。欢乐儿歌，等待网络加载中。`
- The phone currently does nothing because the reconstructed app has no acoustic provisioning UI or playback implementation.
- The sticker includes `XG-SZA26/08`; its meaning is unresolved.

The spoken phrase may be a generic content/network loading prompt, not necessarily an explicit pairing-mode acknowledgement. The two-button gesture may initiate setup, but this has not been proven.

### Revised identification and research plan

1. Obtain a clear photo of the full product, front/back/control panel, and complete sticker (mask QR payloads, serials, UUIDs, MAC addresses and account data before public sharing).
2. Identify the actual hardware model from every label, board marking, packaging/manual, FCC/CE identifiers, and the original app's supported-device catalogue.
3. Search exact model and code only after collecting surrounding label context. Do not equate `XG-SZA26/08` with a model number without evidence.
4. Inspect the original GuRobot app for its device-specific setup flow and determine whether the two-button gesture maps to Voice/Sound Bind, BLE commissioning, a temporary AP, or another procedure.
5. Compare the device's LED and spoken responses with the exact original-app prompts.
6. Implement acoustic provisioning only after matching the correct device family and recovering its actual payload protocol. Do not reuse the V829 guide's assumed 2.4 GHz restriction or button procedure until independently confirmed for this model.

The V829 manual remains archived as a model-specific comparison document, not as the user's device manual.


## Sticker QR-code clue (2026-12-20)

The user supplied the QR destination printed on their robot sticker:
`http://weixin.qq.com/r/AChmfnnEkSTurT0d930S`

This is a Weixin/WeChat short-link URL. The link could not be opened by the available web retrieval service, and exact-string public search did not reveal its destination. Therefore its final destination and purpose are **unverified**. It may lead to a WeChat official account, mini-program, support/contact page, registration page, or another WeChat resource; none of these possibilities is confirmed.

This is useful evidence that the sticker may point to a WeChat-based vendor/support/onboarding resource. It does not identify the hardware model by itself.

### Next safe checks
1. Open the link manually in the user's browser or WeChat and report the visible page title, account name, and text. Do not submit personal details or authorize device/account binding yet.
2. If it opens a WeChat mini-program or official account, record its exact displayed name and any manufacturer/model information.
3. Do not share private QR payloads, device serials, UUIDs, MAC addresses, Wi-Fi credentials, or account tokens.
4. Keep `XG-SZA26/08` as an unresolved sticker marking until the surrounding label and QR destination provide corroborating evidence.


## Packaging QR / Youku instruction-video link (2026-12-20)

The user supplied a second printed link, found on the robot's box:
`http://i.youku.com/i/UMTIzMDIwNjg0ODQ=`

This is a legacy Youku user/channel-style URL (`i.youku.com/i/...`), not an individual video URL. The page could not be opened with the available web retrieval service, and exact-string searches did not return a reliable profile identity. The account owner, channel title, and videos therefore remain unverified.

This is potentially valuable model-identification evidence: the box points to a Youku account that may host Chinese setup/tutorial videos from the manufacturer or seller. It does not alone establish the robot model or manufacturer.

### Recommended manual inspection
1. Open the link in a browser that supports Youku, or in the Youku app.
2. Record the profile/channel display name, avatar/logo, profile description, and titles of videos related to setup, Wi-Fi, binding, or the robot.
3. If videos are visible, share screenshots of the channel and relevant video titles, or upload the video/subtitles for translation and protocol analysis.
4. Do not log into a third-party page or install an APK offered by an unknown account solely on the basis of this link.

Keep the account identity and any discovered model name as unconfirmed until supported by the channel content or another product marking.
