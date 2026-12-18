package com.chessmaster.security;

import javax.net.ssl.SSLParameters;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Locale;
import java.util.Set;

/**
 * Hardened HTTPS-only HTTP client for store & security compliance:
 *  - Enforces HTTPS scheme only (blocks plain HTTP and HTTPS->HTTP downgrade redirects)
 *  - Enforces strict host allowlist (lichess.org, explorer.lichess.ovh, api.chess.com)
 *  - Enforces modern TLS protocols (TLSv1.3 / TLSv1.2)
 *  - Caps response body size (512 KB) to prevent memory exhaustion
 *  - Respects user's global online-services privacy toggle (zero network traffic when disabled)
 *  - Sends zero personal identifiers, device IDs, or telemetry
 */
public final class SecureHttpClient {

    public static final Set<String> ALLOWED_HOSTS = Set.of(
            "lichess.org",
            "explorer.lichess.ovh",
            "api.chess.com"
    );

    private static final int MAX_RESPONSE_BYTES = 512 * 1024; // 512 KB safety cap
    private static final String USER_AGENT = "ChessMaster/1.1 (Privacy-First Desktop Chess Trainer)";

    private static volatile boolean onlineEnabled = true;
    private static volatile HttpClient sharedClient;

    private SecureHttpClient() {}

    public static void setOnlineEnabled(boolean enabled) {
        onlineEnabled = enabled;
    }

    public static boolean isOnlineEnabled() {
        return onlineEnabled;
    }

    /**
     * Validates that a URI uses HTTPS and targets an explicitly allowlisted host.
     */
    public static boolean isAllowedUri(URI uri) {
        if (uri == null) return false;
        String scheme = uri.getScheme();
        String host = uri.getHost();
        if (scheme == null || host == null) return false;
        if (!scheme.equalsIgnoreCase("https")) return false;
        return ALLOWED_HOSTS.contains(host.toLowerCase(Locale.ROOT));
    }

    private static HttpClient getClient() {
        if (sharedClient == null) {
            synchronized (SecureHttpClient.class) {
                if (sharedClient == null) {
                    try {
                        SSLParameters sslParams = new SSLParameters();
                        sslParams.setProtocols(new String[]{"TLSv1.3", "TLSv1.2"});
                        sslParams.setEndpointIdentificationAlgorithm("HTTPS");

                        sharedClient = HttpClient.newBuilder()
                                .connectTimeout(Duration.ofSeconds(7))
                                .followRedirects(HttpClient.Redirect.NEVER)
                                .sslParameters(sslParams)
                                .build();
                    } catch (Throwable ignored) {
                        return null;
                    }
                }
            }
        }
        return sharedClient;
    }

    /**
     * Performs a hardened HTTPS GET request to an allowlisted endpoint, returning UTF-8 body or null on failure/offline.
     */
    public static String getJson(String url, Duration timeout) {
        if (!onlineEnabled) return null;
        URI uri;
        try {
            uri = URI.create(url);
        } catch (Exception e) {
            return null;
        }
        if (!isAllowedUri(uri)) {
            throw new SecurityException("Blocked non-allowlisted or non-HTTPS URL: " + url);
        }

        HttpClient client = getClient();
        if (client == null) return null;

        try {
            HttpRequest req = HttpRequest.newBuilder(uri)
                    .timeout(timeout)
                    .header("Accept", "application/json")
                    .header("User-Agent", USER_AGENT)
                    .GET()
                    .build();

            HttpResponse<InputStream> resp = client.send(req, HttpResponse.BodyHandlers.ofInputStream());
            if (resp.statusCode() != 200) {
                try (InputStream ignored = resp.body()) { /* close cleanly */ }
                return null;
            }

            try (InputStream in = resp.body()) {
                ByteArrayOutputStream baos = new ByteArrayOutputStream(4096);
                byte[] buf = new byte[4096];
                int total = 0;
                int n;
                while ((n = in.read(buf)) != -1) {
                    total += n;
                    if (total > MAX_RESPONSE_BYTES) {
                        return null; // Reject oversized payload
                    }
                    baos.write(buf, 0, n);
                }
                return baos.toString(StandardCharsets.UTF_8);
            }
        } catch (Exception e) {
            return null;
        }
    }
}
