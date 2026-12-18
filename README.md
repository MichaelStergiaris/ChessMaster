# ChessMaster Studio

A native **Java desktop application** for practicing and mastering chess, featuring a Lichess / Chess.com–inspired dark graphical interface, **unlimited live tactical puzzles**, adjustable-difficulty **Stockfish 19** gameplay, a **48-opening interactive study & drill studio**, and a **MultiPV Analysis Board**.

Built in pure standard Java (JDK 21+ / JDK 25) with **zero third-party JAR dependencies**.

---

## Features

### 1. Play vs. Stockfish 19 — 30 Named Bot Personas (Every 100 Elo)
- **30 Distinct Human-Like Personas (400–3200 Elo per 100 Elo + Stockfish 19 MAX):** Every 100 Elo step features its own named opponent (e.g., *Toby 400*, *Elena 1200*, *Marcus 1500*, *Sofia 1800*, *CM Viktor 2000*, *NM Astrid 2200*, *IM Rafael 2400*, *GM Henrik 2700*, *GM Magnus-Style 2800*, *Stockfish Prime 3200*, and *Stockfish 19 MAX*), complete with custom tier-ring vector avatars, playstyle bios, and live contextual reactions.
- **Realistic Human Clock & Thinking Simulation:** Personas play opening book moves briskly, slow down thoughtfully in complex middlegames while their game clock genuinely counts down, and speed up under time pressure (with realistic slight time-scramble accuracy dips and real flagging!).
- **Time Controls & Training Tools:** Bullet (`1+0`), Blitz (`3+2`, `5+0`), Rapid (`10+0`, `15+10`), and Unlimited; live opening name detection; animated **Evaluation Bar**; Stockfish **Hint** arrows; takebacks; clickable move history; and one-click Analysis Board handoff.

### 2. Unlimited Tactical Puzzles
- **Live Popular Puzzle Databases:**
  - **Lichess Unlimited Public Puzzle API** (`/api/puzzle/next`) with **18 tactical theme filters** (*Fork, Pin, Skewer, Sacrifice, Discovered Attack, Deflection, Attraction, Mate in 1/2/3, Back Rank Mate, Smothered Mate, Kingside Attack, Endgame, Trapped Piece, Quiet Move, Crushing, Healthy Mix*) and **5 difficulty tiers** (*Easiest* to *Hardest*).
  - **Lichess Daily Puzzle** (`/api/puzzle/daily`).
  - **Chess.com Random Puzzles** (`/pub/puzzle/random`).
  - **18 Curated Masterpiece Classics** (Morphy's Opera Game, Philidor's Legacy, Anastasia's Mate, Boden's Mate, Légal's Mate, Damiano's Mate, Arabian Mate, Pawn Breakthrough, Knight Underpromotion, and more) that also work **100% offline**.
- **Lichess-Style Experience:** Background prefetch queue for instant puzzle loading, animated opponent blunder setup moves, 2-stage hints (highlight piece -> draw solution arrow), solution playback, and persistent local **Elo puzzle rating & streak tracking** (`~/.chessmaster/profile.json`).

### 3. Interactive Opening Academy (Core Opening → Variation Tree)
- **135 Popular Chess Opening Variations** cleanly organized in an expandable **Core Opening → Variation** tree browser across 24 iconic opening families:
  - **Open Games (`1.e4 e5`):** Italian Game (6 variations: Giuoco Piano, Giuoco Pianissimo, Evans Gambit, Fried Liver, Polerio, Hungarian), Ruy Lopez (12 variations: Morphy, Chigorin, Breyer, Zaitsev, Berlin, Marshall, Anti-Marshall, Exchange, Open, Steinitz, Schliemann, Arkhangelsk), Scotch Game (3), Vienna Game (3), King's Gambit (3), Petrov's Defense (3), plus Philidor, Four Knights, Bishop's Opening, Ponziani, and Danish Gambit.
  - **Semi-Open Games (`1.e4 ...`):** Sicilian Defense (24 variations including Bobby Fischer's Sozin Attack, Fischer's Poisoned Pawn, Sozin-Najdorf, Classical & Adams Najdorf, Dragon Yugoslav/Fischer's h4, Classical Dragon, Levenfish, Accelerated & Hyper-Accelerated Dragon, Sveshnikov, Scheveningen Keres Attack, Kalashnikov, Classical, Taimanov, Kan, Alapin, Rossolimo, Moscow, Smith-Morra, Grand Prix, and Closed), French Defense (5), Caro-Kann Defense (5), Scandinavian Defense (3), Pirc, Modern, and Alekhine.
  - **Closed & Queen's Pawn (`1.d4 ...`):** Queen's Gambit (9 variations: QGD Classical, Exchange, Tartakower, Cambridge Springs, Tarrasch, Ragozin, QGA, Albin Countergambit, Chigorin), Queen's Pawn Opening (8 variations: Torre Attack, Richter-Veresov, Blackmar-Diemer Gambit, Colle-Zukertort, Stonewall Attack, Barry Attack, Englund Gambit Refutation, Classical 1.d4 d5), Slav & Semi-Slav (4), London System (3), Catalan Opening (3).
  - **Indian Defenses (`1.d4 Nf6`):** King's Indian (4), Nimzo-Indian (3), Queen's Indian & Bogo-Indian (3), Grünfeld (3), Benoni, Benko Gambit & Dutch Defense (5).
  - **Flank Openings:** English Opening (9 variations: Symmetrical, Reversed Sicilian, Botvinnik, Four Knights, Kramnik-Shirov, Flohr-Mikenas, Hedgehog, Bremen, Agincourt), Réti, Colle System, Trompowsky, Bird's Opening, Nimzowitsch-Larsen Attack.
- **Guided Interactive Lesson Mode (Default):** Actively teaches you each opening rather than passively replaying moves—gives you a strategic goal before every turn, diagnoses wrong moves with specific chess feedback (hanging pieces, missed castling, wrong piece focus, missed tension), explains opponent replies, displays each variation's **Core Plan** and **Traps to Watch**, and provides progressive 2-stage Coach Hints.
- **Mastery Drill & Free Explore Modes:** Switch to **Mastery Drill** for a zero-hint recall test that awards persistent **`✓ Mastered`** badges per variation, or use **Free Explore** with Auto-Play and live **Lichess Masters Explorer** Win/Draw/Loss bars. One-click **"Spar vs Bot Here"** launches a live match from any opening position!

### 4. Analysis Board
- Free interactive board with live **Stockfish 19 MultiPV (Top 3 Lines)** evaluation, clickable principal variations in SAN notation, animated Evaluation Bar, custom FEN loader/exporter, and right-click board annotations.

### 5. Lichess / Chess.com–Style Interface
- Custom **high-DPI anti-aliased vector Staunton pieces** rendered with `Graphics2D` (crisp at any window size).
- Smooth **drag-and-drop** and **click-to-move** with ease-out piece slide animations.
- Legal move dots, capture corner rings, check radial halo, and visual pawn promotion picker.
- **Right-click board annotations:** Drag right-click to draw colored arrows (`Shift` = red, `Alt` = blue, `Ctrl` = amber, default = green) or right-click a square to circle it.
- **5 Board Themes:** *Lichess Wood*, *Chess.com Green*, *Midnight Slate*, *Tournament Blue*, and *Walnut Dark*.
- Synthesized wooden move, capture, castle, check, and puzzle audio effects (toggleable in the top bar).

---

## Requirements

- **Java JDK 21 or newer** (tested on **JDK 25**)
- **Windows** (for the included `setup-stockfish.ps1`, `build.bat`, and `run.bat` helper scripts; the Java source itself is cross-platform and works on macOS/Linux by placing the platform's Stockfish binary at `engine/stockfish.exe` or `stockfish`)
- Internet connection (optional) for live Lichess / Chess.com puzzles and Lichess Masters opening statistics

---

## Quick Start (Windows)

1. **Clone the repository:**
   ```bash
   git clone https://github.com/MichaelStergiaris/ChessMaster.git
   cd ChessMaster
   ```

2. **Download the official Stockfish 19 binary:**
   ```powershell
   powershell -ExecutionPolicy Bypass -File .\setup-stockfish.ps1
   ```
   *(The binary is excluded from Git due to its ~98 MB size; this script automatically downloads the latest official Windows universal release into `engine/stockfish.exe`.)*

3. **Build the executable JAR:**
   ```cmd
   build.bat
   ```

4. **Launch ChessMaster:**
   ```cmd
   run.bat
   ```
   Or directly via:
   ```cmd
   java -jar ChessMaster.jar
   ```

---

## Running the Automated Verification Suite

ChessMaster includes a self-test suite ([ChessMasterSelfTest.java](src/com/chessmaster/ChessMasterSelfTest.java)) that validates:
- **FIDE Chess Rules & Move Generator** via exact Perft (`Startpos Perft(4) = 197,281`, `Kiwipete Perft(3) = 97,862`)
- All **135 opening variations** grouped by 24 Core Openings, plus coach prompts and mistake diagnosis
- All **30 Bot Personas (400–3200 / 100 Elo + MAX)** and phase-aware thinking-time pacing
- All **18 curated tactical puzzles** (including mate verification) and live **Lichess** API parsing
- **Stockfish 19 UCI** difficulty scaling and MultiPV analysis
- **Security & Privacy Compliance:** HTTPS-only allowlist, UCI injection guard, local profile export/deletion, and Privacy Settings UI
- Vector piece rendering and GUI frame initialization

Run it after building:
```cmd
java -cp out com.chessmaster.ChessMasterSelfTest
```

---

## Project Structure

```text
ChessMaster/
├── src/com/chessmaster/
│   ├── ChessMasterApp.java          # Desktop application entry point
│   ├── ChessMasterSelfTest.java     # Automated Perft, opening, persona, puzzle & engine tests
│   ├── model/
│   │   ├── BoardState.java          # Complete FIDE rules, legal moves, FEN, SAN, PGN parser
│   │   ├── Color.java
│   │   ├── GameStatus.java
│   │   ├── Move.java
│   │   ├── Piece.java
│   │   └── PieceType.java
│   ├── security/
│   │   ├── InputValidator.java        # Strict FEN validation, UCI injection guard, SHA-256 audit
│   │   └── SecureHttpClient.java      # HTTPS/TLS 1.2+ only, host allowlist, redirect & size caps
│   ├── engine/
│   │   ├── BotPersona.java          # 30 named 100-Elo personas, avatars & human clock model
│   │   └── StockfishEngine.java     # UCI Stockfish 19 controller, Elo scaling, MultiPV, fallback AI
│   ├── data/
│   │   ├── JsonParser.java          # Zero-dependency RFC 8259 JSON parser/serializer
│   │   ├── Opening.java             # Opening model + active coach prompts & mistake diagnosis
│   │   ├── OpeningDatabase.java     # Core -> Variation grouping & opening-book prefix detector
│   │   ├── OpeningsOpenAndSemiOpen.java     # 1.e4 e5 & Semi-Open opening families
│   │   ├── OpeningsClosedIndianFlank.java   # 1.d4, Indian & Flank opening families
│   │   ├── OpeningExplorerClient.java       # Live Lichess Masters API client
│   │   ├── Puzzle.java
│   │   ├── PuzzleService.java       # Lichess Unlimited, Lichess Daily, Chess.com & Curated bank
│   │   └── UserProfile.java         # Local JSON persistence for ratings, streaks & mastery
│   └── ui/
│       ├── MainFrame.java           # Main window & top navigation bar
│       ├── ChessBoardPanel.java     # Interactive drag/click board, animations, right-click arrows
│       ├── PieceRenderer.java       # High-DPI custom vector Staunton chess pieces
│       ├── EvalBarPanel.java        # Animated Lichess-style evaluation bar
│       ├── PlayStockfishPanel.java  # Play vs. 30 Bot Personas with live clock & thinking pacing
│       ├── PuzzlesPanel.java        # Unlimited Puzzles mode
│       ├── OpeningsPanel.java       # Opening Academy (Core->Variation tree + Guided Coach + Drill)
│       ├── AnalysisPanel.java       # Stockfish MultiPV Analysis Studio
│       ├── PrivacySettingsDialog.java # In-app Privacy Policy, Data Export/Delete & GPLv3 Licenses
│       ├── SoundManager.java        # Synthesized chess sound effects
│       └── Theme.java               # Dark studio theme & 5 board palettes
├── docs/
│   └── privacy-policy.html          # Standalone web Privacy Policy (for GitHub Pages / App Stores)
├── engine/                          # Place stockfish.exe here (via setup-stockfish.ps1)
├── PRIVACY_POLICY.md                # Full store-ready Privacy Policy
├── TERMS_OF_SERVICE.md              # Terms of Service
├── SECURITY.md                      # Security architecture & disclosure policy
├── STORE_PUBLISHING_GUIDE.md        # Play Store, App Store, Microsoft Store & GPLv3 checklist
├── setup-stockfish.ps1              # Downloads official Stockfish binary
├── build.bat                        # Compiles sources & packages ChessMaster.jar
├── run.bat                          # One-click desktop launcher
└── LICENSE
```

---

## License

This project is released under the [MIT License](LICENSE).  
[Stockfish](https://stockfishchess.org/) is licensed under the GNU GPLv3 and downloaded separately from its official releases.
