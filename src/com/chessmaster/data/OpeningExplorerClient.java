package com.chessmaster.data;

import com.chessmaster.security.SecureHttpClient;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.*;

/**
 * Optional live client for Lichess Masters Opening Explorer API to enrich the Opening Studio
 * with real master-level move frequencies and Win/Draw/Loss bars.
 */
public final class OpeningExplorerClient {

    public static final class ExplorerMove {
        public final String san;
        public final String uci;
        public final int whiteWins;
        public final int draws;
        public final int blackWins;

        public ExplorerMove(String san, String uci, int whiteWins, int draws, int blackWins) {
            this.san = san;
            this.uci = uci;
            this.whiteWins = whiteWins;
            this.draws = draws;
            this.blackWins = blackWins;
        }

        public int totalGames() {
            return whiteWins + draws + blackWins;
        }
    }

    public static final class ExplorerResult {
        public final String openingName;
        public final String eco;
        public final List<ExplorerMove> moves;

        public ExplorerResult(String openingName, String eco, List<ExplorerMove> moves) {
            this.openingName = openingName;
            this.eco = eco;
            this.moves = moves;
        }
    }

    public ExplorerResult queryMasters(String fen) {
        try {
            String encoded = URLEncoder.encode(fen, StandardCharsets.UTF_8);
            String url = "https://explorer.lichess.ovh/masters?fen=" + encoded + "&moves=8";
            String body = SecureHttpClient.getJson(url, Duration.ofSeconds(6));
            if (body == null) return null;

            Map<String, Object> root = JsonParser.parseObject(body);
            String opName = "";
            String eco = "";
            Map<String, Object> opObj = JsonParser.asObject(root.get("opening"));
            if (opObj != null) {
                opName = JsonParser.asString(opObj.get("name"), "");
                eco = JsonParser.asString(opObj.get("eco"), "");
            }

            List<ExplorerMove> list = new ArrayList<>();
            List<Object> movesArr = JsonParser.asArray(root.get("moves"));
            if (movesArr != null) {
                for (Object item : movesArr) {
                    Map<String, Object> m = JsonParser.asObject(item);
                    if (m == null) continue;
                    String san = JsonParser.asString(m.get("san"), "");
                    String uci = JsonParser.asString(m.get("uci"), "");
                    int w = JsonParser.asInt(m.get("white"), 0);
                    int d = JsonParser.asInt(m.get("draws"), 0);
                    int b = JsonParser.asInt(m.get("black"), 0);
                    if (!san.isEmpty()) list.add(new ExplorerMove(san, uci, w, d, b));
                }
            }
            return new ExplorerResult(opName, eco, list);
        } catch (Exception e) {
            return null;
        }
    }
}
