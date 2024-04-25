package client.view;


import client.view.View;
import server.model.utils.card.GameCard;

import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

@SuppressWarnings("SpellCheckingInspection")
public class CLI implements View {

/*
//// CARD VERTICAL
// BACK
╔═══════════════╗
║               ║
╟               ║
║               ║
║               ║
║   ◄   m   ►   ║ // m = Mushroom
║               ║
║               ║
║               ║
║               ║
╚═══════════════╝

// RESOURCE CARD
╔═══╤═══════╤═══╗
║ W │       │ L ║
╟───┘       └───╢
║               ║
║               ║
║   ◄  m r  ►   ║ // m = Mushroom && r = Resource
║               ║
║               ║
╟───┐       ┌───╢
║ B │       │ M ║
╚═══╧═══════╧═══╝

// GOLD CARD
// Static Missions
╔═══╤═══════╤═══╗
║ W │   5   │ L ║
╟───┘       └───╢
║               ║
║               ║
║   ◄  m g  ►   ║ // m = Mushroom && g = Gold
║               ║
║               ║
╟───┐       ┌───╢
║ B │ MMMMM │ M ║
╚═══╧═══════╧═══╝
╔═══╤═══════╤═══╗
║ W │   3   │ L ║
╟───┘       └───╢
║               ║
║               ║
║   ◄  m g  ►   ║ // m = Mushroom && g = Gold
║               ║
║               ║
╟───┐       ┌───╢
║ B │  MMM  │ M ║
╚═══╧═══════╧═══╝
// Simple Positional Missions
╔═══╤═══════╤═══╗
║ W │  2x©  │ L ║
╟───┘       └───╢
║               ║
║               ║
║   ◄  m g  ►   ║ // m = Mushroom && g = Gold
║               ║
║               ║
╟───┐       ┌───╢
║ B │ MM MM │ M ║
╚═══╧═══════╧═══╝
// Object Missions
╔═══╤═══════╤═══╗
║ W │  1xQ  │ L ║
╟───┘       └───╢
║               ║
║               ║
║   ◄  b g  ►   ║ // b = Butterfly && g = Gold
║               ║
║               ║
╟───┐       ┌───╢
║ B │  BBL  │ M ║
╚═══╧═══════╧═══╝

// OBJECTIVE CARD
// Static Missions
╔═══════════════╗
║       2       ║
║               ║
║               ║
║               ║
║    ◄  o  ►    ║ // o = Objective
║               ║
║               ║
║               ║
║      MMM      ║
╚═══════════════╝
// Hard Positional Missions
╔═══════════════╗
║       3       ║
║               ║
║               ║
║               ║
║    ◄  o  ►    ║ // o = Objective
║               ║
║         M     ║
║       W       ║
║       W       ║
╚═══════════════╝

//// CARD HORIZONTAL
// BACK CARD
╔═══════════════════════════╗
║                           ║
║                           ║
║          ◄  m  ►          ║ // m = Mushroom
║                           ║
║                           ║
╚═══════════════════════════╝

 // RESOURCE CARD
╔═══╤═══════════════════╤═══╗
║ W │                   │ L ║
╟───┘                   └───╢
║         ◄  m r  ►         ║ // m = Mushroom && r = Resource
╟───┐                   ┌───╢
║ B │                   │ M ║
╚═══╧═══════════════════╧═══╝

// GOLD CARD
// Static Missions
╔═══╤═══════════════════╤═══╗
║ W │         5         │ L ║
╟───┘                   └───╢
║         ◄  m g  ►         ║ // m = Mushroom && g = Gold
╟───┐                   ┌───╢
║ B │       MMMMM       │ M ║
╚═══╧═══════════════════╧═══╝
╔═══╤═══════════════════╤═══╗
║ W │         3         │ L ║
╟───┘                   └───╢
║         ◄  m g  ►         ║ // m = Mushroom && g = Gold
╟───┐                   ┌───╢
║ B │        MMM        │ M ║
╚═══╧═══════════════════╧═══╝
// Simple Positional Missions
╔═══╤═══════════════════╤═══╗
║ W │        2x©        │ L ║
╟───┘                   └───╢
║         ◄  m g  ►         ║ // m = Mushroom && g = Gold
╟───┐                   ┌───╢
║ B │       MM MM       │ M ║
╚═══╧═══════════════════╧═══╝
// Object Missions
╔═══╤═══════════════════╤═══╗
║ W │        1xQ        │ L ║
╟───┘                   └───╢
║         ◄  b g  ►         ║ // b = Butterfly && g = Gold
╟───┐                   ┌───╢
║ B │        BBL        │ M ║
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


*/


    public CLI() {
    }

    public static void launch() {
        // private List<String> chatMessages = new ArrayList<>();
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
                "═════════════╝";

        String leftVoidHorizontal = "║              ";
        String rightVoidHorizontal = "             ║";
        String middleHorizontal = "║         ◄  I D  ►         ║";

        String voidOnlyCardHorizontal = "                        ";
        String voidBetweenCardsHorizontal = "                   ";
        String voidNoCard = "                             ";

        String[] intersectionHorizontalNonVoidTR = {
                "══════════╟───┐         ",
                "          ║ B │         ",
                "          ╚═══╧═════════"};
        String[] intersectionHorizontalVoidTR = {
                "══════════║             ",
                "          ║             ",
                "          ╚═════════════"};
        String[] intersectionHorizontalNonVoidTL = {
                "          ┌───╢═════════",
                "          │ M ║         ",
                "══════════╧═══╝         "};
        String[] intersectionHorizontalVoidTL = {
                "              ║═════════",
                "              ║         ",
                "══════════════╝         "};
        String[] intersectionHorizontalNonVoidBR = {
                "          ╔═══╤═════════",
                "          ║ W │         ",
                "══════════╟───┘         "};
        String[] intersectionHorizontalVoidBR = {
                "          ╔═════════════",
                "          ║             ",
                "══════════║             "};
        String[] intersectionHorizontalNonVoidBL = {
                "══════════╤═══╗         ",
                "          │ L ║         ",
                "          └───╢═════════"};
        String[] intersectionHorizontalVoidBL = {
                "══════════════╗         ",
                "              ║         ",
                "              ║═════════"};

        System.out.println();
        //  printFileContent("src/main/resources/CLI/CLIStartingPage.txt");
        for (int i = 0; i < 3; i++) {
            System.out.print(cornerHorizontalNonVoidTL[i]);
            System.out.println(cornerHorizontalNonVoidTR[i]);
        }
        System.out.println(middleHorizontal);
        for (int i = 0; i < 3; i++) {
            System.out.print(cornerHorizontalNonVoidBL[i]);
            System.out.println(cornerHorizontalNonVoidBR[i]);
        }

        System.out.print(cornerHorizontalVoidTL);
        System.out.println(cornerHorizontalVoidTR);

        System.out.print(cornerHorizontalVoidBL);
        System.out.println(cornerHorizontalVoidBR);

        System.out.print(leftVoidHorizontal);
        System.out.print(rightVoidHorizontal);

    }

    // Order Cards by position (From Top to Bottom)
    private void sortCardsField(ArrayList<GameCard> field) {

    }

    // Draw player's CodexNaturalis
    private void drawCodexNaturalis() {
        // ArrayList<GameCard> field = sortCardsField();
    }

    private static void printFileContent(String fileName) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.err.println(STR."Error reading the file: \{e.getMessage()}");
        }
    }

}
