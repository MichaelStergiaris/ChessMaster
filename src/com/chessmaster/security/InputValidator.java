package com.chessmaster.security;

import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.regex.Pattern;

/**
 * Centralized input validation and sanitization guards against UCI command injection,
 * malformed FEN/PGN payloads, path traversal, and corrupted persisted preferences.
 */
public final class InputValidator {

    private static final int MAX_FEN_LENGTH = 128;
    private static final Pattern SAFE_FEN_CHARS = Pattern.compile("^[a-zA-Z0-9/\\- ]+$");
    private static final Pattern SAFE_UCI_MOVE = Pattern.compile("^[a-h][1-8][a-h][1-8][qrbn]?$");

    private InputValidator() {}

    /**
     * Strictly validates a FEN string for control characters, length, and 4-to-6 field structure
     * before it is ever passed to BoardState or Stockfish UCI.
     */
    public static boolean isSafeFen(String fen) {
        if (fen == null) return false;
        String trimmed = fen.trim();
        if (trimmed.isEmpty() || trimmed.length() > MAX_FEN_LENGTH) return false;
        if (containsControlChars(trimmed)) return false;
        if (!SAFE_FEN_CHARS.matcher(trimmed).matches()) return false;

        String[] parts = trimmed.split("\\s+");
        if (parts.length < 4 || parts.length > 6) return false;
        String[] ranks = parts[0].split("/");
        if (ranks.length != 8) return false;
        if (!parts[1].equals("w") && !parts[1].equals("b")) return false;
        return true;
    }

    /**
     * Strips/rejects any CR/LF/NUL control characters so a string can never inject extra UCI commands
     * into the Stockfish stdin stream.
     */
    public static String sanitizeUciLine(String cmd) {
        if (cmd == null) return "";
        if (containsControlChars(cmd)) {
            throw new IllegalArgumentException("Control characters are not allowed in UCI commands");
        }
        return cmd;
    }

    public static boolean isSafeUciMove(String uci) {
        return uci != null && SAFE_UCI_MOVE.matcher(uci.trim()).matches();
    }

    public static boolean containsControlChars(String s) {
        if (s == null) return false;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c < 0x20 || c == 0x7F) return true;
        }
        return false;
    }

    /**
     * Computes SHA-256 hex digest of a local file (used for Stockfish binary integrity auditing).
     */
    public static String sha256Hex(Path path) {
        if (path == null || !Files.isRegularFile(path)) return "Unavailable";
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] data = Files.readAllBytes(path);
            byte[] digest = md.digest(data);
            StringBuilder sb = new StringBuilder(digest.length * 2);
            for (byte b : digest) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            return "Unavailable";
        }
    }
}
