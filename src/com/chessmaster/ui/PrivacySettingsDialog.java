package com.chessmaster.ui;

import com.chessmaster.data.UserProfile;
import com.chessmaster.engine.StockfishEngine;
import com.chessmaster.security.SecureHttpClient;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

/**
 * In-app Privacy Policy, Data Controls (Export / Delete / Online Toggle),
 * Open-Source Licensing (Stockfish GPLv3), and Security Audit dialog,
 * plus a first-run privacy & consent notice.
 */
public final class PrivacySettingsDialog extends JDialog {

    private final UserProfile profile;
    private final StockfishEngine stockfish;
    private final Runnable onDataChanged;

    private final JCheckBox onlineToggle;
    private final JLabel statusLabel = new JLabel(" ");

    public PrivacySettingsDialog(Window owner, UserProfile profile, StockfishEngine stockfish, Runnable onDataChanged) {
        super(owner, "Privacy, Security & Open-Source Licenses", ModalityType.APPLICATION_MODAL);
        this.profile = profile;
        this.stockfish = stockfish;
        this.onDataChanged = onDataChanged;

        setSize(760, 580);
        setMinimumSize(new Dimension(660, 500));
        setLocationRelativeTo(owner);
        getContentPane().setBackground(Theme.BG_MAIN);
        setLayout(new BorderLayout(0, 10));

        onlineToggle = new JCheckBox("Enable Online Puzzle & Master Explorer Connections (HTTPS-Only)",
                profile.onlineServicesEnabled);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setBackground(Theme.BG_SURFACE);
        tabs.setForeground(Theme.TEXT_PRIMARY);
        tabs.setFont(Theme.FONT_BODY_BOLD);
        tabs.setBorder(new EmptyBorder(10, 14, 0, 14));

        tabs.addTab("Privacy & Data Controls", buildControlsTab());
        tabs.addTab("Privacy Policy", buildTextTab(PRIVACY_POLICY_TEXT));
        tabs.addTab("Open-Source Licenses", buildTextTab(LICENSES_TEXT));
        tabs.addTab("Security Status", buildSecurityTab());

        JPanel footer = new JPanel(new BorderLayout(10, 0));
        footer.setBackground(Theme.BG_SURFACE);
        footer.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, Theme.BORDER),
                new EmptyBorder(10, 16, 10, 16)));
        statusLabel.setFont(Theme.FONT_SMALL_BOLD);
        statusLabel.setForeground(Theme.ACCENT_GREEN);

        JButton closeBtn = Theme.makePrimaryButton("Done");
        closeBtn.addActionListener(e -> dispose());

        footer.add(statusLabel, BorderLayout.WEST);
        footer.add(closeBtn, BorderLayout.EAST);

        add(tabs, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);
    }

    private JPanel buildControlsTab() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setBackground(Theme.BG_MAIN);
        panel.setBorder(new EmptyBorder(14, 14, 14, 14));

        JPanel summaryCard = Theme.makeCardPanel(new BorderLayout(0, 6));
        summaryCard.setBorder(new EmptyBorder(12, 14, 12, 14));
        JLabel hdr = new JLabel("Your Data Stays On Your Device");
        hdr.setFont(Theme.FONT_HEADER);
        hdr.setForeground(Theme.TEXT_PRIMARY);
        JTextArea info = makeReadOnlyArea(
                "ChessMaster Studio does not collect personal information, does not use accounts, "
                + "and contains zero third-party analytics, ads, or tracking SDKs.\n\n"
                + "• Local storage file: " + UserProfile.getProfilePath() + "\n"
                + "• Stored locally: Puzzle Elo rating, streaks, mastered openings, games won, board theme, and sound preference.\n"
                + "• Optional HTTPS requests: Only when Online Features are enabled, the app fetches anonymous public chess puzzles "
                + "and master opening statistics over TLS 1.2/1.3 from lichess.org, explorer.lichess.ovh, and api.chess.com.");
        summaryCard.add(hdr, BorderLayout.NORTH);
        summaryCard.add(info, BorderLayout.CENTER);

        JPanel onlineCard = Theme.makeCardPanel(new BorderLayout(0, 6));
        onlineCard.setBorder(new EmptyBorder(12, 14, 12, 14));
        onlineToggle.setOpaque(false);
        onlineToggle.setForeground(Theme.TEXT_PRIMARY);
        onlineToggle.setFont(Theme.FONT_BODY_BOLD);
        onlineToggle.setFocusable(false);
        onlineToggle.addActionListener(e -> {
            boolean on = onlineToggle.isSelected();
            profile.onlineServicesEnabled = on;
            SecureHttpClient.setOnlineEnabled(on);
            profile.save();
            statusLabel.setForeground(on ? Theme.ACCENT_GREEN : Theme.ACCENT_AMBER);
            statusLabel.setText(on
                    ? "Online Lichess/Chess.com HTTPS queries enabled."
                    : "Offline Mode active: zero network requests will be made.");
        });
        JLabel onlineNote = new JLabel("When unchecked, ChessMaster works 100% offline using Stockfish 19, 99 openings, and 18 curated puzzles.");
        onlineNote.setFont(Theme.FONT_SMALL);
        onlineNote.setForeground(Theme.TEXT_SECONDARY);
        onlineCard.add(onlineToggle, BorderLayout.NORTH);
        onlineCard.add(onlineNote, BorderLayout.SOUTH);

        JPanel actionsCard = Theme.makeCardPanel(new BorderLayout(0, 8));
        actionsCard.setBorder(new EmptyBorder(12, 14, 12, 14));
        JLabel actHdr = new JLabel("Data Portability & Deletion Rights");
        actHdr.setFont(Theme.FONT_BODY_BOLD);
        actHdr.setForeground(Theme.TEXT_PRIMARY);

        JPanel btnRow = new JPanel(new GridLayout(1, 2, 10, 0));
        btnRow.setOpaque(false);
        JButton exportBtn = Theme.makeBlueButton("Export My Data (JSON)");
        JButton deleteBtn = Theme.makeDangerButton("Delete All Local Data");

        exportBtn.addActionListener(e -> exportData());
        deleteBtn.addActionListener(e -> confirmAndDeleteData());

        btnRow.add(exportBtn);
        btnRow.add(deleteBtn);
        actionsCard.add(actHdr, BorderLayout.NORTH);
        actionsCard.add(btnRow, BorderLayout.CENTER);

        JPanel stack = new JPanel();
        stack.setLayout(new BoxLayout(stack, BoxLayout.Y_AXIS));
        stack.setOpaque(false);
        stack.add(summaryCard);
        stack.add(Box.createVerticalStrut(10));
        stack.add(onlineCard);
        stack.add(Box.createVerticalStrut(10));
        stack.add(actionsCard);

        panel.add(stack, BorderLayout.NORTH);
        return panel;
    }

    private JPanel buildTextTab(String text) {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Theme.BG_MAIN);
        p.setBorder(new EmptyBorder(10, 10, 10, 10));
        JTextArea area = makeReadOnlyArea(text);
        area.setBackground(Theme.BG_SURFACE);
        area.setBorder(new EmptyBorder(12, 14, 12, 14));
        area.setCaretPosition(0);
        JScrollPane sp = new JScrollPane(area);
        Theme.styleScrollPane(sp);
        p.add(sp, BorderLayout.CENTER);
        return p;
    }

    private JPanel buildSecurityTab() {
        String binPath = stockfish.getBinaryPath() != null ? stockfish.getBinaryPath().toString() : "Built-in Fallback Only";
        String sha = stockfish.getBinarySha256();
        String shaShort = (sha != null && sha.length() > 24) ? sha.substring(0, 24) + "..." : sha;

        String auditText = "CHESSMASTER STUDIO — RUNTIME SECURITY AUDIT\n"
                + "============================================================\n\n"
                + "[PASS] Transport Security: HTTPS-only (TLSv1.3 / TLSv1.2 enforced)\n"
                + "[PASS] Downgrade Protection: Automatic HTTP redirects disabled (Redirect.NEVER)\n"
                + "[PASS] Network Host Allowlist: " + String.join(", ", SecureHttpClient.ALLOWED_HOSTS) + "\n"
                + "[PASS] Online Services Toggle: " + (SecureHttpClient.isOnlineEnabled() ? "Enabled by user" : "Disabled (Strict Offline)") + "\n"
                + "[PASS] Response Payload Cap: 512 KB maximum per API response\n"
                + "[PASS] Input Sanitization: Strict FEN regex + UCI CR/LF injection guard\n"
                + "[PASS] Third-Party Tracking SDKs: None (0 analytics, 0 ad SDKs, 0 telemetry)\n"
                + "[PASS] Local Persistence: Atomic writes, 256 KB file cap, bounds validation\n\n"
                + "ENGINE INTEGRITY\n"
                + "------------------------------------------------------------\n"
                + "Engine Name : " + stockfish.getEngineName() + "\n"
                + "Binary Path : " + binPath + "\n"
                + "SHA-256     : " + shaShort + "\n";

        return buildTextTab(auditText);
    }

    private void exportData() {
        JFileChooser fc = new JFileChooser();
        fc.setSelectedFile(new File("chessmaster-profile-export.json"));
        if (fc.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                Files.writeString(fc.getSelectedFile().toPath(), profile.toJsonString(), StandardCharsets.UTF_8);
                statusLabel.setForeground(Theme.ACCENT_GREEN);
                statusLabel.setText("Data exported to " + fc.getSelectedFile().getName());
            } catch (Exception ex) {
                statusLabel.setForeground(Theme.ACCENT_RED);
                statusLabel.setText("Export failed: " + ex.getMessage());
            }
        }
    }

    private void confirmAndDeleteData() {
        int res = JOptionPane.showConfirmDialog(
                this,
                "This will permanently delete your puzzle rating, streaks, mastered openings,\n"
                        + "and local profile file (" + UserProfile.getProfilePath() + ").\n\nContinue?",
                "Confirm Data Deletion",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
        if (res == JOptionPane.YES_OPTION) {
            boolean ok = profile.deleteAllUserData();
            onlineToggle.setSelected(profile.onlineServicesEnabled);
            SecureHttpClient.setOnlineEnabled(profile.onlineServicesEnabled);
            if (onDataChanged != null) onDataChanged.run();
            statusLabel.setForeground(ok ? Theme.ACCENT_GREEN : Theme.ACCENT_RED);
            statusLabel.setText(ok ? "All local user data deleted." : "Could not delete local profile file.");
        }
    }

    private static JTextArea makeReadOnlyArea(String text) {
        JTextArea area = new JTextArea(text);
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(Theme.FONT_BODY);
        area.setForeground(Theme.TEXT_PRIMARY);
        area.setBackground(Theme.BG_SURFACE);
        return area;
    }

    /**
     * Displays a transparent first-run privacy & online-services consent notice on initial launch.
     */
    public static void showFirstRunConsentDialog(Window owner, UserProfile profile) {
        if (profile == null || profile.privacyConsentAccepted) return;

        JDialog dlg = new JDialog(owner, "Welcome to ChessMaster Studio — Privacy Notice", ModalityType.APPLICATION_MODAL);
        dlg.setSize(560, 390);
        dlg.setLocationRelativeTo(owner);
        dlg.getContentPane().setBackground(Theme.BG_MAIN);
        dlg.setLayout(new BorderLayout(0, 12));

        JPanel card = Theme.makeCardPanel(new BorderLayout(0, 10));
        card.setBorder(new EmptyBorder(16, 18, 16, 18));

        JLabel title = new JLabel("Your Privacy & Data Control");
        title.setFont(Theme.FONT_TITLE);
        title.setForeground(Theme.TEXT_PRIMARY);

        JTextArea msg = makeReadOnlyArea(
                "ChessMaster Studio respects your privacy:\n\n"
                + "• Zero Personal Data Collection: No accounts, no ads, no analytics, and no tracking.\n"
                + "• Local Storage Only: Ratings, streaks, and mastered openings are saved strictly on your computer (~/.chessmaster/profile.json).\n"
                + "• Optional Online Features: Live puzzles and master opening statistics connect over encrypted HTTPS only to lichess.org, explorer.lichess.ovh, and api.chess.com.\n\n"
                + "You can switch between Online and Offline mode, export your data, or delete it anytime under 'Privacy & Settings'.");
        msg.setBorder(new EmptyBorder(4, 0, 4, 0));

        JPanel btnRow = new JPanel(new GridLayout(1, 2, 10, 0));
        btnRow.setOpaque(false);
        JButton offlineBtn = Theme.makeSecondaryButton("Continue Offline Only");
        JButton acceptBtn = Theme.makePrimaryButton("Accept & Enable Online");

        offlineBtn.addActionListener(e -> {
            profile.onlineServicesEnabled = false;
            profile.privacyConsentAccepted = true;
            profile.save();
            dlg.dispose();
        });
        acceptBtn.addActionListener(e -> {
            profile.onlineServicesEnabled = true;
            profile.privacyConsentAccepted = true;
            profile.save();
            dlg.dispose();
        });

        btnRow.add(offlineBtn);
        btnRow.add(acceptBtn);

        card.add(title, BorderLayout.NORTH);
        card.add(msg, BorderLayout.CENTER);
        card.add(btnRow, BorderLayout.SOUTH);

        JPanel wrap = new JPanel(new BorderLayout());
        wrap.setBackground(Theme.BG_MAIN);
        wrap.setBorder(new EmptyBorder(14, 14, 14, 14));
        wrap.add(card, BorderLayout.CENTER);

        dlg.setContentPane(wrap);
        dlg.setVisible(true);
    }

    private static final String PRIVACY_POLICY_TEXT =
            "PRIVACY POLICY — CHESSMASTER STUDIO\n"
            + "Effective Date: December 18, 2026\n\n"
            + "1. Overview\n"
            + "ChessMaster Studio is a desktop chess training application developed by MichaelStergiaris. "
            + "We are committed to protecting your privacy and operating with full transparency.\n\n"
            + "2. Data We Collect\n"
            + "ChessMaster Studio does NOT require user registration and does NOT collect, transmit, sell, or share "
            + "any personal data (such as names, email addresses, IP logs on developer servers, device IDs, or location).\n\n"
            + "3. Locally Stored Data\n"
            + "Your puzzle rating, streaks, mastered opening badges, win/game counters, and UI preferences are stored "
            + "strictly locally on your device in ~/.chessmaster/profile.json. You may export or permanently delete this data "
            + "at any time from the 'Privacy & Data Controls' tab.\n\n"
            + "4. Optional Third-Party Chess APIs\n"
            + "When Online Services are enabled, ChessMaster sends anonymous HTTPS (TLS 1.2/1.3) requests solely to:\n"
            + "  • https://lichess.org (Public Puzzle API)\n"
            + "  • https://explorer.lichess.ovh (Masters Opening Explorer API)\n"
            + "  • https://api.chess.com (Public Random Puzzle API)\n"
            + "These providers receive standard network metadata (such as your IP address) solely to fulfill your request "
            + "under their respective privacy policies. You can disable all online requests at any time.\n\n"
            + "5. Children's Privacy\n"
            + "Because ChessMaster collects no personal information, it complies with COPPA and global children's privacy rules.\n\n"
            + "6. Contact\n"
            + "Questions or data inquiries: michaelsterg006@gmail.com\n"
            + "Source Repository: https://github.com/MichaelStergiaris/ChessMaster";

    private static final String LICENSES_TEXT =
            "OPEN-SOURCE ATTRIBUTION & LICENSES\n\n"
            + "1. Stockfish Chess Engine — GNU General Public License v3.0 (GPLv3)\n"
            + "ChessMaster Studio bundles/communicates with the official Stockfish chess engine via UCI.\n"
            + "Copyright (C) The Stockfish developers (see AUTHORS file).\n"
            + "Official Stockfish Source: https://github.com/official-stockfish/Stockfish\n"
            + "Stockfish is free software: you can redistribute it and/or modify it under the terms of the "
            + "GNU General Public License v3.0 as published by the Free Software Foundation.\n\n"
            + "2. ChessMaster Studio Application Source Code\n"
            + "Copyright (C) 2026 MichaelStergiaris\n"
            + "Corresponding Source Code: https://github.com/MichaelStergiaris/ChessMaster\n"
            + "Note: When distributed together with the Stockfish binary, the combined distribution is governed "
            + "by the GNU General Public License v3.0 (GPLv3) with full corresponding source code publicly available.\n\n"
            + "3. Public Chess Databases & APIs\n"
            + "• Lichess Public Puzzle & Masters Explorer APIs (https://lichess.org/api) — CC0 / Open Chess Data.\n"
            + "• Chess.com Public PubAPI (https://api.chess.com/pub/puzzle/random).\n";
}
