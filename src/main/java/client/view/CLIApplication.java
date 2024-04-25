package client.view;


import server.model.utils.card.GameCard;

import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Objects;

@SuppressWarnings("SpellCheckingInspection")
public class CLIApplication implements View {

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
    static String[] cornerHorizontalNonVoidTL = {
            "╔═══╤═════════",
            "║ R │         ",
            "╟───┘         "};
    static String cornerHorizontalVoidTL =
            "╔═════════════";

    static String[] cornerHorizontalNonVoidTR = {
            "══════════╤═══╗",
            "          │ R ║",
            "          └───╢"};
    static String cornerHorizontalVoidTR =
            "══════════════╗";

    static String[] cornerHorizontalNonVoidBL = {
            "╟───┐         ",
            "║ R │         ",
            "╚═══╧═════════"};
    static String cornerHorizontalVoidBL =
            "╚══════════════";

    static String[] cornerHorizontalNonVoidBR = {
            "          ┌───╢",
            "          │ R ║",
            "══════════╧═══╝"};
    static String cornerHorizontalVoidBR =
            "═════════════╝";

    static String leftVoidHorizontal = "║              ";
    static String rightVoidHorizontal = "             ║";
    static String middleHorizontal = "║         ◄  I D  ►         ║";

    static String voidOnlyCardHorizontal = "                        ";
    static String voidBetweenCardsHorizontal = "                   ";
    static String voidNoCard = "                             ";

    static String[] intersectionHorizontalNonVoidTR = {
            "══════════╟───┐         ",
            "          ║ B │         ",
            "          ╚═══╧═════════"};
    static String[] intersectionHorizontalVoidTR = {
            "══════════║             ",
            "          ║             ",
            "          ╚═════════════"};
    static String[] intersectionHorizontalNonVoidTL = {
            "          ┌───╢═════════",
            "          │ M ║         ",
            "══════════╧═══╝         "};
    static String[] intersectionHorizontalVoidTL = {
            "              ║═════════",
            "              ║         ",
            "══════════════╝         "};
    static String[] intersectionHorizontalNonVoidBR = {
            "          ╔═══╤═════════",
            "          ║ W │         ",
            "══════════╟───┘         "};
    static String[] intersectionHorizontalVoidBR = {
            "          ╔═════════════",
            "          ║             ",
            "══════════║             "};
    static String[] intersectionHorizontalNonVoidBL = {
            "══════════╤═══╗         ",
            "          │ L ║         ",
            "          └───╢═════════"};
    static String[] intersectionHorizontalVoidBL = {
            "══════════════╗         ",
            "              ║         ",
            "              ║═════════"};


    public CLIApplication() {
    }

    public static void launch() {
        // private List<String> chatMessages = new ArrayList<>();

        System.out.println();
        //  printFileContent("src/main/resources/CLI/starting_page.txt");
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

    // Order Cards by position (From Top to Bottom and from Left to Right)
    private ArrayList<GameCard> sortCardsField(ArrayList<GameCard> unorderedField) {

        return unorderedField;
    }

    // Draw player's CodexNaturalis
    private void drawCodexNaturalis(ArrayList<GameCard> field) {
        ArrayList<GameCard> orderedField = sortCardsField(field);
        int maxX = 0;
        int minX = 0;
        int row = orderedField.getFirst().getY();
        int heightDifference;
        for (GameCard card : orderedField) {
            if (card.getX() > maxX) maxX = card.getX();
            if (card.getX() < minX) minX = card.getX();
        }
        /*
        for (int fieldIndex = 0; fieldIndex < field.size(); fieldIndex++) {
            {
                for (int cardIndex = fieldIndex; orderedField.get(cardIndex).getY() != row; cardIndex++) {
                    if (orderedField.get(cardIndex).getX() < 0)
                        if (orderedField.get(cardIndex).getY() > 0) {
                            if (orderedField.get(cardIndex).getY() == orderedField.getFirst().getY()) {
                                if(Objects.equals(orderedField.get(cardIndex).getTLCorner(), "N"))
                                    System.out.print( cornerHorizontalVoidTL);

                            } else {

                        }
                    else {
                        if (orderedField.get(cardIndex).getY() > 0) {

                        } else {

                        }
                    }
                    heightDifference = cardIndex - row;
                }
                for (int cardIndex = fieldIndex; orderedField.get(cardIndex).getY() != row; cardIndex++) {
                    if (orderedField.get(cardIndex).getX() < 0)
                        if (orderedField.get(cardIndex).getY() > 0) {

                        } else {

                        }
                    else {
                        if (orderedField.get(cardIndex).getY() > 0) {

                        } else {

                        }
                    }
                }
                row += heightDifference;
            }
        }
        */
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
