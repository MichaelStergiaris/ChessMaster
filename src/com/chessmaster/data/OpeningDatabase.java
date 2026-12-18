package com.chessmaster.data;

import java.util.*;

/**
 * Master Opening Library containing 78 verified popular chess openings cleanly grouped by:
 *   ECO Category -> Core Opening Name (e.g. "Italian Game", "Queen's Gambit") -> Variations.
 * Also provides fast opening-book prefix matching for realistic Bot Persona opening speed.
 */
public final class OpeningDatabase {
    public static final String CAT_ALL = "All Categories";
    public static final String CAT_OPEN = "Open Games (1.e4 e5)";
    public static final String CAT_SEMI_OPEN = "Semi-Open (1.e4 ...)";
    public static final String CAT_CLOSED = "Closed & Queen's Gambit";
    public static final String CAT_INDIAN = "Indian Defenses (1.d4 Nf6)";
    public static final String CAT_FLANK = "Flank Openings";

    private static final List<Opening> OPENINGS = buildAll();
    private static final Set<String> BOOK_PREFIXES = buildBookPrefixes();

    private static List<Opening> buildAll() {
        List<Opening> all = new ArrayList<>();
        all.addAll(OpeningsOpenAndSemiOpen.build());
        all.addAll(OpeningsClosedIndianFlank.build());
        return Collections.unmodifiableList(all);
    }

    private static Set<String> buildBookPrefixes() {
        Set<String> set = new HashSet<>();
        set.add("");
        for (Opening op : OPENINGS) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < op.movesSan.size(); i++) {
                if (i > 0) sb.append(' ');
                sb.append(op.movesSan.get(i));
                set.add(sb.toString());
            }
        }
        return set;
    }

    public static List<Opening> getAll() {
        return OPENINGS;
    }

    public static List<String> getCategories() {
        return List.of(CAT_ALL, CAT_OPEN, CAT_SEMI_OPEN, CAT_CLOSED, CAT_INDIAN, CAT_FLANK);
    }

    /**
     * Groups the given openings by their Core Opening name (preserving natural order).
     */
    public static LinkedHashMap<String, List<Opening>> groupByCoreName(List<Opening> openings) {
        LinkedHashMap<String, List<Opening>> map = new LinkedHashMap<>();
        for (Opening op : openings) {
            map.computeIfAbsent(op.name, k -> new ArrayList<>()).add(op);
        }
        return map;
    }

    /**
     * Returns true if the played SAN sequence matches a known opening book line in the database.
     */
    public static boolean isKnownOpeningLine(List<String> playedSan) {
        if (playedSan == null || playedSan.isEmpty()) return true;
        String joined = String.join(" ", playedSan);
        return BOOK_PREFIXES.contains(joined);
    }

    /**
     * Identifies the closest matching opening name for display during a live game (if known).
     */
    public static Opening detectOpening(List<String> playedSan) {
        if (playedSan == null || playedSan.isEmpty()) return null;
        Opening best = null;
        int bestMatchLen = 0;
        for (Opening op : OPENINGS) {
            int maxCheck = Math.min(playedSan.size(), op.movesSan.size());
            int matched = 0;
            while (matched < maxCheck && playedSan.get(matched).equals(op.movesSan.get(matched))) {
                matched++;
            }
            if (matched >= 2 && matched > bestMatchLen) {
                bestMatchLen = matched;
                best = op;
            }
        }
        return best;
    }
}
