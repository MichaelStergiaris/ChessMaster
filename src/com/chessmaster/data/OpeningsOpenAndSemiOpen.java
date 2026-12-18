package com.chessmaster.data;

import com.chessmaster.model.Color;
import java.util.*;

/**
 * Open Games (1.e4 e5) and Semi-Open Games (1.e4 ...) grouped cleanly by Core Opening -> Variation.
 */
final class OpeningsOpenAndSemiOpen {

    private static final String OPEN = OpeningDatabase.CAT_OPEN;
    private static final String SEMI = OpeningDatabase.CAT_SEMI_OPEN;

    private static Opening o(String id, String eco, String core, String var, String cat,
                             Color side, String diff, String pop, String summary,
                             String plan, String trap, String[] moves, String[] notes) {
        return new Opening(id, eco, core, var, cat, side, diff, pop, summary, plan, trap,
                Arrays.asList(moves), Arrays.asList(notes));
    }

    static List<Opening> build() {
        List<Opening> list = new ArrayList<>();

        // ==================== ITALIAN GAME (6 variations) ====================
        list.add(o("italian-giuoco-piano", "C53", "Italian Game", "Giuoco Piano (Main Line)", OPEN,
            Color.WHITE, "Beginner", "Very High",
            "Classical harmonious development targeting Black's weak f7 square while building an ideal c3+d4 pawn center.",
            "Prepare c3 and d4 to seize the center, castle quickly, and aim bishops at Black's kingside.",
            "Watch out for ...Nxe4 tactics if e4 is left undefended before c3/d3 or O-O.",
            new String[]{"e4","e5","Nf3","Nc6","Bc4","Bc5","c3","Nf6","d4","exd4","cxd4","Bb4+","Bd2","Bxd2+","Nbxd2","d5"},
            new String[]{
                "Claims central space and opens diagonals for the queen and bishop.",
                "Black mirrors in the center to fight for equal space.",
                "Develops a knight with tempo, attacking Black's e5 pawn.",
                "Defends e5 naturally while developing toward the center.",
                "The Italian Bishop targets f7, Black's weakest square.",
                "Black mirrors symmetrically, targeting f2.",
                "Prepares a strong central advance with d4.",
                "Develops and counter-attacks White's e4 pawn.",
                "Strikes in the center immediately!",
                "Black captures to open the e-file.",
                "White establishes an imposing central pawn duo.",
                "Black checks to disrupt White's coordination.",
                "Blocks cleanly and offers a bishop trade.",
                "Black removes White's dark-squared bishop.",
                "Recaptures while keeping the c3 square clear and defending e4.",
                "Black strikes back in the center—lively classical middlegame!"
            }));

        list.add(o("italian-pianissimo", "C50", "Italian Game", "Giuoco Pianissimo (Slow Italian)", OPEN,
            Color.WHITE, "Beginner", "Very High",
            "The modern grandmaster favorite! White plays d3 calmly, castles, and maneuvers Nbd2-f1-g3 for a lasting positional squeeze.",
            "Castle safely, reinforce e4 with Re1, tuck the bishop on b3, and reroute the knight via d2-f1-g3.",
            "Give the light-squared bishop an escape with a4 or Bb3 so ...Na5 can't trap or trade it off.",
            new String[]{"e4","e5","Nf3","Nc6","Bc4","Bc5","c3","Nf6","d3","d6","O-O","O-O","Re1","a6","Bb3","Ba7"},
            new String[]{
                "Controls d5 and f5.", "Contests the center.", "Attacks e5.", "Defends e5.",
                "Aims at f7.", "Classical mirror.", "Supports d3/d4 and creates a c2 retreat.",
                "Attacks e4.", "Giuoco Pianissimo: defends e4 solidly and keeps tension.",
                "Opens Black's c8 bishop and fortifies e5.", "King safety first.", "Black castles too.",
                "Protects e4 and frees f1 for the classic knight maneuver.", "Creates an a7 retreat for Black's bishop.",
                "Steps away from ...Na5 harassment.", "Preserves the active bishop on the a7-g1 diagonal."
            }));

        list.add(o("italian-evans", "C51", "Italian Game", "Evans Gambit", OPEN,
            Color.WHITE, "Intermediate", "High",
            "Romantic attacking classic! White sacrifices the b-pawn to win massive tempos, build a huge center, and storm Black's king.",
            "Accept no slow play: push c3, d4, O-O, and pile onto f7 and the open central files.",
            "Don't let Black consolidate with ...d6 and ...Bb6—strike immediately with d4 and Qb3!",
            new String[]{"e4","e5","Nf3","Nc6","Bc4","Bc5","b4","Bxb4","c3","Ba5","d4","exd4","O-O","d6","cxd4","Bb6"},
            new String[]{
                "King's pawn opening.", "Symmetrical reply.", "Attacks e5.", "Defends e5.",
                "Targets f7.", "Black mirrors.", "The Evans Gambit! Deflects the bishop to gain huge speed.",
                "Black accepts the offered pawn.", "Gains tempo on the bishop and prepares d4.",
                "Retreats while maintaining pressure on c3.", "Seizes the center immediately!",
                "Opens the e-file.", "White castles rapidly, prioritizing attack over material.",
                "Black tries to solidify.", "White regains a massive central pawn duo.",
                "Black retreats safely—fierce initiative for White!"
            }));

        list.add(o("italian-fried-liver", "C57", "Italian Game", "Two Knights — Fried Liver Attack", OPEN,
            Color.WHITE, "Beginner", "Very High",
            "Famous tactical blitz! White jumps Ng5 to attack f7, and if Black carelessly recaptures Nxd5, White sacrifices the knight on f7!",
            "Attack f7 with Ng5, sacrifice Nxf7 to drag Black's king into the center, then follow with Qf3+ and Nc3!",
            "Only play Nxf7 if Black falls for 5...Nxd5! Against 5...Na5, switch to Bb5+.",
            new String[]{"e4","e5","Nf3","Nc6","Bc4","Nf6","Ng5","d5","exd5","Nxd5","Nxf7","Kxf7","Qf3+","Ke6","Nc3"},
            new String[]{
                "Claims center.", "Classical reply.", "Attacks e5.", "Defends e5.",
                "Targets f7.", "Two Knights Defense: counter-attacks e4.", "Immediately piles onto f7!",
                "Blocks the c4 bishop's diagonal.", "Captures the center pawn.",
                "Black takes back—stepping straight into the Fried Liver!", "THE FRIED LIVER SACRIFICE! Forks Queen and Rook!",
                "Black must accept with the king.", "Double attack on the exposed king and d5 knight!",
                "Black's only way to cling to the d5 knight.", "Piles a third attacker onto the pinned d5 knight!"
            }));

        list.add(o("italian-polerio", "C57", "Italian Game", "Two Knights — Polerio Defense", OPEN,
            Color.BLACK, "Intermediate", "High",
            "Black's principled refutation of Ng5! Instead of falling for the Fried Liver, Black plays 5...Na5 to seize active piece counterplay.",
            "Sacrifice one pawn via ...Na5 and ...c6 to open lines, chase White's bishop, and launch a fierce initiative.",
            "Never play 5...Nxd5 unless you're ready for the terrifying Fried Liver attack!",
            new String[]{"e4","e5","Nf3","Nc6","Bc4","Nf6","Ng5","d5","exd5","Na5","Bb5+","c6","dxc6","bxc6","Be2","h6","Nf3","e4"},
            new String[]{
                "e4.", "e5.", "Nf3.", "Nc6.", "Bc4.", "Two Knights Defense.", "Attacks f7.",
                "Blocks the diagonal.", "Captures.", "Polerio Defense: counter-attacks c4 instead of Nxd5!",
                "Checks to gain time.", "Blocks check and attacks the bishop.", "White grabs a pawn.",
                "Black recaptures with open files and rapid development.", "Safe retreat.",
                "Kicks the intrusive g5 knight.", "Knight retreats.", "Black seizes central space and strong initiative!"
            }));

        list.add(o("italian-hungarian", "C50", "Italian Game", "Hungarian Defense", OPEN,
            Color.BLACK, "Beginner", "Medium",
            "Ultra-solid, trap-proof defense against the Italian! Black puts the bishop on e7 to avoid every Fried Liver and Evans Gambit trick.",
            "Keep a rock-solid e5 stronghold with ...d6, ...Nf6, and ...O-O, then counter-attack on the queenside.",
            "Avoid passivity—prepare ...Bg4 or ...exd4 at the right moment so White can't crush your space.",
            new String[]{"e4","e5","Nf3","Nc6","Bc4","Be7","d4","d6","Nc3","Nf6","h3","O-O","O-O","exd4","Nxd4"},
            new String[]{
                "e4.", "e5.", "Nf3.", "Nc6.", "Bc4.", "The Hungarian Defense: completely shuts down Ng5 and b4 gambits!",
                "White grabs central space.", "Solidly defends e5.", "Develops cleanly.",
                "Develops and pressures e4.", "Prevents ...Bg4.", "Black castles into safety.",
                "White castles.", "Releases tension to free Black's pieces.", "Balanced classical middlegame."
            }));

        // ==================== RUY LOPEZ (6 variations) ====================
        list.add(o("ruy-morphy", "C78", "Ruy Lopez", "Morphy Defense (Closed)", OPEN,
            Color.WHITE, "Intermediate", "Very High",
            "The classical gold standard of chess. White pressures Black's e5 defender, builds c3+d4, and launches a patient kingside squeeze.",
            "Preserve the Spanish bishop on b3, push c3+d4, and maneuver Nbd2-f1-g3 toward Black's king.",
            "Don't fall for the Noah's Ark Trap (...c4 trapping the b3 bishop if you forget c3/a4!).",
            new String[]{"e4","e5","Nf3","Nc6","Bb5","a6","Ba4","Nf6","O-O","Be7","Re1","b5","Bb3","d6","c3","O-O","h3"},
            new String[]{
                "Claims central space.", "Mirrors in the center.", "Attacks e5.", "Defends e5.",
                "The Ruy Lopez! Pressures c6, the defender of e5.", "Morphy Defense: challenges the bishop.",
                "Maintains diagonal pressure.", "Develops and attacks e4.", "King safety and prepares Re1.",
                "Prepares castling.", "Defends e4 and threatens Bxc6 + Nxe5.", "Breaks the pin with queenside space.",
                "Ideal diagonal eyeing f7.", "Fortifies e5 and opens the c8 bishop.", "Prepares d4 and gives the bishop c2.",
                "Black castles.", "Prevents ...Bg4 before pushing d4."
            }));

        list.add(o("ruy-berlin", "C65", "Ruy Lopez", "Berlin Defense", OPEN,
            Color.BLACK, "Advanced", "Very High",
            "World-championship fortress popularized by Kramnik. Black trades queens early into the famous 'Berlin Wall' endgame with the bishop pair.",
            "Neutralize White's attack early, stabilize the king on d8/e8, and use your two bishops in the endgame.",
            "Watch out for d4xe5 tactics on the e-file—remember to retreat the knight via ...Nd6!",
            new String[]{"e4","e5","Nf3","Nc6","Bb5","Nf6","O-O","Nxe4","d4","Nd6","Bxc6","dxc6","dxe5","Nf5","Qxd8+","Kxd8"},
            new String[]{
                "e4.", "e5.", "Nf3.", "Nc6.", "Bb5.", "The Berlin Defense! Counter-attacks e4 immediately.",
                "White castles, inviting the endgame.", "Black captures e4.", "Opens the e-file immediately.",
                "Hits the b5 bishop and clears the e-file.", "Damages Black's queenside structure.",
                "Recaptures toward the center.", "Reclaims the pawn and kicks the knight.",
                "Centralizes the knight before queens come off.", "Trades queens.", "The impenetrable Berlin Wall!"
            }));

        list.add(o("ruy-marshall", "C89", "Ruy Lopez", "Marshall Attack", OPEN,
            Color.BLACK, "Advanced", "High",
            "One of the sharpest grandmaster gambits in chess! Black sacrifices the e5 pawn for blazing piece activity against White's kingside.",
            "Play ...d5 as soon as White plays c3, clear the e-file, and swarm White's king with ...Bd6, ...Qh4, and ...Re8.",
            "Be ready if White plays 8.a4 or 8.h3 (Anti-Marshall) to sidestep 8...d5.",
            new String[]{"e4","e5","Nf3","Nc6","Bb5","a6","Ba4","Nf6","O-O","Be7","Re1","b5","Bb3","O-O","c3","d5","exd5","Nxd5","Nxe5","Nxe5","Rxe5","c6"},
            new String[]{
                "e4.", "e5.", "Nf3.", "Nc6.", "Bb5.", "a6.", "Ba4.", "Nf6.", "O-O.", "Be7.", "Re1.", "b5.",
                "Bb3.", "Black castles early, setting up the Marshall!", "Steps into the gambit.",
                "THE MARSHALL ATTACK! Strikes the center at once!", "White accepts.", "Activates the knight.",
                "White grabs the pawn.", "Opens lines.", "Rook recaptures, exposed on e5.",
                "Defends d5 and prepares ...Bd6 attacking the rook and h2!"
            }));

        list.add(o("ruy-exchange", "C68", "Ruy Lopez", "Exchange Variation", OPEN,
            Color.WHITE, "Beginner", "High",
            "Bobby Fischer's strategic weapon! White immediately doubles Black's c-pawns to create a winning 4-vs-3 kingside pawn majority for the endgame.",
            "Trade pieces down toward a pawn endgame where White's healthy kingside majority creates a passed pawn.",
            "Don't take 5.Nxe5 immediately—Black gets it back cleanly with 5...Qd4! Castle first.",
            new String[]{"e4","e5","Nf3","Nc6","Bb5","a6","Bxc6","dxc6","O-O","f6","d4","exd4","Nxd4","c5","Nb3","Qxd1","Rxd1"},
            new String[]{
                "e4.", "e5.", "Nf3.", "Nc6.", "Bb5.", "a6.", "Exchange Variation! Inflicts doubled c-pawns right away.",
                "Recaptures toward the center and opens the d-file.", "Castles safely (avoiding 5.Nxe5 Qd4).",
                "Solidly defends e5.", "Strikes in the center immediately!", "Black captures.",
                "Centralizes the knight.", "Kicks the knight and grabs space.", "Retreats cleanly.",
                "Trades queens toward White's favorable endgame.", "Activates the rook on the open d-file!"
            }));

        list.add(o("ruy-open", "C80", "Ruy Lopez", "Open Defense", OPEN,
            Color.BLACK, "Advanced", "Medium",
            "Active, concrete counter-play! Instead of retreating passively with ...Be7, Black grabs the e4 pawn and fights dynamically for open lines.",
            "Use ...d5, ...Be6, and ...Bc5 to stay super active and keep White's center under constant pressure.",
            "Don't forget ...b5 before ...d5—otherwise White's bishop pins c6 and wins a piece!",
            new String[]{"e4","e5","Nf3","Nc6","Bb5","a6","Ba4","Nf6","O-O","Nxe4","d4","b5","Bb3","d5","dxe5","Be6"},
            new String[]{
                "e4.", "e5.", "Nf3.", "Nc6.", "Bb5.", "a6.", "Ba4.", "Nf6.", "O-O.",
                "Open Defense! Black boldly takes e4.", "Strikes centrally immediately.",
                "Crucial! Kicks the bishop before pushing d5.", "Retreats.", "Stakes a big central claim.",
                "White regains the pawn.", "Develops smoothly and defends d5."
            }));

        list.add(o("ruy-steinitz", "C72", "Ruy Lopez", "Modern Steinitz Defense", OPEN,
            Color.BLACK, "Intermediate", "Medium",
            "Sturdy classical setup where Black inserts ...a6 first and then fortifies e5 with ...d6, keeping a flexible, resilient counter-punch.",
            "Hold the e5 stronghold firmly, develop ...Bd7 and ...Nf6, and prepare ...f5 or ...c5 breaks.",
            "Watch out for White's d4 push—maintain enough defenders on e5!",
            new String[]{"e4","e5","Nf3","Nc6","Bb5","a6","Ba4","d6","O-O","Bd7","c3","Nf6","Re1","Be7","d4","O-O"},
            new String[]{
                "e4.", "e5.", "Nf3.", "Nc6.", "Bb5.", "a6.", "Ba4.",
                "Modern Steinitz: solid support for e5.", "Castles.", "Breaks the pin cleanly.",
                "Prepares d4.", "Develops kingside.", "Protects e4.", "Prepares castling.",
                "White claims central space.", "Black castles into a rock-solid fortress."
            }));

        list.add(o("ruy-chigorin", "C98", "Ruy Lopez", "Chigorin Defense (Closed)", OPEN,
            Color.BLACK, "Intermediate", "Very High",
            "The classic Closed Ruy Lopez main line! Black reroutes the c6 knight to a5 to hit White's b3 bishop and unleash ...c5 counterplay.",
            "Maintain e5 with ...d6 and ...Qc7, drive away or trade the b3 bishop with ...Na5, and fight for queenside space with ...c5.",
            "Don't forget ...c5 after ...Na5—otherwise the knight sits stranded on the rim!",
            new String[]{"e4","e5","Nf3","Nc6","Bb5","a6","Ba4","Nf6","O-O","Be7","Re1","b5","Bb3","d6","c3","O-O","h3","Na5","Bc2","c5","d4","Qc7"},
            new String[]{
                "e4.", "e5.", "Nf3.", "Nc6.", "Bb5.", "a6.", "Ba4.", "Nf6.", "O-O.", "Be7.",
                "Re1.", "b5.", "Bb3.", "d6.", "c3.", "O-O.", "h3.",
                "Chigorin Defense! Attacks the Spanish bishop and clears c5.", "Retreats to preserve the bishop.",
                "Seizes queenside space and challenges d4!", "White strikes centrally.",
                "Overprotects e5 and connects rooks—deep classical battle!"
            }));

        list.add(o("ruy-breyer", "C95", "Ruy Lopez", "Breyer Defense (Closed)", OPEN,
            Color.BLACK, "Advanced", "High",
            "Deep hypermodern masterpiece favored by Magnus Carlsen and Boris Spassky! Black retreats the knight to b8 only to redeploy it harmoniously to d7.",
            "Reroute ...Nb8-d7 to support e5 without blocking the c-pawn, then expand with ...c5 and ...Bb7.",
            "Be patient with ...Nb8—it looks backwards, but it keeps e5 rock-solid and frees ...c5!",
            new String[]{"e4","e5","Nf3","Nc6","Bb5","a6","Ba4","Nf6","O-O","Be7","Re1","b5","Bb3","d6","c3","O-O","h3","Nb8","d4","Nbd7"},
            new String[]{
                "e4.", "e5.", "Nf3.", "Nc6.", "Bb5.", "a6.", "Ba4.", "Nf6.", "O-O.", "Be7.",
                "Re1.", "b5.", "Bb3.", "d6.", "c3.", "O-O.", "h3.",
                "The Breyer! Relocates the knight away from d4/c5 traffic.", "White claims central space.",
                "Completes the Breyer maneuver, reinforcing e5 and opening the c-file!"
            }));

        list.add(o("ruy-zaitsev", "C92", "Ruy Lopez", "Zaitsev Variation (Closed)", OPEN,
            Color.BLACK, "Advanced", "High",
            "Anatoly Karpov's dynamic Closed Ruy Lopez weapon! Black fianchettoes on b7 and plants the rook on e8 to blast pressure at White's e4 pawn.",
            "Keep the c6 knight active while hitting e4 with ...Bb7 and ...Re8, then counter in the center.",
            "Watch out for White's Ng5 tactical shots on f7 when ...Bb7 leaves the kingside!",
            new String[]{"e4","e5","Nf3","Nc6","Bb5","a6","Ba4","Nf6","O-O","Be7","Re1","b5","Bb3","d6","c3","O-O","h3","Bb7","d4","Re8"},
            new String[]{
                "e4.", "e5.", "Nf3.", "Nc6.", "Bb5.", "a6.", "Ba4.", "Nf6.", "O-O.", "Be7.",
                "Re1.", "b5.", "Bb3.", "d6.", "c3.", "O-O.", "h3.",
                "The Zaitsev! Eyes e4 down the long diagonal.", "White claims the center.",
                "Piles central pressure onto White's e4 pawn and prepares ...Bf8!"
            }));

        list.add(o("ruy-anti-marshall", "C88", "Ruy Lopez", "Anti-Marshall (8.a4)", OPEN,
            Color.WHITE, "Intermediate", "Very High",
            "The modern elite antidote to the Marshall Attack! White plays 8.a4 to undermine Black's queenside before touching c3.",
            "Attack b5 with a4, develop d3 smoothly, and build slow kingside pressure while denying Black the Marshall gambit.",
            "After 8...Bb7 9.d3, keep an eye on Black's ...b4 queenside advance.",
            new String[]{"e4","e5","Nf3","Nc6","Bb5","a6","Ba4","Nf6","O-O","Be7","Re1","b5","Bb3","O-O","a4","Bb7","d3","d6"},
            new String[]{
                "e4.", "e5.", "Nf3.", "Nc6.", "Bb5.", "a6.", "Ba4.", "Nf6.", "O-O.", "Be7.",
                "Re1.", "b5.", "Bb3.", "Black castles early.",
                "Anti-Marshall 8.a4! Sidesteps 8...d5 and strikes b5 immediately.", "Develops bishop actively.",
                "Solid support for e4.", "Consolidates—rich maneuvering middlegame!"
            }));

        list.add(o("ruy-schliemann", "C63", "Ruy Lopez", "Schliemann / Jaenisch Gambit (3...f5)", OPEN,
            Color.BLACK, "Intermediate", "Medium",
            "Fiery counter-attack against the Ruy Lopez! Black strikes White's center on move 3 with ...f5, launching wild tactical complications.",
            "Blast open the f-file and center with ...f5 and ...d5, activating both bishops and the queen rapidly.",
            "After 4.Nc3 fxe4 5.Nxe4 d5, stay alert to White's Nxe5 tactical tricks!",
            new String[]{"e4","e5","Nf3","Nc6","Bb5","f5","Nc3","fxe4","Nxe4","d5","Nxe5","dxe4","Nxc6","Qg5","Qe2","Nf6"},
            new String[]{
                "e4.", "e5.", "Nf3.", "Nc6.", "Bb5.",
                "The Schliemann Gambit! Bold flank strike at e4.", "Best response: keeps tension.",
                "Opens the f-file.", "Recaptures centrally.", "Claims central space and kicks the knight!",
                "Sharp tactical counter!", "Takes the knight.", "Attacks Black's queen and threatens discovery!",
                "Double attack on g2 and c6!", "Defends g2 and pins e4!", "Develops smoothly—tactical fireworks!"
            }));

        list.add(o("ruy-arkhangelsk", "C78", "Ruy Lopez", "Arkhangelsk Defense (5...b5 6.Bb3 Bb7)", OPEN,
            Color.BLACK, "Intermediate", "High",
            "Active, aggressive alternative to ...Be7! Black delays ...Be7 to fire BOTH bishops toward White's kingside via ...Bb7 and ...Bc5.",
            "Put maximum pressure on e4 and f2 with ...Bb7 and ...Bc5, creating fast tactical counterplay.",
            "Guard against White's d4 and c3 center break while your king is still uncastled.",
            new String[]{"e4","e5","Nf3","Nc6","Bb5","a6","Ba4","Nf6","O-O","b5","Bb3","Bb7","d3","Bc5","Nc3","d6"},
            new String[]{
                "e4.", "e5.", "Nf3.", "Nc6.", "Bb5.", "a6.", "Ba4.", "Nf6.", "O-O.",
                "Arkhangelsk! Breaks pin early instead of ...Be7.", "Retreats.",
                "Eyes e4 immediately!", "Solidly defends e4.", "Active diagonal targeting f2!",
                "Develops cleanly.", "Reinforces e5—lively attacking battle!"
            }));

        // ==================== SCOTCH GAME (3 variations) ====================
        list.add(o("scotch-classical", "C45", "Scotch Game", "Classical Main Line", OPEN,
            Color.WHITE, "Beginner", "High",
            "Garry Kasparov's championship weapon! White opens the center on move 3 to sidestep Ruy Lopez theory and get open, dynamic piece play.",
            "Control the center, develop quickly with Be3/Bc4, and target Black's queen if it comes to f6.",
            "Don't drop the d4 knight—always count defenders against ...Bc5 and ...Qf6!",
            new String[]{"e4","e5","Nf3","Nc6","d4","exd4","Nxd4","Bc5","Be3","Qf6","c3","Nge7","Bc4","Ne5","Be2"},
            new String[]{
                "e4.", "e5.", "Nf3.", "Nc6.", "The Scotch Game! Immediate central clash.",
                "Black captures to avoid being cramped.", "Recaptures centrally.", "Active development hitting d4.",
                "Defends d4 and develops smoothly.", "Adds pressure on d4 and f2.", "Fortifies d4 firmly.",
                "Develops preparing castling and ...d5.", "Targets f7.", "Centralizes with tempo on the bishop.",
                "Preserves the bishop pair cleanly."
            }));

        list.add(o("scotch-schmidt", "C45", "Scotch Game", "Schmidt Variation (4...Nf6)", OPEN,
            Color.BLACK, "Intermediate", "High",
            "Black's most ambitious counter-attacking reply to the Scotch! Instead of ...Bc5, Black immediately strikes at White's e4 pawn.",
            "Force White's knight trade on c6, open the d-file, and counter-attack e4 with ...Bb4 and ...Qe7.",
            "Be careful after 5.Nxc6 bxc6 6.e5—remember the sharp 6...Qe7 pin!",
            new String[]{"e4","e5","Nf3","Nc6","d4","exd4","Nxd4","Nf6","Nxc6","bxc6","e5","Qe7","Qe2","Nd5","c4","Ba6"},
            new String[]{
                "e4.", "e5.", "Nf3.", "Nc6.", "d4.", "exd4.", "Nxd4.",
                "Schmidt Variation! Immediately attacks e4.", "Doubles Black's c-pawns.", "Recaptures toward the center.",
                "Gains space and kicks the knight.", "Pins e5 to White's king!", "Breaks the pin.",
                "Centralizes the knight actively.", "Kicks the knight.", "Pins the c4 pawn—razor-sharp play!"
            }));

        list.add(o("scotch-gambit", "C44", "Scotch Game", "Scotch Gambit", OPEN,
            Color.WHITE, "Beginner", "High",
            "Aggressive attacking cousin of the Scotch! White develops Bc4 right away instead of recapturing on d4, prioritizing rapid attack over material.",
            "Castle fast, blast open the e-file with Re1, and punish Black if they get greedy grabbing pawns.",
            "Against 4...Nf6, push 5.e5 or 5.O-O to keep maximum attacking momentum!",
            new String[]{"e4","e5","Nf3","Nc6","d4","exd4","Bc4","Bc5","c3","Nf6","cxd4","Bb4+","Bd2","Bxd2+","Nbxd2","d5"},
            new String[]{
                "e4.", "e5.", "Nf3.", "Nc6.", "d4.", "exd4.",
                "The Scotch Gambit! Targets f7 immediately instead of taking d4.", "Black develops actively.",
                "Challenges d4 and builds a huge center.", "Counter-attacks e4.", "Claims a powerful pawn center.",
                "Checks to disrupt White.", "Blocks smoothly.", "Trades bishops.", "Recaptures solidly.",
                "Black fights back in the center."
            }));

        // ==================== VIENNA GAME (3 variations) ====================
        list.add(o("vienna-gambit", "C29", "Vienna Game", "Vienna Gambit", OPEN,
            Color.WHITE, "Intermediate", "High",
            "Practical club crusher! White delays Nf3 to strike with f4—if Black takes carelessly, e5 wins massive space and initiative.",
            "Push f4 to deflect Black's center, seize open f-file play, and develop rapidly.",
            "Against 3...exf4, remember 4.e5! chasing the f6 knight back to g8!",
            new String[]{"e4","e5","Nc3","Nf6","f4","d5","fxe5","Nxe4","Nf3","Bc5","d4","Bb4","Bd2","Nxd2","Qxd2"},
            new String[]{
                "e4.", "e5.", "The Vienna Game: guards e4 and keeps f4 ready.", "Attacks e4 immediately.",
                "The Vienna Gambit! Challenges Black's center aggressively.", "Black's principled central counter-strike.",
                "Captures e5 with tempo on the knight.", "Jumps into e4.", "Develops and controls d4.",
                "Aims at f2.", "Claims the center with tempo.", "Pins c3.", "Unpins cleanly.",
                "Trades off White's dark-squared bishop.", "Recaptures and prepares O-O-O or Bd3."
            }));

        list.add(o("vienna-max-lange", "C25", "Vienna Game", "Max Lange / Copycat Defense", OPEN,
            Color.WHITE, "Beginner", "High",
            "Clean attacking setup against 2...Nc6! White develops Bc4 and can launch a quick f4 or Qh5 threat against unprepared opponents.",
            "Develop Bc4, d3, f4, and Nf3 for a super harmonious King's Gambit without risking early ...Qh4+ checks!",
            "Avoid falling for 3.Bc4 Bc5 4.Qg4? if you leave g2 hanging without calculation—play d3 or f4 soundly!",
            new String[]{"e4","e5","Nc3","Nc6","Bc4","Nf6","d3","Bc5","f4","d6","Nf3","Bg4","Na4","Bb6","Nxb6"},
            new String[]{
                "e4.", "e5.", "Vienna Game.", "Black copies symmetrically.", "Targets f7 cleanly.",
                "Develops kingside.", "Protects e4 solidly and opens the c1 bishop.", "Aims at f2.",
                "The Vienna punch! Strikes on the kingside.", "Supports e5.", "Develops smoothly.",
                "Pins the f3 knight.", "Eliminates Black's active c5 bishop!", "Retreats.", "White wins the bishop pair!"
            }));

        list.add(o("vienna-frankenstein", "C27", "Vienna Game", "Frankenstein-Dracula Variation", OPEN,
            Color.BLACK, "Advanced", "Medium",
            "One of the wildest tactical lines ever named! Black sacrifices a whole rook in some lines for a ferocious king hunt.",
            "Play 3...Nxe4! to blow open the center immediately and counter-attack White's exposed queen.",
            "Calculate every check carefully—one sloppy move by either side loses on the spot!",
            new String[]{"e4","e5","Nc3","Nf6","Bc4","Nxe4","Qh5","Nd6","Bb3","Nc6","Nb5","g6","Qf3","f5"},
            new String[]{
                "e4.", "e5.", "Nc3.", "Nf6.", "Bc4.", "The Frankenstein-Dracula! Bold central tactic.",
                "Threatens Qxf7# and Qxe5+.", "Blocks mate AND attacks the c4 bishop!", "Keeps eye on f7.",
                "Develops cleanly.", "Threatens Nxd6+ and Qxf7#.", "Blocks the queen's diagonal.",
                "Renews mate threats on f7.", "Slams the door shut with a huge center!"
            }));

        // ==================== KING'S GAMBIT (3 variations) ====================
        list.add(o("kg-accepted", "C33", "King's Gambit", "Accepted (Kieseritzky)", OPEN,
            Color.WHITE, "Intermediate", "Medium",
            "The ultimate romantic attacking weapon! White sacrifices the f-pawn on move 2 to open the f-file and build a thunderous center.",
            "Undermine Black's g5-f4 pawn chain with h4, activate pieces fast, and attack f7.",
            "Never allow ...Qh4+ carelessly—play 3.Nf3 to guard h4!",
            new String[]{"e4","e5","f4","exf4","Nf3","g5","h4","g4","Ne5","Nf6","Bc4","d5","exd5","Bd6","d4"},
            new String[]{
                "e4.", "e5.", "The King's Gambit! Attacks e5 from the flank.", "Black accepts.",
                "Stops ...Qh4+ and develops.", "Black clings to f4.", "Immediately attacks Black's kingside pawns.",
                "Pushes past to kick the knight.", "Kieseritzky Gambit: centralizes boldly.", "Attacks e4.",
                "Eyes f7.", "Strikes back in the center.", "Opens lines.", "Attacks the e5 knight.",
                "Claims full central control!"
            }));

        list.add(o("kg-bishops", "C33", "King's Gambit", "Bishop's Gambit", OPEN,
            Color.WHITE, "Intermediate", "Medium",
            "Fearless attacking gem! White plays 3.Bc4 allowing ...Qh4+, welcoming Kf1 so White gains tempos hunting Black's exposed queen!",
            "Allow ...Qh4+ Kf1, then gain rapid development with Nf3, d4, and Nc3 while Black's queen retreats.",
            "Stay calm after Kf1—your king is surprisingly safe while Black's queen is a big target!",
            new String[]{"e4","e5","f4","exf4","Bc4","Qh4+","Kf1","d6","Nf3","Qh5","d4","g5","Nc3","Bg7"},
            new String[]{
                "e4.", "e5.", "King's Gambit.", "Accepted.", "Bishop's Gambit! Targets f7 immediately.",
                "Black checks to strip castling.", "King steps calmly aside—Black's queen will lose time!",
                "Supports development.", "Develops with tempo on the queen!", "Queen retreats.",
                "White builds a huge center.", "Black guards f4.", "Develops smoothly.", "Fianchettoes—sharp fight!"
            }));

        list.add(o("kg-falkbeer", "C31", "King's Gambit", "Falkbeer Countergambit", OPEN,
            Color.BLACK, "Intermediate", "Medium",
            "Fight fire with fire! Instead of defending passively after 2.f4, Black strikes straight back in the center with 2...d5!",
            "Open lines against White's weakened kingside with ...d5 and ...e4, cramping White's development.",
            "Don't take 3...Qxd5? after 3.exd5—push 3...e4! or 3...c6! for real counterplay.",
            new String[]{"e4","e5","f4","d5","exd5","e4","d3","Nf6","dxe4","Nxe4","Nf3","Bc5","Qe2","Bf5"},
            new String[]{
                "e4.", "e5.", "King's Gambit.", "Falkbeer Countergambit! Strikes the center immediately.",
                "White captures.", "Drives a wedge into White's position!", "Challenges the e4 wedge.",
                "Develops and supports e4.", "Opens the e-file.", "Strong central knight.",
                "Develops.", "Targets f2 immediately!", "Pins the knight.", "Defends solidly—super active Black pieces!"
            }));

        // ==================== PETROV'S DEFENSE (3 variations) ====================
        list.add(o("petrov-classical", "C42", "Petrov's Defense", "Classical Main Line", OPEN,
            Color.BLACK, "Intermediate", "High",
            "Super-solid grandmaster fortress! Instead of defending e5, Black mirrors with 2...Nf6 to neutralize White's opening edge.",
            "Chase White's knight with ...d6 BEFORE taking e4, then anchor the center with ...d5 and ...Be7.",
            "NEVER play 3...Nxe4 immediately after 3.Nxe5—4.Qe2 wins your knight or causes huge trouble!",
            new String[]{"e4","e5","Nf3","Nf6","Nxe5","d6","Nf3","Nxe4","d4","d5","Bd3","Nc6","O-O","Be7","c4"},
            new String[]{
                "e4.", "e5.", "Nf3.", "Petrov's Defense! Immediate counter-attack on e4.",
                "White grabs e5.", "Essential! Kick the knight FIRST before taking e4.", "Knight retreats.",
                "Now Black safely restores equality.", "White claims space.", "Black anchors the e4 knight.",
                "Develops.", "Pressures d4.", "White castles.", "Prepares castling.", "Challenges Black's d5 pawn."
            }));

        list.add(o("petrov-stafford", "C42", "Petrov's Defense", "Stafford Gambit", OPEN,
            Color.BLACK, "Beginner", "High",
            "Notorious blitz trap weapon! Black sacrifices a pawn on move 3 to open the c8 bishop and f-file for lightning-fast kingside traps.",
            "Develop ...Bc5, ...Ng4, ...Qh4, and ...h5 to create venomous mating threats on f2 and h2.",
            "If White knows the calm refutation (d3 + c3 + Be2), stay solid and fight for piece activity!",
            new String[]{"e4","e5","Nf3","Nf6","Nxe5","Nc6","Nxc6","dxc6","d3","Bc5","Be2","h5","c3","Ng4"},
            new String[]{
                "e4.", "e5.", "Nf3.", "Petrov's Defense.", "White takes.",
                "The Stafford Gambit! Invites Nxc6 for rapid development.", "White captures.",
                "Opens the d-file and c8 bishop!", "Solid defense.", "Targets f2 immediately!",
                "Safe development.", "Prepares ...Ng4 without allowing Bxg4 hxg4.", "Controls d4.",
                "Aggressive jump targeting f2!"
            }));

        list.add(o("petrov-nimzowitsch", "C42", "Petrov's Defense", "Nimzowitsch Attack (5.Nc3)", OPEN,
            Color.WHITE, "Intermediate", "Medium",
            "Dynamic sharp test of the Petrov! White plays 5.Nc3 preparing Be3, Qd2, and O-O-O for an opposite-side castling attack.",
            "Trade knights on c3, castle queenside, and hurl g4-h4 pawns at Black's castled king!",
            "Make sure your d4 pawn is well supported before pushing f3/g4.",
            new String[]{"e4","e5","Nf3","Nf6","Nxe5","d6","Nf3","Nxe4","Nc3","Nxc3","dxc3","Be7","Be3","O-O","Qd2","Nc6","O-O-O"},
            new String[]{
                "e4.", "e5.", "Nf3.", "Nf6.", "Nxe5.", "d6.", "Nf3.", "Nxe4.",
                "Nimzowitsch Attack! Immediately challenges the e4 knight.", "Black trades.",
                "Opens the d-file and c1 bishop!", "Prepares castling.", "Develops smoothly.",
                "Castles kingside.", "Prepares queenside castling.", "Develops.", "Opposite-side castling battle!"
            }));

        // ==================== OTHER 1.e4 e5 OPENINGS (5 variations) ====================
        list.add(o("philidor-hanham", "C41", "Other 1.e4 e5 Openings", "Philidor Defense (Hanham)", OPEN,
            Color.BLACK, "Beginner", "Medium",
            "Resilient, compact counter-attacking defense where Black keeps the e5 stronghold intact without stepping into sharp Italian traps.",
            "Develop ...Nd7, ...Be7, ...Ngf6, ...c6, and ...O-O, then strike with ...d5 or ...f5.",
            "Avoid 3...Bg4? which gives White easy pressure after 4.dxe5—prefer solid 3...Nd7.",
            new String[]{"e4","e5","Nf3","d6","d4","Nd7","Bc4","c6","O-O","Be7","a4","Ngf6","Nc3","O-O"},
            new String[]{
                "e4.", "e5.", "Nf3.", "Philidor Defense: solid support for e5.", "White takes the center.",
                "Hanham setup: defends e5 smoothly.", "Eyes f7.", "Controls d5 and prepares ...b5 or ...Qc7.",
                "Castles.", "Solid development.", "Prevents ...b5.", "Develops and pressures e4.",
                "Defends e4.", "Black castles into a sturdy fortress."
            }));

        list.add(o("four-knights-scotch", "C47", "Other 1.e4 e5 Openings", "Four Knights Game (Scotch)", OPEN,
            Color.WHITE, "Beginner", "High",
            "Textbook classical opening: develop both knights before bishops, open the center cleanly with 4.d4, and castle early.",
            "Follow fundamental opening principles: central control, fast development, king safety.",
            "After 5...Bb4, don't forget to defend e4 or trade on c6 cleanly!",
            new String[]{"e4","e5","Nf3","Nc6","Nc3","Nf6","d4","exd4","Nxd4","Bb4","Nxc6","bxc6","Bd3","d5","exd5","cxd5","O-O"},
            new String[]{
                "e4.", "e5.", "Nf3.", "Nc6.", "Develops second knight.", "Completes Four Knights.",
                "Scotch Four Knights: opens the center!", "Captures.", "Centralizes knight.",
                "Pins c3 and pressures e4.", "Doubles Black's pawns.", "Recaptures toward center.",
                "Defends e4 and aims kingside.", "Black fights for center.", "Clarifies center.",
                "Black strengthens center.", "White castles safely."
            }));

        list.add(o("bishops-opening", "C23", "Other 1.e4 e5 Openings", "Bishop's Opening", OPEN,
            Color.WHITE, "Beginner", "Medium",
            "Flexible, surprise classical opening! White develops Bc4 on move 2, bypassing the Petrov and keeping f4 or d3/Nf3 open.",
            "Target f7 immediately while keeping options to transpose into a Vienna or Italian setup.",
            "Watch out for 2...Nf6 3.d3 c6 preparing ...d5—meet it actively with Nf3 and O-O!",
            new String[]{"e4","e5","Bc4","Nf6","d3","c6","Nf3","d5","Bb3","Bd6","O-O","O-O","Nc3"},
            new String[]{
                "e4.", "e5.", "Bishop's Opening! Eyes f7 on move 2.", "Counter-attacks e4.",
                "Defends e4 cleanly.", "Prepares ...d5.", "Develops and attacks e5.",
                "Black strikes in the center.", "Retreats smoothly.", "Defends e5 actively.",
                "Castles.", "Castles.", "Pressures d5—rich classical play."
            }));

        list.add(o("ponziani-main", "C44", "Other 1.e4 e5 Openings", "Ponziani Opening", OPEN,
            Color.WHITE, "Beginner", "Medium",
            "Sneaky club weapon! White plays 3.c3 aiming for a full e4+d4 center, catching unprepared opponents in nasty tactical traps.",
            "Build a huge d4+e4 center and punish Black if they ignore the d5 push.",
            "Be prepared for 3...Nf6 and 3...d5—both are Black's strongest counter-strikes!",
            new String[]{"e4","e5","Nf3","Nc6","c3","Nf6","d4","Nxe4","d5","Ne7","Nxe5","Ng6","Bd3","Nxf2","Kxf2","Nxe5"},
            new String[]{
                "e4.", "e5.", "Nf3.", "Nc6.", "The Ponziani! Prepares d4.", "Best counter-attack on e4.",
                "Claims the center anyway.", "Black captures e4.", "Gains space kicking c6.",
                "Knight repositions.", "White regains the pawn.", "Challenges the e5 knight.",
                "Develops quickly.", "Tactical fork sacrifice!", "Accepts.", "Wild sharp tactics!"
            }));

        list.add(o("danish-gambit", "C21", "Other 1.e4 e5 Openings", "Danish Gambit", OPEN,
            Color.WHITE, "Beginner", "Medium",
            "Maximum romantic aggression! White offers TWO pawns on moves 3 and 4 to aim both bishops like twin laser beams at Black's kingside.",
            "Develop Bc4 and Bxb2 at warp speed, then swarm Black's uncastled king before they finish developing.",
            "Against the Schlechter Defense (5...d5!), recapture cleanly with Bxd5 and stay active.",
            new String[]{"e4","e5","d4","exd4","c3","dxc3","Bc4","cxb2","Bxb2","d5","Bxd5","Nf6","Bxf7+","Kxf7","Qxd8"},
            new String[]{
                "e4.", "e5.", "Center Game.", "Captures.", "Danish Gambit! Offers a pawn for speed.",
                "Black takes.", "Develops with tempo on f7!", "Black gets greedy for a second pawn!",
                "Both bishops slice straight at Black's kingside!", "Black tries to return material to develop.",
                "Captures centrally.", "Develops—but misses a deadly tactic!", "DEFLECTION SACRIFICE! Strips the queen's defender!",
                "King must recapture.", "White wins Black's queen! (Black needed 6...Bb4+ first!)"
            }));

        // ==================== SICILIAN DEFENSE (10 variations) ====================
        list.add(o("sicilian-najdorf", "B90", "Sicilian Defense", "Najdorf Variation", SEMI,
            Color.BLACK, "Advanced", "Very High",
            "Fischer and Kasparov's legendary weapon! Fighting, asymmetrical, and rich with counter-attacking possibilities from move 1.",
            "Control b5 with ...a6, strike centrally with ...e5, and launch a queenside counter-attack on the c-file.",
            "Keep an eye on the d5 hole—always fight for control of d5 with ...Be6 and ...Nbd7.",
            new String[]{"e4","c5","Nf3","d6","d4","cxd4","Nxd4","Nf6","Nc3","a6","Be3","e5","Nb3","Be6","f3","Be7","Qd2","O-O","O-O-O"},
            new String[]{
                "e4.", "Sicilian Defense: fights for d4 asymmetrically.", "Prepares d4.", "Controls e5.",
                "Open Sicilian.", "Trades flank pawn for center pawn!", "Central knight.", "Attacks e4.",
                "Defends e4.", "The iconic Najdorf 5...a6! Stops Bb5/Nb5 and prepares ...e5 or ...b5.",
                "English Attack setup.", "Seizes central space and kicks d4!", "Retreats actively.",
                "Clamps down on d5.", "Guards g4 and prepares g4 storm.", "Prepares castling.",
                "Connects rooks.", "Black castles.", "Opposite-side castling showdown!"
            }));

        list.add(o("sicilian-dragon", "B70", "Sicilian Defense", "Dragon Variation", SEMI,
            Color.BLACK, "Intermediate", "Very High",
            "Explosive tactical battleground! Black fianchettoes the dark-squared bishop on g7 to breathe fire down the entire h8-a1 diagonal.",
            "Combine the g7 Dragon bishop with ...Rc8, ...Nc4, and ...Rxc3 exchange sacrifices against White's queenside king!",
            "Against the Yugoslav Attack (Be3-f3-Qd2-O-O-O), NEVER play slowly—every single tempo is life or death!",
            new String[]{"e4","c5","Nf3","d6","d4","cxd4","Nxd4","Nf6","Nc3","g6","Be3","Bg7","f3","O-O","Qd2","Nc6","Bc4","Bd7","O-O-O"},
            new String[]{
                "e4.", "c5.", "Nf3.", "d6.", "d4.", "cxd4.", "Nxd4.", "Nf6.", "Nc3.",
                "The Dragon! Prepares the monstrous g7 bishop.", "Yugoslav Attack.", "Dragon bishop dominates the long diagonal.",
                "Guards e4 and prepares g4-h4.", "Black castles.", "Prepares Bh6 to trade the Dragon bishop.",
                "Pressures d4.", "Controls d5.", "Prepares ...Rc8.", "Opposite-side castling race!"
            }));

        list.add(o("sicilian-acc-dragon", "B35", "Sicilian Defense", "Accelerated Dragon", SEMI,
            Color.BLACK, "Intermediate", "High",
            "Smart move-order trick: Black delays ...d6 to play ...d5 in ONE move, dodging the fiercest Yugoslav Attack lines.",
            "Fianchetto on g7 and strike with ...d5 to equalize cleanly with active pieces.",
            "Be ready for the Maróczy Bind (5.c4!)—meet it with ...Bg7, ...Nf6, ...d6, and ...Qa5/...Bd7.",
            new String[]{"e4","c5","Nf3","Nc6","d4","cxd4","Nxd4","g6","Nc3","Bg7","Be3","Nf6","Bc4","O-O","Bb3","d6","f3"},
            new String[]{
                "e4.", "c5.", "Nf3.", "Develops knight before ...d6.", "Open Sicilian.", "cxd4.", "Nxd4.",
                "Accelerated Dragon!", "Develops.", "Long diagonal pressure.", "Supports d4.",
                "Attacks e4.", "Eyes f7.", "Quick castling.", "Avoids ...Nxe4 tricks.",
                "Solidifies e5.", "Protects e4 cleanly."
            }));

        list.add(o("sicilian-sveshnikov", "B33", "Sicilian Defense", "Sveshnikov Variation", SEMI,
            Color.BLACK, "Advanced", "High",
            "Magnus Carlsen's world championship weapon! Black accepts a backward d6 pawn in exchange for roaring piece activity and an ...f5 break.",
            "Kick White's b5 knight with ...a6 and ...b5, trade on f6, and unleash ...f5 to blow open the kingside!",
            "Don't let White's d5 knight dominate passively—always fight for active counterplay with ...Bg5 and ...f5.",
            new String[]{"e4","c5","Nf3","Nc6","d4","cxd4","Nxd4","Nf6","Nc3","e5","Ndb5","d6","Bg5","a6","Na3","b5","Nd5","Be7","Bxf6","Bxf6"},
            new String[]{
                "e4.", "c5.", "Nf3.", "Nc6.", "d4.", "cxd4.", "Nxd4.", "Nf6.", "Nc3.",
                "The Sveshnikov! Bold central space grab.", "Targets d6.", "Defends d6.",
                "Pins f6 to control d5.", "Kicks the intrusive knight.", "Knight drops to the rim.",
                "Gains queenside space.", "Plants a strong knight on d5.", "Breaks the pin.",
                "Removes the knight.", "Black's bishop pair and ...f5 break create huge counterplay!"
            }));

        list.add(o("sicilian-classical", "B60", "Sicilian Defense", "Classical (Richter-Rauzer)", SEMI,
            Color.BLACK, "Intermediate", "High",
            "Natural, principled Sicilian where Black develops both knights first before committing the kingside pawns.",
            "Develop cleanly with ...e6, ...Be7, ...a6, and counter-attack down the c-file or with ...d5.",
            "Against 6.Bg5, always play 6...e6! to defend d5 and stop Bxf6 damaging your structure prematurely.",
            new String[]{"e4","c5","Nf3","d6","d4","cxd4","Nxd4","Nf6","Nc3","Nc6","Bg5","e6","Qd2","a6","O-O-O","Bd7"},
            new String[]{
                "e4.", "c5.", "Nf3.", "d6.", "d4.", "cxd4.", "Nxd4.", "Nf6.", "Nc3.",
                "Classical Sicilian: rapid natural piece development.", "Richter-Rauzer Attack!",
                "Defends d5 and opens the f8 bishop.", "Prepares O-O-O.", "Guards b5 and prepares ...b5.",
                "White castles queenside.", "Develops and guards against doubled f-pawns."
            }));

        list.add(o("sicilian-taimanov", "B48", "Sicilian Defense", "Taimanov Variation", SEMI,
            Color.BLACK, "Intermediate", "High",
            "Flexible, tricky modern Sicilian! Black plays ...e6 and ...Nc6 to keep all piece placements adaptable while pressuring e4.",
            "Place the queen on c7, play ...a6 and ...Nf6, and strike with ...Bb4 or ...d5 at the ideal moment.",
            "Avoid letting White plant a knight on d6 via Ndb5—that's why ...a6 and ...Qc7 are essential!",
            new String[]{"e4","c5","Nf3","e6","d4","cxd4","Nxd4","Nc6","Nc3","Qc7","Be3","a6","Qd2","Nf6","O-O-O","Bb4"},
            new String[]{
                "e4.", "c5.", "Nf3.", "Flexible e6 Sicilian.", "Open Sicilian.", "cxd4.", "Nxd4.",
                "Taimanov Variation!", "Develops.", "Controls e5 and the c-file.", "Develops.",
                "Stops Ndb5.", "Prepares O-O-O.", "Attacks e4.", "Castles queenside.",
                "Pins c3 and creates immediate counterplay!"
            }));

        list.add(o("sicilian-kan", "B42", "Sicilian Defense", "Kan Variation", SEMI,
            Color.BLACK, "Intermediate", "Medium",
            "Ultra-flexible hedgehog-style Sicilian! By playing 4...a6 before developing knights, Black avoids every Bb5/Nb5 trick.",
            "Build a resilient hedgehog (a6-b6-d6-e6) and spring forward with ...b5 or ...d5 when White overextends.",
            "Keep development brisk with ...Qc7, ...Nf6, and ...Bc5 so White can't crush you in the center.",
            new String[]{"e4","c5","Nf3","e6","d4","cxd4","Nxd4","a6","Bd3","Bc5","Nb3","Ba7","O-O","Nc6"},
            new String[]{
                "e4.", "c5.", "Nf3.", "e6.", "d4.", "cxd4.", "Nxd4.",
                "The Kan! Prevents Bb5/Nb5 and prepares ...Qc7 and ...b5.", "Solid development.",
                "Activates the bishop with tempo on d4!", "Retreats.", "Safe, active diagonal!",
                "White castles.", "Smooth development."
            }));

        list.add(o("sicilian-alapin", "B22", "Sicilian Defense", "Alapin Variation (2.c3)", SEMI,
            Color.WHITE, "Beginner", "Very High",
            "The #1 practical anti-Sicilian! White plays 2.c3 to build a classical e4+d4 center while completely sidestepping Open Sicilian theory.",
            "Push d4, control the center cleanly, and punish Black's early queen or knight sallies with rapid development.",
            "Against 2...Nf6, push 3.e5! Nd5 4.d4 to grab space immediately.",
            new String[]{"e4","c5","c3","Nf6","e5","Nd5","d4","cxd4","Nf3","Nc6","cxd4","d6","Bc4","Nb6","Bb5"},
            new String[]{
                "e4.", "c5.", "The Alapin! Prepares d4 with a pawn recapture.", "Black counter-attacks e4.",
                "Gains space and kicks the knight.", "Centralizes.", "Claims full center.", "Black captures.",
                "Develops smoothly.", "Pressures d4/e5.", "Restores the strong d4 pawn.", "Challenges e5.",
                "Develops with tempo on d5!", "Retreats and hits c4.", "Pins c6—harmonious play!"
            }));

        list.add(o("sicilian-rossolimo", "B30", "Sicilian Defense", "Rossolimo Attack (3.Bb5)", SEMI,
            Color.WHITE, "Intermediate", "High",
            "Elite grandmaster weapon against 2...Nc6! White skips Open Sicilian madness and puts structural pressure on Black's queenside.",
            "Trade on c6 when favorable to inflict doubled c-pawns, control e5/d4, and build a kingside attack.",
            "Don't trade Bxc6 automatically unless you have a clear plan against the c5/c6 pawns!",
            new String[]{"e4","c5","Nf3","Nc6","Bb5","g6","Bxc6","dxc6","d3","Bg7","h3","Nf6","Nc3","O-O","Be3","b6"},
            new String[]{
                "e4.", "c5.", "Nf3.", "Nc6.", "The Rossolimo! Sidesteps Sveshnikov/Accelerated Dragon.",
                "Prepares ...Bg7.", "Doubles Black's c-pawns.", "Opens the d-file.", "Solid structure.",
                "Fianchettoes.", "Stops ...Bg4.", "Develops.", "Guards e4.", "Castles.",
                "Pressures c5 and prepares Qd2/Bh6.", "Supports c5."
            }));

        list.add(o("sicilian-closed", "B23", "Sicilian Defense", "Closed Sicilian (2.Nc3)", SEMI,
            Color.WHITE, "Beginner", "High",
            "Easy-to-learn strategic attacking system! White fianchettoes on g2, keeps the center closed, and launches an f4-f5 kingside storm.",
            "Setup Nc3, g3, Bg2, d3, f4, Nf3, O-O, then push f5 or Bh6 to storm Black's castled king.",
            "Watch out for Black's fast ...b5-b4 queenside expansion—counter quickly on the kingside!",
            new String[]{"e4","c5","Nc3","Nc6","g3","g6","Bg2","Bg7","d3","d6","f4","e6","Nf3","Nge7","O-O","O-O"},
            new String[]{
                "e4.", "c5.", "Closed Sicilian: keeps the center locked.", "Controls d4.",
                "Prepares kingside fianchetto.", "Black mirrors.", "Guards king and eyes d5.",
                "Opposes on long diagonal.", "Solid support.", "Controls e5.", "Launches kingside expansion!",
                "Prepares ...Nge7.", "Develops.", "Keeps Black's f-pawn free.", "Castles.", "Castles."
            }));

        list.add(o("sicilian-fischer-sozin", "B88", "Sicilian Defense", "Fischer-Sozin Attack (6.Bc4)", SEMI,
            Color.WHITE, "Intermediate", "Very High",
            "Bobby Fischer's signature anti-Sicilian weapon with White! White aims the bishop straight at e6 and f7, preparing f4-f5 sacrifices on e6.",
            "Plant the bishop on b3, castle kingside, launch f4-f5 (or Bxe6!), and shred Black's central e6 shield.",
            "Watch out for ...Na5 or ...b5 chasing the bishop—that's why Bb3 and a3/a4 are key prophylaxis!",
            new String[]{"e4","c5","Nf3","d6","d4","cxd4","Nxd4","Nf6","Nc3","Nc6","Bc4","e6","Be3","Be7","Bb3","O-O","O-O"},
            new String[]{
                "e4.", "c5.", "Nf3.", "d6.", "d4.", "cxd4.", "Nxd4.", "Nf6.", "Nc3.", "Nc6.",
                "Fischer-Sozin Attack! Aims straight at f7 and e6.", "Blunts the bishop's diagonal.",
                "Supports d4.", "Prepares castling.", "Fischer's favorite retreat keeping the deadly a2-g8 laser active!",
                "Black castles.", "White castles—ready for f4-f5 and Qe2-g3!"
            }));

        list.add(o("sicilian-najdorf-poisoned-pawn", "B97", "Sicilian Defense", "Najdorf — Fischer's Poisoned Pawn (7...Qb6)", SEMI,
            Color.BLACK, "Advanced", "Very High",
            "Bobby Fischer's legendary fighting Najdorf line (famous from the 1972 World Championship)! Black boldly snatches the 'poisoned' b2 pawn and dares White to prove compensation.",
            "Win the b2 pawn with ...Qb6 and ...Qxb2, then tuck the queen safely on a3 while countering White's e5/f5 storm.",
            "Never play this without knowing 9...Qa3!—if the queen gets trapped on b2, the game is over immediately.",
            new String[]{"e4","c5","Nf3","d6","d4","cxd4","Nxd4","Nf6","Nc3","a6","Bg5","e6","f4","Qb6","Qd2","Qxb2","Rb1","Qa3"},
            new String[]{
                "e4.", "c5.", "Nf3.", "d6.", "d4.", "cxd4.", "Nxd4.", "Nf6.", "Nc3.", "a6.",
                "Main-line 6.Bg5.", "Guards d5.", "Prepares e5/f5 storm.",
                "Fischer's Poisoned Pawn! Attacks b2 and d4 at once!", "Gambits the b2 pawn for massive lead in development!",
                "Black accepts the challenge!", "Chases the queen.", "Safe square—razor-sharp tactical warfare!"
            }));

        list.add(o("sicilian-najdorf-fischer-sozin", "B86", "Sicilian Defense", "Najdorf — Fischer's 6.Bc4 (Sozin-Najdorf)", SEMI,
            Color.WHITE, "Intermediate", "Very High",
            "How Bobby Fischer attacked the Najdorf itself! 6.Bc4 targets e6 and f7 immediately, combining fast castling with sharp f4-f5 or Bxe6 sacrifices.",
            "Retreat Bb3 so ...b5 doesn't win a tempo later, castle, and aim f4+Qf3+Qg3 straight at Black's king.",
            "Never forget Bb3 before Black pushes ...b5 and ...b4!",
            new String[]{"e4","c5","Nf3","d6","d4","cxd4","Nxd4","Nf6","Nc3","a6","Bc4","e6","Bb3","b5","O-O","Be7","Qf3","Qc7"},
            new String[]{
                "e4.", "c5.", "Nf3.", "d6.", "d4.", "cxd4.", "Nxd4.", "Nf6.", "Nc3.", "a6.",
                "Fischer's 6.Bc4 vs the Najdorf!", "Blocks the diagonal.", "Steps off b4/c5 preemptively!",
                "Gains queenside space.", "King safety.", "Develops.", "Eyes e6, f7, and the a8-h1 diagonal!",
                "Guards b7 and prepares ...Bb7!"
            }));

        list.add(o("sicilian-najdorf-classical", "B92", "Sicilian Defense", "Najdorf — Classical 6.Be2", SEMI,
            Color.WHITE, "Intermediate", "High",
            "Karpov and Gelfand's refined positional weapon against the Najdorf! White develops calmly with Be2, aiming to clamp down on the d5 outpost.",
            "Meet 6...e5 with Nb3, control d5 with Be3, f4, and Bf3, and squeeze Black's backward d6 pawn.",
            "Against 6...e5, watch out for Black's ...d5 freeing break—control d5 firmly!",
            new String[]{"e4","c5","Nf3","d6","d4","cxd4","Nxd4","Nf6","Nc3","a6","Be2","e5","Nb3","Be7","O-O","O-O","Be3","Be6"},
            new String[]{
                "e4.", "c5.", "Nf3.", "d6.", "d4.", "cxd4.", "Nxd4.", "Nf6.", "Nc3.", "a6.",
                "Karpov's Classical 6.Be2.", "Claims central space.", "Retreats cleanly.", "Develops.",
                "Castles.", "Castles.", "Controls d5.", "Active control of d5—rich strategic fight!"
            }));

        list.add(o("sicilian-najdorf-adams", "B90", "Sicilian Defense", "Najdorf — Adams Attack (6.h3)", SEMI,
            Color.WHITE, "Advanced", "High",
            "Popularized by GM Michael Adams and Bobby Fischer's flexible h3-g4 ideas! White prevents ...Ng4 and prepares an immediate g4-g5 kingside pawn storm.",
            "Meet 6...e5 with Nde2 followed by g4, Ng3, and Nf5 to dominate the kingside light squares!",
            "Watch out for ...h5 halting g4—respond smoothly with Bg5 or g3/Bg2.",
            new String[]{"e4","c5","Nf3","d6","d4","cxd4","Nxd4","Nf6","Nc3","a6","h3","e5","Nde2","h5","Bg5","Be6"},
            new String[]{
                "e4.", "c5.", "Nf3.", "d6.", "d4.", "cxd4.", "Nxd4.", "Nf6.", "Nc3.", "a6.",
                "Adams Attack 6.h3! Prepares g4!", "Claims center.", "Heads to g3-f5!",
                "Prevents White's g4 storm!", "Pins f6 to contest d5!", "Develops—modern GM battleground!"
            }));

        list.add(o("sicilian-dragon-yugoslav-fischer", "B76", "Sicilian Defense", "Dragon — Yugoslav 9.O-O-O (Fischer's h4 Attack)", SEMI,
            Color.WHITE, "Advanced", "Very High",
            "Bobby Fischer famously said against the Dragon: 'Sac, sac, mate!' White castles queenside, pushes h4-h5, trades the g7 bishop with Bh6, and storms down the h-file.",
            "Castle O-O-O, push h4-h5 (or meet ...d5 aggressively), trade off Black's g7 Dragon bishop, and checkmate on h7/h8!",
            "Never hesitate in opposite-side castling—every tempo matters against Black's ...Rc8 and ...Rxc3 sacrifices!",
            new String[]{"e4","c5","Nf3","d6","d4","cxd4","Nxd4","Nf6","Nc3","g6","Be3","Bg7","f3","O-O","Qd2","Nc6","O-O-O","d5","exd5","Nxd5","Nxc6","bxc6","Bd4"},
            new String[]{
                "e4.", "c5.", "Nf3.", "d6.", "d4.", "cxd4.", "Nxd4.", "Nf6.", "Nc3.", "Dragon!",
                "Yugoslav Attack!", "Long diagonal.", "Protects e4 and stops ...Ng4.", "Castles.",
                "Prepares O-O-O and Bh6.", "Develops.", "Yugoslav 9.O-O-O! Ready for h4-h5!",
                "Black tries to blow open the center immediately!", "Opens lines.", "Centralizes.",
                "Damages Black's queenside.", "Recaptures.", "Challenges Black's prized Dragon bishop head-on!"
            }));

        list.add(o("sicilian-dragon-classical", "B72", "Sicilian Defense", "Dragon — Classical Variation (6.Be2)", SEMI,
            Color.WHITE, "Intermediate", "High",
            "Solid positional alternative to the Yugoslav Attack! White castles kingside with Be2, Be3, Qd2, and launches f4-f5 or Nb3-c5.",
            "Castle safely kingside, prevent ...d5, and push f4-f5 to attack Black's kingside without risking your own king!",
            "Watch out for Black's ...d5 equalizer—control d5 with Nb3 and Bf3.",
            new String[]{"e4","c5","Nf3","d6","d4","cxd4","Nxd4","Nf6","Nc3","g6","Be2","Bg7","Be3","O-O","O-O","Nc6","Nb3","Be6","f4"},
            new String[]{
                "e4.", "c5.", "Nf3.", "d6.", "d4.", "cxd4.", "Nxd4.", "Nf6.", "Nc3.", "Dragon.",
                "Classical 6.Be2.", "Long diagonal.", "Develops.", "Castles.", "White castles safely kingside.",
                "Pressures d4.", "Avoids trades and eyes c5.", "Develops.", "Launches kingside expansion!"
            }));

        list.add(o("sicilian-dragon-levenfish", "B71", "Sicilian Defense", "Dragon — Levenfish Attack (6.f4)", SEMI,
            Color.WHITE, "Intermediate", "Medium",
            "Sharp, direct anti-Dragon! White skips Be3 and immediately strikes with 6.f4 intending e5! before Black even gets to castle.",
            "Push e5 as soon as Black plays ...Bg7 or ...Nc6, disrupting Black's coordination before castling.",
            "After 6.f4 Nc6, play 7.Nxc6 bxc6 8.e5! for immediate central initiative.",
            new String[]{"e4","c5","Nf3","d6","d4","cxd4","Nxd4","Nf6","Nc3","g6","f4","Nc6","Nxc6","bxc6","e5","Nd7","exd6","exd6"},
            new String[]{
                "e4.", "c5.", "Nf3.", "d6.", "d4.", "cxd4.", "Nxd4.", "Nf6.", "Nc3.", "Dragon.",
                "Levenfish Attack! Threatens e5 immediately.", "Prevents instant 6...Bg7 7.e5!", "White trades.",
                "Opens b-file.", "Still pushes e5 with tempo!", "Retreats.", "Clarifies center.", "Sharp imbalanced fight!"
            }));

        list.add(o("sicilian-hyper-acc-dragon", "B27", "Sicilian Defense", "Hyper-Accelerated Dragon (2...g6)", SEMI,
            Color.BLACK, "Intermediate", "High",
            "Clever move order! Playing 2...g6 immediately skips 3.Bb5+ Rossolimo lines and aims straight for a fast ...Bg7 and ...d5.",
            "Fianchetto ...Bg7 rapidly, sidestep the Rossolimo, and fight for the d4/c5 dark squares.",
            "Be ready for 3.c4 (Maróczy Bind) or 3.d4 cxd4 4.Qxd4 Nf6 5.e5!—meet 4.Qxd4 with ...Nf6!",
            new String[]{"e4","c5","Nf3","g6","d4","cxd4","Nxd4","Bg7","Nc3","Nc6","Be3","Nf6","Bc4","O-O","Bb3","d6","f3"},
            new String[]{
                "e4.", "c5.", "Nf3.", "Hyper-Accelerated Dragon! Completely dodges 3.Bb5.",
                "Open Sicilian.", "cxd4.", "Nxd4.", "Fianchettoes at once!", "Develops.", "Pressures d4.",
                "Supports d4.", "Attacks e4.", "Eyes f7.", "Quick castling.", "Safe retreat.", "Reinforces e5.", "Solid!"
            }));

        list.add(o("sicilian-scheveningen-keres", "B81", "Sicilian Defense", "Scheveningen — Keres Attack (6.g4)", SEMI,
            Color.WHITE, "Advanced", "High",
            "Paul Keres's ferocious attacking weapon! Seeing Black play the flexible 5...e6, White immediately hurls 6.g4! to drive Black's f6 knight away.",
            "March g4-g5, h4, Rg1, and launch an all-out kingside assault against Black's small center.",
            "Meet 6...h6 with 7.h4! preparing g5 or Rg1-g3!",
            new String[]{"e4","c5","Nf3","d6","d4","cxd4","Nxd4","Nf6","Nc3","e6","g4","h6","h4","Nc6","Rg1","d5","Bb5","Bd7"},
            new String[]{
                "e4.", "c5.", "Nf3.", "d6.", "d4.", "cxd4.", "Nxd4.", "Nf6.", "Nc3.", "Scheveningen setup.",
                "The Keres Attack! Immediate kingside pawn storm!", "Stops g5 for now.", "Supports g5!",
                "Develops.", "Prepares g5!", "Classic central counter-strike!", "Pins c6.", "Unpins—thrilling clash!"
            }));

        list.add(o("sicilian-kalashnikov", "B32", "Sicilian Defense", "Kalashnikov Variation (4...e5)", SEMI,
            Color.BLACK, "Intermediate", "High",
            "Sveshnikov's streamlined cousin! Black pushes 4...e5 right away without ...Nf6, keeping ...f5 and ...Ne7 options wide open.",
            "Kick Nb5 with ...a6, anchor d6, and unleash ...f5 or ...Bg5/...b5 counterplay.",
            "Don't panic about the d5 hole—use ...Be7, ...Nf6, and ...f5 to keep White busy!",
            new String[]{"e4","c5","Nf3","Nc6","d4","cxd4","Nxd4","e5","Nb5","d6","c4","Be7","N1c3","a6","Na3","Nf6","Be2","O-O"},
            new String[]{
                "e4.", "c5.", "Nf3.", "Nc6.", "d4.", "cxd4.", "Nxd4.",
                "The Kalashnikov! Immediate central space grab.", "Eyes d6.", "Guards d6.",
                "Maróczy clamp on d5.", "Smooth development.", "Controls d5.", "Kicks the knight.",
                "Drops back.", "Develops.", "Prepares castling.", "Castles—rich strategic battle!"
            }));

        list.add(o("sicilian-moscow", "B52", "Sicilian Defense", "Moscow Variation (3.Bb5+)", SEMI,
            Color.WHITE, "Beginner", "High",
            "Clean, practical anti-Sicilian against 2...d6! White checks on b5, trades off Black's light-squared bishop, and builds a strong d4+c3 center.",
            "Play c3 and d4 to establish a broad pawn center and enjoy easy piece play.",
            "After 3...Bd7 4.Bxd7+ Qxd7, push c4 or O-O + c3 + d4 depending on Black's setup!",
            new String[]{"e4","c5","Nf3","d6","Bb5+","Bd7","Bxd7+","Qxd7","O-O","Nc6","c3","Nf6","d4","Nxe4","d5","Ne5"},
            new String[]{
                "e4.", "c5.", "Nf3.", "d6.", "Moscow Variation! Check on move 3.",
                "Blocks cleanly.", "Trades bishops.", "Recaptures.", "Castles.", "Develops.",
                "Prepares d4.", "Attacks e4.", "Strikes centrally!", "Black grabs e4.", "Gains space kicking c6!", "Lively play!"
            }));

        list.add(o("sicilian-smith-morra", "B21", "Sicilian Defense", "Smith-Morra Gambit (3.c3)", SEMI,
            Color.WHITE, "Beginner", "High",
            "Exciting club favorite! White sacrifices a central pawn on move 3 for lightning-fast piece development, open c/d-files, and lethal sacrifices on e6/f7.",
            "Develop Bc4, Nf3, O-O, Qe2, Rd1, and look for Nd5 or Bxe6 tactical breakthroughs!",
            "Avoid letting Black play ...a6 and ...e6 comfortably without putting pressure down the d- and c-files.",
            new String[]{"e4","c5","d4","cxd4","c3","dxc3","Nxc3","Nc6","Nf3","d6","Bc4","e6","O-O","Nf6","Qe2","Be7","Rd1"},
            new String[]{
                "e4.", "c5.", "d4.", "cxd4.", "Smith-Morra Gambit! Offers a pawn for speed.",
                "Black accepts.", "Develops with tempo.", "Develops.", "Develops.", "Controls e5.",
                "Targets f7/e6!", "Blunts the bishop.", "Castles.", "Develops.", "Connects rooks and prepares e5!",
                "Develops.", "X-rays Black's queen down the open d-file!"
            }));

        list.add(o("sicilian-grand-prix", "B23", "Sicilian Defense", "Grand Prix Attack (3.f4)", SEMI,
            Color.WHITE, "Beginner", "High",
            "Fierce club attacking system! White skips d4 completely and launches an immediate kingside attack with Nc3, f4, Nf3, Bc4/Bb5, Qe1-h4.",
            "Swing the queen via Qe1-h4, aim Bc4 at f7, and storm with f5!",
            "Against 3...d5, keep the tension or trade cleanly with exd5 and Bb5+!",
            new String[]{"e4","c5","Nc3","Nc6","f4","g6","Nf3","Bg7","Bb5","Nd4","O-O","Nxb5","Nxb5","d6","d3","Nf6"},
            new String[]{
                "e4.", "c5.", "Nc3.", "Nc6.", "Grand Prix Attack! Prepares f5 and kingside assault.",
                "Black prepares fianchetto.", "Develops.", "Long diagonal.", "Pins c6 to disrupt ...d5.",
                "Jumps in to trade White's bishop.", "Castles.", "Eliminates the bishop.", "Recaptures.",
                "Controls e5.", "Supports e4.", "Lively tactical battle!"
            }));

        // ==================== FRENCH DEFENSE (5 variations) ====================
        list.add(o("french-advance", "C02", "French Defense", "Advance Variation (3.e5)", SEMI,
            Color.BLACK, "Beginner", "Very High",
            "The textbook lesson on attacking pawn chains! White grabs space with e5, and Black immediately attacks the base on d4 with ...c5 and ...Qb6.",
            "Pile onto d4 with ...c5, ...Nc6, and ...Qb6; if White overprotects d4, undermine the chain with ...f6!",
            "Beware the Milner-Barry trap—don't grab the d4 pawn if your queen gets trapped or b7/d5 collapses!",
            new String[]{"e4","e6","d4","d5","e5","c5","c3","Nc6","Nf3","Qb6","a3","c4","Nbd2","Na5","Be2"},
            new String[]{
                "e4.", "French Defense: prepares ...d5 solidly.", "Full center.", "Challenges e4.",
                "Advance Variation: grabs kingside space.", "Attacks the base of White's pawn chain!",
                "Bolsters d4.", "Adds pressure on d4.", "Defends d4.", "Triple-attacks d4 and eyes b2!",
                "Prepares b4.", "Locks the queenside and grabs space.", "Develops knight.", "Clamps down on b3.",
                "Prepares castling."
            }));

        list.add(o("french-winawer", "C15", "French Defense", "Winawer Variation (3...Bb4)", SEMI,
            Color.BLACK, "Advanced", "High",
            "Wild, deeply strategic showdown! Black pins c3 and trades off the dark-squared bishop to shatter White's queenside pawns.",
            "Double White's c-pawns, destroy the center with ...c5, and counter-attack on the dark squares.",
            "In the Poisoned Pawn (7.Qg4), memorize ...Qc7 and ...Rg8 so White's queen doesn't crush your kingside!",
            new String[]{"e4","e6","d4","d5","Nc3","Bb4","e5","c5","a3","Bxc3+","bxc3","Ne7","Qg4","Qc7","Qxg7","Rg8","Qxh7","cxd4"},
            new String[]{
                "e4.", "e6.", "d4.", "d5.", "Nc3.", "The Winawer! Pins c3 and threatens ...dxe4.",
                "Closes center.", "Strikes d4.", "Forces the trade.", "Shatters White's c-pawns.",
                "White gains the bishop pair.", "Prepares ...Qc7.", "Targets g7!", "Defends and prepares counterplay.",
                "White grabs g7.", "Counters down the g-file!", "White takes h7.", "Black demolishes White's center!"
            }));

        list.add(o("french-tarrasch", "C03", "French Defense", "Tarrasch Variation (3.Nd2)", SEMI,
            Color.WHITE, "Intermediate", "High",
            "Solid positional choice avoiding the Winawer pin. White defends e4 with Nd2, keeping c3 free to support d4.",
            "Maintain a rock-solid d4 outpost with c3, aim Bd3 at h7, and exploit Black's hemmed-in c8 bishop.",
            "After 3...c5, recapture 4.exd5 cleanly and play against Black's isolated d5 pawn!",
            new String[]{"e4","e6","d4","d5","Nd2","Nf6","e5","Nfd7","Bd3","c5","c3","Nc6","Ne2","cxd4","cxd4","f6"},
            new String[]{
                "e4.", "e6.", "d4.", "d5.", "Tarrasch: avoids ...Bb4 pin.", "Attacks e4.",
                "Gains space.", "Retreats to support ...c5/...f6.", "Targets h7.", "Standard French break.",
                "Solidifies d4.", "Pressures d4.", "Develops smoothly.", "Opens c-file.",
                "Maintains d4.", "Attacks the head of White's chain!"
            }));

        list.add(o("french-classical", "C11", "French Defense", "Classical Variation (3...Nf6)", SEMI,
            Color.BLACK, "Intermediate", "High",
            "Principled classical French! Black develops naturally with ...Nf6, inviting 4.Bg5 or 4.e5 for rich central counter-play.",
            "Break with ...c5 and ...f6, trade off your bad light-squared bishop, and activate rooks.",
            "Against 4.Bg5 Be7 5.e5 Nfd7, remember 6...a6/c5 so White's center doesn't steamroll you!",
            new String[]{"e4","e6","d4","d5","Nc3","Nf6","e5","Nfd7","f4","c5","Nf3","Nc6","Be3","cxd4","Nxd4","Bc5"},
            new String[]{
                "e4.", "e6.", "d4.", "d5.", "Nc3.", "Classical French: attacks e4.",
                "Steinitz Variation: claims space.", "Retreats cleanly.", "Fortifies e5 and gains kingside space.",
                "Strikes at d4!", "Develops.", "Increases pressure on d4.", "Overprotects d4.",
                "Opens the c-file.", "Centralizes.", "Activates the bishop onto a great diagonal!"
            }));

        list.add(o("french-exchange", "C01", "French Defense", "Exchange Variation (3.exd5)", SEMI,
            Color.WHITE, "Beginner", "High",
            "Symmetrical, open French with zero locked pawn chains! Great for players who prefer clean open-file tactics.",
            "Develop rapidly, contest the open e-file, and create an asymmetry with c4 or opposite-side castling.",
            "Don't drift into pure symmetry—look for c4 or Bg5+Qd2+O-O-O to play for a win!",
            new String[]{"e4","e6","d4","d5","exd5","exd5","Nf3","Nf6","Bd3","Bd6","O-O","O-O","Bg5","Bg4","Nbd2"},
            new String[]{
                "e4.", "e6.", "d4.", "d5.", "Exchange Variation: clarifies the center early.", "Symmetrical recapture.",
                "Develops.", "Develops.", "Active diagonal.", "Mirrors.", "Castles.", "Castles.",
                "Pins f6.", "Pins f3.", "Connects pieces and prepares c3/Re1."
            }));

        // ==================== CARO-KANN DEFENSE (5 variations) ====================
        list.add(o("caro-classical", "B18", "Caro-Kann Defense", "Classical Variation", SEMI,
            Color.BLACK, "Beginner", "Very High",
            "Rock-solid and super healthy! Unlike the French, Black develops the c8 bishop to f5 OUTSIDE the pawn chain before playing ...e6.",
            "Free your light-squared bishop to f5, tuck it on g6/h7, then play ...e6, ...Nd7, ...Ngf6, and ...c5!",
            "Always play ...h6 when White pushes h4 so your g6 bishop has an h7 escape square!",
            new String[]{"e4","c6","d4","d5","Nc3","dxe4","Nxe4","Bf5","Ng3","Bg6","h4","h6","Nf3","Nd7","h5","Bh7"},
            new String[]{
                "e4.", "Caro-Kann: prepares ...d5 cleanly.", "Full center.", "Challenges e4.",
                "Defends e4.", "Opens the center.", "Centralizes knight.", "Key Caro-Kann move: bishop OUTSIDE the pawn chain!",
                "Chases the bishop.", "Tucks safely on g6.", "White gains kingside space.", "Essential escape hatch on h7!",
                "Develops.", "Stops Ne5 and supports ...Ngf6.", "Fixes kingside.", "Safe haven on h7!"
            }));

        list.add(o("caro-advance", "B12", "Caro-Kann Defense", "Advance Variation (3.e5)", SEMI,
            Color.WHITE, "Intermediate", "Very High",
            "Modern elite test of the Caro-Kann! White claims space with e5 and chooses between solid development (Short) or fierce attack (Tal).",
            "Clamp down on Black's kingside space, develop smoothly with Nf3/Be2/O-O, and contest the c5 break.",
            "Watch out for 3...c5! (Botvinnik-Carls)—meet it actively with dxc5 or c3!",
            new String[]{"e4","c6","d4","d5","e5","Bf5","Nf3","e6","Be2","c5","Be3","cxd4","Nxd4","Ne7","O-O"},
            new String[]{
                "e4.", "c6.", "d4.", "d5.", "Advance Variation: claims space.", "Activates bishop outside chain.",
                "Short Variation: solid development.", "Builds dark-square shell.", "Prepares castling.",
                "Black challenges the center.", "Develops and pressures c5.", "Opens c-file.",
                "Centralizes.", "Develops flexibly.", "King safety."
            }));

        list.add(o("caro-exchange", "B13", "Caro-Kann Defense", "Exchange Variation", SEMI,
            Color.WHITE, "Beginner", "High",
            "Bobby Fischer's clean positional choice! White gets an asymmetrical Carlsbad pawn structure with easy minority-attack and kingside plans.",
            "Develop Bd3, c3, Bf4, Nd2, Ngf3, O-O, and aim at Black's kingside or central e5 outpost.",
            "Avoid allowing Black an effortless ...Bf5 trade without contesting the diagonal!",
            new String[]{"e4","c6","d4","d5","exd5","cxd5","Bd3","Nc6","c3","Nf6","Bf4","Bg4","Qb3","Qc8","Nd2"},
            new String[]{
                "e4.", "c6.", "d4.", "d5.", "Exchange Variation.", "Creates the Carlsbad pawn structure.",
                "Controls b1-h7 diagonal.", "Pressures d4.", "Reinforces d4 solidly.", "Develops.",
                "Controls e5.", "Pins f3 square.", "Eyes b7 immediately!", "Defends b7.", "Smooth development."
            }));

        list.add(o("caro-panov", "B14", "Caro-Kann Defense", "Panov-Botvinnik Attack", SEMI,
            Color.WHITE, "Intermediate", "High",
            "Aggressive anti-Caro-Kann! White immediately plays 4.c4 to create an open, dynamic Isolated Queen's Pawn (IQP) attacking game.",
            "Use your open lines, e5 outpost, and rapid piece activity to launch a kingside attack before the endgame.",
            "Don't let Black blockade d5 for free—fight actively for the d5 square and open files!",
            new String[]{"e4","c6","d4","d5","exd5","cxd5","c4","Nf6","Nc3","e6","Nf3","Bb4","cxd5","Nxd5","Bd2","Nc6"},
            new String[]{
                "e4.", "c6.", "d4.", "d5.", "exd5.", "cxd5.", "Panov Attack! Immediately strikes the center.",
                "Defends d5.", "Adds pressure on d5.", "Solidifies.", "Develops.", "Pins c3 actively.",
                "Resolves tension.", "Centralizes knight.", "Breaks the pin.", "Dynamic IQP battle!"
            }));

        list.add(o("caro-fantasy", "B12", "Caro-Kann Defense", "Fantasy Variation (3.f3)", SEMI,
            Color.WHITE, "Intermediate", "Medium",
            "Tricky, ambitious weapon! White supports e4 with 3.f3 aiming to build a massive pawn center and open the f-file after castling.",
            "Maintain a huge central pawn duo, open the f-file for your rook, and attack quickly.",
            "Never ignore ...Qh4+ checks on the weakened e1-h4 diagonal!",
            new String[]{"e4","c6","d4","d5","f3","dxe4","fxe4","e5","Nf3","Bg4","Bc4","Nd7","O-O","Ngf6"},
            new String[]{
                "e4.", "c6.", "d4.", "d5.", "The Fantasy Variation! Supports e4 with the f-pawn.",
                "Black takes to open lines.", "White builds a huge center and opens the f-file!",
                "Sharp central counter-strike!", "Develops and controls d4.", "Pins f3.",
                "Targets f7 right away!", "Develops smoothly.", "Castles onto the open f-file!", "Active battle!"
            }));

        // ==================== SCANDINAVIAN DEFENSE (3 variations) ====================
        list.add(o("scand-qa5", "B01", "Scandinavian Defense", "Classical Main Line (3...Qa5)", SEMI,
            Color.BLACK, "Beginner", "High",
            "Direct, practical, and easy to learn! Black challenges e4 on move 1 and tucks the queen on a5 before building a rock-solid Caro-Kann shell.",
            "Develop ...Bf5 BEFORE playing ...e6, create a c7 retreat with ...c6, and castle safely.",
            "Watch out for Bd2 + Nd5 discovered attacks on your a5 queen—...c6 gives it a safe c7 home!",
            new String[]{"e4","d5","exd5","Qxd5","Nc3","Qa5","d4","Nf6","Nf3","c6","Bc4","Bf5","Bd2","e6"},
            new String[]{
                "e4.", "Scandinavian Defense: immediate central clash!", "White captures.", "Black recaptures.",
                "Develops with tempo on the queen.", "Classical Qa5: stays active and pins c3.", "Claims center.",
                "Develops.", "Develops.", "Creates c7 escape square and guards b5.", "Active bishop.",
                "Develops OUTSIDE the pawn chain before ...e6!", "Prepares Nd5.", "Rock-solid structure."
            }));

        list.add(o("scand-qd6", "B01", "Scandinavian Defense", "Modern Queen Retreat (3...Qd6)", SEMI,
            Color.BLACK, "Intermediate", "High",
            "Modern grandmaster favorite (popularized by Tiviakov)! By retreating to d6, Black keeps the queen centralized and prepares fast queenside castling.",
            "Play ...Nf6, ...a6, ...Nc6, ...Bg4, and ...O-O-O for a dynamic, active position.",
            "Remember ...a6 early so White's Nb5 can't harass your d6 queen!",
            new String[]{"e4","d5","exd5","Qxd5","Nc3","Qd6","d4","Nf6","Nf3","a6","g3","Bg4","Bg2","Nc6","O-O"},
            new String[]{
                "e4.", "d5.", "exd5.", "Qxd5.", "Nc3.", "Modern 3...Qd6 retreat: flexible and safe.",
                "Claims center.", "Develops.", "Develops.", "Stops Nb5 immediately!",
                "Prepares Bg2.", "Pins f3 and prepares ...O-O-O.", "Fianchettoes.", "Pressures d4.", "Castles."
            }));

        list.add(o("scand-icelandic", "B01", "Scandinavian Defense", "Modern 2...Nf6 & Icelandic Gambit", SEMI,
            Color.BLACK, "Intermediate", "Medium",
            "Aggressive gambit approach to the Scandinavian! Black avoids moving the queen early and sacrifices a pawn for lightning development.",
            "Push ...e6 to unleash both bishops and attack White's uncastled king before they consolidate.",
            "Keep playing aggressively with ...Bb4+ and ...Qe7—never slow down a gambit!",
            new String[]{"e4","d5","exd5","Nf6","c4","e6","dxe6","Bxe6","d4","Bb4+","Nc3","Qe7","Be2","Ne4"},
            new String[]{
                "e4.", "d5.", "exd5.", "Modern 2...Nf6: avoids early queen exposure.",
                "White tries to hold the extra pawn.", "The Icelandic Gambit! Opens lines at once.",
                "White accepts.", "Develops with tempo on c4!", "White builds center.",
                "Disruptive check!", "Blocks.", "X-rays White's king on the e-file!",
                "Prepares castling.", "Leaps in with fierce pressure on c3!"
            }));

        // ==================== PIRC, MODERN & ALEKHINE (4 variations) ====================
        list.add(o("pirc-austrian", "B09", "Pirc, Modern & Alekhine", "Pirc Defense — Austrian Attack", SEMI,
            Color.BLACK, "Intermediate", "Medium",
            "Sharp hypermodern clash! White builds a gigantic 3-pawn center (d4-e4-f4), and Black aims to blow it apart with ...c5 and the g7 bishop.",
            "Castle fast, strike with ...c5 or ...e5, and exploit any overextension in White's big center.",
            "Don't play passively—if you don't hit White's center with ...c5, e5 will steamroll you!",
            new String[]{"e4","d6","d4","Nf6","Nc3","g6","f4","Bg7","Nf3","O-O","Bd3","Na6","O-O","c5","d5"},
            new String[]{
                "e4.", "Pirc Defense.", "d4.", "Attacks e4.", "Defends e4.", "Prepares fianchetto.",
                "Austrian Attack: massive 3-pawn center!", "Targets d4.", "Develops.", "Quick castling.",
                "Aims kingside.", "Clears the c-pawn for ...c5!", "Castles.", "Strikes at White's center!", "Sharp fight!"
            }));

        list.add(o("pirc-classical", "B08", "Pirc, Modern & Alekhine", "Pirc Defense — Classical System", SEMI,
            Color.BLACK, "Beginner", "Medium",
            "Positional Pirc battle where White develops solidly with Nf3 and Be2, giving Black a smooth setup to counter-strike with ...e5 or ...c5.",
            "Complete ...Bg7, ...O-O, ...Bg4 or ...c6, then equalize dynamically with ...e5.",
            "Avoid letting White play e5 cleanly without a good retreat square for your f6 knight.",
            new String[]{"e4","d6","d4","Nf6","Nc3","g6","Nf3","Bg7","Be2","O-O","O-O","Bg4","Be3","Nc6"},
            new String[]{
                "e4.", "d6.", "d4.", "Nf6.", "Nc3.", "g6.", "Classical development.",
                "Fianchettoes.", "Solid.", "Castles.", "Castles.", "Pressures d4 via f3.",
                "Supports d4.", "Prepares ...e5 counter-strike!"
            }));

        list.add(o("modern-robatsch", "B06", "Pirc, Modern & Alekhine", "Modern Defense (1...g6)", SEMI,
            Color.BLACK, "Intermediate", "Medium",
            "Ultra-flexible hypermodern weapon! Black delays ...Nf6 so the g7 bishop stays unobstructed on the long diagonal.",
            "Pressure d4 with ...Bg7, ...c5, and ...Nc6 while keeping your kingside flexible.",
            "Don't neglect piece development while pushing flank pawns!",
            new String[]{"e4","g6","d4","Bg7","Nc3","d6","Be3","a6","Qd2","b5","f3","Nd7","h4","h5"},
            new String[]{
                "e4.", "Modern Defense! Hypermodern fianchetto.", "d4.", "Long diagonal pressure.",
                "Develops.", "Controls e5.", "Prepares Qd2/Bh6.", "Prepares queenside expansion.",
                "Connects rooks.", "Gains queenside space!", "Supports e4.", "Flexible knight.",
                "White storms kingside.", "Black halts h5 cleanly!"
            }));

        list.add(o("alekhine-modern", "B04", "Pirc, Modern & Alekhine", "Alekhine's Defense (Modern)", SEMI,
            Color.BLACK, "Intermediate", "Medium",
            "Provocative masterpiece named after World Champion Alexander Alekhine! Black invites e4-e5 to turn White's pawns into targets.",
            "Lure White's pawns forward, immediately chip away with ...d6 and ...Bg4, and attack the overextended center.",
            "Don't let your d5 knight get trapped—always maintain active squares like b6 and c6!",
            new String[]{"e4","Nf6","e5","Nd5","d4","d6","Nf3","Bg4","Be2","e6","O-O","Be7","c4","Nb6","exd6","cxd6"},
            new String[]{
                "e4.", "Alekhine's Defense! Provokes e5.", "Gains space.", "Centralizes.",
                "Takes center.", "Immediately attacks e5!", "Modern Variation: keeps structure healthy.",
                "Pins f3 and hits d4.", "Unpins.", "Solidifies.", "Castles.", "Prepares castling.",
                "Kicks d5 knight.", "Pressures c4.", "Clarifies center.", "Healthy dynamic structure for Black!"
            }));

        return list;
    }
}
