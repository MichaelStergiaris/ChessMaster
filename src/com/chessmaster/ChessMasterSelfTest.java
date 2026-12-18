package com.chessmaster;

import com.chessmaster.data.*;
import com.chessmaster.engine.BotPersona;
import com.chessmaster.engine.StockfishEngine;
import com.chessmaster.model.*;
import com.chessmaster.security.InputValidator;
import com.chessmaster.security.SecureHttpClient;
import com.chessmaster.ui.MainFrame;
import com.chessmaster.ui.PieceRenderer;
import com.chessmaster.ui.PrivacySettingsDialog;
import com.chessmaster.ui.Theme;

import javax.swing.*;
import java.awt.image.BufferedImage;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.*;

/**
 * Comprehensive verification suite covering FIDE Perft accuracy, 80+ grouped openings
 * with interactive coach prompts/mistake diagnosis, 30 Bot Personas (400-3200 / 100 Elo)
 * with phase-aware thinking times, curated & live puzzles, Stockfish 19 UCI, and GUI smoke test.
 */
public final class ChessMasterSelfTest {

    private static long perft(BoardState st, int depth) {
        if (depth == 0) return 1;
        List<Move> moves = st.generateLegalMoves();
        if (depth == 1) return moves.size();
        long nodes = 0;
        for (Move m : moves) {
            nodes += perft(st.applyMove(m), depth - 1);
        }
        return nodes;
    }

    private static void assertEq(String name, long actual, long expected) {
        if (actual != expected) {
            throw new AssertionError(name + " failed: expected " + expected + ", got " + actual);
        }
        System.out.println("[PASS] " + name + " = " + actual);
    }

    private static void assertTrue(String name, boolean cond) {
        if (!cond) throw new AssertionError(name + " failed!");
        System.out.println("[PASS] " + name);
    }

    public static void main(String[] args) throws Exception {
        System.out.println("=== 1. FIDE Perft Move Generation Verification ===");
        BoardState start = new BoardState();
        assertEq("Startpos Perft(1)", perft(start, 1), 20);
        assertEq("Startpos Perft(2)", perft(start, 2), 400);
        assertEq("Startpos Perft(3)", perft(start, 3), 8902);
        assertEq("Startpos Perft(4)", perft(start, 4), 197281);

        BoardState kiwi = BoardState.fromFen("r3k2r/p1ppqpb1/bn2pnp1/3PN3/1p2P3/2N2Q1p/PPPBBPPP/R3K2R w KQkq - 0 1");
        assertEq("Kiwipete Perft(1)", perft(kiwi, 1), 48);
        assertEq("Kiwipete Perft(2)", perft(kiwi, 2), 2039);
        assertEq("Kiwipete Perft(3)", perft(kiwi, 3), 97862);

        System.out.println("\n=== 2. Opening Academy (Core -> Variation) Verification ===");
        List<Opening> openings = OpeningDatabase.getAll();
        LinkedHashMap<String, List<Opening>> grouped = OpeningDatabase.groupByCoreName(openings);
        assertTrue("Opening variations >= 130 (" + openings.size() + " across " + grouped.size() + " core openings)",
                openings.size() >= 130);
        assertTrue("Sicilian Defense core has 24 variations", grouped.getOrDefault("Sicilian Defense", List.of()).size() == 24);
        assertTrue("Ruy Lopez core has 12 variations", grouped.getOrDefault("Ruy Lopez", List.of()).size() == 12);
        assertTrue("Queen's Gambit core has 9 variations", grouped.getOrDefault("Queen's Gambit", List.of()).size() == 9);
        assertTrue("Queen's Pawn Opening core has 8 variations", grouped.getOrDefault("Queen's Pawn Opening", List.of()).size() == 8);
        assertTrue("English Opening core has 9 variations", grouped.getOrDefault("English Opening", List.of()).size() == 9);
        assertTrue("Italian Game core has 6 variations", grouped.getOrDefault("Italian Game", List.of()).size() == 6);

        Set<String> seenOpeningIds = new HashSet<>();
        for (Opening op : openings) {
            if (!seenOpeningIds.add(op.id)) {
                throw new AssertionError("Duplicate opening id: " + op.id);
            }
            if (op.keyPlan == null || op.keyPlan.isBlank() || op.commonTrap == null || op.commonTrap.isBlank()) {
                throw new AssertionError("Missing keyPlan/commonTrap in opening: " + op.id);
            }
            BoardState st = new BoardState();
            for (int i = 0; i < op.movesSan.size(); i++) {
                String san = op.movesSan.get(i);
                Move m = st.parseSan(san);
                if (m == null) {
                    throw new AssertionError("Illegal SAN '" + san + "' at ply " + i + " in opening " + op.id);
                }
                String prompt = op.buildCoachPrompt(st, m, i);
                if (prompt == null || prompt.isBlank()) {
                    throw new AssertionError("Empty coach prompt in " + op.id);
                }
                if (i == 0) {
                    List<Move> legal = st.generateLegalMoves();
                    Move wrong = legal.stream().filter(x -> !x.equals(m)).findFirst().orElse(m);
                    String fb = op.diagnoseMistake(st, wrong, m, i);
                    if (fb == null || fb.isBlank()) throw new AssertionError("Empty mistake diagnosis in " + op.id);
                }
                st = st.applyMove(m);
            }
            if (op.explanations.size() != op.movesSan.size()) {
                throw new AssertionError("Explanation count mismatch in opening " + op.id
                        + ": moves=" + op.movesSan.size() + " notes=" + op.explanations.size());
            }
        }
        assertTrue("Opening book prefix recognition works",
                OpeningDatabase.isKnownOpeningLine(List.of("e4", "e5", "Nf3", "Nc6", "Bc4")));
        System.out.println("[PASS] All " + openings.size() + " variations verified with 100% legal SAN, prompts & coach feedback!");

        System.out.println("\n=== 3. Bot Personas (400-3200 / 100 Elo) & Clock Pacing Verification ===");
        List<BotPersona> personas = BotPersona.ALL_PERSONAS;
        assertEq("Total Bot Personas (400..3200 per 100 + MAX)", personas.size(), 30);
        Set<String> names = new HashSet<>();
        for (int elo = 400; elo <= 3200; elo += 100) {
            BotPersona bp = BotPersona.findByElo(elo);
            if (bp.elo != elo) throw new AssertionError("Missing persona for Elo " + elo);
            if (!names.add(bp.name)) throw new AssertionError("Duplicate persona name: " + bp.name);
            BufferedImage av = bp.getAvatar(40);
            if (av == null || av.getWidth() != 40) throw new AssertionError("Avatar failed for " + bp.name);
        }
        // Verify phase-aware human clock pacing: opening fast, middlegame slower, time scramble faster!
        BotPersona clubBot = BotPersona.findByElo(1500);
        long sumOpening = 0, sumMiddle = 0, sumScramble = 0;
        for (int trial = 0; trial < 20; trial++) {
            sumOpening += clubBot.planMove(start, 2, true, 300_000, 300_000, 0, true).totalThinkMs;
            sumMiddle += clubBot.planMove(kiwi, 20, true, 240_000, 300_000, 0, false).totalThinkMs;
            sumScramble += clubBot.planMove(kiwi, 35, true, 8_000, 300_000, 0, false).totalThinkMs;
        }
        long avgOpen = sumOpening / 20;
        long avgMid = sumMiddle / 20;
        long avgScramble = sumScramble / 20;
        System.out.println("  Persona 1500 avg think (5+0): Opening=" + avgOpen + "ms, Middlegame=" + avgMid + "ms, TimeScramble=" + avgScramble + "ms");
        assertTrue("Opening faster than middlegame (" + avgOpen + "ms < " + avgMid + "ms)", avgOpen < avgMid);
        assertTrue("Time scramble faster than middlegame (" + avgScramble + "ms < " + avgMid + "ms)", avgScramble < avgMid);

        System.out.println("\n=== 4. Curated & Live Puzzles Verification ===");
        PuzzleService ps = new PuzzleService();
        for (Puzzle p : ps.getCuratedBank()) {
            BoardState st = BoardState.fromFen(p.startFen);
            for (String uci : p.solutionUci) {
                Move m = st.parseUci(uci);
                if (m == null) throw new AssertionError("Illegal move " + uci + " in puzzle " + p.id);
                st = st.applyMove(m);
            }
            if (p.themes.stream().anyMatch(t -> t.contains("Mate"))) {
                GameStatus gs = st.getGameStatus();
                if (gs != GameStatus.WHITE_WINS_CHECKMATE && gs != GameStatus.BLACK_WINS_CHECKMATE) {
                    throw new AssertionError("Mate puzzle " + p.id + " did not checkmate!");
                }
            }
        }
        System.out.println("[PASS] All " + ps.getCuratedBank().size() + " curated puzzles verified!");

        Puzzle liveLichess = ps.fetchNextPuzzle(PuzzleService.SOURCE_LICHESS_UNLIMITED, "fork", "normal");
        assertTrue("Live Lichess Puzzle validated (" + liveLichess.id + ")",
                liveLichess != null && PuzzleService.validateSolution(liveLichess.startFen, liveLichess.solutionUci));
        ps.shutdown();

        System.out.println("\n=== 5. Stockfish 19 UCI Engine Verification ===");
        StockfishEngine sf = new StockfishEngine();
        assertTrue("Stockfish 19 active (" + sf.getEngineName() + ")", sf.isStockfishReady());
        assertTrue("Stockfish 500 Elo move valid", start.parseUci(sf.computeMove(start, 500, false, 200)) != null);
        assertTrue("Stockfish 1800 Elo move valid", start.parseUci(sf.computeMove(start, 1800, false, 250)) != null);
        assertTrue("Stockfish MAX move valid", start.parseUci(sf.computeMove(start, 3500, true, 300)) != null);
        sf.shutdown();

        System.out.println("\n=== 6. GUI Construction Smoke Test ===");
        SwingUtilities.invokeAndWait(() -> {
            Theme.applyGlobalLookAndFeel();
            MainFrame frame = new MainFrame();
            frame.pack();
            frame.dispose();
        });
        System.out.println("[PASS] MainFrame & all 4 tabs constructed and disposed cleanly with 0 errors!");

        System.out.println("\n=== 7. Security & Privacy Compliance Verification ===");
        assertTrue("Allowlist accepts lichess.org HTTPS",
                SecureHttpClient.isAllowedUri(URI.create("https://lichess.org/api/puzzle/daily")));
        assertTrue("Allowlist accepts explorer.lichess.ovh HTTPS",
                SecureHttpClient.isAllowedUri(URI.create("https://explorer.lichess.ovh/masters")));
        assertTrue("Allowlist accepts api.chess.com HTTPS",
                SecureHttpClient.isAllowedUri(URI.create("https://api.chess.com/pub/puzzle/random")));
        assertTrue("Allowlist rejects plain HTTP",
                !SecureHttpClient.isAllowedUri(URI.create("http://lichess.org/api/puzzle/daily")));
        assertTrue("Allowlist rejects unapproved host",
                !SecureHttpClient.isAllowedUri(URI.create("https://evil.example.com/api")));

        boolean prevOnline = SecureHttpClient.isOnlineEnabled();
        try {
            SecureHttpClient.setOnlineEnabled(true);
            boolean threwSecurity = false;
            try {
                SecureHttpClient.getJson("https://evil.example.com/test", Duration.ofSeconds(2));
            } catch (SecurityException se) {
                threwSecurity = true;
            }
            assertTrue("SecureHttpClient blocks non-allowlisted host with SecurityException", threwSecurity);

            SecureHttpClient.setOnlineEnabled(false);
            assertTrue("Offline mode returns null immediately without network traffic",
                    SecureHttpClient.getJson("https://lichess.org/api/puzzle/daily", Duration.ofSeconds(2)) == null);
        } finally {
            SecureHttpClient.setOnlineEnabled(prevOnline);
        }

        assertTrue("InputValidator accepts standard starting FEN", InputValidator.isSafeFen(BoardState.START_FEN));
        assertTrue("InputValidator rejects FEN with newline UCI injection",
                !InputValidator.isSafeFen(BoardState.START_FEN + "\nquit"));
        assertTrue("InputValidator rejects malformed FEN", !InputValidator.isSafeFen("not-a-valid-fen"));

        boolean threwUci = false;
        try {
            InputValidator.sanitizeUciLine("position fen " + BoardState.START_FEN + "\nquit");
        } catch (IllegalArgumentException iae) {
            threwUci = true;
        }
        assertTrue("InputValidator blocks CR/LF UCI command injection", threwUci);

        Path tempProfile = Files.createTempFile("chessmaster-profile-test-", ".json");
        try {
            UserProfile tp = new UserProfile();
            tp.puzzleRating = 1750;
            tp.onlineServicesEnabled = false;
            tp.privacyConsentAccepted = true;
            tp.masteredOpenings.add("italian-evans");
            tp.saveTo(tempProfile);

            UserProfile reloaded = UserProfile.loadFrom(tempProfile);
            assertEq("Temp profile round-trip puzzleRating", reloaded.puzzleRating, 1750);
            assertTrue("Temp profile round-trip onlineServicesEnabled=false", !reloaded.onlineServicesEnabled);
            assertTrue("Temp profile round-trip privacyConsentAccepted=true", reloaded.privacyConsentAccepted);
            assertTrue("Temp profile round-trip masteredOpenings", reloaded.masteredOpenings.contains("italian-evans"));

            assertTrue("Temp profile deleteAt removes file", reloaded.deleteAt(tempProfile));
            assertTrue("Temp profile file does not exist after deletion", !Files.exists(tempProfile));
        } finally {
            Files.deleteIfExists(tempProfile);
            SecureHttpClient.setOnlineEnabled(prevOnline);
        }

        SwingUtilities.invokeAndWait(() -> {
            StockfishEngine tempSf = new StockfishEngine();
            PrivacySettingsDialog dlg = new PrivacySettingsDialog(null, new UserProfile(), tempSf, null);
            dlg.pack();
            dlg.dispose();
            tempSf.shutdown();
        });
        System.out.println("[PASS] PrivacySettingsDialog constructed and disposed cleanly!");

        System.out.println("\nALL TESTS PASSED SUCCESSFULLY!");
        System.exit(0);
    }
}
