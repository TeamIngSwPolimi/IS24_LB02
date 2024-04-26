package client.view;


import org.jetbrains.annotations.NotNull;
import server.model.utils.card.GameCard;
import server.model.utils.mission.ObjectMission;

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
        //  printFileContent("src/main/resources/CLI/starting_page.txt");
        // GET THE USERNAME

        ////// IF this is the first User => send lobby creator message

        ////// ELSE => LOBBY
        ////IF 2 players => ("src/main/resources/CLI/lobby2_page.txt")
        ////IF 3 players => ("src/main/resources/CLI/lobby3_page.txt")
        ////IF 4 players => ("src/main/resources/CLI/lobby4_page.txt")
    }


    // Order Cards by position (From Top to Bottom and from Left to Right)
    private @NotNull ArrayList<GameCard> sortCardsField(ArrayList<GameCard> unorderedField) {
        ArrayList<GameCard> orderedField = new ArrayList<>(unorderedField);

        orderedField.sort((card1, card2) -> {
            int compareY = Integer.compare(card2.getY(), card1.getY());
            if (compareY == 0) {
                return Integer.compare(card1.getX(), card2.getX());
            }
            return compareY;
        });

        return orderedField;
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
                "P         │ R ║",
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
                "M         │ R ║",
                "══════════╧═══╝"};
        String[] cornerHorizontalNullBR = {
                "              ║",
                "              ║",
                "══════════════╝"};

        String[] intersectionTL = {
                "═════════",
                "         ",
                "         "};
        String[] intersectionTR = {
                "══════════",
                "P         ",
                "          "};
        String[] intersectionBL = {
                "         ",
                "         ",
                "═════════"};
        String[] intersectionBR = {
                "          ",
                "M         ",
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
                    toString(orderedField, orderedField.get(cardIndex).getTLCorner(), orderedField.get(cardIndex).getTRCorner(), printingRow, printIndex, placingIndex, cardIndex, cornerHorizontalNullTL, cornerHorizontalNotNullTL, intersectionTL, intersectionTR, cornerHorizontalNullTR, cornerHorizontalNotNullTR);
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
                    toString(orderedField, orderedField.get(cardIndex).getBLCorner(), orderedField.get(cardIndex).getBRCorner(), printingRow, printIndex, placingIndex, cardIndex, cornerHorizontalNullBL, cornerHorizontalNotNullBL, intersectionBL, intersectionBR, cornerHorizontalNullBR, cornerHorizontalNotNullBR);
                }
                printingRow.append("\n");
                printingField.add(printingRow);
            }
            fieldIndex += heightDifference;

        }
        return printingField;
    }

    private void toString(@NotNull ArrayList<GameCard> orderedField, String cornerLeft, String cornerRight, StringBuilder printingRow, int printIndex, int placingIndex, int cardIndex, String[] cornerHorizontalNullLeft, String[] cornerHorizontalNotNullLeft, String[] intersectionLeft, String[] intersectionRight, String[] cornerHorizontalNullRight, String[] cornerHorizontalNotNullRight) {
        String nullNoCard = "                             ";
        if (orderedField.get(cardIndex).getX() == placingIndex) {
            if (printingRow.length() >= 5 && printingRow.substring(printingRow.length() - 5).equals("     "))
                printingRow.setLength(printingRow.length() - 5);
            // LEFT CORNER
            String invisibleChar = "\u200E";
            switch (cornerLeft) {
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
                        printingRow.append(intersectionLeft[printIndex]);
                    }
                    break;
            }
            // RIGHT CORNER
            switch (cornerRight) {
                case "N":
                    if (printIndex == 2) {
                        if (cornerHorizontalNullRight[printIndex].charAt(0) == 'P') {
                            switch (orderedField.get(cardIndex).getMissionId().charAt(0)) {
                                case 's':
                                    printingRow.append(cornerHorizontalNullRight[printIndex]
                                            .replace("P", orderedField.get(cardIndex).getMission().getPoints() == 0 ? invisibleChar : String.valueOf(orderedField.get(cardIndex).getMission().getPoints())));
                                    break;
                                case 'o':
                                    printingRow.setLength(printingRow.length() - 1);
                                    printingRow.append(cornerHorizontalNullRight[printIndex]
                                            .replace("P", STR."\{orderedField.get(cardIndex).getMission().getPoints()}x\{((ObjectMission) orderedField.get(cardIndex).getMission()).getSimpleSeed()}"));
                                    break;
                                case 'p':
                                    printingRow.setLength(printingRow.length() - 1);
                                    printingRow.append(cornerHorizontalNullRight[printIndex]
                                            .replace("P", STR."\{orderedField.get(cardIndex).getMission().getPoints()}x©"));
                                    break;

                            }
                        } else {
                            switch (orderedField.get(cardIndex).getMission().getRequirementsNumber()) { //
                                case 3:
                                    printingRow.setLength(printingRow.length() - 1);
                                    printingRow.append(cornerHorizontalNullRight[printIndex]
                                            .replace("M", orderedField.get(cardIndex).getMission().getRequirementsToString()));
                                    break;
                                case 4:
                                case 5:
                                    printingRow.setLength(printingRow.length() - 2);
                                    printingRow.append(cornerHorizontalNullRight[printIndex]
                                            .replace("M", orderedField.get(cardIndex).getMission().getRequirementsToString()));
                                    break;
                            }
                        }
                        break;
                    }
                    printingRow.append(cornerHorizontalNullRight[printIndex]);
                    break;
                case "V":
                    if (printIndex == 2) {
                        replacerHelper(orderedField, invisibleChar, printingRow, printIndex, cardIndex, cornerHorizontalNotNullRight, invisibleChar);
                        break;
                    }
                    printingRow.append(cornerHorizontalNotNullRight[printIndex]);
                    break;
                default:
                    if (cornerRight.length() == 1) {
                        replacerMissionPoints(orderedField, cornerRight, printingRow, printIndex, cardIndex, cornerHorizontalNotNullRight, cornerHorizontalNotNullRight, invisibleChar);
                    } else {
                        replacerMissionPoints(orderedField, cornerRight, printingRow, printIndex, cardIndex, intersectionRight, cornerHorizontalNotNullRight, invisibleChar);
                        break;
                    }
                    break;
            }
        } else printingRow.append(nullNoCard);
    }

    private void replacerMissionPoints(@NotNull ArrayList<GameCard> orderedField, String cornerRight, StringBuilder printingRow, int printIndex, int cardIndex, String[] intersectionRight, String[] cornerHorizontalNotNullRight, String invisibleChar) {
        if (printIndex == 2) {
            replacerHelper(orderedField, cornerRight, printingRow, printIndex, cardIndex, cornerHorizontalNotNullRight, invisibleChar);
            return;
        }
        printingRow.append(intersectionRight[printIndex]);
    }

    private void replacerHelper(@NotNull ArrayList<GameCard> orderedField, String replacingString, StringBuilder printingRow, int printIndex, int cardIndex, String @NotNull [] cornerHorizontalRight, String invisibleChar) {
        if (cornerHorizontalRight[printIndex].charAt(0) == 'P') {
            switch (orderedField.get(cardIndex).getMissionId().charAt(0)) {
                case 's':
                    printingRow.append(cornerHorizontalRight[printIndex]
                            .replace("R", replacingString)
                            .replace("P", orderedField.get(cardIndex).getMission().getPoints() == 0 ? invisibleChar : String.valueOf(orderedField.get(cardIndex).getMission().getPoints())));
                    break;
                case 'o':
                    printingRow.setLength(printingRow.length() - 1);
                    printingRow.append(cornerHorizontalRight[printIndex]
                            .replace("R", replacingString)
                            .replace("P", STR."\{orderedField.get(cardIndex).getMission().getPoints()}x\{((ObjectMission) orderedField.get(cardIndex).getMission()).getSimpleSeed()}"));
                    break;
                case 'p':
                    printingRow.setLength(printingRow.length() - 1);
                    printingRow.append(cornerHorizontalRight[printIndex]
                            .replace("R", replacingString)
                            .replace("P", STR."\{orderedField.get(cardIndex).getMission().getPoints()}x©"));
                    break;

            }
        } else {
            switch (orderedField.get(cardIndex).getMission().getRequirementsNumber()) { //
                case 3:
                    printingRow.setLength(printingRow.length() - 1);
                    printingRow.append(cornerHorizontalRight[printIndex]
                            .replace("R", replacingString)
                            .replace("M", orderedField.get(cardIndex).getMission().getRequirementsToString()));
                    break;
                case 4:
                case 5:
                    printingRow.setLength(printingRow.length() - 2);
                    printingRow.append(cornerHorizontalRight[printIndex]
                            .replace("R", replacingString)
                            .replace("M", orderedField.get(cardIndex).getMission().getRequirementsToString()));
                    break;
            }
        }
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