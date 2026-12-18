package com.chessmaster.data;

import com.chessmaster.security.SecureHttpClient;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

/**
 * Local-only user profile storage (~/.chessmaster/profile.json).
 * Zero cloud tracking or personal identifiers. Supports atomic writes, bounds validation,
 * privacy consent & online-services toggle, JSON data export, and full in-app data deletion.
 */
public final class UserProfile {
    private static final Path PROFILE_DIR = Paths.get(System.getProperty("user.home"), ".chessmaster");
    private static final Path PROFILE_PATH = PROFILE_DIR.resolve("profile.json");

    public int puzzleRating = 1400;
    public int currentStreak = 0;
    public int bestStreak = 0;
    public int puzzlesSolved = 0;
    public int puzzlesAttempted = 0;
    public int gamesPlayed = 0;
    public int gamesWon = 0;
    public String boardTheme = "Lichess Wood";
    public boolean soundEnabled = true;
    public boolean onlineServicesEnabled = true;
    public boolean privacyConsentAccepted = false;
    public final Set<String> masteredOpenings = new LinkedHashSet<>();

    public static Path getProfilePath() {
        return PROFILE_PATH;
    }

    public static UserProfile load() {
        UserProfile p = loadFrom(PROFILE_PATH);
        SecureHttpClient.setOnlineEnabled(p.onlineServicesEnabled);
        return p;
    }

    public static UserProfile loadFrom(Path path) {
        UserProfile p = new UserProfile();
        if (path == null || !Files.exists(path)) {
            return p;
        }
        try {
            if (Files.size(path) > 256 * 1024) return p;

            String raw = Files.readString(path, StandardCharsets.UTF_8);
            Map<String, Object> m = JsonParser.parseObject(raw);
            p.puzzleRating = clamp(JsonParser.asInt(m.get("puzzleRating"), 1400), 400, 3200);
            p.currentStreak = Math.max(0, JsonParser.asInt(m.get("currentStreak"), 0));
            p.bestStreak = Math.max(0, JsonParser.asInt(m.get("bestStreak"), 0));
            p.puzzlesSolved = Math.max(0, JsonParser.asInt(m.get("puzzlesSolved"), 0));
            p.puzzlesAttempted = Math.max(0, JsonParser.asInt(m.get("puzzlesAttempted"), 0));
            p.gamesPlayed = Math.max(0, JsonParser.asInt(m.get("gamesPlayed"), 0));
            p.gamesWon = Math.max(0, JsonParser.asInt(m.get("gamesWon"), 0));
            p.boardTheme = JsonParser.asString(m.get("boardTheme"), "Lichess Wood");

            if (m.get("soundEnabled") instanceof Boolean b) p.soundEnabled = b;
            if (m.get("onlineServicesEnabled") instanceof Boolean b) p.onlineServicesEnabled = b;
            if (m.get("privacyConsentAccepted") instanceof Boolean b) p.privacyConsentAccepted = b;

            List<Object> mo = JsonParser.asArray(m.get("masteredOpenings"));
            if (mo != null) {
                for (Object item : mo) {
                    if (item instanceof String s && s.length() <= 64) p.masteredOpenings.add(s);
                }
            }
        } catch (Exception ignored) {
        }
        return p;
    }

    public String toJsonString() {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("puzzleRating", puzzleRating);
        map.put("currentStreak", currentStreak);
        map.put("bestStreak", bestStreak);
        map.put("puzzlesSolved", puzzlesSolved);
        map.put("puzzlesAttempted", puzzlesAttempted);
        map.put("gamesPlayed", gamesPlayed);
        map.put("gamesWon", gamesWon);
        map.put("boardTheme", boardTheme);
        map.put("soundEnabled", soundEnabled);
        map.put("onlineServicesEnabled", onlineServicesEnabled);
        map.put("privacyConsentAccepted", privacyConsentAccepted);
        map.put("masteredOpenings", new ArrayList<>(masteredOpenings));
        return JsonParser.stringify(map);
    }

    public void save() {
        SecureHttpClient.setOnlineEnabled(onlineServicesEnabled);
        saveTo(PROFILE_PATH);
    }

    public void saveTo(Path path) {
        if (path == null) return;
        try {
            Path dir = path.getParent();
            if (dir != null) Files.createDirectories(dir);
            Path tmp = path.resolveSibling(path.getFileName().toString() + ".tmp");
            Files.writeString(tmp, toJsonString(), StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            try {
                Files.move(tmp, path, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(tmp, path, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException ignored) {
        }
    }

    /**
     * Permanently deletes all locally stored user data and resets profile stats in memory.
     * Satisfies Google Play Data Safety & Apple App Store in-app data deletion requirements.
     */
    public boolean deleteAllUserData() {
        return deleteAt(PROFILE_PATH);
    }

    public boolean deleteAt(Path path) {
        puzzleRating = 1400;
        currentStreak = 0;
        bestStreak = 0;
        puzzlesSolved = 0;
        puzzlesAttempted = 0;
        gamesPlayed = 0;
        gamesWon = 0;
        boardTheme = "Lichess Wood";
        soundEnabled = true;
        masteredOpenings.clear();
        if (path == null) return true;
        try {
            Files.deleteIfExists(path);
            Files.deleteIfExists(path.resolveSibling(path.getFileName().toString() + ".tmp"));
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    /**
     * Elo-style rating update after a puzzle attempt. Returns the rating delta.
     */
    public int recordPuzzleResult(int puzzleElo, boolean solvedCleanly) {
        puzzlesAttempted++;
        double expected = 1.0 / (1.0 + Math.pow(10.0, (puzzleElo - puzzleRating) / 400.0));
        int k = puzzlesAttempted < 20 ? 32 : 20;
        double score = solvedCleanly ? 1.0 : 0.0;
        int delta = (int) Math.round(k * (score - expected));
        if (solvedCleanly) {
            delta = Math.max(4, delta);
            puzzlesSolved++;
            currentStreak++;
            if (currentStreak > bestStreak) bestStreak = currentStreak;
        } else {
            delta = Math.min(-4, delta);
            currentStreak = 0;
        }
        puzzleRating = clamp(puzzleRating + delta, 400, 3200);
        save();
        return delta;
    }

    public void markOpeningMastered(String openingId) {
        if (masteredOpenings.add(openingId)) {
            save();
        }
    }

    private static int clamp(int v, int lo, int hi) {
        return Math.max(lo, Math.min(hi, v));
    }
}
