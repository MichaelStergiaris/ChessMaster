# App Store Publishing & Compliance Guide — ChessMaster Studio

This guide summarizes everything required to publish **ChessMaster Studio** cleanly on **Microsoft Store** (Windows desktop), **Google Play Store** (Android), and **Apple App Store** (iOS / macOS), including exact privacy form answers, security checks, and **Stockfish GPLv3** licensing rules.

---

## 1. Important Platform Reality (Java Swing Desktop vs. Mobile Stores)
- **Current App Target:** ChessMaster Studio is built in **Java 25 + Swing**, which runs natively on **Windows, macOS, and Linux** desktops.
  - **Microsoft Store (Windows):** Can publish this exact Java app directly by bundling a JRE via `jpackage` into an `.msix` installer!
  - **Mac App Store (macOS):** Can package this Java app via `jpackage` into a signed/sandboxed `.pkg`/`.app` bundle (note: Apple's macOS App Sandbox requires executing helper binaries from inside the signed app bundle).
  - **Google Play Store (Android) & Apple App Store (iOS):** Neither Play Store nor iOS accepts desktop Java Swing `.jar` binaries directly. To ship on Android/iOS, reuse the pure-Java `model/`, `data/`, `engine/`, and `security/` packages cleanly inside an **Android Studio (Kotlin/Java)** project (`.aab`) or port the UI to **Compose Multiplatform / Flutter / SwiftUI** while keeping the exact same compliance architecture.

---

## 2. Public Privacy Policy URL (Required by Both Google Play & Apple App Store)
Both stores require a **publicly accessible `https://` URL** (not a PDF or local file) with no login required:
1. This repo includes `docs/privacy-policy.html`.
2. In your GitHub repository **Settings → Pages**, set **Source** to `Deploy from a branch`, select **`main`** and folder **`/docs`**, and save.
3. Your live public Privacy Policy URL will be:
   `https://michaelstergiaris.github.io/ChessMaster/privacy-policy.html`
4. Paste that exact URL into **Google Play Console → App content → Privacy policy** and **App Store Connect → App Privacy**.
5. Inside the app itself, the Privacy Policy is already accessible on first launch and anytime via **Privacy & Info** in the top navigation bar.

---

## 3. Google Play Console — Exact Data Safety Form Answers
Because ChessMaster Studio collects zero personal data, uses zero tracking SDKs, and only sends anonymous HTTPS requests to public chess APIs when Online Services are enabled:

- **Does your app collect or share any of the required user data types?** → **No**
  *(Note: Local-only storage in `~/.chessmaster/profile.json` and anonymous read-only fetches from `lichess.org` / `api.chess.com` without user identifiers do not collect/share user data off-device to you or ad brokers. Always ensure you do NOT add Firebase Analytics, AdMob, or Crashlytics without updating this answer!)*
- **Is all of the user data collected by your app encrypted in transit?** → **Yes** (if declared, all network calls are strictly `TLS 1.2 / 1.3` via `SecureHttpClient`).
- **Do you provide a way for users to request that their data is deleted?** → **Yes** (in-app **Privacy & Info → Delete All Local Data**; no accounts exist).
- **Android Manifest Security Checklist (when building `.aab`):**
  - Set `android:allowBackup="false"` or exclude sensitive prefs.
  - Use a `network_security_config.xml` with `cleartextTrafficPermitted="false"` (matching `SecureHttpClient`'s HTTPS-only policy).
  - Target the latest required Android API level (API 35+ in 2026).

---

## 4. Apple App Store — Privacy Nutrition Labels & Technical Checklist
- **App Privacy Details (App Store Connect):** Select **"Data Not Collected"** (since zero personal data, analytics, or device IDs are collected or linked to the user).
- **App Tracking Transparency (ATT):** Not required as long as you perform zero cross-app tracking.
- **Privacy Manifest (`PrivacyInfo.xcprivacy` for iOS/macOS):**
  - Declare `NSPrivacyTracking = false`
  - Declare `NSPrivacyCollectedDataTypes = []`
  - Declare `NSPrivacyAccessedAPITypes` if using `UserDefaults` (`CA92.1` app-only functionality) or file timestamp APIs.
- **App Transport Security (ATS):** Leave `NSAllowsArbitraryLoads = false` (default) so iOS/macOS enforces HTTPS + TLS 1.2+, matching `SecureHttpClient`.
- **Account Deletion Guideline 5.1.1(v):** Satisfied—ChessMaster has no accounts, and local data can be deleted in one click in-app.

---

## 5. Stockfish GNU GPLv3 Compliance (Critical!)
Stockfish is licensed under **GNU GPLv3**. Whenever you distribute an app bundled with Stockfish on any store:
1. **Keep Corresponding Source Code Public:** Ensure https://github.com/MichaelStergiaris/ChessMaster contains the complete, matching source code for every release you publish, and keep the repo licensed compatibly with **GPLv3** when distributing Stockfish binaries together.
2. **In-App Attribution & License:** Already implemented in **Privacy & Info → Open-Source Licenses** (credits Stockfish developers, states GPLv3, and links to both Stockfish's source and your repository).
3. **Store Listing Description:** Mention in your store description: *"Powered by Stockfish (open-source chess engine licensed under GPLv3; source code available at https://github.com/MichaelStergiaris/ChessMaster)."*
4. **Apple App Store GPLv3 Note:** Apple's standard App Store terms conflict with GPLv3 unless copyright holders grant an App Store exception or you avoid bundling GPLv3 binaries directly inside an iOS App Store binary (many iOS chess apps ship a permissive MIT/BSD/Apache engine or obtain written App Store permission, whereas desktop distributions and Google Play/open-source builds routinely include Stockfish with full source disclosure).

---

## 6. Windows Microsoft Store Packaging (`jpackage` + MSIX)
To create a standalone Windows installer with bundled Java runtime (no separate Java install needed by users):
```powershell
jpackage `
  --input . `
  --main-jar ChessMaster.jar `
  --main-class com.chessmaster.ChessMasterApp `
  --name "ChessMaster Studio" `
  --app-version 1.1.0 `
  --vendor "MichaelStergiaris" `
  --win-dir-chooser `
  --win-shortcut `
  --win-menu
```
Sign the resulting installer/MSIX with a trusted code-signing certificate (required by Microsoft Store / Windows SmartScreen).
