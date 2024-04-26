package client.view;


import org.jetbrains.annotations.NotNull;
import server.model.utils.card.GameCard;

import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

@SuppressWarnings("SpellCheckingInspection")
public class CLIApplication implements View {

    /*
    ////// CARD VERTICAL
    // BACK GAMECARD
    //// RESOURCE CARD
    ╔═══╤═══════╤═══╗
    ║   │       │   ║
    ╟───┘       └───╢
    ║               ║
    ║               ║
    ║   ◄  m r  ►   ║ // m = Mushroom && r = Resource
    ║               ║
    ║               ║
    ╟───┐       ┌───╢
    ║   │       │   ║
    ╚═══╧═══════╧═══╝
    //// RESOURCE CARD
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

    //// GOLD CARD
    // private static Missions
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

    //// OBJECTIVE CARD
    // BACK OBJECTIVE
    ╔═══════════════╗
    ║               ║
    ╟               ║
    ║               ║
    ║               ║
    ║   ◄   o   ►   ║ // o = Objective
    ║               ║
    ║               ║
    ║               ║
    ║               ║
    ╚═══════════════╝
    // private static Missions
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

    ////// CARD HORIZONTAL
    //// BACK GAME CARD
    ╔═══╤═══════════════════╤═══╗
    ║   │                   │   ║
    ╟───┘                   └───╢
    ║         ◄  m r  ►         ║ // m = Mushroom && r = Resource
    ╟───┐                   ┌───╢
    ║   │                   │   ║
    ╚═══╧═══════════════════╧═══╝

     // RESOURCE CARD
    ╔═══╤═══════════════════╤═══╗
    ║ W │                   │ L ║
    ╟───┘                   └───╢
    ║         ◄  m r  ►         ║ // m = Mushroom && r = Resource
    ╟───┐                   ┌───╢
    ║ B │                   │ M ║
    ╚═══╧═══════════════════╧═══╝

    //// GOLD CARD
    // private static Missions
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
    */


    // private static List<String> chatMessages = new ArrayList<>();

    public CLIApplication() {
    }

    public static void launch() {

        System.out.println();
        //  printFileContent("src/main/resources/CLI/starting_page.txt");


    }

    // Order Cards by position (From Top to Bottom and from Left to Right)
    private ArrayList<GameCard> sortCardsField(ArrayList<GameCard> unorderedField) {

        return unorderedField;
    }

    // Draw CodexNaturalis
    private @NotNull ArrayList<StringBuilder> drawCodexNaturalis(ArrayList<GameCard> field) {

        String[] cornerHorizontalNotNullTL = {
                "╔═══╤═════════",
                "║ R │         ",
                "╟───┘         "};
        String[] cornerHorizontalNullTL = {
                "╔═════════════",
                "║             ",
                "║             "};

        String[] cornerHorizontalNotNullTR = {
                "══════════╤═══╗",
                "          │ R ║",
                "          └───╢"};
        String[] cornerHorizontalNullTR = {
                "══════════════╗",
                "              ║",
                "              ║"};

        String[] cornerHorizontalNotNullBL = {
                "╟───┐         ",
                "║ R │         ",
                "╚═══╧═════════"};
        String[] cornerHorizontalNullBL = {
                "║             ",
                "║             ",
                "╚═════════════"};

        String[] cornerHorizontalNotNullBR = {
                "          ┌───╢",
                "          │ R ║",
                "══════════╧═══╝"};
        String[] cornerHorizontalNullBR = {
                "              ║",
                "              ║",
                "══════════════╝"};

        String[] intersectionTop = {
                "═════════",
                "         ",
                "         "};
        String[] intersectionBottom = {
                "          ",
                "          ",
                "══════════"};

        ArrayList<GameCard> orderedField = sortCardsField(field);
        int maxX = 0;
        int minX = 0;
        int row = orderedField.getFirst().getY();
        int heightDifference = 0;
        StringBuilder printingRow;
        ArrayList<StringBuilder> printingField = new ArrayList<>(7);
        for (GameCard card : orderedField) {
            if (card.getX() > maxX) maxX = card.getX();
            if (card.getX() < minX) minX = card.getX();
        }

        for (int fieldIndex = 0; fieldIndex < field.size(); fieldIndex++) {
            //Top
            for (int printIndex = 0; printIndex < 3; printIndex++) {
                printingRow = new StringBuilder();
                for (int placingIndex = minX, cardIndex = fieldIndex; cardIndex <= maxX && orderedField.get(cardIndex).getY() != row; cardIndex++, placingIndex++) { // Check if <= needed or < better
                    toString(orderedField, printingRow, printIndex, placingIndex, cardIndex, cornerHorizontalNullTL, cornerHorizontalNotNullTL, intersectionTop, cornerHorizontalNullTR, cornerHorizontalNotNullTR);
                    row = orderedField.get(cardIndex).getY();
                    heightDifference = cardIndex - fieldIndex;
                }
                printingRow.append("\n");
                printingField.add(printingRow);
            }

            // Middle
            printingRow = new StringBuilder();
            for (int placingIndex = minX, cardIndex = fieldIndex; cardIndex <= maxX && orderedField.get(cardIndex).getY() != row; cardIndex++, placingIndex++) { // Check if <= needed or < better
                printingField.add(new StringBuilder(STR."║         ◄  \{field.get(cardIndex).getId().charAt(0)} \{field.get(cardIndex).getId().charAt(1)}  ►         ║"));
                row = orderedField.get(cardIndex).getY();
                heightDifference = cardIndex - fieldIndex;
            }
            printingRow.append("\n");
            printingField.add(printingRow);

            // Bottom
            for (int printIndex = 0; printIndex < 3; printIndex++) {
                printingRow = new StringBuilder();
                for (int placingIndex = minX, cardIndex = fieldIndex; cardIndex <= maxX && orderedField.get(cardIndex).getY() != row; cardIndex++, placingIndex++) { // Check if <= needed or < better
                    toString(orderedField, printingRow, printIndex, placingIndex, cardIndex, cornerHorizontalNullBL, cornerHorizontalNotNullBL, intersectionBottom, cornerHorizontalNullBR, cornerHorizontalNotNullBR);
                }
                printingRow.append("\n");
                printingField.add(printingRow);
            }
            fieldIndex += heightDifference;

        }
        return printingField;
    }

    private void toString(@NotNull ArrayList<GameCard> orderedField, StringBuilder printingRow, int printIndex, int placingIndex, int cardIndex, String[] cornerHorizontalNullLeft, String[] cornerHorizontalNotNullLeft, String[] intersection, String[] cornerHorizontalNullRight, String[] cornerHorizontalNotNullRight) {
        String nullNoCard = "                             ";
        if (orderedField.get(cardIndex).getX() == placingIndex) {
            if (printingRow.length() >= 5 && printingRow.substring(printingRow.length() - 5).equals("     "))
                printingRow.setLength(printingRow.length() - 5);
            // BOTTOM LEFT CORNER
            String invisibleChar = "\u200E";
            switch (orderedField.get(cardIndex).getTLCorner()) {
                case "N":
                    printingRow.append(cornerHorizontalNullLeft[printIndex]);
                    break;
                case "V":
                    if (printIndex == 2) {
                        printingRow.append(cornerHorizontalNotNullLeft[printIndex].replace("R", invisibleChar));
                        break;
                    }
                    printingRow.append(cornerHorizontalNotNullLeft[printIndex]);
                    break;
                default:
                    if (orderedField.get(cardIndex).getTLCorner().length() == 1) {
                        if (printIndex == 2) {
                            printingRow.append(cornerHorizontalNotNullLeft[printIndex].replace("R", orderedField.get(cardIndex).getTLCorner()));
                            break;
                        }
                        printingRow.append(cornerHorizontalNotNullLeft[printIndex]);
                    } else {
                        printingRow.append(intersection[printIndex]);
                    }
                    break;
            }
            // BOTTOM RIGHT CORNER
            switch (orderedField.get(cardIndex).getTRCorner()) {
                case "N":
                    printingRow.append(cornerHorizontalNullRight[printIndex]);
                    break;
                case "V":
                    if (printIndex == 2) {
                        printingRow.append(cornerHorizontalNotNullRight[printIndex].replace("R", invisibleChar));
                        break;
                    }
                    printingRow.append(cornerHorizontalNotNullRight[printIndex]);
                    break;
                default:
                    if (orderedField.get(cardIndex).getTLCorner().length() == 1) {
                        if (printIndex == 2) {
                            System.out.print(cornerHorizontalNotNullRight[printIndex].replace("R", orderedField.get(cardIndex).getTLCorner()));
                            break;
                        }
                        printingRow.append(cornerHorizontalNotNullRight[printIndex]);
                    } else {
                        printingRow.append(intersection[printIndex]);
                    }
                    break;
            }
        } else printingRow.append(nullNoCard);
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


