# Privacy Policy — ChessMaster Studio

**Effective Date:** December 18, 2026  
**Developer:** MichaelStergiaris  
**Contact Email:** michaelsterg006@gmail.com  
**Source Repository:** https://github.com/MichaelStergiaris/ChessMaster  

---

## 1. Overview
ChessMaster Studio ("the App") is a privacy-first chess training application. This Privacy Policy explains what information the App processes, how optional online features work, and the controls you have over your data.

## 2. Personal Information We Collect
**We do not collect, store, sell, or share any personal information.**

Specifically, ChessMaster Studio:
- Does **not** require account creation or login.
- Does **not** collect your name, email address, phone number, contacts, photos, location, or device/advertising identifiers.
- Contains **zero** third-party advertising SDKs, analytics trackers, or crash-reporting telemetry.

## 3. Data Stored Locally on Your Device
To remember your training progress, the App stores a single local JSON file on your device (`~/.chessmaster/profile.json`) containing:
- Puzzle Elo rating, current/best streaks, and puzzles attempted/solved
- Games played/won and mastered opening badges
- UI preferences (board theme, sound toggle, online services toggle, and privacy notice acknowledgement)

This data **never leaves your device** and is never transmitted to developer servers.

## 4. Optional Online Chess APIs
When **Online Services** are enabled (which you can toggle on or off at any time in **Privacy & Info → Privacy & Data Controls**), the App makes anonymous, encrypted **HTTPS (TLS 1.2 / 1.3)** requests solely to these public chess databases:
- `https://lichess.org` (Lichess Public Puzzle API)
- `https://explorer.lichess.ovh` (Lichess Masters Opening Explorer)
- `https://api.chess.com` (Chess.com Public Random Puzzle API)

No personal identifiers, cookies, or tracking tokens are included in these requests. As with any standard internet request, those third-party API providers receive standard network transport metadata (such as your IP address) to deliver the requested puzzle or opening statistics under their own respective privacy policies.

If you disable Online Services, ChessMaster Studio makes **zero network connections** and operates 100% offline.

## 5. Data Security
ChessMaster Studio enforces:
- Strict HTTPS-only connections with modern TLS 1.2 / 1.3 and automatic HTTP downgrade/redirect blocking (`Redirect.NEVER`)
- Strict domain allowlisting (`lichess.org`, `explorer.lichess.ovh`, `api.chess.com`)
- Response size caps and strict FEN/UCI input sanitization
- Atomic local file writes with size limits

## 6. Your Rights: Export & Deletion
You have full control over your local data inside the App under **Privacy & Info → Privacy & Data Controls**:
- **Export:** Click **Export My Data (JSON)** to save a copy of your profile data anywhere on your device.
- **Delete:** Click **Delete All Local Data** to permanently erase `~/.chessmaster/profile.json` and reset all stats. You may also delete the `~/.chessmaster` folder directly or uninstall the App.

Because we store no data on any developer-controlled server, there is no remote account or cloud data to request deletion for.

## 7. Children's Privacy
ChessMaster Studio does not knowingly collect any personal information from anyone, including children under 13 (or the applicable age of digital consent in your jurisdiction), and contains no ads or user-to-user chat.

## 8. Changes & Contact
If this Privacy Policy is updated, the new version and effective date will be published in this repository and inside the App. For any privacy questions, contact **michaelsterg006@gmail.com**.
