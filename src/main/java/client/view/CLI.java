package client.view;

@SuppressWarnings("SpellCheckingInspection")
public class CLI implements View {
    // private List<String> chatMessages = new ArrayList<>();
 /*
 
 // CARD HORIZONTAL
╔═══╤═══════════════════╤═══╗
║ W │                   │ L ║
╟───┘                   └───╢
║         ◄  m r  ►         ║ // m = Mushroom && r = Resource
╟───┐                   ┌───╢
║ B │                   │ M ║
╚═══╧═══════════════════╧═══╝

// INTERSECTION TR
                        ╔═══╤═══════════════════╤═══╗
                        ║ W │                   │ L ║
                        ╟───┘                   └───╢
                        ║         ◄  m r  ►         ║
╔═══╤═══════════════════╟───┐                   ┌───╢
║ W │                   ║ B │                   │ M ║
╟───┘                   ╚═══╧═══════════════════╧═══╝
║         ◄  m r  ►         ║
╟───┐                   ┌───╢
║ B │                   │ M ║
╚═══╧═══════════════════╧═══╝
// WIP


// INTERSECTION TL
╔═══╤═══════════════════╤═══╗
║ W │                   │ L ║
╟───┘                   └───╢
║         ◄  m r  ►         ║
╟───┐                   ┌───╢═══════════════════╤═══╗
║ B │                   │ M ║                   │ L ║
╚═══╧═══════════════════╧═══╝                   └───╢
                        ║         ◄  m r  ►         ║
                        ╟───┐                   ┌───╢
                        ║ B │                   │ M ║
                        ╚═══╧═══════════════════╧═══╝
// WIP

// INTERSECTION BR
╔═══╤═══════════════════╤═══╗
║ W │                   │ L ║
╟───┘                   └───╢
║         ◄  m r  ►         ║
╟───┐                   ╔═══╤═══════════════════╤═══╗
║ B │                   ║ W │                   │ L ║
╚═══╧═══════════════════╟───┘                   └───╢
                        ║         ◄  m r  ►         ║
                        ╟───┐                   ┌───╢
                        ║ B │                   │ M ║
                        ╚═══╧═══════════════════╧═══╝
// WIP

// INTERSECTION BL
                        ╔═══╤═══════════════════╤═══╗
                        ║ W │                   │ L ║
                        ╟───┘                   └───╢
                        ║         ◄  m r  ►         ║
╔═══╤═══════════════════╤═══╗                   ┌───╢
║ W │                   │ L ║                   │ M ║
╟───┘                   └───╢═══════════════════╧═══╝
║         ◄  m r  ►         ║
╟───┐                   ┌───╢
║ B │                   │ M ║
╚═══╧═══════════════════╧═══╝
// WIP



// CARD VERTICAL

╔═══╤═══════╤═══╗
║ W │       │ L ║
╟───┘       └───╢
║               ║
║               ║
║   ◄  m g  ►   ║ // m = Mushroom && r = Resource
║               ║
║               ║
╟───┐       ┌───╢
║ B │ MMMMM │ M ║
╚═══╧═══════╧═══╝
╔═══╤═══════╤═══╗
║ W │       │ L ║
╟───┘       └───╢
║               ║
║               ║
║   ◄  m g  ►   ║ // m = Mushroom && r = Resource
║               ║
║               ║
╟───┐       ┌───╢
║ B │ MM MM │ M ║
╚═══╧═══════╧═══╝
╔═══╤═══════╤═══╗
║ W │       │ L ║
╟───┘       └───╢
║               ║
║               ║
║   ◄  m g  ►   ║ // m = Mushroom && r = Resource
║               ║
║               ║
╟───┐       ┌───╢
║ B │  MMM  │ M ║
╚═══╧═══════╧═══╝
*/


    public CLI() {
    }

    public static void launch() {
        System.out.println();

        String[] cornerHorizontalNonVoidTL = {
                "╔═══╤═════════",
                "║ R │         ",
                "╟───┘         "};
        String cornerHorizontalVoidTL =
                "╔═════════════";

        String[] cornerHorizontalNonVoidTR = {
                "══════════╤═══╗",
                "          │ R ║",
                "          └───╢"};
        String cornerHorizontalVoidTR =
                "══════════════╗";

        String[] cornerHorizontalNonVoidBL = {
                "╟───┐         ",
                "║ R │         ",
                "╚═══╧═════════"};
        String cornerHorizontalVoidBL =
                "╚══════════════";

        String[] cornerHorizontalNonVoidBR = {
                "          ┌───╢",
                "          │ R ║",
                "══════════╧═══╝"};
        String cornerHorizontalVoidBR =
                "══════════════╝";

        String leftVoid = "║              ";
        String rightVoid = "              ║";
        String middleHorizontal = "║         ◄  I D  ►         ║";

        for (int i = 0; i < 3; i++) {
            System.out.print(cornerHorizontalNonVoidTL[i]);
            System.out.println(cornerHorizontalNonVoidTR[i]);
        }
        System.out.println(middleHorizontal);
        for (int i = 0; i < 3; i++) {
            System.out.print(cornerHorizontalNonVoidBL[i]);
            System.out.println(cornerHorizontalNonVoidBR[i]);
        }
    }
}
