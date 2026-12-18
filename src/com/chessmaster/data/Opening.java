package com.chessmaster.data;

import com.chessmaster.model.*;

import java.util.List;
import java.util.Locale;

/**
 * Represents a specific opening variation grouped under a Core Opening name (e.g., "Italian Game" -> "Evans Gambit"),
 * complete with teaching metadata, strategic plans, common traps, and move-by-move coaching logic.
 */
public final class Opening {
    public final String id;
    public final String eco;
    public final String name;       // Core opening family name (e.g. "Italian Game", "Queen's Gambit")
    public final String variation;  // Specific variation name (e.g. "Evans Gambit", "Declined — Exchange")
    public final String category;
    public final Color trainSide;
    public final String difficulty;
    public final String popularity;
    public final String summary;
    public final String keyPlan;
    public final String commonTrap;
    public final List<String> movesSan;
    public final List<String> explanations;

    public Opening(String id, String eco, String name, String variation, String category,
                   Color trainSide, String difficulty, String popularity, String summary,
                   String keyPlan, String commonTrap,
                   List<String> movesSan, List<String> explanations) {
        this.id = id;
        this.eco = eco;
        this.name = name;
        this.variation = variation;
        this.category = category;
        this.trainSide = trainSide;
        this.difficulty = difficulty;
        this.popularity = popularity;
        this.summary = summary;
        this.keyPlan = keyPlan;
        this.commonTrap = commonTrap;
        this.movesSan = List.copyOf(movesSan);
        this.explanations = List.copyOf(explanations);
    }

    public String fullTitle() {
        return variation.isEmpty() ? name : name + ": " + variation;
    }

    public String getExplanation(int plyIndex) {
        if (plyIndex >= 0 && plyIndex < explanations.size()) {
            return explanations.get(plyIndex);
        }
        return "Develop smoothly, contest the center, and keep your king safe.";
    }

    /**
     * Generates an interactive teaching prompt BEFORE the student plays a move,
     * guiding their chess thinking without spoiling the exact square.
     */
    public String buildCoachPrompt(BoardState state, Move expected, int plyIndex) {
        Piece moving = state.getPiece(expected.from);
        String moveNum = "Step " + (plyIndex + 1) + " of " + movesSan.size() + " — Your Move (" + trainSide.displayName() + "): ";
        if (expected.isCastleKingside) {
            return moveNum + "Your king is still in the center while pieces are mobilizing. Secure your king and connect your rooks by castling kingside!";
        }
        if (expected.isCastleQueenside) {
            return moveNum + "Time to tuck your king safely on the queenside and bring your rook straight onto the central file!";
        }
        if (moving == null) return moveNum + "Find the principled opening move.";

        String targetPiece = pieceName(moving.type());
        String cue = sanitizeCue(getExplanation(plyIndex), movesSan.get(plyIndex), expected);

        if (expected.isCapture) {
            Piece cap = state.getPiece(expected.to);
            String capName = cap != null ? pieceName(cap.type()).toLowerCase(Locale.ROOT) : "piece";
            return moveNum + "There's tension on the board! Consider capturing the enemy " + capName
                    + " with your " + targetPiece.toLowerCase(Locale.ROOT) + ". Idea: " + cue;
        }
        if (moving.type() == PieceType.PAWN) {
            return moveNum + "Look for a key PAWN push to shape the center or prepare piece activity. Idea: " + cue;
        }
        return moveNum + "Think about developing or repositioning your " + targetPiece.toUpperCase(Locale.ROOT)
                + " to its most active square. Idea: " + cue;
    }

    /**
     * Analyzes a student's incorrect move and returns constructive, chess-specific coaching feedback.
     */
    public String diagnoseMistake(BoardState state, Move played, Move expected, int plyIndex) {
        Piece playedPiece = state.getPiece(played.from);
        Piece expectedPiece = state.getPiece(expected.from);
        BoardState afterPlayed = state.applyMove(played);

        StringBuilder fb = new StringBuilder();
        fb.append("Not quite — you played ").append(state.moveToSan(played)).append(". ");

        // Check if the played move hangs the moved piece immediately
        if (playedPiece != null && playedPiece.type() != PieceType.PAWN
                && afterPlayed.isSquareAttacked(played.to, playedPiece.color().opposite())
                && !afterPlayed.isSquareAttacked(played.to, playedPiece.color())) {
            fb.append("Watch out! That leaves your ")
                    .append(pieceName(playedPiece.type()).toLowerCase(Locale.ROOT))
                    .append(" undefended on ").append(BoardState.squareToAlgebraic(played.to)).append(". ");
        } else if (expected.isCastleKingside || expected.isCastleQueenside) {
            fb.append("In this variation, king safety is the top priority right now — look at castling! ");
        } else if (expected.isCapture && !played.isCapture) {
            fb.append("Don't ignore the central/tactical tension — there is an important capture to make right now. ");
        } else if (playedPiece != null && expectedPiece != null && playedPiece.type() != expectedPiece.type()) {
            fb.append("Good try, but instead of moving your ")
                    .append(pieceName(playedPiece.type()).toLowerCase(Locale.ROOT))
                    .append(", focus on your ")
                    .append(pieceName(expectedPiece.type()).toLowerCase(Locale.ROOT))
                    .append(". ");
        } else if (playedPiece != null && expectedPiece != null && played.from == expected.from) {
            fb.append("Right piece! You chose the right ")
                    .append(pieceName(playedPiece.type()).toLowerCase(Locale.ROOT))
                    .append(", just look for a more purposeful square for it. ");
        } else {
            fb.append("That's playable in some positions, but it steps outside the core plan of the ")
                    .append(fullTitle()).append(". ");
        }

        fb.append("Try again (or press 'Coach Hint' for a visual nudge).");
        return fb.toString();
    }

    private static String sanitizeCue(String rawNote, String san, Move expected) {
        if (rawNote == null || rawNote.isBlank()) {
            return "Fight for the center and coordinate your pieces.";
        }
        // Mask the exact SAN move or destination square if it appears verbatim in the explanation
        String cleaned = rawNote
                .replace(san, "the key move")
                .replace(BoardState.squareToAlgebraic(expected.to), "the target square");
        return cleaned;
    }

    private static String pieceName(PieceType pt) {
        return switch (pt) {
            case PAWN -> "Pawn";
            case KNIGHT -> "Knight";
            case BISHOP -> "Bishop";
            case ROOK -> "Rook";
            case QUEEN -> "Queen";
            case KING -> "King";
        };
    }
}
