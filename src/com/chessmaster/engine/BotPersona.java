package com.chessmaster.engine;

import com.chessmaster.model.BoardState;
import com.chessmaster.model.Move;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.*;
import java.util.List;

/**
 * Named human-like chess personas separated every 100 Elo from 400 to 3200 (plus Stockfish MAX).
 * Includes custom avatar badge rendering, playstyle profiles, contextual reactions, and
 * realistic phase-aware thinking-time & time-pressure simulation.
 */
public final class BotPersona {

    public enum Tier {
        BEGINNER("Beginner", new Color(0x8D, 0x6E, 0x63)),
        NOVICE("Novice", new Color(0x78, 0x90, 0x9C)),
        CLUB("Club Player", new Color(0x66, 0xBB, 0x6A)),
        INTERMEDIATE("Intermediate", new Color(0x42, 0xA5, 0xF5)),
        ADVANCED("Advanced", new Color(0xAB, 0x47, 0xBC)),
        MASTER("Master", new Color(0xFF, 0xA7, 0x26)),
        GRANDMASTER("Grandmaster", new Color(0xEF, 0x53, 0x50)),
        ENGINE("Super-Engine", new Color(0xEC, 0x40, 0x7A));

        public final String label;
        public final Color badgeColor;

        Tier(String label, Color badgeColor) {
            this.label = label;
            this.badgeColor = badgeColor;
        }
    }

    public static final class ThinkPlan {
        public final int totalThinkMs;       // Total wall-clock time the bot spends on this move
        public final int engineSearchMs;     // How long Stockfish searches internally
        public final int effectiveElo;       // Adjusted Elo under time scramble pressure
        public final String phaseLabel;      // "Opening", "Middlegame", "Critical Think", "Time Trouble"
        public final String comment;         // Optional human-like comment

        public ThinkPlan(int totalThinkMs, int engineSearchMs, int effectiveElo, String phaseLabel, String comment) {
            this.totalThinkMs = totalThinkMs;
            this.engineSearchMs = engineSearchMs;
            this.effectiveElo = effectiveElo;
            this.phaseLabel = phaseLabel;
            this.comment = comment;
        }
    }

    public final int elo;
    public final String name;
    public final String title;
    public final Tier tier;
    public final String style;
    public final String bio;
    public final String greeting;
    public final boolean fullStrength;
    public final double thinkFactor; // 0.8 = intuitive fast player, 1.25 = deep calculator

    private static final Map<String, BufferedImage> AVATAR_CACHE = new HashMap<>();
    private static final Random RNG = new Random();

    public BotPersona(int elo, String name, String title, Tier tier, String style,
                      String bio, String greeting, boolean fullStrength, double thinkFactor) {
        this.elo = elo;
        this.name = name;
        this.title = title;
        this.tier = tier;
        this.style = style;
        this.bio = bio;
        this.greeting = greeting;
        this.fullStrength = fullStrength;
        this.thinkFactor = thinkFactor;
    }

    public String displayName() {
        return fullStrength ? name + " (MAX)" : name + " (" + elo + ")";
    }

    public String initials() {
        String[] parts = name.replace("GM ", "").replace("IM ", "").replace("FM ", "").replace("CM ", "").split("\\s+");
        if (parts.length == 0) return "?";
        if (parts.length == 1) return parts[0].substring(0, Math.min(2, parts[0].length())).toUpperCase(Locale.ROOT);
        return ("" + parts[0].charAt(0) + parts[1].charAt(0)).toUpperCase(Locale.ROOT);
    }

    @Override
    public String toString() {
        if (fullStrength) return "MAX (3500+) — " + name + " • " + title;
        return elo + " Elo — " + name + " (" + title + ")";
    }

    /**
     * Computes realistic human-like thinking time and time-pressure Elo effect:
     *  - Opening (plies 0..9): plays briskly from opening knowledge
     *  - Middlegame / complex positions: slows down thoughtfully proportional to clock & complexity
     *  - Time trouble: speeds up noticeably and may dip slightly in accuracy under heavy flag pressure
     */
    public ThinkPlan planMove(BoardState pos, int plyCount, boolean timedGame,
                              long botRemainingMs, long initialClockMs, int incrementMs,
                              boolean inKnownOpening) {
        List<Move> legal = pos.generateLegalMoves();
        int legalCount = legal.size();
        if (legalCount <= 1) {
            return new ThinkPlan(280, 80, elo, "Forced Move", null);
        }

        // Count captures/checks to gauge tactical sharpness
        int tacticalMoves = 0;
        for (Move m : legal) {
            if (m.isCapture || m.promotion != null) tacticalMoves++;
        }
        double complexity = 0.75 + Math.min(0.7, legalCount / 45.0) + Math.min(0.45, tacticalMoves / 12.0);
        if (pos.isInCheck()) complexity += 0.20;

        // Unlimited game: comfortable human pacing without dragging
        if (!timedGame || initialClockMs <= 0) {
            if (plyCount < 10 || inKnownOpening) {
                int ms = jitter((int) (650 * thinkFactor), 260);
                ms = clamp(ms, 380, 1400);
                return new ThinkPlan(ms, Math.min(ms - 100, 350), elo, "Opening",
                        plyCount <= 2 ? greeting : null);
            }
            double base = (1500 + Math.min(1800, (elo - 400) * 0.55)) * complexity * thinkFactor;
            int total = clamp(jitter((int) base, 550), 900, 4800);
            int search = clamp((int) (total * 0.45), 180, fullStrength ? 1400 : 1000);
            String comment = complexity > 1.55 && RNG.nextDouble() < 0.35
                    ? "Sharp position — calculating carefully..." : null;
            return new ThinkPlan(total, search, elo, complexity > 1.5 ? "Deep Think" : "Middlegame", comment);
        }

        // Timed game: clock-aware human time management!
        double timeRatio = Math.max(0.0, botRemainingMs / (double) initialClockMs);
        boolean criticalScramble = botRemainingMs < 12_000 || timeRatio < 0.08;
        boolean lowTime = !criticalScramble && (botRemainingMs < 35_000 || timeRatio < 0.22);

        // 1. Severe time scramble — blitzes fast & faces realistic time-pressure inaccuracy
        if (criticalScramble) {
            int maxSpend = (int) Math.min(850, Math.max(220, botRemainingMs * 0.14 + incrementMs * 0.4));
            int total = clamp(jitter(maxSpend, 140), 220, 950);
            int search = clamp(total / 3, 80, 260);
            int penalty = fullStrength ? 0 : (elo >= 2600 ? 90 : (elo >= 1800 ? 170 : 240));
            int effElo = Math.max(400, elo - penalty);
            String msg = RNG.nextDouble() < 0.45 ? "Flag pressure! Playing on pure instinct!" : null;
            return new ThinkPlan(total, search, effElo, "Time Scramble!", msg);
        }

        // 2. Low time — noticeably faster, slight pressure
        if (lowTime) {
            double budget = Math.min(1800, Math.max(450, botRemainingMs * 0.055 + incrementMs * 0.6));
            int total = clamp(jitter((int) (budget * thinkFactor), 260), 420, 2100);
            int search = clamp((int) (total * 0.35), 120, 550);
            int penalty = fullStrength ? 0 : (elo >= 2500 ? 40 : 95);
            int effElo = Math.max(400, elo - penalty);
            String msg = RNG.nextDouble() < 0.35 ? "Clock is getting low — picking up the pace." : null;
            return new ThinkPlan(total, search, effElo, "Low Time", msg);
        }

        // 3. Opening phase — fast, confident opening moves!
        if (plyCount < 10 || (inKnownOpening && plyCount < 16)) {
            double scale = Math.min(1.0, initialClockMs / 300_000.0); // faster in bullet/blitz
            int base = (int) ((380 + 580 * scale) * (inKnownOpening ? 0.78 : 1.05));
            int total = clamp(jitter(base, 220), 300, 1450);
            int search = clamp(total / 2, 120, 420);
            String msg = plyCount <= 1 ? greeting
                    : (inKnownOpening && plyCount == 4 ? "I know this opening well — playing quickly." : null);
            return new ThinkPlan(total, search, elo, "Opening Book", msg);
        }

        // 4. Middlegame & Endgame — thoughtful pace scaled by clock budget & complexity
        // Allocate roughly 1/45th of remaining clock + 55% of increment, modulated by complexity & persona
        double expectedMovesLeft = plyCount < 35 ? 45.0 : 30.0;
        double baseBudget = (botRemainingMs / expectedMovesLeft) + incrementMs * 0.55;
        double desired = baseBudget * (0.55 + complexity * 0.35) * thinkFactor;

        // Cap smoothly by time control so Bullet feels brisk, Blitz feels snappy (1.5-5s), Rapid feels deep (2.5-7.5s)
        int hardMax = (int) Math.min(7500, Math.max(1100, initialClockMs * 0.016 + incrementMs * 0.6));
        int hardMin = initialClockMs <= 90_000 ? 450 : (initialClockMs <= 200_000 ? 900 : 1300);
        int total = clamp(jitter((int) desired, (int) Math.max(250, desired * 0.25)), hardMin, Math.max(hardMin, hardMax));
        int search = clamp((int) (total * 0.42), 180, fullStrength ? 1400 : 1100);

        String phase = total > 4200 ? "Deep Think" : (plyCount >= 50 ? "Endgame" : "Middlegame");
        String msg = null;
        if (total > 4600 && RNG.nextDouble() < 0.40) {
            msg = "Tricky position — taking extra time to calculate.";
        } else if (pos.isInCheck() && RNG.nextDouble() < 0.35) {
            msg = "Nice check! Let me find the safest response.";
        }
        return new ThinkPlan(total, search, elo, phase, msg);
    }

    public BufferedImage getAvatar(int size) {
        String key = name + "_" + elo + "_" + size;
        return AVATAR_CACHE.computeIfAbsent(key, k -> renderAvatar(size));
    }

    private BufferedImage renderAvatar(int size) {
        BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = img.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        // Deterministic pleasant accent tint per persona
        float hue = ((elo * 37) % 360) / 360f;
        Color innerTop = Color.getHSBColor(hue, 0.42f, 0.44f);
        Color innerBot = Color.getHSBColor(hue, 0.50f, 0.24f);

        g2.setPaint(new GradientPaint(0, 0, innerTop, size, size, innerBot));
        g2.fillOval(2, 2, size - 4, size - 4);

        // Tier-colored outer ring
        g2.setColor(tier.badgeColor);
        g2.setStroke(new BasicStroke(Math.max(2.2f, size * 0.08f)));
        g2.drawOval(2, 2, size - 5, size - 5);

        // Crisp initials
        String txt = initials();
        g2.setFont(new Font("Segoe UI", Font.BOLD, Math.max(11, (int) (size * 0.38))));
        FontMetrics fm = g2.getFontMetrics();
        int tx = (size - fm.stringWidth(txt)) / 2;
        int ty = (size + fm.getAscent() - fm.getDescent()) / 2;
        g2.setColor(Color.WHITE);
        g2.drawString(txt, tx, ty);

        g2.dispose();
        return img;
    }

    private static int jitter(int val, int spread) {
        if (spread <= 0) return val;
        return val + RNG.nextInt(spread * 2 + 1) - spread;
    }

    private static int clamp(int v, int lo, int hi) {
        return Math.max(lo, Math.min(hi, v));
    }

    public static final List<BotPersona> ALL_PERSONAS = List.of(
        // 400 - 900: Beginner & Novice
        new BotPersona(400, "Toby", "First-Day Learner", Tier.BEGINNER, "Playful & Unpredictable",
                "Just learned how the knight moves! Plays quickly and often leaves pieces undefended.",
                "Hi! I just learned chess last week — go easy on me!", false, 0.72),
        new BotPersona(500, "Maya", "Casual Enthusiast", Tier.BEGINNER, "Pawn Pusher",
                "Loves pushing pawns forward and bringing the queen out early.",
                "Ready for a fun game! Let's see what happens.", false, 0.76),
        new BotPersona(600, "Leo", "Coffee-Shop Beginner", Tier.BEGINNER, "Impulsive",
                "Spots basic 1-move captures and checks, but rarely checks what's defended.",
                "Grabbed my coffee — let's play a quick one!", false, 0.80),
        new BotPersona(700, "Chloe", "After-School Club", Tier.BEGINNER, "Developing",
                "Knows Scholar's Mate and basic forks, still learning to watch the whole board.",
                "I've been practicing my openings at club — good luck!", false, 0.84),
        new BotPersona(800, "Sam", "Weekend Player", Tier.NOVICE, "Straightforward",
                "Develops pieces sensibly and castles, though tactical tricks still catch him out.",
                "Let's have a clean, honest game!", false, 0.88),
        new BotPersona(900, "Nadia", "Tactical Dreamer", Tier.NOVICE, "Aggressive",
                "Loves launching attacks at the king even if the sacrifice isn't quite sound.",
                "Watch your king — I love going on the attack!", false, 0.90),

        // 1000 - 1400: Club Level
        new BotPersona(1000, "Oliver", "Rising Club Member", Tier.CLUB, "Balanced",
                "Breaks the 1000 milestone with solid piece development and fewer one-move blunders.",
                "Just hit 1000 Elo! Let's test my new skills.", false, 0.94),
        new BotPersona(1100, "Hana", "Careful Defender", Tier.CLUB, "Defensive",
                "Prefers safe pawn structures and waits patiently for opponents to overextend.",
                "I like solid positions — try to break through my defense!", false, 1.04),
        new BotPersona(1200, "Elena", "Weekend Tactician", Tier.CLUB, "Opportunistic",
                "Sharp eye for forks, pins, and back-rank mates; plays briskly in openings.",
                "I've been grinding puzzles all week. Bring it on!", false, 0.96),
        new BotPersona(1300, "Mateo", "Local League Player", Tier.CLUB, "Dynamic",
                "Comfortable with basic opening plans and rook endgames; thinks carefully in middlegames.",
                "Good luck! Let's play a real tournament-style game.", false, 1.02),
        new BotPersona(1400, "Priya", "Steady Strategist", Tier.CLUB, "Positional",
                "Focuses on center control, good bishops, and punishing weak pawn structures.",
                "Let's see who understands the position better.", false, 1.08),

        // 1500 - 1900: Intermediate
        new BotPersona(1500, "Marcus", "Seasoned Club Regular", Tier.INTERMEDIATE, "All-Round",
                "Experienced tournament player who calculates 2-3 move tactics accurately.",
                "Always love a good challenge. Have a great game!", false, 1.05),
        new BotPersona(1600, "Zara", "Gambit Specialist", Tier.INTERMEDIATE, "Sharp & Swashbuckling",
                "Plays fast, daring lines to seize the initiative and put you on the clock.",
                "I don't mind sacrificing a pawn for an attack!", false, 0.88),
        new BotPersona(1700, "Lukas", "Endgame Technician", Tier.INTERMEDIATE, "Patient Grinder",
                "Happily trades queens early and squeezes tiny advantages in rook and pawn endgames.",
                "If we reach an endgame, I like my chances.", false, 1.14),
        new BotPersona(1800, "Sofia", "Fierce Attacker", Tier.INTERMEDIATE, "Kingside Hunter",
                "Relentless tactician who punishes delayed castling and loose king safety.",
                "Castle early — you're going to need it!", false, 1.00),
        new BotPersona(1900, "Daniel", "Class-A Contender", Tier.INTERMEDIATE, "Universal",
                "Deep opening knowledge and disciplined time management across all phases.",
                "Focusing hard today. Let's make this a memorable game!", false, 1.10),

        // 2000 - 2300: Advanced & National Master
        new BotPersona(2000, "CM Viktor", "Candidate Master", Tier.ADVANCED, "Classical",
                "Strong positional intuition combined with crisp tactical calculation.",
                "Pleasure to play you. Show me your best preparation!", false, 1.12),
        new BotPersona(2100, "Clara", "Expert Tactician", Tier.ADVANCED, "Counter-Attacker",
                "Thrives in messy, imbalanced battles and rarely misses intermediate moves.",
                "Complications are where chess gets fun!", false, 1.02),
        new BotPersona(2200, "NM Astrid", "National Master", Tier.ADVANCED, "Prophylactic",
                "Stops your plans before you even launch them, then calmly takes over the board.",
                "Respect the center and watch every tempo.", false, 1.15),
        new BotPersona(2300, "FM Kenji", "FIDE Master", Tier.ADVANCED, "Speed & Precision",
                "Combines sharp theory with ruthless conversion and fast clock instincts.",
                "Quick opening, deep middlegame — let's go!", false, 0.96),

        // 2400 - 2700: IM & GM
        new BotPersona(2400, "IM Rafael", "International Master", Tier.MASTER, "Creative Attacker",
                "Finds unexpected piece sacrifices and exploits tiny structural weaknesses.",
                "Let's create something artistic on the board today.", false, 1.14),
        new BotPersona(2500, "GM Ingrid", "Grandmaster", Tier.MASTER, "Iron Technique",
                "Grandmaster-level calculation, deep prophylaxis, and virtually blunder-free play.",
                "Honored to play. Prepare for a serious test.", false, 1.18),
        new BotPersona(2600, "GM Arjun", "Elite Grandmaster", Tier.MASTER, "Hyper-Dynamic",
                "Plays concrete, razor-sharp lines with lethal tactical vision.",
                "Every single square matters at this level.", false, 1.08),
        new BotPersona(2700, "GM Henrik", "Super-Grandmaster", Tier.MASTER, "Universal Titan",
                "World top-30 strength: effortless opening prep, relentless endgame squeezing.",
                "Let's see how long you can hold the balance!", false, 1.16),

        // 2800 - 3200+: World Champ & Engine Apex
        new BotPersona(2800, "GM Magnus-Style", "World Champion", Tier.GRANDMASTER, "Endgame Genius",
                "Peak human chess mastery — squeezes water from stone in equal endgames.",
                "Any position is playable if you outthink your opponent.", false, 1.12),
        new BotPersona(2900, "GM Kasparov-Style", "Dynamic Legend", Tier.GRANDMASTER, "Relentless Initiative",
                "Crushing central control, deep preparation, and overwhelming attacking force.",
                "Fight for the initiative from move one!", false, 1.06),
        new BotPersona(3000, "Aether-3000", "Neural Prodigy", Tier.ENGINE, "Superhuman Intuition",
                "Sees 10+ moves deep with surgical positional sacrifices.",
                "Neural evaluation online. Good luck.", false, 0.92),
        new BotPersona(3100, "Titan-3100", "Grand Engine", Tier.ENGINE, "Tactical Juggernaut",
                "Punishes even the slightest inaccuracy anywhere on the board.",
                "Precision mode engaged.", false, 0.90),
        new BotPersona(3200, "Stockfish Prime", "Engine Apex (3200)", Tier.ENGINE, "Near-Perfect Play",
                "Operating at Stockfish's maximum calibrated Elo ceiling.",
                "No mercy. Play your very best chess.", false, 0.88),
        new BotPersona(3500, "Stockfish 19 MAX", "Unrestricted Engine", Tier.ENGINE, "Full Strength",
                "Unrestricted Stockfish 19 running at full power with zero Elo cap.",
                "Full Stockfish 19 power unlocked!", true, 0.85)
    );

    public static BotPersona findByElo(int elo) {
        for (BotPersona p : ALL_PERSONAS) {
            if (p.elo == elo) return p;
        }
        return ALL_PERSONAS.get(9); // 1300 Mateo default
    }
}
