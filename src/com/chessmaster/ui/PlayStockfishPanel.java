package com.chessmaster.ui;

import com.chessmaster.data.Opening;
import com.chessmaster.data.OpeningDatabase;
import com.chessmaster.data.UserProfile;
import com.chessmaster.engine.BotPersona;
import com.chessmaster.engine.StockfishEngine;
import com.chessmaster.model.*;
import com.chessmaster.model.Color;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.util.*;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

/**
 * Play vs. Stockfish Personas (separated every 100 Elo from 400 to 3200 + MAX) with:
 *  - Named human-like opponent personas, custom vector avatars, playstyle bios, and live chat reactions
 *  - Realistic clock & thinking-time simulation: fast opening book moves, deeper middlegame reflection
 *    while their clock genuinely ticks down, and accelerated time-scramble play under flag pressure!
 *  - Live opening detection, Eval Bar, Stockfish Hints, takebacks, and full move-history navigation.
 */
public final class PlayStockfishPanel extends JPanel {

    private static final class TimeControl {
        final String label;
        final int initialSeconds;
        final int incrementSeconds;

        TimeControl(String label, int initialSeconds, int incrementSeconds) {
            this.label = label;
            this.initialSeconds = initialSeconds;
            this.incrementSeconds = incrementSeconds;
        }

        @Override public String toString() { return label; }
    }

    private static final List<TimeControl> TIME_CONTROLS = List.of(
        new TimeControl("Bullet 1+0", 60, 0),
        new TimeControl("Blitz 3+2", 180, 2),
        new TimeControl("Blitz 5+0", 300, 0),
        new TimeControl("Rapid 10+0", 600, 0),
        new TimeControl("Rapid 15+10", 900, 10),
        new TimeControl("Unlimited (No Clock)", 0, 0)
    );

    private final StockfishEngine engine;
    private final SoundManager sound;
    private final UserProfile profile;
    private final Consumer<String> onOpenAnalysis;

    private final ChessBoardPanel boardPanel = new ChessBoardPanel();
    private final EvalBarPanel evalBar = new EvalBarPanel();

    // Game history
    private final List<BoardState> historyStates = new ArrayList<>();
    private final List<Move> historyMoves = new ArrayList<>();
    private final List<String> historySan = new ArrayList<>();
    private int viewPly = 0;

    private BotPersona activePersona = BotPersona.findByElo(1300);
    private Color humanColor = Color.WHITE;
    private GameStatus status = GameStatus.IN_PROGRESS;
    private volatile boolean engineThinking = false;
    private volatile int gameGeneration = 0;

    // Clocks
    private boolean timedGame = true;
    private long initialClockMs = 300_000L;
    private volatile long whiteMs = 300_000L;
    private volatile long blackMs = 300_000L;
    private int incrementMs = 0;
    private long lastTickMs = 0;
    private final javax.swing.Timer clockTimer;

    // Board player bars
    private final JLabel topAvatarLabel = new JLabel();
    private final JLabel topNameLabel = new JLabel("");
    private final JLabel topSubLabel = new JLabel("");
    private final JLabel topCapLabel = new JLabel("");
    private final JLabel topClockLabel = new JLabel("05:00");

    private final JLabel bottomAvatarLabel = new JLabel();
    private final JLabel bottomNameLabel = new JLabel("You");
    private final JLabel bottomSubLabel = new JLabel("Player");
    private final JLabel bottomCapLabel = new JLabel("");
    private final JLabel bottomClockLabel = new JLabel("05:00");

    // Sidebar Persona selector & preview
    private final JComboBox<BotPersona> personaCombo;
    private final JLabel previewAvatarLabel = new JLabel();
    private final JLabel previewTitleLabel = new JLabel();
    private final JLabel previewTierStyleLabel = new JLabel();
    private final JTextArea previewBioArea = new JTextArea(2, 24);

    private final JComboBox<String> sideCombo = new JComboBox<>(new String[]{"White", "Random", "Black"});
    private final JComboBox<TimeControl> timeCombo;
    private final JCheckBox humanClockThinkCheck = new JCheckBox("Human-Like Thinking & Clock Pressure", true);
    private final JCheckBox showEvalCheck = new JCheckBox("Show Live Evaluation Bar", true);
    private final JButton newGameBtn = Theme.makePrimaryButton("Start Match");

    private final JLabel openingDetectedLabel = new JLabel("Opening: Starting Position");
    private final JLabel statusBanner = new JLabel("Ready to play");
    private final DefaultTableModel moveTableModel;
    private final JTable moveTable;

    private String latestBotChat = "";

    private final ExecutorService worker = Executors.newSingleThreadExecutor(r -> {
        Thread t = new Thread(r, "PlayPersonaWorker");
        t.setDaemon(true);
        return t;
    });

    public PlayStockfishPanel(StockfishEngine engine, SoundManager sound, UserProfile profile,
                              Consumer<String> onOpenAnalysis) {
        this.engine = engine;
        this.sound = sound;
        this.profile = profile;
        this.onOpenAnalysis = onOpenAnalysis;

        setLayout(new BorderLayout(16, 0));
        setBackground(Theme.BG_MAIN);
        setBorder(new EmptyBorder(14, 18, 14, 18));

        personaCombo = new JComboBox<>(BotPersona.ALL_PERSONAS.toArray(new BotPersona[0]));
        personaCombo.setSelectedItem(activePersona);
        personaCombo.setRenderer(new PersonaComboRenderer());
        Theme.styleComboBox(personaCombo);

        timeCombo = new JComboBox<>(TIME_CONTROLS.toArray(new TimeControl[0]));
        timeCombo.setSelectedIndex(2); // Blitz 5+0 default so clock pacing shines right away!
        Theme.styleComboBox(timeCombo);
        Theme.styleComboBox(sideCombo);

        moveTableModel = new DefaultTableModel(new String[]{"#", "White", "Black"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        moveTable = new JTable(moveTableModel);

        add(buildBoardArea(), BorderLayout.CENTER);
        add(buildSidebar(), BorderLayout.EAST);

        boardPanel.setMoveListener(this::handleHumanMove);

        clockTimer = new javax.swing.Timer(100, e -> tickClock());
        updatePersonaPreview();
        startNewGame(BoardState.START_FEN);
    }

    public ChessBoardPanel getBoardPanel() {
        return boardPanel;
    }

    private JPanel buildBoardArea() {
        JPanel wrapper = new JPanel(new BorderLayout(10, 8));
        wrapper.setOpaque(false);

        JPanel topBar = buildPlayerBar(topAvatarLabel, topNameLabel, topSubLabel, topCapLabel, topClockLabel);
        JPanel bottomBar = buildPlayerBar(bottomAvatarLabel, bottomNameLabel, bottomSubLabel, bottomCapLabel, bottomClockLabel);

        JPanel centerBox = new JPanel(new BorderLayout(10, 0));
        centerBox.setOpaque(false);
        centerBox.add(evalBar, BorderLayout.WEST);
        centerBox.add(boardPanel, BorderLayout.CENTER);

        wrapper.add(topBar, BorderLayout.NORTH);
        wrapper.add(centerBox, BorderLayout.CENTER);
        wrapper.add(bottomBar, BorderLayout.SOUTH);
        return wrapper;
    }

    private JPanel buildPlayerBar(JLabel avatarLbl, JLabel nameLbl, JLabel subLbl, JLabel capLbl, JLabel clockLbl) {
        JPanel bar = Theme.makeCardPanel(new BorderLayout(12, 0));
        bar.setBorder(new EmptyBorder(7, 12, 7, 12));

        JPanel left = new JPanel(new BorderLayout(10, 0));
        left.setOpaque(false);
        left.add(avatarLbl, BorderLayout.WEST);

        JPanel textCol = new JPanel();
        textCol.setLayout(new BoxLayout(textCol, BoxLayout.Y_AXIS));
        textCol.setOpaque(false);

        JPanel nameRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        nameRow.setOpaque(false);
        nameLbl.setFont(Theme.FONT_HEADER);
        nameLbl.setForeground(Theme.TEXT_PRIMARY);
        capLbl.setFont(Theme.FONT_BODY);
        capLbl.setForeground(Theme.TEXT_SECONDARY);
        nameRow.add(nameLbl);
        nameRow.add(capLbl);

        subLbl.setFont(Theme.FONT_SMALL);
        subLbl.setForeground(Theme.TEXT_MUTED);
        subLbl.setBorder(new EmptyBorder(0, 8, 0, 0));

        textCol.add(nameRow);
        textCol.add(subLbl);
        left.add(textCol, BorderLayout.CENTER);

        clockLbl.setFont(Theme.FONT_CLOCK);
        clockLbl.setForeground(Theme.TEXT_PRIMARY);
        clockLbl.setOpaque(true);
        clockLbl.setBackground(Theme.BG_INPUT);
        clockLbl.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER, 1),
                new EmptyBorder(4, 12, 4, 12)));

        bar.add(left, BorderLayout.CENTER);
        bar.add(clockLbl, BorderLayout.EAST);
        return bar;
    }

    private JPanel buildSidebar() {
        JPanel side = new JPanel(new BorderLayout(0, 10));
        side.setOpaque(false);
        side.setPreferredSize(new Dimension(400, 650));

        // 1. Bot Persona & Match Setup Card
        JPanel setupCard = Theme.makeCardPanel(new GridBagLayout());
        setupCard.setBorder(new EmptyBorder(12, 14, 12, 14));
        GridBagConstraints gc = new GridBagConstraints();
        gc.fill = GridBagConstraints.HORIZONTAL;
        gc.weightx = 1.0;
        gc.gridx = 0;
        gc.insets = new Insets(3, 0, 3, 0);

        JPanel hdrRow = new JPanel(new BorderLayout());
        hdrRow.setOpaque(false);
        JLabel title = new JLabel("Choose Opponent (400–3200 / 100 Elo)");
        title.setFont(Theme.FONT_BODY_BOLD);
        title.setForeground(Theme.TEXT_PRIMARY);
        hdrRow.add(title, BorderLayout.WEST);
        gc.gridy = 0;
        setupCard.add(hdrRow, gc);

        // Stepper + Persona dropdown
        JPanel pickerRow = new JPanel(new BorderLayout(5, 0));
        pickerRow.setOpaque(false);
        JButton prev100 = Theme.makeSecondaryButton("-100");
        JButton next100 = Theme.makeSecondaryButton("+100");
        prev100.setBorder(new EmptyBorder(6, 8, 6, 8));
        next100.setBorder(new EmptyBorder(6, 8, 6, 8));
        prev100.addActionListener(e -> stepPersona(-1));
        next100.addActionListener(e -> stepPersona(1));
        personaCombo.addActionListener(e -> updatePersonaPreview());
        pickerRow.add(prev100, BorderLayout.WEST);
        pickerRow.add(personaCombo, BorderLayout.CENTER);
        pickerRow.add(next100, BorderLayout.EAST);
        gc.gridy = 1;
        setupCard.add(pickerRow, gc);

        // Persona Bio Preview Card
        JPanel bioCard = new JPanel(new BorderLayout(10, 4));
        bioCard.setBackground(Theme.BG_CARD);
        bioCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER, 1),
                new EmptyBorder(8, 10, 8, 10)));
        bioCard.add(previewAvatarLabel, BorderLayout.WEST);

        JPanel bioText = new JPanel();
        bioText.setLayout(new BoxLayout(bioText, BoxLayout.Y_AXIS));
        bioText.setOpaque(false);
        previewTitleLabel.setFont(Theme.FONT_BODY_BOLD);
        previewTitleLabel.setForeground(Theme.TEXT_PRIMARY);
        previewTierStyleLabel.setFont(Theme.FONT_SMALL_BOLD);
        previewTierStyleLabel.setForeground(Theme.ACCENT_AMBER);
        previewBioArea.setEditable(false);
        previewBioArea.setLineWrap(true);
        previewBioArea.setWrapStyleWord(true);
        previewBioArea.setOpaque(false);
        previewBioArea.setFont(Theme.FONT_SMALL);
        previewBioArea.setForeground(Theme.TEXT_SECONDARY);
        bioText.add(previewTitleLabel);
        bioText.add(previewTierStyleLabel);
        bioText.add(Box.createVerticalStrut(2));
        bioText.add(previewBioArea);
        bioCard.add(bioText, BorderLayout.CENTER);
        gc.gridy = 2;
        setupCard.add(bioCard, gc);

        JPanel twoCol = new JPanel(new GridLayout(1, 2, 8, 0));
        twoCol.setOpaque(false);
        twoCol.add(makeFieldRow("Play As", sideCombo));
        twoCol.add(makeFieldRow("Time Control", timeCombo));
        gc.gridy = 3;
        setupCard.add(twoCol, gc);

        humanClockThinkCheck.setOpaque(false);
        humanClockThinkCheck.setForeground(Theme.TEXT_PRIMARY);
        humanClockThinkCheck.setFont(Theme.FONT_SMALL);
        humanClockThinkCheck.setFocusable(false);
        humanClockThinkCheck.setToolTipText("Personas play openings fast, think longer in middlegames as their clock ticks, and speed up in time trouble.");
        gc.gridy = 4;
        setupCard.add(humanClockThinkCheck, gc);

        showEvalCheck.setOpaque(false);
        showEvalCheck.setForeground(Theme.TEXT_SECONDARY);
        showEvalCheck.setFont(Theme.FONT_SMALL);
        showEvalCheck.setFocusable(false);
        showEvalCheck.addActionListener(e -> evalBar.setVisible(showEvalCheck.isSelected()));
        gc.gridy = 5;
        setupCard.add(showEvalCheck, gc);

        newGameBtn.addActionListener(e -> startNewGame(BoardState.START_FEN));
        gc.gridy = 6;
        gc.insets = new Insets(5, 0, 2, 0);
        setupCard.add(newGameBtn, gc);

        // 2. Opening Detector + Status + Move Table
        JPanel midCard = Theme.makeCardPanel(new BorderLayout(0, 6));
        midCard.setBorder(new EmptyBorder(10, 12, 10, 12));

        JPanel bannerStack = new JPanel(new GridLayout(2, 1, 0, 4));
        bannerStack.setOpaque(false);
        openingDetectedLabel.setFont(Theme.FONT_SMALL_BOLD);
        openingDetectedLabel.setForeground(Theme.ACCENT_BLUE);
        openingDetectedLabel.setHorizontalAlignment(SwingConstants.CENTER);

        statusBanner.setFont(Theme.FONT_BODY_BOLD);
        statusBanner.setForeground(Theme.ACCENT_GREEN);
        statusBanner.setHorizontalAlignment(SwingConstants.CENTER);
        statusBanner.setOpaque(true);
        statusBanner.setBackground(Theme.BG_CARD);
        statusBanner.setBorder(new EmptyBorder(6, 10, 6, 10));
        bannerStack.add(openingDetectedLabel);
        bannerStack.add(statusBanner);
        midCard.add(bannerStack, BorderLayout.NORTH);

        styleMoveTable();
        JScrollPane tableScroll = new JScrollPane(moveTable);
        Theme.styleScrollPane(tableScroll);
        midCard.add(tableScroll, BorderLayout.CENTER);

        JPanel navBar = new JPanel(new GridLayout(1, 4, 6, 0));
        navBar.setOpaque(false);
        JButton bFirst = Theme.makeSecondaryButton("|<");
        JButton bPrev = Theme.makeSecondaryButton("<");
        JButton bNext = Theme.makeSecondaryButton(">");
        JButton bLast = Theme.makeSecondaryButton(">|");
        bFirst.addActionListener(e -> jumpToPly(0));
        bPrev.addActionListener(e -> jumpToPly(viewPly - 1));
        bNext.addActionListener(e -> jumpToPly(viewPly + 1));
        bLast.addActionListener(e -> jumpToPly(historyStates.size() - 1));
        navBar.add(bFirst); navBar.add(bPrev); navBar.add(bNext); navBar.add(bLast);
        midCard.add(navBar, BorderLayout.SOUTH);

        // 3. Action Buttons
        JPanel actionCard = Theme.makeCardPanel(new GridLayout(2, 3, 6, 6));
        actionCard.setBorder(new EmptyBorder(10, 10, 10, 10));
        JButton hintBtn = Theme.makeBlueButton("Hint");
        JButton undoBtn = Theme.makeSecondaryButton("Takeback");
        JButton flipBtn = Theme.makeSecondaryButton("Flip");
        JButton analyzeBtn = Theme.makeSecondaryButton("Analyze");
        JButton fenBtn = Theme.makeSecondaryButton("Copy FEN");
        JButton resignBtn = Theme.makeDangerButton("Resign");

        hintBtn.addActionListener(e -> requestHint());
        undoBtn.addActionListener(e -> performTakeback());
        flipBtn.addActionListener(e -> flipBoard());
        analyzeBtn.addActionListener(e -> {
            if (onOpenAnalysis != null && !historyStates.isEmpty()) {
                onOpenAnalysis.accept(historyStates.get(viewPly).toFen());
            }
        });
        fenBtn.addActionListener(e -> {
            if (!historyStates.isEmpty()) {
                Toolkit.getDefaultToolkit().getSystemClipboard().setContents(
                        new StringSelection(historyStates.get(viewPly).toFen()), null);
                statusBanner.setText("FEN copied to clipboard!");
            }
        });
        resignBtn.addActionListener(e -> resignGame());

        actionCard.add(hintBtn); actionCard.add(undoBtn); actionCard.add(flipBtn);
        actionCard.add(analyzeBtn); actionCard.add(fenBtn); actionCard.add(resignBtn);

        side.add(setupCard, BorderLayout.NORTH);
        side.add(midCard, BorderLayout.CENTER);
        side.add(actionCard, BorderLayout.SOUTH);
        return side;
    }

    private void stepPersona(int delta) {
        int idx = personaCombo.getSelectedIndex() + delta;
        if (idx >= 0 && idx < personaCombo.getItemCount()) {
            personaCombo.setSelectedIndex(idx);
        }
    }

    private void updatePersonaPreview() {
        BotPersona p = (BotPersona) personaCombo.getSelectedItem();
        if (p == null) return;
        previewAvatarLabel.setIcon(new ImageIcon(p.getAvatar(48)));
        previewTitleLabel.setText(p.displayName() + " — " + p.title);
        previewTierStyleLabel.setForeground(p.tier.badgeColor);
        previewTierStyleLabel.setText(p.tier.label + "  •  Style: " + p.style);
        previewBioArea.setText(p.bio);
        newGameBtn.setText("Play vs " + p.name + (p.fullStrength ? " (MAX)" : " (" + p.elo + ")"));
    }

    private JPanel makeFieldRow(String labelText, JComponent comp) {
        JPanel p = new JPanel(new BorderLayout(0, 3));
        p.setOpaque(false);
        JLabel l = new JLabel(labelText);
        l.setFont(Theme.FONT_SMALL_BOLD);
        l.setForeground(Theme.TEXT_SECONDARY);
        p.add(l, BorderLayout.NORTH);
        p.add(comp, BorderLayout.CENTER);
        return p;
    }

    private void styleMoveTable() {
        moveTable.setBackground(Theme.BG_SURFACE);
        moveTable.setForeground(Theme.TEXT_PRIMARY);
        moveTable.setFont(Theme.FONT_MONO);
        moveTable.setRowHeight(25);
        moveTable.setGridColor(Theme.BG_CARD);
        moveTable.setSelectionBackground(Theme.BG_ELEVATED);
        moveTable.setSelectionForeground(Theme.TEXT_PRIMARY);
        moveTable.getTableHeader().setBackground(Theme.BG_CARD);
        moveTable.getTableHeader().setForeground(Theme.TEXT_SECONDARY);
        moveTable.getTableHeader().setFont(Theme.FONT_SMALL_BOLD);
        moveTable.getColumnModel().getColumn(0).setMaxWidth(42);
        moveTable.setCellSelectionEnabled(true);

        DefaultTableCellRenderer centerNum = new DefaultTableCellRenderer();
        centerNum.setHorizontalAlignment(SwingConstants.CENTER);
        centerNum.setBackground(Theme.BG_CARD);
        centerNum.setForeground(Theme.TEXT_MUTED);
        moveTable.getColumnModel().getColumn(0).setCellRenderer(centerNum);

        moveTable.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                int row = moveTable.rowAtPoint(e.getPoint());
                int col = moveTable.columnAtPoint(e.getPoint());
                if (row >= 0 && (col == 1 || col == 2)) {
                    int ply = row * 2 + col;
                    if (ply < historyStates.size()) jumpToPly(ply);
                }
            }
        });
    }

    public void startNewGame(String startFen) {
        gameGeneration++;
        engineThinking = false;
        clockTimer.stop();
        engine.newGame();

        BotPersona selected = (BotPersona) personaCombo.getSelectedItem();
        if (selected != null) activePersona = selected;
        latestBotChat = "\"" + activePersona.greeting + "\"";

        String sideStr = (String) sideCombo.getSelectedItem();
        if ("Black".equals(sideStr)) humanColor = Color.BLACK;
        else if ("Random".equals(sideStr)) humanColor = new Random().nextBoolean() ? Color.WHITE : Color.BLACK;
        else humanColor = Color.WHITE;

        TimeControl tc = (TimeControl) timeCombo.getSelectedItem();
        timedGame = tc != null && tc.initialSeconds > 0;
        initialClockMs = timedGame ? tc.initialSeconds * 1000L : 0;
        whiteMs = initialClockMs;
        blackMs = initialClockMs;
        incrementMs = timedGame ? tc.incrementSeconds * 1000 : 0;
        lastTickMs = System.currentTimeMillis();

        historyStates.clear();
        historyMoves.clear();
        historySan.clear();
        BoardState initial = BoardState.fromFen(startFen);
        historyStates.add(initial);
        viewPly = 0;
        status = initial.getGameStatus();

        boolean flip = (humanColor == Color.BLACK);
        boardPanel.setFlipped(flip);
        evalBar.setFlipped(flip);
        evalBar.reset();

        openingDetectedLabel.setText(BoardState.START_FEN.equals(startFen)
                ? "Opening: Starting Position" : "Custom Position");
        rebuildMoveTable();
        updateBoardAndLabels(false);

        if (timedGame) clockTimer.start();

        if (!status.isGameOver() && initial.getSideToMove() != humanColor) {
            triggerPersonaMove();
        } else {
            refreshEvalAsync(initial, gameGeneration);
        }
    }

    private void handleHumanMove(Move move) {
        if (status.isGameOver() || engineThinking) return;
        if (viewPly != historyStates.size() - 1) {
            jumpToPly(historyStates.size() - 1);
            return;
        }
        BoardState current = historyStates.get(historyStates.size() - 1);
        if (current.getSideToMove() != humanColor) return;

        commitMove(move, false);

        if (!status.isGameOver()) {
            triggerPersonaMove();
        }
    }

    private void commitMove(Move move, boolean animate) {
        BoardState prev = historyStates.get(historyStates.size() - 1);
        String san = prev.moveToSan(move);
        BoardState next = prev.applyMove(move);

        if (timedGame) {
            if (prev.getSideToMove() == Color.WHITE) whiteMs += incrementMs;
            else blackMs += incrementMs;
            lastTickMs = System.currentTimeMillis();
        }

        historyMoves.add(move);
        historySan.add(san);
        historyStates.add(next);
        viewPly = historyStates.size() - 1;
        status = next.getGameStatus();

        Opening detected = OpeningDatabase.detectOpening(historySan);
        if (detected != null) {
            openingDetectedLabel.setText(detected.eco + " • " + detected.fullTitle());
        }

        if (next.isInCheck()) sound.playCheck();
        else if (move.isCastleKingside || move.isCastleQueenside) sound.playCastle();
        else if (move.isCapture) sound.playCapture();
        else sound.playMove();

        rebuildMoveTable();
        updateBoardAndLabels(animate);

        if (status.isGameOver()) {
            clockTimer.stop();
            profile.gamesPlayed++;
            boolean humanWon = (status == GameStatus.WHITE_WINS_CHECKMATE && humanColor == Color.WHITE)
                    || (status == GameStatus.BLACK_WINS_CHECKMATE && humanColor == Color.BLACK)
                    || (status == GameStatus.WHITE_WINS_TIMEOUT && humanColor == Color.WHITE)
                    || (status == GameStatus.BLACK_WINS_TIMEOUT && humanColor == Color.BLACK);
            if (humanWon) {
                profile.gamesWon++;
                latestBotChat = "\"Well played! You beat me fair and square!\"";
                sound.playSuccess();
            } else {
                latestBotChat = "\"Good game! Want a rematch?\"";
            }
            profile.save();
            updatePlayerBars();
        }

        refreshEvalAsync(next, gameGeneration);
    }

    private void triggerPersonaMove() {
        final int gen = gameGeneration;
        final BoardState pos = historyStates.get(historyStates.size() - 1);
        final BotPersona persona = activePersona;
        final int ply = historySan.size();
        final boolean inBook = OpeningDatabase.isKnownOpeningLine(historySan);
        final boolean humanPacing = humanClockThinkCheck.isSelected();
        final Color botColor = humanColor.opposite();
        final long botClockNow = (botColor == Color.WHITE) ? whiteMs : blackMs;

        final BotPersona.ThinkPlan plan = humanPacing
                ? persona.planMove(pos, ply, timedGame, botClockNow, initialClockMs, incrementMs, inBook)
                : new BotPersona.ThinkPlan(300, 260, persona.elo, "Fast Engine", null);

        engineThinking = true;
        boardPanel.setInteractive(false);
        if (plan.comment != null) {
            latestBotChat = "\"" + plan.comment + "\"";
        }
        statusBanner.setForeground(Theme.ACCENT_AMBER);
        statusBanner.setText(persona.name + " thinking (" + plan.phaseLabel + ")...");
        updatePlayerBars();

        worker.submit(() -> {
            long t0 = System.currentTimeMillis();
            String uci = engine.computeMove(pos, plan.effectiveElo, persona.fullStrength, plan.engineSearchMs);

            // Simulate realistic human contemplation time while the bot's clock genuinely runs down
            if (humanPacing) {
                long elapsed = System.currentTimeMillis() - t0;
                long remainingWait = plan.totalThinkMs - elapsed;
                while (remainingWait > 0 && gen == gameGeneration && !status.isGameOver()) {
                    // Never sleep past the bot's own remaining clock in a timed game unless flagging naturally
                    long slice = Math.min(60L, remainingWait);
                    try {
                        Thread.sleep(slice);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                    remainingWait -= slice;
                }
            }

            SwingUtilities.invokeLater(() -> {
                if (gen != gameGeneration || status.isGameOver()) {
                    engineThinking = false;
                    return;
                }
                engineThinking = false;
                if (uci != null) {
                    Move m = pos.parseUci(uci);
                    if (m != null) {
                        commitMove(m, true);
                    }
                }
                updateBoardAndLabels(false);
            });
        });
    }

    private void refreshEvalAsync(BoardState pos, int gen) {
        if (!showEvalCheck.isSelected()) return;
        worker.submit(() -> {
            if (gen != gameGeneration) return;
            StockfishEngine.EvalResult res = engine.analyzePosition(pos, 1, 180);
            SwingUtilities.invokeLater(() -> {
                if (gen == gameGeneration) {
                    evalBar.setEvaluation(res.centipawnsWhite, res.mateInWhite);
                }
            });
        });
    }

    private void requestHint() {
        if (status.isGameOver() || engineThinking) return;
        BoardState pos = historyStates.get(viewPly);
        int gen = gameGeneration;
        statusBanner.setText("Calculating Stockfish hint...");
        worker.submit(() -> {
            StockfishEngine.EvalResult res = engine.analyzePosition(pos, 1, 450);
            SwingUtilities.invokeLater(() -> {
                if (gen != gameGeneration || res.bestMoveUci == null) return;
                Move m = pos.parseUci(res.bestMoveUci);
                if (m != null) {
                    boardPanel.setHintArrow(m.from, m.to, new java.awt.Color(0x4C, 0xAF, 0x50, 215));
                    statusBanner.setForeground(Theme.ACCENT_BLUE);
                    statusBanner.setText("Stockfish recommends: " + pos.moveToSan(m) + " (" + res.formattedScore() + ")");
                }
            });
        });
    }

    private void performTakeback() {
        if (engineThinking || historyStates.size() <= 1) return;
        int removePlies = (historyStates.size() >= 3
                && historyStates.get(historyStates.size() - 1).getSideToMove() == humanColor) ? 2 : 1;
        for (int i = 0; i < removePlies && historyStates.size() > 1; i++) {
            historyStates.remove(historyStates.size() - 1);
            historyMoves.remove(historyMoves.size() - 1);
            historySan.remove(historySan.size() - 1);
        }
        viewPly = historyStates.size() - 1;
        status = historyStates.get(viewPly).getGameStatus();
        rebuildMoveTable();
        updateBoardAndLabels(false);
        refreshEvalAsync(historyStates.get(viewPly), gameGeneration);
    }

    private void resignGame() {
        if (status.isGameOver()) return;
        gameGeneration++;
        engineThinking = false;
        status = humanColor == Color.WHITE ? GameStatus.BLACK_WINS_RESIGNATION : GameStatus.WHITE_WINS_RESIGNATION;
        latestBotChat = "\"Good game! Ready for another round whenever you are.\"";
        clockTimer.stop();
        profile.gamesPlayed++;
        profile.save();
        updateBoardAndLabels(false);
    }

    public void flipBoard() {
        boolean f = !boardPanel.isFlipped();
        boardPanel.setFlipped(f);
        evalBar.setFlipped(f);
        updatePlayerBars();
    }

    private void jumpToPly(int ply) {
        if (ply < 0 || ply >= historyStates.size()) return;
        viewPly = ply;
        updateBoardAndLabels(false);
    }

    private void updateBoardAndLabels(boolean animate) {
        BoardState st = historyStates.get(viewPly);
        int lFrom = viewPly > 0 ? historyMoves.get(viewPly - 1).from : -1;
        int lTo = viewPly > 0 ? historyMoves.get(viewPly - 1).to : -1;

        boardPanel.setBoardState(st, lFrom, lTo, animate);
        boolean canPlay = !status.isGameOver() && !engineThinking && viewPly == historyStates.size() - 1
                && st.getSideToMove() == humanColor;
        boardPanel.setInteractive(canPlay);
        boardPanel.setAllowedMoveColor(humanColor);

        if (status.isGameOver()) {
            statusBanner.setForeground(Theme.ACCENT_AMBER);
            statusBanner.setText(status.description());
        } else if (viewPly != historyStates.size() - 1) {
            statusBanner.setForeground(Theme.ACCENT_BLUE);
            statusBanner.setText("Reviewing move " + viewPly + " / " + (historyStates.size() - 1));
        } else if (engineThinking) {
            statusBanner.setForeground(Theme.ACCENT_AMBER);
        } else {
            statusBanner.setForeground(Theme.ACCENT_GREEN);
            statusBanner.setText("Your turn (" + humanColor.displayName() + ")"
                    + (st.isInCheck() ? " — CHECK!" : ""));
        }

        updatePlayerBars();
    }

    private void updatePlayerBars() {
        BoardState st = historyStates.get(viewPly);
        Color bottomColor = boardPanel.isFlipped() ? Color.BLACK : Color.WHITE;
        Color topColor = bottomColor.opposite();

        ImageIcon botIcon = new ImageIcon(activePersona.getAvatar(38));
        ImageIcon humanIcon = new ImageIcon(PieceRenderer.getPieceImage(new Piece(humanColor, PieceType.KING), 38));

        boolean topIsBot = (topColor != humanColor);
        topAvatarLabel.setIcon(topIsBot ? botIcon : humanIcon);
        bottomAvatarLabel.setIcon(topIsBot ? humanIcon : botIcon);

        topNameLabel.setText(topIsBot ? activePersona.displayName() : "You (" + humanColor.displayName() + ")");
        bottomNameLabel.setText(topIsBot ? "You (" + humanColor.displayName() + ")" : activePersona.displayName());

        String botSub = latestBotChat.isEmpty() ? activePersona.title + " • " + activePersona.style : latestBotChat;
        String humanSub = "Games Won: " + profile.gamesWon + " / " + profile.gamesPlayed;
        topSubLabel.setText(topIsBot ? botSub : humanSub);
        bottomSubLabel.setText(topIsBot ? humanSub : botSub);

        int matWhite = st.materialBalanceWhite();
        int topAdv = topColor == Color.WHITE ? matWhite : -matWhite;
        int botAdv = bottomColor == Color.WHITE ? matWhite : -matWhite;

        topCapLabel.setText(formatCaptured(st.getCapturedPiecesOf(topColor.opposite()), topAdv));
        bottomCapLabel.setText(formatCaptured(st.getCapturedPiecesOf(bottomColor.opposite()), botAdv));

        long topMs = topColor == Color.WHITE ? whiteMs : blackMs;
        long botMs = bottomColor == Color.WHITE ? whiteMs : blackMs;
        topClockLabel.setText(timedGame ? formatClock(topMs) : "∞");
        bottomClockLabel.setText(timedGame ? formatClock(botMs) : "∞");

        Color active = st.getSideToMove();
        topClockLabel.setForeground(clockColor(!status.isGameOver() && active == topColor, timedGame ? topMs : 999_999));
        bottomClockLabel.setForeground(clockColor(!status.isGameOver() && active == bottomColor, timedGame ? botMs : 999_999));
    }

    private static java.awt.Color clockColor(boolean active, long ms) {
        if (!active) return Theme.TEXT_MUTED;
        if (ms < 15_000) return Theme.ACCENT_RED;
        if (ms < 35_000) return Theme.ACCENT_AMBER;
        return Theme.ACCENT_GREEN;
    }

    private static String formatCaptured(List<PieceType> caps, int adv) {
        StringBuilder sb = new StringBuilder();
        for (PieceType pt : caps) {
            sb.append(switch (pt) {
                case QUEEN -> "♛";
                case ROOK -> "♜";
                case BISHOP -> "♝";
                case KNIGHT -> "♞";
                case PAWN -> "♟";
                case KING -> "";
            });
        }
        if (adv > 0) sb.append(" +").append(adv);
        return sb.toString();
    }

    private void tickClock() {
        if (!timedGame || status.isGameOver()) return;
        long now = System.currentTimeMillis();
        long dt = now - lastTickMs;
        lastTickMs = now;
        BoardState latest = historyStates.get(historyStates.size() - 1);
        if (latest.getSideToMove() == Color.WHITE) {
            whiteMs = Math.max(0, whiteMs - dt);
            if (whiteMs == 0) {
                status = GameStatus.BLACK_WINS_TIMEOUT;
                clockTimer.stop();
                engineThinking = false;
                if (humanColor == Color.BLACK) {
                    latestBotChat = "\"Oh no, I flagged on time! Good game!\"";
                    sound.playSuccess();
                }
                updateBoardAndLabels(false);
                return;
            }
        } else {
            blackMs = Math.max(0, blackMs - dt);
            if (blackMs == 0) {
                status = GameStatus.WHITE_WINS_TIMEOUT;
                clockTimer.stop();
                engineThinking = false;
                if (humanColor == Color.WHITE) {
                    latestBotChat = "\"Oh no, I flagged on time! Good game!\"";
                    sound.playSuccess();
                }
                updateBoardAndLabels(false);
                return;
            }
        }
        updatePlayerBars();
    }

    private static String formatClock(long ms) {
        if (ms < 10_000 && ms > 0) {
            return String.format(Locale.US, "0:%04.1f", ms / 1000.0);
        }
        long totalSec = (ms + 999) / 1000;
        long m = totalSec / 60;
        long s = totalSec % 60;
        return String.format("%02d:%02d", m, s);
    }

    private void rebuildMoveTable() {
        moveTableModel.setRowCount(0);
        for (int i = 0; i < historySan.size(); i += 2) {
            String w = historySan.get(i);
            String b = (i + 1 < historySan.size()) ? historySan.get(i + 1) : "";
            moveTableModel.addRow(new Object[]{(i / 2 + 1) + ".", w, b});
        }
        if (moveTable.getRowCount() > 0) {
            moveTable.scrollRectToVisible(moveTable.getCellRect(moveTable.getRowCount() - 1, 0, true));
        }
    }

    private static final class PersonaComboRenderer extends JPanel implements ListCellRenderer<BotPersona> {
        private final JLabel iconLbl = new JLabel();
        private final JLabel textLbl = new JLabel();
        private final JLabel eloLbl = new JLabel();

        PersonaComboRenderer() {
            setLayout(new BorderLayout(8, 0));
            setBorder(new EmptyBorder(4, 6, 4, 6));
            textLbl.setFont(Theme.FONT_BODY_BOLD);
            eloLbl.setFont(Theme.FONT_MONO);
            add(iconLbl, BorderLayout.WEST);
            add(textLbl, BorderLayout.CENTER);
            add(eloLbl, BorderLayout.EAST);
        }

        @Override
        public Component getListCellRendererComponent(JList<? extends BotPersona> list, BotPersona val,
                                                      int index, boolean isSelected, boolean cellHasFocus) {
            setBackground(isSelected ? Theme.ACCENT_BLUE : Theme.BG_INPUT);
            if (val != null) {
                iconLbl.setIcon(new ImageIcon(val.getAvatar(24)));
                textLbl.setText(val.name + " — " + val.title);
                textLbl.setForeground(isSelected ? java.awt.Color.WHITE : Theme.TEXT_PRIMARY);
                eloLbl.setText(val.fullStrength ? "MAX" : String.valueOf(val.elo));
                eloLbl.setForeground(isSelected ? java.awt.Color.WHITE : val.tier.badgeColor);
            }
            return this;
        }
    }

    public void shutdown() {
        clockTimer.stop();
        worker.shutdownNow();
    }
}
