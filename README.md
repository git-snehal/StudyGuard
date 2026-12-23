<div align="center">
  <img src="app/src/main/res/mipmap-xxxhdpi/ic_launcher.png" width="112" alt="StudyGuard icon" />
  <h1>StudyGuard</h1>
  <p>An Android app that blocks distracting apps while you study, with a companion browser extension for your laptop.</p>
</div>

<table align="center">
  <tr>
    <td align="center"><img src="docs/screenshots/dashboard.png" width="240" alt="Dashboard with the daily study target and app locks" /></td>
    <td align="center"><img src="docs/screenshots/blocked-apps.png" width="240" alt="Blocked Apps tab with the nightly window and Shorts switches" /></td>
    <td align="center"><img src="docs/screenshots/block-screen.png" width="240" alt="Screen shown when YouTube is opened outside its hours" /></td>
  </tr>
  <tr>
    <td align="center">Dashboard</td>
    <td align="center">Blocked apps</td>
    <td align="center">Block screen</td>
  </tr>
</table>

## Features

### Blocking

- **Study sessions:** the apps you mark as distractions stay locked while the timer runs.
- **Nightly window:** YouTube and Telegram open only from 10 PM to 12 AM. The switch can only be turned off during those two hours.
- **Custom locks:** lock apps at set times and days until you finish a required amount of study.
- **Daily app limits:** set a number of minutes per app. Halfway through, the app takes a 2-hour break; at the limit, it locks for the rest of the day.
- **YouTube Shorts shield:** blocks Shorts during a session and leaves normal videos alone.
- **Nuclear mode:** a lockout with no early exit, including study marathons with breaks.
- **Notification shield:** hides notifications from blocked apps. Calls still come through.

### Studying

- Daily study target, session history, statistics and achievements
- Flashcards
- Study music, including your own audio files
- Reminders and a home screen widget
- AI study coach powered by Gemini, with built-in offline answers when no API key is set

## Set up the app on your phone

StudyGuard needs Android 7.0 or later. Turn these on after installing:

| Permission | Used for |
| --- | --- |
| Accessibility service | Detecting and blocking apps. **Nothing is blocked without it.** |
| Usage access | Counting time for daily limits |
| Display over other apps | The floating timer |
| Notification access | Hiding notifications from blocked apps |

Some phones, including realme, Oppo and Xiaomi, close background apps. Allow StudyGuard to auto-launch and run in the background, or blocking may stop.

## Build it yourself

You need JDK 21 and the Android SDK with platform `android-36.1`. [Android Studio](https://developer.android.com/studio) includes both a JDK and the SDK manager.

1. Clone the repository:

   ```bash
   git clone https://github.com/git-snehal/StudyGuard.git
   cd StudyGuard
   ```

2. Create a signing key in the project folder. Keep this file: Android only accepts updates signed with the same key.

   ```bash
   keytool -genkeypair -keystore debug.keystore -storepass android -keypass android -alias androiddebugkey -keyalg RSA -keysize 2048 -validity 10000 -dname "CN=Android Debug,O=Android,C=US"
   ```

3. Open the folder in Android Studio and run the app. With Gradle 9.3.1 installed, you can also build from the command line:

   ```bash
   gradle assembleDebug
   gradle testDebugUnitTest
   ```

   The APK is written to `app/build/outputs/apk/debug/`.

### Live AI coach answers (optional)

Replace the placeholder in `.env` with your [Gemini API key](https://aistudio.google.com/apikey). Git tracks that file, so run this first to avoid publishing your key:

```bash
git update-index --skip-worktree .env
```

The key is stored inside the APK, so don't share a build that contains it.

### Builds from GitHub

Every push to `main` builds a debug APK, available under **Artifacts** on the [Actions page](https://github.com/git-snehal/StudyGuard/actions). Each one is signed with a new key, so it can't update a copy that is already installed.

## Browser extension

[`laptop-extension/`](laptop-extension) works in Chrome, Edge, Brave and Opera. It blocks YouTube Shorts, recommendations and other distracting sites, and has a 45/15 study marathon mode for long lectures.

1. Open `chrome://extensions` (or `edge://extensions`).
2. Turn on **Developer mode**.
3. Click **Load unpacked** and select the `laptop-extension` folder.

Phone and laptop study stats can be combined by exporting and importing them in the Sync tab. The nightly window applies to the Android app only. See the [extension README](laptop-extension/README.md) for details.

## Tech

Kotlin, Jetpack Compose, Room, and an Android accessibility service. The extension uses Manifest V3.
