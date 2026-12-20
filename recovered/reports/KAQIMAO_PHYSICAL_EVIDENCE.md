# KAQIMAO robot — physical evidence and onboarding investigation

**Status:** partial identification from owner-supplied photographs; exact hardware model and provisioning protocol remain unconfirmed.  
**Repository:** `MagixNvrsk/GuRobot`  
**Evidence branch:** `android-modernization`  
**Physical evidence uploaded by owner:** files in the repository's `main` branch, inspected read-only on 2026-12-20.

## 1. Product identification from packaging

The photographed retail box clearly shows the brand **KAQIMAO** and the Chinese name **卡奇猫**. The product is labelled:

- `AI智能陪伴机器人` — AI companion robot.
- `AI智能聊天` — AI smart chat.
- `wifi+同步学习功能` — Wi-Fi + synchronized learning function.
- `家长后台推送内容` — content pushed through a parent/back-office portal.

This is direct packaging evidence. It supersedes the earlier assumption that the owner's unit was V829: **the owner's unit must not be treated as V829**. The packaging does not itself establish a precise hardware model, chipset, Wi-Fi band, BLE support, or setup gesture.

## 2. Physical appearance and sticker

The uploaded photographs show a small white humanoid robot with a dark front display/face, side ear-like protrusions, a top carrying loop, a circular perforated grille on the rear of the head, and a QR/ID sticker on the lower rear body.

The sticker text is legible as:

`XG-SZA26/08`

The sticker also contains a QR code. The owner previously supplied its decoded destination:

`http://weixin.qq.com/r/AChmfnnEkSTurT0d930S`

The destination is a Weixin/WeChat short link; its final redirect has not been verified. The code `XG-SZA26/08` is still **unclassified**. Do not call it a model number, serial, MAC, UUID, Wi-Fi key, or pairing code without additional evidence.

The rear circular grille is visually consistent with an acoustic transducer/speaker opening, but photographs alone do not identify the microphone location. Do not assume the grille is the provisioning microphone.

## 3. Instructions page visible in the uploaded photographs

One photographed manual page is headed:

`4.1 陪伴云` — “4.1 Companion Cloud”.

The readable instruction says that tapping “故事云” (“Story Cloud”) exposes four categories of content:

- `童话故事` — fairy tales;
- `欢乐儿歌` — cheerful children's songs;
- `启蒙英语` — introductory English;
- `国学经典` — Chinese classics.

This supports a cloud-content model in which the robot/app can retrieve stories, songs and learning materials. It does **not** document the initial Wi-Fi setup procedure. The photographed app screen appears to show a companion-cloud/content area; small UI labels are not sufficiently legible for reliable transcription.

## 4. Owner-observed startup behavior (carried forward)

The owner reports that pressing the left and right body buttons together causes LEDs to blink and the robot speaks:

`小主人你好呀，我是小虎聪明宝宝，我们一起学习成长吧。欢乐儿歌，等待网络加载中。`

Approximate translation:

“Hello, little master! I am Xiaohu, the clever baby. Let's learn and grow together. Happy children's songs, waiting for network content to load.”

This may be a startup/content-loading prompt. It is **not** proof that the robot has entered Wi-Fi provisioning mode. The two-button gesture may change the device state, but no exact mapping is established yet.

## 5. Relation to the recovered GuRobot APK

The recovered GuRobot 1.0.1 APK contains three distinct paths:

1. SoftAP provisioning using a temporary `GuRobot_xxx` network and local HTTP request to `192.168.51.1`.
2. Acoustic provisioning: generate a WAV from SSID/password, play it five times, then listen for a UUID on UDP port 12476.
3. Five-digit spoken-code account binding through the cloud.

Those are confirmed **APK capabilities**, not yet confirmed capabilities of this KAQIMAO-labeled physical unit. The packaging/brand match alone does not prove that the device firmware implements all three paths. Before implementing or triggering any one path, match the exact physical gesture and app instructions to the unit.

The separate V829 FCC manual remains a comparison reference only. Its dedicated Wi-Fi-button instructions must not be applied to this unit.

## 6. General Chinese provisioning terminology (research lead, not device-specific proof)

Chinese companion-robot manuals commonly use these terms:

- `配网` — network provisioning/configuration;
- `声波配网` — acoustic provisioning;
- `蓝牙配网` — Bluetooth provisioning;
- `设备绑定` — device binding;
- `网络匹配中，请稍候` — network matching, please wait;
- `我收到网络信息啦` — I received the network information;
- `连上网了` — connected to the network.

A generic public guide describes WeChat-based setup and acoustic provisioning, where the phone plays an encoded audio signal and the robot acknowledges receipt before connecting. This is a useful hypothesis for investigating the QR/WeChat onboarding route, but it is **not evidence that this KAQIMAO unit uses the same protocol**.

## 7. Audio evidence status

The owner uploaded `20.12.2026 08.10.m4a` (542,383 bytes) to the repository's `main` branch. Its presence and exact filename/size are confirmed. The audio has **not yet been transcribed or signal-analyzed** in this report; no claims about its contents should be made until the recording itself is decoded.

The recording is a priority input because it may contain:
- the robot's startup or pairing voice prompt;
- a phone-generated provisioning sound;
- a device acknowledgement;
- ambient audio that helps identify when a mode change occurs.

Do not confuse ordinary robot speech/music with the encoded provisioning waveform. If the file contains only a spoken prompt, that alone does not reveal the SSID/password codec.

## 8. Next investigation steps

1. Transcribe the uploaded M4A, preserving Chinese speech and timestamps.
2. Determine whether the recording is robot output, phone playback, or both; identify any non-speech tones.
3. Inspect the remaining manual photographs at readable resolution, especially pages describing device binding, network configuration, Wi-Fi, Bluetooth, sound-wave setup, and QR/WeChat use.
4. Decode the QR link's final destination using WeChat or a browser that can follow the redirect; identify the official account/mini-program and its menu labels.
5. Search the original APK for the exact app screens and labels matching the manual screenshots. Compare UI strings and navigation, not just the shared brand.
6. Establish the exact button gesture and voice prompt from the manual/video before testing SoftAP, acoustic provisioning or BLE.
7. Test only the matching original-app flow on the physical unit. Capture whether the robot acknowledges receipt, whether a temporary AP/BLE device appears, and whether the app receives a UUID.
8. Keep SSID/password, QR payloads, serials, UUIDs, MAC addresses, account identifiers and tokens out of public logs and documentation.

## 9. Uploaded evidence index (main branch; read-only)

- `IMG_20261220_081230.jpg` — close-up of rear sticker and QR code.
- `IMG_20261220_081253.jpg` — rear view of the robot; shows rear grille and sticker.
- `IMG_20261220_081306.jpg` — front of KAQIMAO retail packaging and feature claims.
- `IMG_20261220_081521.jpg` — photographed manual page 4.1, Companion Cloud.
- `20.12.2026 08.10.m4a` — audio recording awaiting transcription and signal inspection.
- Additional photographs uploaded on `main` were inventoried but not all could be rendered at readable resolution in this pass.

**Important:** this report records evidence and open questions. It does not assert that KAQIMAO is the device manufacturer, that `XG-SZA26/08` is the model, or that any particular provisioning method has been validated on the owner's robot.


## 10. Mainboard / processor identification update (owner clarification, 2026-12-20)

The owner points out that the uploaded photographs also include the device's main PCB and that the processor marking is **GUROBOT GU101**. This is a key hardware-platform clue and takes precedence over relying on the retail-box brand alone.

Current interpretation:
- The physical unit is marketed as KAQIMAO (卡奇猫).
- The mainboard processor is identified by the owner from the uploaded board photo as GUROBOT GU101.
- This strongly motivates treating the unit as part of the GuRobot hardware/software ecosystem and completing the existing GuRobot Android application as the primary route to commissioning.
- The chip marking alone does not prove which radio chipset, firmware revision, provisioning gesture, or exact acoustic/SoftAP protocol is enabled. GU101 should be treated as the processor/platform identifier, not as a complete board model or Wi-Fi module identifier.

## 11. Project direction — restore the original GuRobot app, no WeChat dependency

The owner cannot use WeChat registration and explicitly wants the existing GuRobot app completed so the robot can be configured directly. Do not make WeChat registration, account creation, or QR-based WeChat onboarding a prerequisite.

Implementation target is the existing modern reconstruction under `modern/`, based on the recovered GuRobot 1.0.1 APK. Current code is still a feature scaffold:
- Wi-Fi scanning UI and Android bridge exist.
- SoftAP SSID detection/open-settings guidance exists, but credential transfer to the robot is not implemented.
- UDP/12476 listener exists, but physical UUID discovery is not validated.
- Acoustic credential-record serialization is forensic-only; complete bit-exact PCM generation and playback are not connected.
- Account/device binding UI and authenticated API flow are incomplete.
- The majority of original application routes remain inventory placeholders.

Required order:
1. Preserve and inspect the mainboard photographs, transcribe all readable IC markings, especially GU101 and any separate Wi-Fi/RF module.
2. Complete the old app's actual local provisioning paths first: SoftAP and acoustic Wi-Fi setup, keeping their protocols distinct.
3. Finish the recovered acoustic encoder exactly; do not play a generic tone or speech in place of credential-bearing provisioning audio.
4. Implement UDP/12476 result handling and verify the actual packet/UUID on hardware.
5. Restore device binding using the original API contract and a supported authentication path. Do not invent credentials or require WeChat if the APK has a direct account/device flow.
6. Restore the minimum account/session functionality needed to configure and bind this device, then implement the remaining app functions.
7. Test on the owner's GU101-based robot and POCO X7 Pro; do not label provisioning complete before the robot joins Wi-Fi and the app receives/validates its device identity.

Security: never commit Wi-Fi passwords, access tokens, QR secrets, UUIDs, MAC addresses, or account credentials. Do not re-enable the legacy app's credential-bearing URL logging.
