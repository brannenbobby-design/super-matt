# Skynet Widget — Android 4 × 1

An unofficial, native Android home-screen widget for opening the existing ChatGPT app.
Designed for Galaxy S24 Ultra and One UI Home. The four short labels fit a
single home-screen row: Status, Tasks, Voice and Chat. This project is not an
OpenAI product and cannot access the Dot service directly.

## What the buttons do

| Button | Behavior |
|---|---|
| SKYNET | Opens widget setup and optional experimental link setting. |
| Status | Copies `Status` to the Android clipboard and opens ChatGPT. Select Skynet, paste and send yourself. |
| Tasks | Copies a pending-task/approval review request and opens ChatGPT. Select Skynet, paste and send yourself. |
| Voice | Starts the installed Android speech-input service; review or type a draft, then copy and open ChatGPT. Nothing is submitted. |
| Chat | Opens the installed official ChatGPT Android app. Choose your Dot if necessary. |

The optional Dots link tries the official https://chatgpt.com/dots URL in the
installed ChatGPT app only. It is disabled by default because the official help
page documents that Dots are not supported on mobile web and does not specify a
public Android deep-link contract. Turn it off if it doesn't land on your Dot.
No approval, task state, account, Square information, or messages are queried.
No direct Dot integration is claimed.

Official reference:
https://help.openai.com/en/articles/20001530-getting-started-with-your-dot

## Build and install

This archive contains editable source, not a compiled APK. It uses Android
Gradle Plugin 8.7.3, Gradle 8.9, Java 17 and Android SDK 35; it has no third-party
runtime libraries. The Android SDK and Gradle are required to build.

### Android Studio on a computer

1. Extract the archive and open the `SkynetWidget` folder in Android Studio.
2. Install Android SDK Platform 35 and Build Tools 35.0.0 via SDK Manager.
3. Set Gradle JDK to Java 17 and use Gradle 8.9. If Studio asks you to generate
   a Gradle wrapper, do so using an installed Gradle 8.9 (`gradle wrapper --gradle-version 8.9`).
4. Build the debug APK: Build > Build Bundle(s) / APK(s) > Build APK(s).
   The command-line equivalent is `gradle :app:assembleDebug :app:lintDebug`.
5. The signed debug APK is at `app/build/outputs/apk/debug/app-debug.apk`. Verify
   it using `apksigner verify --verbose app-debug.apk` from SDK Build Tools.
6. Transfer the APK to your phone and install only the APK you built or
   received from a trusted builder. Prefer standard Android installation
   security settings; do not disable system-wide protection.

A private GitHub Actions alternative is included under `.github/workflows`.
With your authorization, upload the project to a private repository, run the
Build Skynet Android widget workflow, and download its SkynetWidget artifact.
GitHub-hosted runners compile, lint and verify the debug APK. Do not make a
public repository containing private information just to run a build.

### Add to your home screen

1. Open Skynet Widget once; tap Add 4 × 1 widget and confirm if your launcher supports it.
2. Otherwise, long-press a blank home-screen area > Widgets > Skynet Widget >
   drag the 4 × 1 widget onto the home screen.
3. If Samsung's layout preferences cause a different initial width, long-press
   the widget and resize horizontally. Keep at least four cells.
4. Tap SKYNET (the robot) for settings.

## Privacy and approvals

No INTERNET, RECORD_AUDIO, accessibility or overlay permission is requested.
The on-device speech provider may request permission or send audio according
to its own settings; use typed text if preferred. The widget copies drafts to
your device clipboard; Android may expose clipboard previews. Avoid dictating
or copying passwords. The widget never logs into ChatGPT, reads the private
conversation, or sends a prompt automatically. Square and other business
approvals remain in the existing Dot conversation and require your explicit
review and approval.

## Acceptance checklist for the phone

- [ ] Installs and shows Skynet Widget in One UI Home's widget list.
- [ ] Pins to one horizontal row with visible labels.
- [ ] Each tap selects the correct action; two widget instances work independently.
- [ ] Chat opens signed-in ChatGPT or reports that the app is missing.
- [ ] Status and Tasks copy their own distinct drafts, do not send them.
- [ ] Voice opens the system speech service; cancel and edit are safe; typed fallback works.
- [ ] Experimental link off by default; when enabled, test where it lands and disable if needed.
- [ ] No credential prompts or special permissions requested by the widget.
- [ ] Screen rotation, larger fonts, and widget resize do not clip important controls.
- [ ] No customer-facing message or approval is sent automatically.

The source was checked for structure and action wiring in the authoring
environment. An APK was not built there (the Android SDK, Gradle and Java
compiler were not installed), and no physical Samsung device was available.
