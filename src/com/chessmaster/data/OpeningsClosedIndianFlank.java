package com.chessmaster.data;

import com.chessmaster.model.Color;
import java.util.*;

/**
 * Closed Games & Queen's Gambit, Indian Defenses (1.d4 Nf6), and Flank Openings
 * grouped cleanly by Core Opening -> Variation.
 */
final class OpeningsClosedIndianFlank {

    private static final String CLOSED = OpeningDatabase.CAT_CLOSED;
    private static final String INDIAN = OpeningDatabase.CAT_INDIAN;
    private static final String FLANK = OpeningDatabase.CAT_FLANK;

    private static Opening o(String id, String eco, String core, String var, String cat,
                             Color side, String diff, String pop, String summary,
                             String plan, String trap, String[] moves, String[] notes) {
        return new Opening(id, eco, core, var, cat, side, diff, pop, summary, plan, trap,
                Arrays.asList(moves), Arrays.asList(notes));
    }

    static List<Opening> build() {
        List<Opening> list = new ArrayList<>();

        // ==================== QUEEN'S GAMBIT (7 variations) ====================
        list.add(o("qg-declined-classical", "D37", "Queen's Gambit", "Declined — Classical Orthodox", CLOSED,
            Color.WHITE, "Beginner", "Very High",
            "One of chess's oldest pillars! White pressures d5 with c4, pins f6 with Bg5, and plays for central space and a queenside minority attack.",
            "Keep tension on d5, develop Rc1 and Bd3, and only recapture on c4 cleanly while dominating the c-file.",
            "Watch out for the Elephant Trap (...Nxd5! after cxd5 exd5 Nxd5?)—always defend your d4 knight/bishop!",
            new String[]{"d4","d5","c4","e6","Nc3","Nf6","Bg5","Be7","e3","O-O","Nf3","Nbd7","Rc1","c6","Bd3","dxc4","Bxc4"},
            new String[]{
                "Claims central space.", "Symmetrical reply.", "The Queen's Gambit! Challenges d5 from the flank.",
                "Declines solidly.", "Pressures d5 and controls e4.", "Guards d5.", "Pins f6 to pressure d5.",
                "Breaks the pin calmly.", "Supports d4 and opens the f1 bishop.", "Black castles.",
                "Develops smoothly.", "Prepares ...c6 and ...dxc4.", "Places rook on the future open c-file.",
                "Bolsters d5.", "Targets h7.", "Waits for Bd3 before taking to gain a tempo.", "Recaptures cleanly!"
            }));

        list.add(o("qg-declined-exchange", "D35", "Queen's Gambit", "Declined — Exchange Variation", CLOSED,
            Color.WHITE, "Intermediate", "Very High",
            "Positional powerhouse favored by Kasparov and Carlsen! White fixes the Carlsbad structure to launch either a queenside minority attack (b4-b5) or central e4 break.",
            "Play Nge2, f3, and e4 for a kingside attack—OR play Rb1, b4, b5 to shatter Black's queenside pawns!",
            "Avoid allowing Black to free their c8 bishop easily to f5 without contesting it.",
            new String[]{"d4","d5","c4","e6","Nc3","Nf6","cxd5","exd5","Bg5","c6","e3","Be7","Bd3","Nbd7","Qc2","O-O","Nge2"},
            new String[]{
                "d4.", "d5.", "c4.", "e6.", "Nc3.", "Nf6.", "Exchange Variation: creates the iconic Carlsbad structure!",
                "Recaptures, locking in Black's c8 bishop.", "Pins f6.", "Solidifies d5.", "Opens f1 bishop.",
                "Unpins.", "Eyes h7.", "Develops.", "Controls e4 and b1-h7 diagonal.", "Castles.",
                "Flexible knight keeping f3+e4 available!"
            }));

        list.add(o("qg-declined-tartakower", "D58", "Queen's Gambit", "Declined — Tartakower Defense", CLOSED,
            Color.BLACK, "Intermediate", "High",
            "Garry Kasparov's favorite classical QGD defense! Black solves the notorious c8-bishop problem immediately by fianchettoing with ...b6 and ...Bb7.",
            "Fianchetto ...b6/...Bb7, play ...c5 to open the long diagonal, and gain active piece counterplay.",
            "Watch out for Hanging Pawns after ...c5—keep your pieces super active so they stay dynamic!",
            new String[]{"d4","d5","c4","e6","Nc3","Nf6","Bg5","Be7","e3","O-O","Nf3","h6","Bh4","b6","cxd5","Nxd5","Bxe7","Qxe7"},
            new String[]{
                "d4.", "d5.", "c4.", "e6.", "Nc3.", "Nf6.", "Bg5.", "Be7.", "e3.", "O-O.", "Nf3.",
                "Questions the bishop.", "Keeps the pin.", "The Tartakower! Frees the c8 bishop via b7!",
                "White clarifies center.", "Simplifies smoothly.", "Trades dark-squared bishops.", "Healthy, active Black game!"
            }));

        list.add(o("qg-cambridge-springs", "D52", "Queen's Gambit", "Declined — Cambridge Springs", CLOSED,
            Color.BLACK, "Intermediate", "High",
            "Sneaky tactical defense full of traps! Black plays ...Qa5 to pin c3, unleash ...Ne4, and eye the c3-b4-a5 diagonals.",
            "Combine ...Qa5, ...Bb4, and ...Ne4 to overwhelm White's pinned c3 knight!",
            "White must watch out for ...Nxd5 or ...Bb4 winning material if c3 isn't protected!",
            new String[]{"d4","d5","c4","e6","Nc3","Nf6","Bg5","Nbd7","e3","c6","Nf3","Qa5","Nd2","Bb4","Qc2","O-O"},
            new String[]{
                "d4.", "d5.", "c4.", "e6.", "Nc3.", "Nf6.", "Bg5.", "Develops flexibly.", "e3.",
                "Supports d5.", "Nf3.", "Cambridge Springs! Pins c3 and threatens ...Ne4!",
                "Sidesteps the pin.", "Adds pressure on c3!", "Defends c3.", "Castles—super dynamic!"
            }));

        list.add(o("qg-accepted", "D20", "Queen's Gambit", "Accepted — Classical Main Line", CLOSED,
            Color.BLACK, "Intermediate", "High",
            "Active, honest chess! Black takes c4 temporarily—not to cling to it, but to trade White's central control for easy piece development and a ...c5 break.",
            "Never try to cling to c4 with ...b5! Return the pawn cleanly and strike White's center with ...c5!",
            "Avoid 3...b5? 4.a4 c6 5.axb5 cxb5 6.Qf3! winning a rook on a8!",
            new String[]{"d4","d5","c4","dxc4","Nf3","Nf6","e3","e6","Bxc4","c5","O-O","a6","Bb3","cxd4","exd4","Nc6"},
            new String[]{
                "d4.", "d5.", "c4.", "Queen's Gambit Accepted!", "Stops ...e5 and develops.", "Controls e4.",
                "Prepares Bxc4.", "Opens f8 bishop.", "Restores material.", "THE freeing break! Strikes White's center.",
                "Castles.", "Prepares ...b5.", "Safe retreat.", "Creates an IQP battle.", "Open lines.", "Pressures d4!"
            }));

        list.add(o("qg-albin", "D08", "Queen's Gambit", "Albin Countergambit", CLOSED,
            Color.BLACK, "Intermediate", "Medium",
            "Feisty counter-gambit! Black pushes 2...e5! to drive a wedge onto d4 and lay the famous Lasker Trap (with a knight underpromotion!).",
            "Plant a disruptive pawn on d4, develop ...Nc6, ...Bg4, ...Qe7, and castle queenside for an attack!",
            "Don't fall behind in development—always attack White's e5 pawn actively!",
            new String[]{"d4","d5","c4","e5","dxe5","d4","Nf3","Nc6","g3","Be6","Nbd2","Qd7","Bg2","O-O-O"},
            new String[]{
                "d4.", "d5.", "c4.", "The Albin Countergambit! Strikes back immediately.",
                "White takes.", "Wedges deep into White's camp!", "Stops ...Bb4+ tricks.", "Develops.",
                "Prepares Bg2.", "Attacks c4!", "Defends.", "Prepares O-O-O and ...Bh3.", "Fianchettoes.", "Sharp opposite castling!"
            }));

        list.add(o("qg-chigorin", "D07", "Queen's Gambit", "Chigorin Defense (2...Nc6)", CLOSED,
            Color.BLACK, "Intermediate", "Medium",
            "Unorthodox, piece-active battle! Black blocks their own c-pawn on purpose to put immediate piece pressure on d4.",
            "Fight for open diagonals with ...Bg4, ...e5, and ...O-O-O; value piece activity over pawn structure!",
            "Don't play slowly—if White consolidates the center with e3/Nf3, your c-pawn can feel cramped.",
            new String[]{"d4","d5","c4","Nc6","Nc3","Nf6","cxd5","Nxd5","Nf3","Bg4","e4","Bxf3","gxf3","Nxc3","bxc3"},
            new String[]{
                "d4.", "d5.", "c4.", "Chigorin Defense! Immediate piece pressure on d4.", "Develops.",
                "Defends d5.", "Clarifies center.", "Active central knight.", "Develops.",
                "Pins f3 to undermine d4!", "White takes big center.", "Damages White's kingside!",
                "Recaptures.", "Trades knights.", "Wild asymmetrical fight!"
            }));

        list.add(o("qg-tarrasch", "D32", "Queen's Gambit", "Declined — Tarrasch Defense (3...c5)", CLOSED,
            Color.BLACK, "Intermediate", "High",
            "Boris Spassky's active classical defense! Black strikes at White's center immediately with 3...c5, embracing an Isolated Queen's Pawn for free piece play.",
            "Accept the isolated d5 pawn if needed—prioritize rapid development, open files, and dynamic piece activity!",
            "Don't let White trade down all minor pieces into a lifeless endgame where the isolated d5 pawn becomes weak.",
            new String[]{"d4","d5","c4","e6","Nc3","c5","cxd5","exd5","Nf3","Nc6","g3","Nf6","Bg2","Be7","O-O","O-O"},
            new String[]{
                "d4.", "d5.", "c4.", "e6.", "Nc3.",
                "Tarrasch Defense! Strikes at White's center on move 3.", "White opens lines.", "Recaptures actively.",
                "Develops.", "Pressures d4.", "Rubinstein Attack: targets d5 with Bg2!", "Develops.",
                "X-rays d5 down the long diagonal.", "Prepares castling.", "White castles.", "Black castles—active IQP fight!"
            }));

        list.add(o("qg-ragozin", "D38", "Queen's Gambit", "Declined — Ragozin Defense (4...Bb4)", CLOSED,
            Color.BLACK, "Advanced", "Very High",
            "Today's #1 elite grandmaster defense against the Queen's Gambit! Black pins c3 and combines QGD solidity with Nimzo-Indian dynamic counterplay.",
            "Pin c3 with ...Bb4, hit the center quickly with ...c5 or ...dxc4, and activate pieces smoothly.",
            "Be ready after 5.Bg5 h6 6.Bh4—remember 6...dxc4 or 6...c5 to avoid passive pinning!",
            new String[]{"d4","d5","c4","e6","Nc3","Nf6","Nf3","Bb4","cxd5","exd5","Bg5","h6","Bh4","c5","e3"},
            new String[]{
                "d4.", "d5.", "c4.", "e6.", "Nc3.", "Nf6.", "Nf3.",
                "The Ragozin! Pins c3 and fights for e4 dynamically.", "White clarifies center.", "Opens the c8 bishop!",
                "Pins f6.", "Questions the bishop immediately.", "Keeps the pin.", "Sharp central counter-strike!",
                "Solidifies—top-level GM battleground!"
            }));

        // ==================== QUEEN'S PAWN OPENING (8 variations) ====================
        list.add(o("qp-torre", "A46", "Queen's Pawn Opening", "Torre Attack (3.Bg5)", CLOSED,
            Color.WHITE, "Beginner", "High",
            "Clean, practical Queen's Pawn system named after Carlos Torre! White pins the f6 knight early, builds a sturdy pyramid (c3-d4-e3), and pushes e4.",
            "Develop Nf3, Bg5, e3, c3, Nbd2, Bd3, then prepare the central e4 break or kingside attack!",
            "Against ...h6, decide cleanly between Bh4 (keeping tension) or Bxf6 (if Black's structure weakens).",
            new String[]{"d4","Nf6","Nf3","e6","Bg5","c5","e3","Be7","Nbd2","b6","c3","Bb7","Bd3"},
            new String[]{
                "d4.", "Nf6.", "Nf3.", "e6.", "Torre Attack! Pins f6 and avoids mainline QG theory.",
                "Challenges d4.", "Solid support.", "Unpins calmly.", "Supports e4 and c3.",
                "Prepares ...Bb7.", "Completes the sturdy Queen's Pawn pyramid.", "Controls e4.", "Aims straight at h7!"
            }));

        list.add(o("qp-veresov", "D01", "Queen's Pawn Opening", "Richter-Veresov Attack", CLOSED,
            Color.WHITE, "Intermediate", "Medium",
            "Aggressive Queen's Pawn weapon! White pairs Nc3 with Bg5, aiming to destroy Black's center with f3 + e4 and castle queenside.",
            "Pin f6 with Bg5, support e4 with f3, castle queenside, and storm Black's kingside!",
            "Against 3...c5, avoid getting your center crushed—meet ...c5 with e3 or dxc5/Bxf6 cleanly.",
            new String[]{"d4","d5","Nc3","Nf6","Bg5","Nbd7","f3","c5","e4","cxd4","Qxd4","e5","Qa4"},
            new String[]{
                "d4.", "d5.", "Nc3.", "Nf6.", "Richter-Veresov Attack! Eyes e4 and threatens Bxf6.",
                "Reinforces f6.", "Prepares a bold e4 advance!", "Strikes at d4.", "White breaks open the center!",
                "Captures.", "Queen recaptures centrally.", "Black attacks the queen.", "Active pin on d7—sharp fight!"
            }));

        list.add(o("qp-blackmar-diemer", "D00", "Queen's Pawn Opening", "Blackmar-Diemer Gambit", CLOSED,
            Color.WHITE, "Beginner", "Medium",
            "Swashbuckling gambit for 1.d4 players! White offers the e4 pawn to win huge development speed, open the f-file with f3, and storm Black's king.",
            "Recapture on f3 with Nxf3, open lines down the f- and e-files, castle fast, and attack f7!",
            "Never play passively after sacrificing the pawn—every tempo must create threats!",
            new String[]{"d4","d5","e4","dxe4","Nc3","Nf6","f3","exf3","Nxf3","Bf5","Ne5","e6","g4","Bg6"},
            new String[]{
                "d4.", "d5.", "Blackmar-Diemer setup!", "Black accepts.", "Attacks e4.", "Defends e4.",
                "THE GAMBIT! Opens the f-file at once.", "Takes.", "Develops onto the open f-file!",
                "Develops actively.", "Leaps into e5 targeting f7!", "Solidifies.", "Gains space chasing the bishop!", "Sharp battle!"
            }));

        list.add(o("qp-colle-zukertort", "D05", "Queen's Pawn Opening", "Colle-Zukertort System (b3 + Bb2)", CLOSED,
            Color.WHITE, "Beginner", "High",
            "Super-dangerous attacking cousin of the Colle! White fianchettoes the dark-squared bishop on b2, aiming BOTH bishops and a knight on e5 straight at Black's king.",
            "Arrange d4, Nf3, e3, Bd3, b3, Bb2, O-O, Nbd2, Ne5, then launch f4 or Qh5!",
            "Don't push c4 too early if you want the pure Colle-Zukertort b2-diagonal attack—keep the pawn on c2/c3 until ready.",
            new String[]{"d4","d5","Nf3","Nf6","e3","e6","Bd3","c5","b3","Nc6","Bb2","Bd6","O-O","O-O","Nbd2"},
            new String[]{
                "d4.", "d5.", "Nf3.", "Nf6.", "e3.", "e6.", "Aims at h7.", "Challenges d4.",
                "Colle-Zukertort! Opens the a1-h8 diagonal for the dark-squared bishop!", "Pressures d4.",
                "Slices toward g7/h7!", "Active bishop.", "Castles.", "Castles.", "Prepares Ne5 and c4/e4!"
            }));

        list.add(o("qp-stonewall", "D00", "Queen's Pawn Opening", "Stonewall Attack (d4-e3-f4-c3)", CLOSED,
            Color.WHITE, "Beginner", "High",
            "Concrete kingside attacking formation! White builds an unbreakable c3-d4-e3-f4 pawn wall, plants a knight on e5, and swings Rf1-f3-h3 at Black's king.",
            "Lock down e5 with d4 and f4, plant Ne5, swing Rf3-h3, and launch a direct mating attack!",
            "Watch out for Black's ...Bf5/...Ba6 trading off your precious Bd3 attacking bishop!",
            new String[]{"d4","d5","e3","Nf6","Bd3","c5","c3","Nc6","f4","e6","Nd2","Bd6","Ngf3","O-O","O-O"},
            new String[]{
                "d4.", "d5.", "e3.", "Nf6.", "Aims at h7.", "Challenges d4.", "Builds pyramid.", "Pressures d4.",
                "THE STONEWALL! Clamps down on e5 and opens the f1 rook lift!", "Solidifies.", "Supports e4/f3.",
                "Active bishop.", "Controls e5.", "Castles.", "White castles—ready for Ne5 and Rf3-h3!"
            }));

        list.add(o("qp-barry", "D00", "Queen's Pawn Opening", "Barry Attack (vs. King's Indian)", CLOSED,
            Color.WHITE, "Intermediate", "Medium",
            "Fierce English grandmaster weapon against 1...Nf6 2...g6! White pairs Nc3 and Bf4 with an immediate h4-h5 pawn storm.",
            "Meet ...d5 with Bf4, Qd2, O-O-O, and h4-h5 to crack open Black's fianchetto!",
            "Watch out for ...c5 and ...Qb6 hitting b2—defend cleanly or counter fast on the h-file.",
            new String[]{"d4","Nf6","Nf3","g6","Nc3","d5","Bf4","Bg7","e3","O-O","Be2","c5","Ne5","Nc6"},
            new String[]{
                "d4.", "Nf6.", "Nf3.", "g6.", "Barry Attack setup!", "Claims central space.",
                "Active London-style bishop.", "Fianchettoes.", "Solid support.", "Castles.",
                "Prepares h4-h5 or O-O.", "Strikes d4.", "Centralizes knight actively!", "Lively battle!"
            }));

        list.add(o("qp-englund-refutation", "A40", "Queen's Pawn Opening", "Englund Gambit Refutation (1.d4 e5)", CLOSED,
            Color.WHITE, "Beginner", "High",
            "Essential survival guide against the tricky Englund Gambit (1.d4 e5)! Learn the exact moves that refute Black's traps and leave White with a winning lead.",
            "Accept dxe5, develop Nf3, Bf4, Bd2, Nc3, and trap Black's greedy queen with Rb1 + Rb3!",
            "NEVER play Bf4-g3? allowing ...Qb4+ without knowing Bd2! And after Qxb2, play Nc3! (NOT Bc3? which loses to ...Bb4!).",
            new String[]{"d4","e5","dxe5","Nc6","Nf3","Qe7","Bf4","Qb4+","Bd2","Qxb2","Nc3","Bb4","Rb1","Qa3","Rb3"},
            new String[]{
                "d4.", "The Englund Gambit! Tricky blitz trap.", "Accept cleanly!", "Attacks e5.",
                "Develops and guards e5.", "Double attack on e5.", "Defends e5 naturally.",
                "The Englund check—attacks b2 and f4!", "Calmly blocks and defends b2? Wait—b2 is a clever lure!",
                "Black takes the poisoned b2 pawn!", "CRUCIAL MOVE! Protects a1 and prepares Rb1 (NOT Bc3?? Bb4!).",
                "Pins c3.", "Attacks the queen!", "Forced retreat.", "Chases the queen again—White has a huge advantage!"
            }));

        list.add(o("qp-classical-bf4", "D02", "Queen's Pawn Opening", "Classical 1.d4 d5 (Nf3 + Bf4)", CLOSED,
            Color.WHITE, "Beginner", "Very High",
            "Principled, flexible 1.d4 d5 opening without committing c4 right away—ideal for players who like solid central control and clear piece squares.",
            "Develop Nf3, Bf4, e3, c3, Nbd2, Bd3, O-O, and fight for the e5 outpost.",
            "Always drop Bf4 to Bg3 when Black challenges it with ...Bd6 so ...Bxg3 opens your h-file!",
            new String[]{"d4","d5","Nf3","Nf6","Bf4","e6","e3","c5","c3","Nc6","Nbd2","Bd6","Bg3","O-O","Bd3"},
            new String[]{
                "d4.", "d5.", "Nf3.", "Nf6.", "Develops bishop outside the pawn chain.", "Opens f8 bishop.",
                "Solid support.", "Challenges d4.", "Builds classic pyramid.", "Pressures d4.",
                "Supports e4/c3.", "Challenges f4 bishop.", "Classic retreat inviting an open h-file!",
                "Castles.", "Aims straight at h7!"
            }));

        // ==================== SLAV & SEMI-SLAV (4 variations) ====================
        list.add(o("slav-main", "D15", "Slav & Semi-Slav Defense", "Slav Defense — Main Line", CLOSED,
            Color.BLACK, "Intermediate", "Very High",
            "Rock-solid answer to 1.d4! Supporting d5 with ...c6 keeps Black's light-squared bishop free to jump actively to f5.",
            "Wait for White's Nc3, take ...dxc4, develop ...Bf5 OUTSIDE the pawn chain, then play ...e6 cleanly.",
            "Don't play ...Bf5 before ...dxc4 if White can hit b7 with Qb3!",
            new String[]{"d4","d5","c4","c6","Nf3","Nf6","Nc3","dxc4","a4","Bf5","e3","e6","Bxc4","Bb4","O-O","O-O"},
            new String[]{
                "d4.", "d5.", "c4.", "Slav Defense! Keeps the c8 bishop free.", "Nf3.", "Nf6.", "Nc3.",
                "Captures right before freeing the bishop.", "Stops ...b5.", "Bishop develops actively!",
                "Prepares Bxc4.", "Solidifies.", "Reclaims pawn.", "Pins c3.", "Castles.", "Castles—super solid!"
            }));

        list.add(o("slav-exchange", "D13", "Slav & Semi-Slav Defense", "Slav — Exchange Variation", CLOSED,
            Color.WHITE, "Beginner", "High",
            "Clean, straightforward positional line! White opens the c-file immediately, aiming for harmonious development and subtle pressure.",
            "Develop Bf4, e3, Bd3, O-O, and contest the open c-file with Rc1.",
            "Avoid mindless symmetry—break symmetry with Qb3 or Ne5 at the right moment!",
            new String[]{"d4","d5","c4","c6","cxd5","cxd5","Nc3","Nf6","Nf3","Nc6","Bf4","Bf5","e3","e6","Bb5"},
            new String[]{
                "d4.", "d5.", "c4.", "c6.", "Exchange Slav: opens the c-file immediately.", "Symmetrical recapture.",
                "Develops.", "Develops.", "Develops.", "Develops.", "Active bishop.", "Black mirrors.",
                "Opens f1 bishop.", "Solid.", "Breaks symmetry with a pin on c6!"
            }));

        list.add(o("semi-slav-meran", "D46", "Slav & Semi-Slav Defense", "Semi-Slav — Meran Variation", CLOSED,
            Color.BLACK, "Advanced", "High",
            "Dynamic hybrid of QGD and Slav! Black builds the rock-solid c6-d5-e6 triangle, then explodes on the queenside with ...dxc4 and ...b5!",
            "Wait for White's Bd3, capture ...dxc4 to gain a tempo, expand with ...b5, and free your c8 bishop on b7!",
            "Follow up ...b5 with ...Bb7 or ...a6+...c5 so your queenside stays dynamic.",
            new String[]{"d4","d5","c4","c6","Nf3","Nf6","Nc3","e6","e3","Nbd7","Bd3","dxc4","Bxc4","b5","Bd3","Bb7"},
            new String[]{
                "d4.", "d5.", "c4.", "c6.", "Nf3.", "Nf6.", "Nc3.", "Completes the Semi-Slav triangle!",
                "Solid support.", "Supports ...e5/...dxc4.", "Develops.", "Meran Variation: takes after Bd3 for tempo!",
                "Recaptures.", "Attacks bishop and grabs space!", "Retreats.", "Frees the bishop on the long diagonal!"
            }));

        list.add(o("semi-slav-botvinnik", "D44", "Slav & Semi-Slav Defense", "Semi-Slav — Botvinnik System", CLOSED,
            Color.WHITE, "Advanced", "Medium",
            "One of the sharpest, wildest systems in modern chess! White launches 5.Bg5 inviting ...dxc4 and 6.e4, throwing pawns into a tactical volcano.",
            "Pin f6, seize the center with e4-e5, and attack Black's king while Black fights to keep the extra c4 pawn.",
            "Calculate accurately—both kings stay under massive tactical fire!",
            new String[]{"d4","d5","c4","c6","Nf3","Nf6","Nc3","e6","Bg5","dxc4","e4","b5","e5","h6","Bh4","g5"},
            new String[]{
                "d4.", "d5.", "c4.", "c6.", "Nf3.", "Nf6.", "Nc3.", "e6.",
                "Botvinnik/Anti-Moscow: sharp pin!", "Black accepts the challenge.", "Full center!",
                "Clings to c4!", "Attacks the pinned knight!", "Questions the bishop.", "Maintains the pin.",
                "Wild tactical chaos—one of chess's richest battlegrounds!"
            }));

        // ==================== LONDON SYSTEM (3 variations) ====================
        list.add(o("london-classical", "D02", "London System", "Classical Pyramid", CLOSED,
            Color.WHITE, "Beginner", "Very High",
            "The ultimate universal system! Easy to learn, ultra-solid, and packed with sneaky kingside attacks using Ne5, Bd3, and Qh5.",
            "Build the c3-d4-e3 pyramid, plant a knight on e5, tuck Bg3 to invite an open h-file, and aim Bd3 at h7!",
            "Against an early ...Qb6 hitting b2, defend calmly with Qb3 (inviting a rook-opening trade on b3!).",
            new String[]{"d4","d5","Bf4","Nf6","e3","c5","c3","Nc6","Nd2","e6","Ngf3","Bd6","Bg3","O-O","Bd3"},
            new String[]{
                "d4.", "d5.", "The London Bishop develops outside the chain on move 2!", "Develops.",
                "Solid dark-square shell.", "Challenges center.", "Completes the ironclad London pyramid!",
                "Pressures d4.", "Guards e4 and supports c3.", "Opens f8 bishop.", "Controls the e5 outpost!",
                "Challenges White's London bishop.", "Classic retreat! ...Bxg3 hxg3 opens the h-file for White's rook!",
                "Castles.", "Aims straight at h7!"
            }));

        list.add(o("london-jobava", "D00", "London System", "Jobava London (Nc3 + Bf4)", CLOSED,
            Color.WHITE, "Intermediate", "High",
            "The ferocious modern cousin of the London! Pairing Nc3 with Bf4 immediately threatens Nb5 targeting c7, leading to creative attacking games.",
            "Threaten Nb5-c7, push f3+e4 or h4-g4 on the kingside, and keep Black guessing!",
            "Remember if Black plays ...c5, you can play e3 or Nb5 depending on whether c7 is guarded.",
            new String[]{"d4","d5","Nc3","Nf6","Bf4","e6","e3","Bd6","Bg3","O-O","Bd3","c5","Nf3","Nc6"},
            new String[]{
                "d4.", "d5.", "Aggressive Jobava move order: threatens Nb5 or e4!", "Controls e4.",
                "Jobava London! Eyes c7 alongside Nb5.", "Prepares ...Bd6.", "Solid support.",
                "Challenges f4.", "Invites open h-file.", "Castles.", "Targets h7.", "Strikes center.",
                "Develops.", "Rich original middlegame."
            }));

        list.add(o("london-anti-kid", "A48", "London System", "London vs. King's Indian (Bf4 + h3)", CLOSED,
            Color.WHITE, "Beginner", "High",
            "How to crush King's Indian setups with the London! White secures the f4 bishop with h3 (making an h2 refuge) and challenges Black's g7 bishop with Qd2+Bh6.",
            "Play h3 early so ...Nh5 can't trap your bishop, then trade off Black's prized g7 bishop with Bh6!",
            "Don't forget h3—otherwise ...Nh5 trades off your strong dark-squared bishop immediately!",
            new String[]{"d4","Nf6","Nf3","g6","Bf4","Bg7","e3","O-O","h3","d6","Be2","Nbd7","O-O","Re8","c3"},
            new String[]{
                "d4.", "Nf6.", "Nf3.", "Prepares King's Indian.", "London Bishop!", "Fianchettoes.",
                "Solid support.", "Castles.", "Crucial! Gives the f4 bishop a safe h2 retreat from ...Nh5!",
                "Prepares ...e5.", "Smooth development.", "Supports ...e5.", "Castles.", "Prepares ...e5.",
                "Solid pyramid ready for Bh2 and Nbd2!"
            }));

        // ==================== CATALAN OPENING (3 variations) ====================
        list.add(o("catalan-open", "E04", "Catalan Opening", "Open Catalan", CLOSED,
            Color.WHITE, "Advanced", "Very High",
            "Magnus Carlsen and Kramnik's positional masterpiece! Combines the Queen's Gambit with a monstrous g2 bishop X-raying Black's entire queenside.",
            "Sacrifice c4 temporarily if needed—focus on the g2 bishop's long-diagonal pressure and central domination.",
            "Don't rush to grab c4 back at the cost of development; Qc2 or Ne5 regains it with huge pressure!",
            new String[]{"d4","Nf6","c4","e6","g3","d5","Bg2","dxc4","Nf3","Be7","O-O","O-O","Qc2","a6","Qxc4","b5","Qc2"},
            new String[]{
                "d4.", "Nf6.", "c4.", "e6.", "The Catalan! Prepares the mighty g2 bishop.",
                "Claims center.", "X-rays d5 and b7!", "Open Catalan: grabs c4.", "Develops first.",
                "Prepares castling.", "King safety.", "Castles.", "Prepares to recapture c4 cleanly.",
                "Prepares ...b5.", "Restores material.", "Gains queenside space.", "Drops back cleanly on the c-file."
            }));

        list.add(o("catalan-closed", "E06", "Catalan Opening", "Closed Catalan", CLOSED,
            Color.WHITE, "Intermediate", "High",
            "Patient strategic squeeze! When Black declines c4 with ...Be7 and ...c6, White dominates space and pushes e4 at the ideal moment.",
            "Castle fast, develop Qc2 and Nbd2, and prepare the central e4 break to open the g2 bishop's diagonal!",
            "Avoid letting Black solve their c8 bishop easily—keep pressure on b7 and d5.",
            new String[]{"d4","Nf6","c4","e6","g3","d5","Bg2","Be7","Nf3","O-O","O-O","c6","Qc2","b6","Nbd2","Bb7","e4"},
            new String[]{
                "d4.", "Nf6.", "c4.", "e6.", "g3.", "d5.", "Bg2.", "Closed Catalan: Black holds d5.",
                "Develops.", "Castles.", "Castles.", "Solid pyramid.", "Prepares e4.", "Prepares ...Bb7.",
                "Supports e4.", "Fianchettoes.", "THE BREAK! Opens lines for the Catalan bishop!"
            }));

        list.add(o("catalan-bb4", "E01", "Catalan Opening", "Catalan — 4...Bb4+ Check", CLOSED,
            Color.BLACK, "Intermediate", "High",
            "Black's active modern reply! Giving check on b4 disrupts White's natural Nbd2/Nc3 development before Black chooses a structure.",
            "Lure White's bishop to d2, retreat cleanly to e7, and play solidly against White's slight disharmony.",
            "After 5.Bd2 Be7, watch out for c4xd5 and stay alert on the c-file!",
            new String[]{"d4","Nf6","c4","e6","g3","d5","Bg2","Bb4+","Bd2","Be7","Nf3","O-O","O-O","c6","Qc2","Nbd7"},
            new String[]{
                "d4.", "Nf6.", "c4.", "e6.", "g3.", "d5.", "Bg2.", "Disruptive check on b4!",
                "Blocks check.", "Retreats smoothly—now White's d2 bishop blocks the knight!",
                "Develops.", "Castles.", "Castles.", "Solid center.", "Controls e4.", "Harmonious Black setup!"
            }));

        // ==================== KING'S INDIAN DEFENSE (4 variations) ====================
        list.add(o("kid-classical", "E90", "King's Indian Defense", "Classical (Mar del Plata)", INDIAN,
            Color.BLACK, "Intermediate", "Very High",
            "Kasparov and Fischer's fiercest attacking defense! Black lets White lock the center with d5, then unleashes a blistering ...f5-f4-g5 kingside mate attack.",
            "Lock the center with ...e5, clear the f-pawn via ...Ne7/...Nd7, and storm White's king with ...f5-f4-g5!",
            "It's a race: White attacks your queenside (c5) while you checkmate White's king—never slow down your ...f5 storm!",
            new String[]{"d4","Nf6","c4","g6","Nc3","Bg7","e4","d6","Nf3","O-O","Be2","e5","O-O","Nc6","d5","Ne7","Ne1","Nd7","Be3","f5"},
            new String[]{
                "d4.", "Nf6.", "c4.", "Prepares King's Indian!", "Nc3.", "The mighty g7 bishop.",
                "White builds a huge center.", "Controls e5.", "Nf3.", "Quick castling.", "Be2.",
                "Strikes White's center!", "Castles.", "Pressures d4!", "Mar del Plata: locks center!",
                "Knight pivots kingside.", "Prepares Nd3+c5.", "Clears the f-pawn!", "Controls c5.",
                "THE KINGSIDE BREAK! Launches Black's famous mating storm!"
            }));

        list.add(o("kid-samisch", "E81", "King's Indian Defense", "Sämisch Variation (5.f3)", INDIAN,
            Color.WHITE, "Intermediate", "High",
            "Rock-solid and aggressive anti-KID! White plays 5.f3 to fortify e4, stop ...Ng4, and launch a ferocious Be3-Qd2-O-O-O-g4-h4 attack!",
            "Cement e4 with f3, castle queenside, and storm Black's fianchettoed king with h4-h5 and Bh6!",
            "Watch out for Black's ...c5 and ...b5 queenside gambit counter-strikes!",
            new String[]{"d4","Nf6","c4","g6","Nc3","Bg7","e4","d6","f3","O-O","Be3","e5","d5","c6","Qd2","cxd5","cxd5"},
            new String[]{
                "d4.", "Nf6.", "c4.", "g6.", "Nc3.", "Bg7.", "e4.", "d6.",
                "The Sämisch! Cements e4 and prepares g4-h4.", "Castles.", "Develops.",
                "Strikes center.", "Locks center.", "Undermines White's chain.", "Prepares O-O-O.",
                "Opens c-file.", "White dominates space!"
            }));

        list.add(o("kid-four-pawns", "E76", "King's Indian Defense", "Four Pawns Attack (5.f4)", INDIAN,
            Color.WHITE, "Intermediate", "Medium",
            "All-out space domination! White marches FOUR pawns to the 4th rank (c4-d4-e4-f4), daring Black to prove they are overextended.",
            "Use your overwhelming space to push e5 and crush Black before they undermine d4 with ...c5!",
            "Don't neglect king safety—castle promptly before Black blows open the center with ...c5 and ...e6!",
            new String[]{"d4","Nf6","c4","g6","Nc3","Bg7","e4","d6","f4","O-O","Nf3","c5","d5","e6","Be2","exd5","cxd5"},
            new String[]{
                "d4.", "Nf6.", "c4.", "g6.", "Nc3.", "Bg7.", "e4.", "d6.",
                "Four Pawns Attack! Maximum central ambition!", "Castles.", "Develops.",
                "Black immediately hits White's big center!", "Claims space.", "Undermines d5!",
                "Prepares castling.", "Opens e-file.", "Sharp Benoni-style showdown!"
            }));

        list.add(o("kid-fianchetto", "E60", "King's Indian Defense", "Fianchetto Variation (g3 + Bg2)", INDIAN,
            Color.WHITE, "Intermediate", "High",
            "Positional nightmare for aggressive KID players! White mirrors with Bg2 so Black's kingside attack hits a brick wall while White presses on the queenside.",
            "Keep your king rock-safe behind Bg2, control e4, and expand on the queenside with Rb1 and b4!",
            "Avoid allowing Black free ...e4/f5 play—stay firmly in control of the e4 square.",
            new String[]{"d4","Nf6","c4","g6","Nf3","Bg7","g3","O-O","Bg2","d6","O-O","Nbd7","Nc3","e5","e4"},
            new String[]{
                "d4.", "Nf6.", "c4.", "g6.", "Nf3.", "Bg7.", "Fianchetto Variation: super-solid kingside shield!",
                "Castles.", "Opposes Black's g7 bishop.", "Prepares ...e5.", "Castles.",
                "Supports ...e5.", "Develops.", "Black claims central space.", "White claims full classical center!"
            }));

        // ==================== NIMZO-INDIAN DEFENSE (3 variations) ====================
        list.add(o("nimzo-rubinstein", "E54", "Nimzo-Indian Defense", "Rubinstein Main Line (4.e3)", INDIAN,
            Color.BLACK, "Intermediate", "Very High",
            "The gold standard of hypermodern chess! Black pins c3 to fight for e4 with pieces rather than pawns, then strikes with ...d5 and ...c5.",
            "Castle fast, strike with ...d5 and ...c5, double White's c-pawns when prompted, and target the static c4 pawn.",
            "Don't trade ...Bxc3 without a reason—wait for White to spend a tempo on a3!",
            new String[]{"d4","Nf6","c4","e6","Nc3","Bb4","e3","O-O","Bd3","d5","Nf3","c5","O-O","Nc6","a3","Bxc3","bxc3","dxc4","Bxc4"},
            new String[]{
                "d4.", "Nf6.", "c4.", "e6.", "Nc3.", "The Nimzo-Indian! Pins c3 and stops e4.",
                "Rubinstein Variation.", "Fast king safety.", "Aims kingside.", "Claims central share.",
                "Develops.", "Strikes center!", "Castles.", "Pressures d4.", "Forces the bishop's decision.",
                "Doubles White's c-pawns.", "Recaptures.", "Clarifies center.", "Rich strategic battle!"
            }));

        list.add(o("nimzo-classical", "E32", "Nimzo-Indian Defense", "Classical Variation (4.Qc2)", INDIAN,
            Color.WHITE, "Intermediate", "High",
            "Capablanca's favorite anti-Nimzo! White plays 4.Qc2 to recapture Qxc3 without doubled pawns while keeping the bishop pair.",
            "Win the bishop pair cleanly with a3, build a strong e4 center, and dominate the open board.",
            "Don't fall behind in development while moving the queen—develop Nf3/Bg5/e3 promptly!",
            new String[]{"d4","Nf6","c4","e6","Nc3","Bb4","Qc2","O-O","a3","Bxc3+","Qxc3","b6","Bg5","Bb7","f3"},
            new String[]{
                "d4.", "Nf6.", "c4.", "e6.", "Nc3.", "Bb4.", "Classical 4.Qc2! Prevents doubled c-pawns!",
                "Castles.", "Wins the bishop pair immediately.", "Black trades.", "Clean recapture!",
                "Prepares ...Bb7.", "Pins f6.", "Fianchettoes.", "Prepares a strong e4 push!"
            }));

        list.add(o("nimzo-samisch", "E24", "Nimzo-Indian Defense", "Sämisch Variation (4.a3)", INDIAN,
            Color.WHITE, "Intermediate", "Medium",
            "Double-edged, ultra-aggressive test! White accepts doubled c-pawns right away to build a colossal e4+f4 center and attack Black's king.",
            "Push f3, e4, and Bd3 to overwhelm Black's kingside before Black can blockade your c4 pawn!",
            "Beware Black's ...c5, ...Nc6, ...b6, ...Ba6, ...Na5 blockade on c4—attack the kingside fast!",
            new String[]{"d4","Nf6","c4","e6","Nc3","Bb4","a3","Bxc3+","bxc3","c5","e3","Nc6","Bd3","O-O","Ne2","b6","e4"},
            new String[]{
                "d4.", "Nf6.", "c4.", "e6.", "Nc3.", "Bb4.", "The Sämisch! Forces the issue on move 4!",
                "Black doubles White's pawns.", "White gains the bishop pair and big center potential.",
                "Targets c4.", "Solid support.", "Eyes a5-c4.", "Aims at h7.", "Castles.",
                "Keeps f4 free.", "Prepares ...Ba6.", "White seizes the center and launches an attack!"
            }));

        // ==================== QUEEN'S INDIAN & BOGO-INDIAN (3 variations) ====================
        list.add(o("qid-fianchetto", "E15", "Queen's Indian & Bogo-Indian", "Queen's Indian — Fianchetto", INDIAN,
            Color.BLACK, "Intermediate", "High",
            "Harmonious partner to the Nimzo-Indian when White avoids Nc3! Black controls e4 with ...b6 and ...Ba6/...Bb7.",
            "Target White's c4 pawn with ...Ba6, challenge the long diagonal, and equalize cleanly with ...d5.",
            "Don't let White build e4+d4 unchallenged—keep tight piece control over e4!",
            new String[]{"d4","Nf6","c4","e6","Nf3","b6","g3","Ba6","b3","Bb4+","Bd2","Be7","Bg2","c6","O-O","d5"},
            new String[]{
                "d4.", "Nf6.", "c4.", "e6.", "Avoids Nimzo pin.", "Queen's Indian!",
                "White fianchettoes.", "Immediately attacks c4!", "Defends c4.", "Disrupts White with check.",
                "Blocks.", "Retreats cleanly.", "Fianchettoes.", "Prepares ...d5.", "Castles.", "Solid center!"
            }));

        list.add(o("qid-petrosian", "E12", "Queen's Indian & Bogo-Indian", "Queen's Indian — Petrosian (4.a3)", INDIAN,
            Color.WHITE, "Intermediate", "High",
            "Garry Kasparov's favorite weapon vs the Queen's Indian! White plays 4.a3 to stop ...Bb4+, planning Nc3 and an overwhelming e4 center.",
            "Prevent ...Bb4+, play Nc3, Qc2, and push e4 to grab a huge central advantage.",
            "Watch out for 4...Bb7 5.Nc3 d5—meet it actively with cxd5 and e3/Qc2!",
            new String[]{"d4","Nf6","c4","e6","Nf3","b6","a3","Bb7","Nc3","d5","cxd5","Nxd5","e3","Be7","Bb5+","c6","Bd3"},
            new String[]{
                "d4.", "Nf6.", "c4.", "e6.", "Nf3.", "b6.", "Petrosian System! Stops ...Bb4+ completely.",
                "Controls e4.", "Prepares e4.", "Strikes center.", "Clarifies.", "Centralizes.",
                "Opens bishop.", "Develops.", "Provokes ...c6 blocking Black's b7 bishop!", "Blocks check.", "Strong diagonal!"
            }));

        list.add(o("bogo-indian", "E11", "Queen's Indian & Bogo-Indian", "Bogo-Indian Defense (3...Bb4+)", INDIAN,
            Color.BLACK, "Beginner", "High",
            "Super-practical, low-theory response to 3.Nf3! Black immediately checks on b4 to trade off the dark-squared bishop and build a rock-solid dark-square fortress.",
            "Trade on d2, place pawns on d6 and e5, and maneuver comfortably with zero weaknesses.",
            "After 4.Bd2 Qe7 or 4...Bxd2+ 5.Qxd2 d6, keep solid control over e5!",
            new String[]{"d4","Nf6","c4","e6","Nf3","Bb4+","Bd2","Qe7","g3","Nc6","Bg2","Bxd2+","Nbxd2","d6","O-O","e5"},
            new String[]{
                "d4.", "Nf6.", "c4.", "e6.", "Nf3.", "Bogo-Indian Defense! Immediate check.",
                "Blocks.", "Flexible: defends b4 and prepares ...e5!", "Prepares Bg2.", "Supports ...e5.",
                "Fianchettoes.", "Trades dark-squared bishops.", "Recaptures.", "Prepares ...e5.", "Castles.",
                "Black claims an ideal central pawn on e5!"
            }));

        // ==================== GRÜNFELD DEFENSE (3 variations) ====================
        list.add(o("grunfeld-exchange", "D85", "Grünfeld Defense", "Exchange Variation", INDIAN,
            Color.BLACK, "Advanced", "Very High",
            "Super-dynamic hypermodern favorite! Black invites White to build a colossal pawn center, then destroys it with ...c5, ...Bg7, and ...Qa5.",
            "Hammer White's d4 pawn relentlessly with ...Bg7, ...c5, ...Nc6, and ...Bg4!",
            "Never let White's center stand untouched—play ...c5 immediately!",
            new String[]{"d4","Nf6","c4","g6","Nc3","d5","cxd5","Nxd5","e4","Nxc3","bxc3","Bg7","Nf3","c5","Be3","Qa5","Qd2","Nc6"},
            new String[]{
                "d4.", "Nf6.", "c4.", "g6.", "Nc3.", "The Grünfeld! Immediate counter-strike.",
                "Exchange Variation.", "Centralizes.", "Huge center!", "Trades knights.", "Massive pawn phalanx.",
                "X-rays d4 and c3!", "Develops.", "THE Grünfeld blow hitting d4!", "Supports d4.",
                "Pressures c3 and d4!", "Defends c3.", "Adds another attacker on d4!"
            }));

        list.add(o("grunfeld-russian", "D97", "Grünfeld Defense", "Russian System (Qb3)", INDIAN,
            Color.WHITE, "Advanced", "High",
            "Sharp positional-tactical test! White plays Nf3 and Qb3 to force Black's d5 pawn decision while keeping a healthy structure.",
            "Pressure d5 and b7 simultaneously with Qb3, claim space with e4, and keep pieces active.",
            "Watch out for ...c5 and ...Nc6 hitting your queen and d4 pawn!",
            new String[]{"d4","Nf6","c4","g6","Nc3","d5","Nf3","Bg7","Qb3","dxc4","Qxc4","O-O","e4","Bg4","Be3","Nfd7"},
            new String[]{
                "d4.", "Nf6.", "c4.", "g6.", "Nc3.", "d5.", "Nf3.", "Bg7.",
                "Russian System! Pressures d5 and b7 at once.", "Black yields center.", "Recaptures.",
                "Castles.", "White builds full center!", "Pins f3.", "Defends d4.", "Prepares ...Nb6/...Nc6!"
            }));

        list.add(o("grunfeld-fianchetto", "D78", "Grünfeld Defense", "Neo-Grünfeld / Fianchetto", INDIAN,
            Color.WHITE, "Intermediate", "Medium",
            "Calm, clean positional antidote to the Grünfeld! White fianchettoes Bg2 without Nc3, sidestepping wild Exchange theory.",
            "Castle fast, develop cleanly, and play for a long-term edge on the long diagonal and c-file.",
            "Watch out for Black's ...c5 equalizer—keep d4 solid with Nf3 and e3/cxd5.",
            new String[]{"d4","Nf6","c4","g6","g3","Bg7","Bg2","d5","cxd5","Nxd5","Nf3","O-O","O-O","Nb6","Nc3","Nc6"},
            new String[]{
                "d4.", "Nf6.", "c4.", "g6.", "g3.", "Bg7.", "Bg2.", "Grünfeld strike.",
                "Clarifies center.", "Recaptures.", "Develops.", "Castles.", "Castles.",
                "Avoids e4 tempo.", "Develops.", "Pressures d4—balanced positional fight."
            }));

        // ==================== BENONI, BENKO & DUTCH (5 variations) ====================
        list.add(o("benoni-modern", "A60", "Benoni, Benko & Dutch", "Modern Benoni", INDIAN,
            Color.BLACK, "Advanced", "Medium",
            "Asymmetrical fighting defense! Black creates a dangerous queenside pawn majority (a-b-c) while firing the g7 bishop and e8 rook at White's center.",
            "Expand on the queenside with ...a6 and ...b5, pressure e4 with ...Re8, and use the e5 outpost.",
            "Never allow White to push e5 smoothly before your pieces are coordinated!",
            new String[]{"d4","Nf6","c4","c5","d5","e6","Nc3","exd5","cxd5","d6","e4","g6","Nf3","Bg7","Be2","O-O","O-O","Re8"},
            new String[]{
                "d4.", "Nf6.", "c4.", "Benoni! Fights for dark squares.", "Claims space.", "Undermines d5.",
                "Develops.", "Creates asymmetrical structure.", "White central majority vs Black queenside majority.",
                "Stops e5.", "Big center.", "Prepares g7 bishop.", "Develops.", "Long diagonal!",
                "Prepares castling.", "Castles.", "Castles.", "Pressures e4 immediately!"
            }));

        list.add(o("benko-gambit", "A57", "Benoni, Benko & Dutch", "Benko Gambit", INDIAN,
            Color.BLACK, "Intermediate", "Medium",
            "Pure positional gambit magic! Black sacrifices the b-pawn on move 3 to open BOTH the a- and b-files for relentless endgame-long rook pressure.",
            "Trade dark-squared bishops with ...Bxa6 to strip White's castling, then double rooks on the a- and b-files!",
            "You're happy to trade queens—your rook and g7 bishop pressure is actually STRONGER in the endgame!",
            new String[]{"d4","Nf6","c4","c5","d5","b5","cxb5","a6","bxa6","Bxa6","Nc3","d6","e4","Bxf1","Kxf1","g6"},
            new String[]{
                "d4.", "Nf6.", "c4.", "c5.", "d5.", "The Benko Gambit! Undermines White's queenside.",
                "Accepts.", "Opens BOTH a- and b-files!", "Fully accepted.", "Develops with tempo on f1!",
                "Controls e4.", "Solidifies.", "Takes center.", "Strips castling rights!", "Must take with king.",
                "Prepares ...Bg7, ...O-O, and huge pressure on a2/b2!"
            }));

        list.add(o("dutch-leningrad", "A87", "Benoni, Benko & Dutch", "Dutch Defense — Leningrad", INDIAN,
            Color.BLACK, "Intermediate", "Medium",
            "Ambitious attacking fusion of the Dutch ...f5 with a King's Indian fianchetto! Fighting for a win against 1.d4 from move 1.",
            "Complete ...Bg7, ...O-O, ...d6, ...Qe8, and strike in the center with ...e5!",
            "Watch your weakened e8-h5 diagonal early—don't hang tactics on e6!",
            new String[]{"d4","f5","g3","Nf6","Bg2","g6","Nf3","Bg7","O-O","O-O","c4","d6","Nc3","Qe8"},
            new String[]{
                "d4.", "Dutch Defense: immediately fights for e4!", "White fianchettoes.", "Controls e4.",
                "Strong diagonal.", "Leningrad setup!", "Develops.", "Active bishop.", "Castles.",
                "Castles.", "Claims queenside space.", "Prepares ...e5.", "Develops.", "Classic Leningrad queen supporting ...e5!"
            }));

        list.add(o("dutch-stonewall", "A90", "Benoni, Benko & Dutch", "Dutch Defense — Stonewall", INDIAN,
            Color.BLACK, "Beginner", "Medium",
            "Rock-solid dark-square fortress! Black locks down e4 with a c6-d5-e6-f5 pawn wall, plants a knight on e4, and launches a kingside attack.",
            "Plant a monster knight on e4, swing the rook via ...Rf6-h6, and attack White's castled king!",
            "Guard the weak e5 square carefully and trade off your passive c8 bishop via ...Bd7-e8-h5!",
            new String[]{"d4","f5","g3","Nf6","Bg2","e6","Nf3","d5","O-O","Bd6","c4","c6","b3","Qe7","Bb2","O-O"},
            new String[]{
                "d4.", "Dutch Defense.", "g3.", "Nf6.", "Bg2.", "Supports ...d5.", "Nf3.",
                "The Stonewall! Clamps down on e4.", "Castles.", "Active attacking bishop.", "Challenges center.",
                "Completes the Stonewall pawn wall!", "Prepares Ba3.", "Covers e5 and prepares kingside play.",
                "Fianchettoes.", "Castles into a fierce attacking setup!"
            }));

        list.add(o("dutch-classical", "A96", "Benoni, Benko & Dutch", "Dutch Defense — Classical", INDIAN,
            Color.BLACK, "Intermediate", "Medium",
            "Dynamic classical Dutch! Black develops ...Be7, ...O-O, ...d6, and swings the queen to e8-h5 for a direct kingside assault.",
            "Transfer the queen via ...Qe8-h5, push ...e5, and attack White's kingside.",
            "Avoid letting White open the center before your king is safely tucked away!",
            new String[]{"d4","f5","g3","Nf6","Bg2","e6","Nf3","Be7","O-O","O-O","c4","d6","Nc3","Qe8","Qc2","Qh5"},
            new String[]{
                "d4.", "f5.", "g3.", "Nf6.", "Bg2.", "e6.", "Nf3.", "Classical Dutch development.",
                "Castles.", "Castles.", "c4.", "Prepares ...e5.", "Nc3.", "Swings queen toward kingside!",
                "Prepares e4.", "Eyes f3 and h2—classic Dutch attack!"
            }));

        // ==================== ENGLISH, RÉTI & FLANK OPENINGS (8 variations) ====================
        list.add(o("english-symmetrical", "A30", "English Opening", "Symmetrical Variation", FLANK,
            Color.WHITE, "Intermediate", "High",
            "Flexible strategic weapon! White controls d5 from the flank and builds long-diagonal dominance with g3+Bg2.",
            "Develop Nc3, g3, Bg2, Nf3, O-O, and break first in the center with d4 or on the queenside with b4.",
            "Watch out for Black's ...d5 break—keep firm piece control over the d5 square!",
            new String[]{"c4","c5","Nc3","Nc6","g3","g6","Bg2","Bg7","Nf3","Nf6","O-O","O-O","d4","cxd4","Nxd4"},
            new String[]{
                "English Opening: controls d5 from the flank.", "Symmetrical reply.", "Controls d5/e4.",
                "Black mirrors.", "Prepares fianchetto.", "Mirrors.", "Long diagonal.", "Opposes.",
                "Develops.", "Develops.", "Castles.", "Castles.", "White strikes the center first!",
                "Captures.", "Active central knight!"
            }));

        list.add(o("english-reversed-sicilian", "A20", "English Opening", "Reversed Sicilian (1...e5)", FLANK,
            Color.WHITE, "Intermediate", "Very High",
            "Play the Sicilian Dragon WITH AN EXTRA TEMPO! White dominates the h1-a8 diagonal and expands on the queenside with Rb1 and b4.",
            "Fianchetto Bg2, play d3, Rb1, a3, and push b4-b5 to crush Black's queenside.",
            "Don't allow Black an easy ...d5 break unless you're ready to win the resulting open battle!",
            new String[]{"c4","e5","Nc3","Nf6","Nf3","Nc6","g3","d5","cxd5","Nxd5","Bg2","Nb6","O-O","Be7","d3","O-O"},
            new String[]{
                "English Opening.", "Creates a Reversed Sicilian!", "Controls d5.", "Develops.",
                "Attacks e5.", "Defends e5.", "Prepares the mighty g2 bishop!", "Black strikes center.",
                "Trades flank for center pawn!", "Recaptures.", "X-rays d5!", "Retreats from the bishop's fire.",
                "Castles.", "Develops.", "Controls e4.", "Castles."
            }));

        list.add(o("english-botvinnik", "A26", "English Opening", "Botvinnik System", FLANK,
            Color.WHITE, "Beginner", "High",
            "World Champion Mikhail Botvinnik's ironclad setup! White builds a c4-d3-e4 pawn triangle with a g2 bishop, then expands on EITHER wing with f4 or b4.",
            "Arrange c4, Nc3, g3, Bg2, d3, e4, Nge2, O-O—then launch a roaring f4 kingside attack!",
            "Guard the d4 hole carefully with Nc3 and Bg2 so Black can't plant a permanent knight there.",
            new String[]{"c4","e5","Nc3","Nc6","g3","g6","Bg2","Bg7","d3","d6","e4","Nf6","Nge2","O-O","O-O","Be6"},
            new String[]{
                "c4.", "e5.", "Nc3.", "Nc6.", "g3.", "g6.", "Bg2.", "Bg7.", "d3.", "d6.",
                "Completes the Botvinnik pawn triangle!", "Develops.", "Keeps the f-pawn free for f4!",
                "Castles.", "Castles.", "Develops actively, eyeing c4 and preparing ...Qd7—rich strategic battle!"
            }));

        list.add(o("english-four-knights", "A28", "English Opening", "Four Knights Variation", FLANK,
            Color.WHITE, "Intermediate", "Very High",
            "One of the most principled, popular English main lines! White develops both knights before committing the d-pawn, inviting a sharp ...Bb4 pin.",
            "Keep the c4+e3 structure flexible, recapture Qxc3 to keep an unharmed structure, and push d4 at the right moment.",
            "After 4.e3 Bb4, play Qc2! so ...Bxc3 doesn't double your c-pawns.",
            new String[]{"c4","e5","Nc3","Nf6","Nf3","Nc6","e3","Bb4","Qc2","Bxc3","Qxc3","Qe7","d4","Ne4","Qd3","exd4","Nxd4"},
            new String[]{
                "c4.", "e5.", "Nc3.", "Nf6.", "Nf3.", "Nc6.", "Quiet flexible setup.",
                "Pins c3 and prepares ...e4/...O-O.", "Avoids doubled c-pawns!", "Black trades.",
                "Clean recapture!", "Supports e5 and eyes e-file.", "White strikes in the center!",
                "Active central jump hitting the queen!", "Steps back cleanly.", "Opens center.", "Recaptures—rich middlegame!"
            }));

        list.add(o("english-kramnik-shirov", "A21", "English Opening", "Kramnik-Shirov Counterattack (2...Bb4)", FLANK,
            Color.BLACK, "Intermediate", "High",
            "Fighting modern weapon against the English! Instead of symmetric play, Black immediately develops 2...Bb4 to disrupt White's setup.",
            "Provoke Nd5, retreat cleanly to e7/c5, and seize central space with ...d6, ...e4, and ...f5!",
            "Avoid losing tempos with your dark-squared bishop—tuck it calmly on e7 and fight on the kingside.",
            new String[]{"c4","e5","Nc3","Bb4","Nd5","Be7","Nf3","d6","d4","e4","Nd2","f5","e3","Nf6"},
            new String[]{
                "c4.", "e5.", "Nc3.", "Kramnik-Shirov 2...Bb4! Seizes immediate initiative.",
                "White jumps in.", "Calmly retreats—e5 is well defended.", "Attacks e5.",
                "Solid support.", "White claims space.", "Gains kingside space with tempo!",
                "Knight repositions.", "Claims huge space on the kingside!", "Solidifies.", "Dynamic, imbalanced fight!"
            }));

        list.add(o("english-flohr-mikenas", "A18", "English Opening", "Anglo-Indian — Flohr-Mikenas Attack", FLANK,
            Color.WHITE, "Intermediate", "High",
            "Sharp, aggressive test of 1...Nf6 2...e6! White builds a huge e4 pawn center immediately with 3.Nc3 and 4.e4, aiming for a fierce attack.",
            "Push e4-e5 to gain central space, seize the bishop pair or open b-file, and attack Black's king!",
            "After 4...d5 5.e5 d4 6.exf6 dxc3, stay sharp—White gets rapid development and open lines!",
            new String[]{"c4","Nf6","Nc3","e6","e4","d5","e5","d4","exf6","dxc3","bxc3","Qxf6","d4","c5","Nf3"},
            new String[]{
                "c4.", "Nf6.", "Nc3.", "e6.", "Flohr-Mikenas! Seizes e4 without playing d4 first!",
                "Black counter-strikes in the center.", "Kicks the knight.", "Counter-attacks c3!",
                "Captures.", "Takes c3.", "Builds a strong central pawn base.", "Recaptures.",
                "White grabs the full center!", "Black hits d4.", "Sharp, fighting middlegame!"
            }));

        list.add(o("english-symmetrical-hedgehog", "A30", "English Opening", "Symmetrical — Hedgehog Setup", FLANK,
            Color.BLACK, "Advanced", "Very High",
            "Bobby Fischer and Anatoly Karpov's hypermodern defensive jewel! Black builds a coiled a6-b6-d6-e6 pawn wall and waits to explode with ...b5 or ...d5.",
            "Place pawns on a6-b6-d6-e6, rooks on c8/e8, knights on f6/d7, and spring ...d5 or ...b5 when White overextends!",
            "Don't push ...d5 prematurely—wait until every piece is coordinated behind your coiled pawn wall!",
            new String[]{"c4","c5","Nf3","Nf6","g3","b6","Bg2","Bb7","O-O","e6","Nc3","Be7","d4","cxd4","Qxd4","d6","Rd1","a6"},
            new String[]{
                "c4.", "c5.", "Nf3.", "Nf6.", "g3.", "Prepares Hedgehog fianchetto.", "Bg2.",
                "Long diagonal.", "Castles.", "Solid.", "Develops.", "Smooth development.",
                "White grabs central space.", "Opens c-file.", "Centralized queen.", "Coils into the Hedgehog shell!",
                "Eyes d6.", "Prevents Nb5—textbook Hedgehog fortress!"
            }));

        list.add(o("english-bremen", "A22", "English Opening", "Bremen / Reversed Dragon (3.g3)", FLANK,
            Color.WHITE, "Intermediate", "High",
            "Reversed Sicilian Dragon setup! White fianchettoes Bg2 against 2...Nf6, allowing Black ...d5 and enjoying effortless pressure on d5 and b7.",
            "Fianchetto Bg2, play Nf3, O-O, d3, and either Rb1+b4 or Bg5/Qb3 targeting Black's center.",
            "Keep an eye on Black's ...Be6 and ...Qd7 ideas—contest the center actively.",
            new String[]{"c4","e5","Nc3","Nf6","g3","d5","cxd5","Nxd5","Bg2","Nb6","Nf3","Nc6","O-O","Be7","d3","O-O"},
            new String[]{
                "c4.", "e5.", "Nc3.", "Nf6.", "Bremen System: prepares Bg2 immediately.", "Black strikes center.",
                "Trades flank for center pawn!", "Recaptures.", "X-rays d5 and b7!", "Sidesteps trades.",
                "Develops.", "Supports e5.", "Castles.", "Prepares castling.", "Solid support.", "Castles—classic Reversed Dragon!"
            }));

        list.add(o("english-agincourt", "A13", "English Opening", "Agincourt Defense (1...e6)", FLANK,
            Color.BLACK, "Beginner", "High",
            "Solid, universal defense against 1.c4! Black prepares ...d5 safely without committing to risky gambits and keeps transposition options to QGD or Catalan.",
            "Support d5 with ...e6 and ...Nf6, develop ...Be7 and ...O-O, then strike cleanly with ...c5!",
            "After 2.Nf3 d5 3.g3, follow up with ...Nf6, ...Be7, ...O-O, and ...c5 for easy equality.",
            new String[]{"c4","e6","Nf3","d5","g3","Nf6","Bg2","Be7","O-O","O-O","b3","c5","Bb2","Nc6"},
            new String[]{
                "c4.", "Agincourt Defense: solid, flexible reply.", "Develops.", "Claims center.",
                "Prepares Catalan-style fianchetto.", "Develops.", "Long diagonal.", "Prepares castling.",
                "Castles.", "Castles.", "Double fianchetto!", "Challenges White's center cleanly!",
                "Eyes e5/d4.", "Develops—rock-solid equality for Black!"
            }));

        list.add(o("reti-opening", "A09", "Réti & Flank Systems", "Réti Opening (1.Nf3 d5 2.c4)", FLANK,
            Color.WHITE, "Intermediate", "High",
            "Pure hypermodern art! White invites Black to occupy the center, then chips it down with c4, b3, and g3.",
            "Undermine Black's center from both flanks with c4 and b3/g3 while maintaining a huge lead in development.",
            "After 2...d4, strike immediately with 3.e3 or 3.b4! so Black can't lock you out.",
            new String[]{"Nf3","d5","c4","d4","e3","Nc6","exd4","Nxd4","Nxd4","Qxd4","Nc3","e5","d3","Nf6","Be3"},
            new String[]{
                "The Réti: flexible central control.", "Black takes center.", "Flank strike on d5!",
                "Gains space.", "Immediately undermines d4!", "Supports d4.", "Opens center.",
                "Centralizes.", "Trades active knight.", "Queen recaptures.", "Develops with tempo on the queen!",
                "Black claims space.", "Solid.", "Develops.", "Develops with tempo again!"
            }));

        list.add(o("colle-system", "D05", "Réti & Flank Systems", "Colle System", FLANK,
            Color.WHITE, "Beginner", "High",
            "Simple, reliable, and deadly! White develops quietly with d4, Nf3, e3, Bd3, Nbd2, c3, O-O—then unleashes the e4 break to blow open Black's kingside!",
            "Build the compact pyramid, prepare e4 with Re1/Nbd2, and aim Bd3 straight at h7!",
            "Don't leave your c1 bishop trapped forever—the whole point of the e4 break is to unleash it!",
            new String[]{"d4","d5","Nf3","Nf6","e3","e6","Bd3","c5","c3","Nc6","Nbd2","Bd6","O-O","O-O","Re1","e5"},
            new String[]{
                "d4.", "d5.", "Nf3.", "Nf6.", "The Colle System: ultra-solid.", "e6.",
                "Targets h7.", "Challenges center.", "Builds pyramid.", "Pressures d4.",
                "Prepares e4!", "Active bishop.", "Castles.", "Castles.", "Supports the e4 push!", "Dynamic clash!"
            }));

        list.add(o("trompowsky-main", "A45", "Réti & Flank Systems", "Trompowsky Attack (2.Bg5)", FLANK,
            Color.WHITE, "Intermediate", "Medium",
            "Practical surprise weapon against 1...Nf6! Sidesteps every Indian Defense and immediately threatens to double Black's pawns.",
            "Play sharp, original positions—either damage Black's structure with Bxf6 or drop back to a strong f4/h4 diagonal.",
            "Against 2...Ne4, retreat calmly to Bf4 or h4—don't lose your bishop for nothing!",
            new String[]{"d4","Nf6","Bg5","Ne4","Bf4","d5","e3","c5","Bd3","Nf6","c3","Nc6","Nd2"},
            new String[]{
                "d4.", "Nf6.", "The Trompowsky! Bypasses all Indian theory.", "Sharpest reply hitting the bishop.",
                "Retreats to a strong London diagonal.", "Claims center.", "Solid.", "Challenges d4.",
                "Kicks e4 knight.", "Retreats safely.", "Solid pyramid.", "Develops.", "Flexible setup!"
            }));

        list.add(o("birds-opening", "A02", "Réti & Flank Systems", "Bird's Opening (1.f4)", FLANK,
            Color.WHITE, "Beginner", "Medium",
            "Fun offbeat attacking opening! White clamps down on e5 from move 1, playing a Dutch Defense with an extra tempo.",
            "Fianchetto Bb2 to supercharge control over e5, castle kingside, and launch a rook-lift attack!",
            "Watch out for From's Gambit (1...e5!)—know 2.fxe5 d6 3.exd6 Bxd6 to stay safe!",
            new String[]{"f4","d5","Nf3","Nf6","e3","g6","b3","Bg7","Bb2","O-O","Be2","c5","O-O","Nc6"},
            new String[]{
                "Bird's Opening! Grabs e5 control immediately.", "Black claims center.", "Controls e5.",
                "Develops.", "Solid support.", "Black fianchettoes.", "Prepares Bb2!", "Long diagonal.",
                "Slices toward Black's king!", "Castles.", "Prepares castling.", "Challenges center.",
                "Castles.", "Rich original fight!"
            }));

        list.add(o("nimzo-larsen", "A01", "Réti & Flank Systems", "Nimzowitsch-Larsen Attack (1.b3)", FLANK,
            Color.WHITE, "Beginner", "Medium",
            "Creative hypermodern weapon loved by Hikaru Nakamura and Bent Larsen! White fianchettoes on b2 immediately to aim at e5 and Black's kingside.",
            "Control the a1-h8 diagonal with Bb2, target e5, and outplay opponents in fresh, non-theoretical middlegames.",
            "Don't let Black's pawns roll over you—keep pressure on e5 with Nf3, Bb5, or f4!",
            new String[]{"b3","e5","Bb2","Nc6","e3","Nf6","Bb5","Bd6","Na3","O-O","Nc4","Re8","Ne2"},
            new String[]{
                "1.b3! Sidesteps mainstream theory.", "Claims center.", "Immediately attacks e5!",
                "Defends e5.", "Opens f1 bishop.", "Develops.", "Pins the defender of e5!",
                "Solid support.", "Heads straight to c4 to hit d6!", "Castles.",
                "Pressures d6 and e5.", "Supports e5.", "Flexible, creative chess!"
            }));

        return list;
    }
}
