# Security Policy — ChessMaster Studio

## Built-In Security Controls

ChessMaster Studio implements defense-in-depth protections designed for safe desktop and app-store distribution:

1. **Strict Transport Security (`SecureHttpClient.java`)**
   - **HTTPS-Only:** Plain `http://` URLs are rejected (`SecurityException`).
   - **Modern TLS:** Enforces `TLSv1.3` and `TLSv1.2` with HTTPS hostname verification (`EndpointIdentificationAlgorithm = "HTTPS"`).
   - **Anti-Downgrade Redirect Protection:** `HttpClient.Redirect.NEVER` prevents silent redirects to unverified hosts or HTTP downgrade attacks.
   - **Domain Allowlist:** Network requests are strictly restricted to `lichess.org`, `explorer.lichess.ovh`, and `api.chess.com`.
   - **Payload Size Cap:** API responses exceeding 512 KB are rejected before buffering.
   - **Offline Kill-Switch:** Disabling Online Services in **Privacy & Info** stops all outbound HTTP calls at the client boundary.

2. **UCI Command Injection & Input Sanitization (`InputValidator.java`)**
   - All user-supplied FEN strings are validated against length limits (`<= 128`), allowed character sets, rank/field structure, and zero control characters (`< 0x20` or `0x7F`) before parsing or sending to Stockfish.
   - All commands written to Stockfish stdin pass through `InputValidator.sanitizeUciLine(...)` to block CR/LF newline injection.

3. **Engine & Persistence Integrity**
   - Stockfish binary paths are canonicalized via `Path.toRealPath()` and verified as regular executable files; SHA-256 digests are surfaced in the in-app **Security Status** audit tab.
   - Local profile data (`~/.chessmaster/profile.json`) uses atomic temp-file replacement, a 256 KB read cap, and strict numeric bounds clamping.

## Reporting a Vulnerability
If you discover a security vulnerability, please report it responsibly to **michaelsterg006@gmail.com** with reproduction steps rather than opening a public issue containing exploit details.
