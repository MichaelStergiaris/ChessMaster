package com.chessmaster.ui;

import com.chessmaster.data.Opening;
import com.chessmaster.data.OpeningDatabase;
import com.chessmaster.data.OpeningExplorerClient;
import com.chessmaster.data.UserProfile;
import com.chessmaster.model.*;
import com.chessmaster.model.Color;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.tree.*;
import java.awt.*;
import java.util.*;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

/**
 * Interactive Opening Academy featuring:
 *  - Hierarchical Core Opening -> Variation tree browser (80+ variations across 20+ core opening families)
 *  - Guided Interactive Lesson Mode: actively teaches every move with strategic clues, mistake diagnosis,
 *    opponent threat explanations, progressive hints, and key plans/traps
 *  - Mastery Drill Mode: pure recall quiz awarding persistent mastery checkmarks
 *  - Free Explore Mode: step freely, auto-play, try sidelines, and inspect live Lichess Masters Win/Draw/Loss stats
 */
public final class OpeningsPanel extends JPanel {

    private enum Mode { LESSON, DRILL, EXPLORE }

    private static final class CoreGroupNode {
        final String coreName;
        final List<Opening> variations;
        CoreGroupNode(String coreName, List<Opening> variations) {
            this.coreName = coreName;
            this.variations = variations;
        }
        @Override public String toString() { return coreName; }
    }

    private final SoundManager sound;
    private final UserProfile profile;
    private final Consumer<String> onPlayFromFen;
    private final Consumer<String> onAnalyzeFen;
    private final OpeningExplorerClient explorerClient = new OpeningExplorerClient();

    private final ChessBoardPanel boardPanel = new ChessBoardPanel();

    // Left Tree Browser widgets
    private final JTextField searchField = new JTextField();
    private final JComboBox<String> categoryCombo;
    private final JComboBox<String> sideFilterCombo = new JComboBox<>(new String[]{"All Sides", "White Openings", "Black Defenses"});
    private final DefaultMutableTreeNode rootNode = new DefaultMutableTreeNode("Openings");
    private final DefaultTreeModel treeModel = new DefaultTreeModel(rootNode);
    private final JTree openingTree = new JTree(treeModel);
    private final JLabel libraryCountLabel = new JLabel();

    // Active opening & line state
    private Opening currentOpening;
    private final List<BoardState> lineStates = new ArrayList<>();
    private final List<Move> lineMoves = new ArrayList<>();
    private int currentPly = 0;

    // Lesson / Drill state
    private Mode mode = Mode.LESSON;
    private int mistakes = 0;
    private int playerMovesExpected = 0;
    private int playerMovesClean = 0;
    private boolean failedCurrentPly = false;
    private boolean sessionCompleted = false;
    private int hintStage = 0;
    private int sessionSeq = 0;
    private javax.swing.Timer autoPlayTimer;
    private int explorerSeq = 0;

    // Mode tabs & status
    private final JButton lessonTabBtn = Theme.makePrimaryButton("Guided Lesson");
    private final JButton drillTabBtn = Theme.makeSecondaryButton("Mastery Drill");
    private final JButton exploreTabBtn = Theme.makeSecondaryButton("Free Explore");
    private final JLabel statusBanner = new JLabel("Select an opening variation to begin your lesson");
    private final JProgressBar progressBar = new JProgressBar(0, 100);

    // Right Coach & Details widgets
    private final JLabel coreTitleLabel = new JLabel("");
    private final JLabel variationTitleLabel = new JLabel("");
    private final JLabel metaLabel = new JLabel("");
    private final JLabel coachBadgeLabel = new JLabel("INTERACTIVE COACH");
    private final JTextArea coachArea = new JTextArea(5, 24);
    private final JTextArea planTrapArea = new JTextArea(4, 24);
    private final JTextArea lineMovesArea = new JTextArea(2, 24);
    private final JPanel explorerContainer = new JPanel();

    // Bottom action buttons
    private final JButton hintBtn = Theme.makeBlueButton("Coach Hint");
    private final JButton showMoveBtn = Theme.makeSecondaryButton("Show Move");
    private final JButton prevBtn = Theme.makeSecondaryButton("< Prev");
    private final JButton nextBtn = Theme.makeSecondaryButton("Next >");
    private final JButton autoBtn = Theme.makeSecondaryButton("Auto-Play");

    private final ExecutorService explorerExec = Executors.newSingleThreadExecutor(r -> {
        Thread t = new Thread(r, "OpeningExplorerExec");
        t.setDaemon(true);
        return t;
    });

    public OpeningsPanel(SoundManager sound, UserProfile profile,
                         Consumer<String> onPlayFromFen, Consumer<String> onAnalyzeFen) {
        this.sound = sound;
        this.profile = profile;
        this.onPlayFromFen = onPlayFromFen;
        this.onAnalyzeFen = onAnalyzeFen;

        setLayout(new BorderLayout(14, 0));
        setBackground(Theme.BG_MAIN);
        setBorder(new EmptyBorder(14, 16, 14, 16));

        categoryCombo = new JComboBox<>(OpeningDatabase.getCategories().toArray(new String[0]));
        Theme.styleComboBox(categoryCombo);
        Theme.styleComboBox(sideFilterCombo);

        add(buildLibrarySidebar(), BorderLayout.WEST);
        add(buildCenterBoardArea(), BorderLayout.CENTER);
        add(buildCoachSidebar(), BorderLayout.EAST);

        boardPanel.setMoveListener(this::handleBoardMove);
        rebuildTree(false);
        selectFirstVariation();
    }

    public ChessBoardPanel getBoardPanel() {
        return boardPanel;
    }

    private JPanel buildLibrarySidebar() {
        JPanel card = Theme.makeCardPanel(new BorderLayout(0, 8));
        card.setPreferredSize(new Dimension(305, 650));
        card.setBorder(new EmptyBorder(12, 12, 12, 12));

        JPanel top = new JPanel(new GridBagLayout());
        top.setOpaque(false);
        GridBagConstraints gc = new GridBagConstraints();
        gc.fill = GridBagConstraints.HORIZONTAL;
        gc.weightx = 1.0;
        gc.gridx = 0;
        gc.insets = new Insets(2, 0, 4, 0);

        libraryCountLabel.setFont(Theme.FONT_HEADER);
        libraryCountLabel.setForeground(Theme.TEXT_PRIMARY);
        gc.gridy = 0;
        top.add(libraryCountLabel, gc);

        JLabel subHint = new JLabel("Grouped by Core Opening → Variation");
        subHint.setFont(Theme.FONT_SMALL);
        subHint.setForeground(Theme.TEXT_MUTED);
        gc.gridy = 1;
        top.add(subHint, gc);

        searchField.setBackground(Theme.BG_INPUT);
        searchField.setForeground(Theme.TEXT_PRIMARY);
        searchField.setCaretColor(Theme.TEXT_PRIMARY);
        searchField.setFont(Theme.FONT_BODY);
        searchField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER, 1),
                new EmptyBorder(6, 8, 6, 8)));
        searchField.setToolTipText("Search core opening, variation, or ECO code (e.g. Italian, Sicilian, D37)...");
        searchField.getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e) { rebuildTree(true); }
            @Override public void removeUpdate(DocumentEvent e) { rebuildTree(!searchField.getText().trim().isEmpty()); }
            @Override public void changedUpdate(DocumentEvent e) { rebuildTree(true); }
        });
        gc.gridy = 2;
        top.add(searchField, gc);

        categoryCombo.addActionListener(e -> rebuildTree(false));
        sideFilterCombo.addActionListener(e -> rebuildTree(false));
        gc.gridy = 3;
        top.add(categoryCombo, gc);
        gc.gridy = 4;
        top.add(sideFilterCombo, gc);

        openingTree.setRootVisible(false);
        openingTree.setShowsRootHandles(true);
        openingTree.setBackground(Theme.BG_SURFACE);
        openingTree.setRowHeight(32);
        openingTree.setToggleClickCount(1);
        openingTree.getSelectionModel().setSelectionMode(TreeSelectionModel.SINGLE_TREE_SELECTION);
        openingTree.setCellRenderer(new OpeningTreeRenderer());

        openingTree.addTreeSelectionListener(e -> {
            Object comp = openingTree.getLastSelectedPathComponent();
            if (!(comp instanceof DefaultMutableTreeNode node)) return;
            Object obj = node.getUserObject();
            if (obj instanceof Opening op) {
                selectOpening(op);
            } else if (obj instanceof CoreGroupNode) {
                TreePath path = new TreePath(node.getPath());
                if (!openingTree.isExpanded(path)) {
                    openingTree.expandPath(path);
                }
            }
        });

        JScrollPane sp = new JScrollPane(openingTree);
        Theme.styleScrollPane(sp);

        card.add(top, BorderLayout.NORTH);
        card.add(sp, BorderLayout.CENTER);
        return card;
    }

    private JPanel buildCenterBoardArea() {
        JPanel p = new JPanel(new BorderLayout(0, 8));
        p.setOpaque(false);

        JPanel topCard = Theme.makeCardPanel(new BorderLayout(8, 6));
        topCard.setBorder(new EmptyBorder(9, 14, 9, 14));

        JPanel modeRow = new JPanel(new BorderLayout(8, 0));
        modeRow.setOpaque(false);
        statusBanner.setFont(Theme.FONT_BODY_BOLD);
        statusBanner.setForeground(Theme.TEXT_PRIMARY);
        modeRow.add(statusBanner, BorderLayout.CENTER);

        JPanel modeBtns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        modeBtns.setOpaque(false);
        lessonTabBtn.addActionListener(e -> switchMode(Mode.LESSON));
        drillTabBtn.addActionListener(e -> switchMode(Mode.DRILL));
        exploreTabBtn.addActionListener(e -> switchMode(Mode.EXPLORE));
        modeBtns.add(lessonTabBtn);
        modeBtns.add(drillTabBtn);
        modeBtns.add(exploreTabBtn);
        modeRow.add(modeBtns, BorderLayout.EAST);

        progressBar.setStringPainted(true);
        progressBar.setForeground(Theme.ACCENT_GREEN);
        progressBar.setBackground(Theme.BG_INPUT);
        progressBar.setBorder(BorderFactory.createLineBorder(Theme.BORDER, 1));
        progressBar.setFont(Theme.FONT_SMALL_BOLD);
        progressBar.setPreferredSize(new Dimension(200, 18));

        topCard.add(modeRow, BorderLayout.NORTH);
        topCard.add(progressBar, BorderLayout.SOUTH);

        JPanel bottomBar = Theme.makeCardPanel(new FlowLayout(FlowLayout.CENTER, 7, 6));
        JButton restartBtn = Theme.makeSecondaryButton("Restart");
        JButton flipBtn = Theme.makeSecondaryButton("Flip");

        restartBtn.addActionListener(e -> {
            stopAutoPlay();
            if (mode == Mode.EXPLORE) goToPly(0, false);
            else startInteractiveSession();
        });
        hintBtn.addActionListener(e -> showCoachHint());
        showMoveBtn.addActionListener(e -> demonstrateCurrentMove());
        prevBtn.addActionListener(e -> { stopAutoPlay(); if (mode == Mode.EXPLORE) goToPly(currentPly - 1, false); });
        nextBtn.addActionListener(e -> { stopAutoPlay(); if (mode == Mode.EXPLORE) goToPly(currentPly + 1, true); });
        autoBtn.addActionListener(e -> toggleAutoPlay());
        flipBtn.addActionListener(e -> boardPanel.setFlipped(!boardPanel.isFlipped()));

        bottomBar.add(restartBtn);
        bottomBar.add(hintBtn);
        bottomBar.add(showMoveBtn);
        bottomBar.add(prevBtn);
        bottomBar.add(nextBtn);
        bottomBar.add(autoBtn);
        bottomBar.add(flipBtn);

        p.add(topCard, BorderLayout.NORTH);
        p.add(boardPanel, BorderLayout.CENTER);
        p.add(bottomBar, BorderLayout.SOUTH);
        return p;
    }

    private JPanel buildCoachSidebar() {
        JPanel side = new JPanel(new BorderLayout(0, 10));
        side.setOpaque(false);
        side.setPreferredSize(new Dimension(375, 650));

        // 1. Opening Header + Interactive Coach Dialogue
        JPanel topCard = Theme.makeCardPanel(new BorderLayout(0, 8));
        topCard.setBorder(new EmptyBorder(12, 14, 12, 14));

        JPanel hdr = new JPanel();
        hdr.setLayout(new BoxLayout(hdr, BoxLayout.Y_AXIS));
        hdr.setOpaque(false);
        coreTitleLabel.setFont(Theme.FONT_SMALL_BOLD);
        coreTitleLabel.setForeground(Theme.ACCENT_AMBER);
        variationTitleLabel.setFont(Theme.FONT_HEADER);
        variationTitleLabel.setForeground(Theme.TEXT_PRIMARY);
        metaLabel.setFont(Theme.FONT_SMALL);
        metaLabel.setForeground(Theme.TEXT_SECONDARY);
        hdr.add(coreTitleLabel);
        hdr.add(Box.createVerticalStrut(2));
        hdr.add(variationTitleLabel);
        hdr.add(Box.createVerticalStrut(3));
        hdr.add(metaLabel);

        // Prominent Coach Panel
        JPanel coachWrap = new JPanel(new BorderLayout(0, 4));
        coachWrap.setOpaque(false);
        coachBadgeLabel.setFont(Theme.FONT_SMALL_BOLD);
        coachBadgeLabel.setForeground(Theme.ACCENT_GREEN);
        styleReadOnlyArea(coachArea, Theme.FONT_BODY, Theme.TEXT_PRIMARY, Theme.BG_CARD);
        coachArea.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 4, 1, 1, Theme.ACCENT_GREEN),
                new EmptyBorder(8, 10, 8, 10)));
        JScrollPane coachScroll = new JScrollPane(coachArea);
        Theme.styleScrollPane(coachScroll);
        coachScroll.setBorder(null);
        coachScroll.setPreferredSize(new Dimension(340, 118));
        coachWrap.add(coachBadgeLabel, BorderLayout.NORTH);
        coachWrap.add(coachScroll, BorderLayout.CENTER);

        // Strategic Plan & Trap to Watch card
        styleReadOnlyArea(planTrapArea, Theme.FONT_SMALL, Theme.TEXT_SECONDARY, Theme.BG_INPUT);
        planTrapArea.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER, 1),
                new EmptyBorder(7, 9, 7, 9)));

        topCard.add(hdr, BorderLayout.NORTH);
        topCard.add(coachWrap, BorderLayout.CENTER);
        topCard.add(planTrapArea, BorderLayout.SOUTH);

        // 2. Played Sequence + Live Masters Explorer
        JPanel midCard = Theme.makeCardPanel(new BorderLayout(0, 8));
        midCard.setBorder(new EmptyBorder(10, 12, 10, 12));

        styleReadOnlyArea(lineMovesArea, Theme.FONT_MONO, Theme.TEXT_PRIMARY, Theme.BG_INPUT);
        lineMovesArea.setBorder(new EmptyBorder(6, 9, 6, 9));
        JScrollPane mvScroll = new JScrollPane(lineMovesArea);
        Theme.styleScrollPane(mvScroll);
        mvScroll.setPreferredSize(new Dimension(340, 66));

        JPanel expWrap = new JPanel(new BorderLayout(0, 4));
        expWrap.setOpaque(false);
        JLabel expTitle = new JLabel("Lichess Masters Continuations (Win / Draw / Loss)");
        expTitle.setFont(Theme.FONT_SMALL_BOLD);
        expTitle.setForeground(Theme.TEXT_SECONDARY);
        explorerContainer.setLayout(new BoxLayout(explorerContainer, BoxLayout.Y_AXIS));
        explorerContainer.setBackground(Theme.BG_SURFACE);
        JScrollPane expScroll = new JScrollPane(explorerContainer);
        Theme.styleScrollPane(expScroll);
        expWrap.add(expTitle, BorderLayout.NORTH);
        expWrap.add(expScroll, BorderLayout.CENTER);

        midCard.add(mvScroll, BorderLayout.NORTH);
        midCard.add(expWrap, BorderLayout.CENTER);

        // 3. Footer Practice Shortcuts
        JPanel footer = Theme.makeCardPanel(new GridLayout(1, 2, 8, 0));
        footer.setBorder(new EmptyBorder(10, 10, 10, 10));
        JButton playBtn = Theme.makePrimaryButton("Spar vs Bot Here");
        JButton analyzeBtn = Theme.makeSecondaryButton("Analyze Stockfish");
        playBtn.addActionListener(e -> {
            if (onPlayFromFen != null && !lineStates.isEmpty()) {
                onPlayFromFen.accept(lineStates.get(currentPly).toFen());
            }
        });
        analyzeBtn.addActionListener(e -> {
            if (onAnalyzeFen != null && !lineStates.isEmpty()) {
                onAnalyzeFen.accept(lineStates.get(currentPly).toFen());
            }
        });
        footer.add(playBtn);
        footer.add(analyzeBtn);

        side.add(topCard, BorderLayout.NORTH);
        side.add(midCard, BorderLayout.CENTER);
        side.add(footer, BorderLayout.SOUTH);
        return side;
    }

    private void styleReadOnlyArea(JTextArea area, Font font, java.awt.Color fg, java.awt.Color bg) {
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(font);
        area.setForeground(fg);
        area.setBackground(bg);
    }

    private void rebuildTree(boolean expandAll) {
        String query = searchField.getText().trim().toLowerCase(Locale.ROOT);
        String cat = (String) categoryCombo.getSelectedItem();
        String sideFilter = (String) sideFilterCombo.getSelectedItem();

        List<Opening> filtered = new ArrayList<>();
        for (Opening op : OpeningDatabase.getAll()) {
            if (cat != null && !cat.equals(OpeningDatabase.CAT_ALL) && !op.category.equals(cat)) continue;
            if ("White Openings".equals(sideFilter) && op.trainSide != Color.WHITE) continue;
            if ("Black Defenses".equals(sideFilter) && op.trainSide != Color.BLACK) continue;
            if (!query.isEmpty()) {
                String hay = (op.eco + " " + op.name + " " + op.variation + " " + op.summary).toLowerCase(Locale.ROOT);
                if (!hay.contains(query)) continue;
            }
            filtered.add(op);
        }

        LinkedHashMap<String, List<Opening>> grouped = OpeningDatabase.groupByCoreName(filtered);
        rootNode.removeAllChildren();
        for (Map.Entry<String, List<Opening>> entry : grouped.entrySet()) {
            DefaultMutableTreeNode groupNode = new DefaultMutableTreeNode(
                    new CoreGroupNode(entry.getKey(), entry.getValue()));
            for (Opening op : entry.getValue()) {
                groupNode.add(new DefaultMutableTreeNode(op));
            }
            rootNode.add(groupNode);
        }
        treeModel.reload();
        libraryCountLabel.setText("Opening Academy (" + grouped.size() + " Cores • " + filtered.size() + " Lines)");

        if (expandAll || grouped.size() <= 4) {
            for (int i = 0; i < rootNode.getChildCount(); i++) {
                DefaultMutableTreeNode child = (DefaultMutableTreeNode) rootNode.getChildAt(i);
                openingTree.expandPath(new TreePath(child.getPath()));
            }
        } else if (rootNode.getChildCount() > 0) {
            // Expand the first family by default so the hierarchy is immediately obvious
            DefaultMutableTreeNode first = (DefaultMutableTreeNode) rootNode.getChildAt(0);
            openingTree.expandPath(new TreePath(first.getPath()));
        }
    }

    private void selectFirstVariation() {
        if (rootNode.getChildCount() > 0) {
            DefaultMutableTreeNode group = (DefaultMutableTreeNode) rootNode.getChildAt(0);
            if (group.getChildCount() > 0) {
                DefaultMutableTreeNode leaf = (DefaultMutableTreeNode) group.getChildAt(0);
                TreePath path = new TreePath(leaf.getPath());
                openingTree.expandPath(new TreePath(group.getPath()));
                openingTree.setSelectionPath(path);
                if (leaf.getUserObject() instanceof Opening op) {
                    selectOpening(op);
                }
            }
        }
    }

    private void selectOpening(Opening op) {
        stopAutoPlay();
        this.currentOpening = op;
        lineStates.clear();
        lineMoves.clear();

        BoardState st = new BoardState();
        lineStates.add(st);
        for (String san : op.movesSan) {
            Move m = st.parseSan(san);
            if (m == null) break;
            lineMoves.add(m);
            st = st.applyMove(m);
            lineStates.add(st);
        }

        coreTitleLabel.setText(op.name.toUpperCase(Locale.ROOT) + "  •  " + op.eco + "  •  " + op.category);
        variationTitleLabel.setText(op.variation);
        refreshMetaLabel();

        planTrapArea.setText("CORE PLAN: " + op.keyPlan + "\nWATCH OUT: " + op.commonTrap);
        boardPanel.setFlipped(op.trainSide == Color.BLACK);

        if (mode == Mode.EXPLORE) {
            goToPly(0, false);
        } else {
            startInteractiveSession();
        }
    }

    private void refreshMetaLabel() {
        if (currentOpening == null) return;
        boolean mastered = profile.masteredOpenings.contains(currentOpening.id);
        metaLabel.setText("Train as: " + currentOpening.trainSide.displayName()
                + "  •  " + currentOpening.difficulty
                + "  •  " + currentOpening.movesSan.size() + " plies"
                + (mastered ? "  •  ✓ MASTERED" : ""));
    }

    private void switchMode(Mode newMode) {
        stopAutoPlay();
        this.mode = newMode;
        updateModeButtons();
        if (currentOpening == null) return;
        if (mode == Mode.EXPLORE) {
            goToPly(currentPly, false);
        } else {
            startInteractiveSession();
        }
    }

    private void updateModeButtons() {
        lessonTabBtn.setForeground(mode == Mode.LESSON ? java.awt.Color.WHITE : Theme.TEXT_SECONDARY);
        drillTabBtn.setForeground(mode == Mode.DRILL ? java.awt.Color.WHITE : Theme.TEXT_SECONDARY);
        exploreTabBtn.setForeground(mode == Mode.EXPLORE ? java.awt.Color.WHITE : Theme.TEXT_SECONDARY);

        boolean explore = (mode == Mode.EXPLORE);
        prevBtn.setEnabled(explore);
        nextBtn.setEnabled(explore);
        autoBtn.setEnabled(explore);
        showMoveBtn.setEnabled(!explore);
    }

    private void startInteractiveSession() {
        if (currentOpening == null) return;
        sessionSeq++;
        mistakes = 0;
        playerMovesExpected = 0;
        playerMovesClean = 0;
        failedCurrentPly = false;
        sessionCompleted = false;
        hintStage = 0;
        currentPly = 0;

        boardPanel.setFlipped(currentOpening.trainSide == Color.BLACK);
        boardPanel.setBoardState(lineStates.get(0), -1, -1, false);
        boardPanel.setAllowedMoveColor(currentOpening.trainSide);
        updateModeButtons();
        updateProgressAndMoves();
        fetchMastersExplorer(lineStates.get(0).toFen());

        advanceInteractiveTurn();
    }

    private void advanceInteractiveTurn() {
        if (currentOpening == null || mode == Mode.EXPLORE) return;

        if (currentPly >= lineMoves.size()) {
            finishInteractiveSession();
            return;
        }

        BoardState st = lineStates.get(currentPly);
        if (st.getSideToMove() != currentOpening.trainSide) {
            // Opponent plays the book response with explanation!
            boardPanel.setInteractive(false);
            statusBanner.setForeground(Theme.TEXT_SECONDARY);
            statusBanner.setText("Opponent playing book reply (" + currentOpening.movesSan.get(currentPly) + ")...");

            final int seqSnap = sessionSeq;
            final int plySnap = currentPly;
            javax.swing.Timer t = new javax.swing.Timer(mode == Mode.LESSON ? 650 : 420, e -> {
                if (seqSnap != sessionSeq || currentPly != plySnap || currentPly >= lineMoves.size()) return;
                Move oppMove = lineMoves.get(currentPly);
                String oppSan = currentOpening.movesSan.get(currentPly);
                String oppReason = currentOpening.getExplanation(currentPly);
                currentPly++;
                boardPanel.setBoardState(lineStates.get(currentPly), oppMove.from, oppMove.to, true);
                if (lineStates.get(currentPly).isInCheck()) sound.playCheck();
                else if (oppMove.isCapture) sound.playCapture();
                else sound.playMove();
                updateProgressAndMoves();
                fetchMastersExplorer(lineStates.get(currentPly).toFen());

                if (currentPly < lineMoves.size()) {
                    promptStudentForMove("Opponent played " + oppSan + " (" + oppReason + ")\n\n");
                } else {
                    finishInteractiveSession();
                }
            });
            t.setRepeats(false);
            t.start();
        } else {
            promptStudentForMove(currentPly == 0 ? currentOpening.summary + "\n\n" : "");
        }
    }

    private void promptStudentForMove(String prefixContext) {
        if (currentPly >= lineMoves.size()) {
            finishInteractiveSession();
            return;
        }
        failedCurrentPly = false;
        hintStage = 0;
        boardPanel.setInteractive(true);
        BoardState st = lineStates.get(currentPly);
        Move expected = lineMoves.get(currentPly);

        if (mode == Mode.LESSON) {
            coachBadgeLabel.setForeground(Theme.ACCENT_GREEN);
            coachBadgeLabel.setText("GUIDED LESSON — YOUR TURN (" + currentOpening.trainSide.displayName().toUpperCase(Locale.ROOT) + ")");
            coachArea.setText(prefixContext + currentOpening.buildCoachPrompt(st, expected, currentPly));
            statusBanner.setForeground(Theme.ACCENT_GREEN);
            statusBanner.setText("Lesson Step " + (currentPly + 1) + "/" + lineMoves.size() + " — Find " + currentOpening.trainSide.displayName() + "'s key move!");
        } else {
            coachBadgeLabel.setForeground(Theme.ACCENT_BLUE);
            coachBadgeLabel.setText("MASTERY DRILL — RECALL FROM MEMORY");
            coachArea.setText(prefixContext + "Play " + currentOpening.trainSide.displayName()
                    + "'s exact repertoire move from memory! (Zero hints = Mastered ✓)");
            statusBanner.setForeground(Theme.ACCENT_BLUE);
            statusBanner.setText("Drill Step " + (currentPly + 1) + "/" + lineMoves.size() + " — Your move!");
        }
    }

    private void handleBoardMove(Move move) {
        if (currentOpening == null) return;
        if (mode == Mode.EXPLORE) {
            if (currentPly < lineMoves.size() && move.equals(lineMoves.get(currentPly))) {
                goToPly(currentPly + 1, false);
            } else {
                BoardState cur = lineStates.get(currentPly);
                String san = cur.moveToSan(move);
                BoardState next = cur.applyMove(move);
                boardPanel.setBoardState(next, move.from, move.to, false);
                sound.playMove();
                coachBadgeLabel.setText("EXPLORING SIDELINE");
                coachArea.setText("You tried sideline " + san + ". Use '< Prev' or 'Next >' to return to the "
                        + currentOpening.fullTitle() + " main line.");
                fetchMastersExplorer(next.toFen());
            }
            return;
        }

        if (sessionCompleted || currentPly >= lineMoves.size()) return;
        BoardState st = lineStates.get(currentPly);
        Move expected = lineMoves.get(currentPly);

        if (move.equals(expected)) {
            playerMovesExpected++;
            if (!failedCurrentPly) playerMovesClean++;

            String san = currentOpening.movesSan.get(currentPly);
            String note = currentOpening.getExplanation(currentPly);
            currentPly++;
            boardPanel.setBoardState(lineStates.get(currentPly), move.from, move.to, false);
            if (lineStates.get(currentPly).isInCheck()) sound.playCheck();
            else if (move.isCapture) sound.playCapture();
            else sound.playMove();

            coachBadgeLabel.setForeground(Theme.ACCENT_GREEN);
            coachBadgeLabel.setText("EXCELLENT! (" + san + ")");
            coachArea.setText("Spot on! " + san + " — " + note);
            updateProgressAndMoves();
            fetchMastersExplorer(lineStates.get(currentPly).toFen());

            advanceInteractiveTurn();
        } else {
            mistakes++;
            failedCurrentPly = true;
            sound.playError();
            boardPanel.flashErrorSquare(move.to);

            coachBadgeLabel.setForeground(Theme.ACCENT_RED);
            coachBadgeLabel.setText("COACH FEEDBACK — TRY AGAIN");
            coachArea.setText(currentOpening.diagnoseMistake(st, move, expected, currentPly));
            statusBanner.setForeground(Theme.ACCENT_RED);
            statusBanner.setText("Not the repertoire move — read the coach tip and try again!");
        }
    }

    private void showCoachHint() {
        if (currentOpening == null || currentPly >= lineMoves.size()) return;
        Move m = lineMoves.get(currentPly);
        BoardState st = lineStates.get(currentPly);
        if (mode != Mode.EXPLORE) failedCurrentPly = true;
        hintStage++;

        if (hintStage == 1) {
            boardPanel.setHintSquare(m.from);
            coachBadgeLabel.setForeground(Theme.ACCENT_BLUE);
            coachBadgeLabel.setText("COACH HINT (1/2) — PIECE HIGHLIGHT");
            coachArea.setText("Focus on the highlighted piece on " + BoardState.squareToAlgebraic(m.from)
                    + "! Remember the plan: " + currentOpening.keyPlan
                    + "\n(Click 'Coach Hint' once more to see the exact arrow.)");
        } else {
            boardPanel.setHintArrow(m.from, m.to, new java.awt.Color(0x38, 0x93, 0xE8, 225));
            coachBadgeLabel.setForeground(Theme.ACCENT_BLUE);
            coachBadgeLabel.setText("COACH HINT (2/2) — RECOMMENDED MOVE");
            coachArea.setText("Play " + currentOpening.movesSan.get(currentPly) + ": "
                    + currentOpening.getExplanation(currentPly));
        }
    }

    private void demonstrateCurrentMove() {
        if (currentOpening == null || mode == Mode.EXPLORE || sessionCompleted || currentPly >= lineMoves.size()) return;
        Move m = lineMoves.get(currentPly);
        String san = currentOpening.movesSan.get(currentPly);
        String note = currentOpening.getExplanation(currentPly);
        failedCurrentPly = true;
        mistakes++;
        playerMovesExpected++;
        currentPly++;

        boardPanel.setBoardState(lineStates.get(currentPly), m.from, m.to, true);
        sound.playMove();
        coachBadgeLabel.setForeground(Theme.ACCENT_AMBER);
        coachBadgeLabel.setText("DEMONSTRATED MOVE: " + san);
        coachArea.setText("Here is the move: " + san + " — " + note);
        updateProgressAndMoves();
        advanceInteractiveTurn();
    }

    private void finishInteractiveSession() {
        sessionCompleted = true;
        boardPanel.setInteractive(false);
        sound.playSuccess();

        int pct = playerMovesExpected == 0 ? 100 : (int) Math.round(100.0 * playerMovesClean / playerMovesExpected);
        if (mistakes == 0) {
            profile.markOpeningMastered(currentOpening.id);
            refreshMetaLabel();
            openingTree.repaint();
        }

        statusBanner.setForeground(Theme.ACCENT_GREEN);
        if (mode == Mode.LESSON) {
            statusBanner.setText("Lesson Complete! (" + pct + "% first-try accuracy)");
            coachBadgeLabel.setForeground(Theme.ACCENT_GREEN);
            coachBadgeLabel.setText("LESSON MASTERED — KEY TAKEAWAY");
            coachArea.setText("Great job completing " + currentOpening.fullTitle() + " (" + pct + "% accuracy)!\n"
                    + "Remember the middlegame goal: " + currentOpening.keyPlan
                    + "\nNext step: Switch to 'Mastery Drill' to test recall, or click 'Spar vs Bot Here'!");
        } else {
            statusBanner.setText(mistakes == 0
                    ? "Mastery Drill Cleared — 100% Perfect! ✓"
                    : "Drill Complete (" + pct + "% accuracy, " + mistakes + " mistake" + (mistakes == 1 ? "" : "s") + ")");
            coachBadgeLabel.setForeground(Theme.ACCENT_GREEN);
            coachBadgeLabel.setText(mistakes == 0 ? "VARIATION MASTERED ✓" : "DRILL SUMMARY");
            coachArea.setText(mistakes == 0
                    ? "Flawless recall! You earned the Mastered ✓ badge for " + currentOpening.fullTitle() + "!"
                    : "Good practice! Try 'Restart' for a clean 0-mistake run to unlock the Mastered ✓ badge.");
        }
        updateProgressAndMoves();
    }

    private void goToPly(int ply, boolean animate) {
        if (lineStates.isEmpty()) return;
        currentPly = Math.max(0, Math.min(lineStates.size() - 1, ply));
        BoardState st = lineStates.get(currentPly);
        int lf = currentPly > 0 ? lineMoves.get(currentPly - 1).from : -1;
        int lt = currentPly > 0 ? lineMoves.get(currentPly - 1).to : -1;

        boardPanel.setInteractive(true);
        boardPanel.setAllowedMoveColor(null);
        boardPanel.setBoardState(st, lf, lt, animate);
        if (animate && currentPly > 0) sound.playMove();

        if (currentPly < lineMoves.size()) {
            Move nextBook = lineMoves.get(currentPly);
            boardPanel.setHintArrow(nextBook.from, nextBook.to, new java.awt.Color(0x4C, 0xAF, 0x50, 165));
        }

        statusBanner.setForeground(Theme.TEXT_PRIMARY);
        statusBanner.setText("Explore: " + currentOpening.fullTitle() + " (" + currentPly + "/" + lineMoves.size() + ")");
        coachBadgeLabel.setForeground(Theme.ACCENT_BLUE);
        coachBadgeLabel.setText(currentPly == 0 ? "OPENING OVERVIEW"
                : "MOVE " + ((currentPly + 1) / 2) + (currentPly % 2 == 1 ? ". " : "... ")
                + currentOpening.movesSan.get(currentPly - 1));
        coachArea.setText(currentPly == 0
                ? currentOpening.summary
                : currentOpening.getExplanation(currentPly - 1));

        updateProgressAndMoves();
        fetchMastersExplorer(st.toFen());
    }

    private void toggleAutoPlay() {
        if (autoPlayTimer != null && autoPlayTimer.isRunning()) {
            stopAutoPlay();
            return;
        }
        if (mode != Mode.EXPLORE) switchMode(Mode.EXPLORE);
        if (currentPly >= lineStates.size() - 1) goToPly(0, false);
        autoPlayTimer = new javax.swing.Timer(1200, e -> {
            if (currentPly < lineStates.size() - 1) {
                goToPly(currentPly + 1, true);
            } else {
                stopAutoPlay();
            }
        });
        autoPlayTimer.start();
    }

    private void stopAutoPlay() {
        if (autoPlayTimer != null) autoPlayTimer.stop();
    }

    private void updateProgressAndMoves() {
        if (currentOpening == null) return;
        int total = Math.max(1, lineMoves.size());
        int pct = (int) Math.round(100.0 * currentPly / total);
        progressBar.setValue(pct);
        progressBar.setString(currentPly + " / " + lineMoves.size() + " moves (" + pct + "%)");

        StringBuilder sb = new StringBuilder();
        int limit = (mode == Mode.EXPLORE) ? currentOpening.movesSan.size() : currentPly;
        for (int i = 0; i < limit; i++) {
            if (i % 2 == 0) sb.append((i / 2 + 1)).append(". ");
            if (mode == Mode.EXPLORE && i == currentPly - 1) {
                sb.append("[").append(currentOpening.movesSan.get(i)).append("] ");
            } else {
                sb.append(currentOpening.movesSan.get(i)).append(" ");
            }
        }
        if (limit == 0) sb.append("Moves played in your lesson will appear here...");
        lineMovesArea.setText(sb.toString().trim());
    }

    private void fetchMastersExplorer(String fen) {
        final int seq = ++explorerSeq;
        explorerContainer.removeAll();
        JLabel loading = new JLabel("  Loading master games...");
        loading.setFont(Theme.FONT_SMALL);
        loading.setForeground(Theme.TEXT_MUTED);
        explorerContainer.add(loading);
        explorerContainer.revalidate();
        explorerContainer.repaint();

        explorerExec.submit(() -> {
            OpeningExplorerClient.ExplorerResult res = explorerClient.queryMasters(fen);
            SwingUtilities.invokeLater(() -> {
                if (seq != explorerSeq) return;
                explorerContainer.removeAll();
                if (res == null || res.moves.isEmpty()) {
                    JLabel empty = new JLabel("  No further master games recorded here.");
                    empty.setFont(Theme.FONT_SMALL);
                    empty.setForeground(Theme.TEXT_MUTED);
                    explorerContainer.add(empty);
                } else {
                    for (OpeningExplorerClient.ExplorerMove em : res.moves) {
                        explorerContainer.add(buildExplorerRow(em));
                    }
                }
                explorerContainer.revalidate();
                explorerContainer.repaint();
            });
        });
    }

    private JPanel buildExplorerRow(OpeningExplorerClient.ExplorerMove em) {
        JPanel row = new JPanel(new BorderLayout(8, 0));
        row.setBackground(Theme.BG_SURFACE);
        row.setBorder(new EmptyBorder(3, 6, 3, 6));
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));

        JLabel moveLbl = new JLabel(em.san);
        moveLbl.setFont(Theme.FONT_MONO);
        moveLbl.setForeground(Theme.TEXT_PRIMARY);
        moveLbl.setPreferredSize(new Dimension(54, 20));

        JLabel countLbl = new JLabel(String.format("%,d", em.totalGames()));
        countLbl.setFont(Theme.FONT_SMALL);
        countLbl.setForeground(Theme.TEXT_MUTED);
        countLbl.setPreferredSize(new Dimension(56, 20));

        JPanel wdlBar = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                int total = Math.max(1, em.totalGames());
                int w = getWidth(), h = getHeight();
                int wPx = (int) Math.round(w * (em.whiteWins / (double) total));
                int dPx = (int) Math.round(w * (em.draws / (double) total));
                int bPx = Math.max(0, w - wPx - dPx);
                g.setColor(new java.awt.Color(0xE8, 0xE6, 0xDF));
                g.fillRect(0, 2, wPx, h - 4);
                g.setColor(new java.awt.Color(0x88, 0x85, 0x7E));
                g.fillRect(wPx, 2, dPx, h - 4);
                g.setColor(new java.awt.Color(0x36, 0x34, 0x31));
                g.fillRect(wPx + dPx, 2, bPx, h - 4);
            }
        };
        wdlBar.setOpaque(false);
        wdlBar.setPreferredSize(new Dimension(130, 18));

        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        left.setOpaque(false);
        left.add(moveLbl);
        left.add(countLbl);

        row.add(left, BorderLayout.WEST);
        row.add(wdlBar, BorderLayout.CENTER);
        return row;
    }

    private final class OpeningTreeRenderer extends JPanel implements TreeCellRenderer {
        private final JLabel leftLbl = new JLabel();
        private final JLabel titleLbl = new JLabel();
        private final JLabel rightLbl = new JLabel();

        OpeningTreeRenderer() {
            setLayout(new BorderLayout(6, 0));
            setBorder(new EmptyBorder(4, 6, 4, 6));
            add(leftLbl, BorderLayout.WEST);
            add(titleLbl, BorderLayout.CENTER);
            add(rightLbl, BorderLayout.EAST);
        }

        @Override
        public Component getTreeCellRendererComponent(JTree tree, Object value, boolean sel,
                                                      boolean expanded, boolean leaf, int row, boolean hasFocus) {
            DefaultMutableTreeNode node = (DefaultMutableTreeNode) value;
            Object obj = node.getUserObject();

            if (obj instanceof CoreGroupNode group) {
                setBackground(sel ? Theme.BG_ELEVATED : Theme.BG_CARD);
                setOpaque(true);
                int masteredCount = 0;
                for (Opening op : group.variations) {
                    if (profile.masteredOpenings.contains(op.id)) masteredCount++;
                }
                leftLbl.setText(expanded ? "▾" : "▸");
                leftLbl.setFont(Theme.FONT_BODY_BOLD);
                leftLbl.setForeground(Theme.ACCENT_AMBER);

                titleLbl.setText(group.coreName);
                titleLbl.setFont(Theme.FONT_BODY_BOLD);
                titleLbl.setForeground(Theme.TEXT_PRIMARY);

                rightLbl.setText(masteredCount > 0
                        ? masteredCount + "/" + group.variations.size() + " ✓"
                        : group.variations.size() + " vars");
                rightLbl.setFont(Theme.FONT_SMALL_BOLD);
                rightLbl.setForeground(masteredCount == group.variations.size() ? Theme.ACCENT_GREEN : Theme.TEXT_MUTED);
            } else if (obj instanceof Opening op) {
                setBackground(sel ? Theme.ACCENT_BLUE : Theme.BG_SURFACE);
                setOpaque(true);
                leftLbl.setText(op.eco);
                leftLbl.setFont(new Font("Consolas", Font.BOLD, 11));
                leftLbl.setForeground(sel ? java.awt.Color.WHITE : Theme.ACCENT_AMBER);

                titleLbl.setText(op.variation);
                titleLbl.setFont(Theme.FONT_SMALL_BOLD);
                titleLbl.setForeground(sel ? java.awt.Color.WHITE : Theme.TEXT_PRIMARY);

                boolean mastered = profile.masteredOpenings.contains(op.id);
                String sideTag = op.trainSide == Color.WHITE ? "W" : "B";
                rightLbl.setText(mastered ? sideTag + " ✓" : sideTag);
                rightLbl.setFont(Theme.FONT_SMALL_BOLD);
                rightLbl.setForeground(sel ? java.awt.Color.WHITE : (mastered ? Theme.ACCENT_GREEN : Theme.TEXT_MUTED));
            } else {
                setOpaque(false);
                leftLbl.setText("");
                titleLbl.setText(String.valueOf(obj));
                rightLbl.setText("");
            }
            return this;
        }
    }

    public void shutdown() {
        stopAutoPlay();
        explorerExec.shutdownNow();
    }
}
