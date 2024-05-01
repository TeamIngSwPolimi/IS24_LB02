package client.view;


import org.jetbrains.annotations.NotNull;
import server.model.utils.card.Card;
import server.model.utils.card.GameCard;
import server.model.utils.card.TerrainCard;
import server.model.utils.mission.HardPositionMission;
import server.model.utils.mission.ObjectMission;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("SpellCheckingInspection")
public class CLIApplication implements View {
    /*
    ////// CARD
    // BACK GAMECARD
    ╔═══╤═════╤═══╗
    ║   │     │   ║
    ╟───┘     └───╢
    ║     m¦g     ║ // m = Mushroom && g = Gold
    ╟───┐     ┌───╢
    ║   │     │   ║
    ╚═══╧═════╧═══╝
    //// RESOURCE CARD
    ╔═══╤═════╤═══╗
    ║ W │     │ L ║
    ╟───┘     └───╢
    ║ x:0 m¦g y:1 ║ // m = Mushroom && g = Gold
    ╟───┐     ┌───╢
    ║ B │     │ M ║
    ╚═══╧═════╧═══╝

    //// GOLD CARD
    // Static Missions
    ╔═══╤═════╤═══╗
    ║ W │  5  │ L ║
    ╟───┘     └───╢
    ║ x:0 m¦g y:1 ║ // m = Mushroom && g = Gold
    ╟───┐     ┌───╢
    ║ B │MMMMM│ M ║
    ╚═══╧═════╧═══╝

    ╔═══╤═════╤═══╗
    ║ W │  3  │ L ║
    ╟───┘     └───╢
    ║ x:0 m¦g y:1 ║ // m = Mushroom && g = Gold
    ╟───┐     ┌───╢
    ║ B │ MMM │ M ║
    ╚═══╧═════╧═══╝

    // Simple Positional Missions
    ╔═══╤═════╤═══╗
    ║ W │ 2x© │ L ║
    ╟───┘     └───╢
    ║ x:0 m¦g y:1 ║ // m = Mushroom && g = Gold
    ╟───┐     ┌───╢
    ║ B │MM MM│ M ║
    ╚═══╧═════╧═══╝

    // Object Missions
    ╔═══╤═════╤═══╗
    ║ W │ 1xQ │ L ║
    ╟───┘     └───╢
    ║ x:0 m¦g y:1 ║ // m = Mushroom && g = Gold
    ╟───┐     ┌───╢
    ║ B │ BBL │ M ║
    ╚═══╧═════╧═══╝

    //// OBJECTIVE CARD
    // BACK OBJECTIVE
    ╔═════════════╗
    ║             ║
    ║  ◄   o   ►  ║ // o = Objective
    ║             ║
    ║             ║
    ║             ║
    ╚═════════════╝
    // Static Missions
    ╔═════════════╗
    ║      2      ║
    ║   ◄  o  ►   ║ // o = Objective
    ║             ║
    ║     MMM     ║
    ║             ║
    ╚═════════════╝
    // Hard Positional Missions
    ╔═════════════╗
    ║      3      ║
    ║   ◄  o  ►   ║ // o = Objective
    ║        M    ║
    ║      W      ║
    ║      W      ║
    ╚═════════════╝


    //// INTERSECTION TL
    ╔═══╤═════╤═══╗
    ║ W │ 1xQ │ L ║
    ╟───┘     └───╢
    ║ x:0 m¦g y:1 ║
    ╟───┐     ┌───╢═════╤═══╗
    ║ B │ BBL │ M ║ 1xQ │ L ║
    ╚═══╧═════╧═══╝     └───╢
              ║ x:1 m¦g y:0 ║
              ╟───┐     ┌───╢
              ║ B │ BBL │ M ║
              ╚═══╧═════╧═══╝

    // INTERSECTION TR
              ╔═══╤═════╤═══╗
              ║ W │ 1xQ │ L ║
              ╟───┘     └───╢
              ║ x:0 m¦g y:1 ║
    ╔═══╤═════╤═══╗     ┌───╢
    ║ W │ 1xQ │ L ║ BBL │ M ║
    ╟───┘     └───╢═════╧═══╝
    ║ x:0 m¦g y:1 ║
    ╟───┐     ┌───╢
    ║ B │ BBL │ M ║
    ╚═══╧═════╧═══╝

    // INTERSECTION BL
              ╔═══╤═════╤═══╗
              ║ W │ 1xQ │ L ║
              ╟───┘     └───╢
              ║ x:0 m¦g y:1 ║
    ╔═══╤═════╟───┐     ┌───╢
    ║ W │ 1xQ ║ B │ BBL │ M ║
    ╟───┘     ╚═══╧═════╧═══╝
    ║ x:0 m¦g y:1 ║
    ╟───┐     ┌───╢
    ║ B │ BBL │ M ║
    ╚═══╧═════╧═══╝

    // INTERSECTION BR
    ╔═══╤═════╤═══╗
    ║ W │ 1xQ │ L ║
    ╟───┘     └───╢
    ║ x:0 m¦g y:1 ║
    ╟───┐     ╔═══╤═════╤═══╗
    ║ B │ BBL ║ W │ 1xQ │ L ║
    ╚═══╧═════╟───┘     └───╢
              ║ x:1 m¦g y:0 ║
              ╟───┐     ┌───╢
              ║ B │ BBL │ M ║
              ╚═══╧═════╧═══╝
    */
    String[] cornerNotNullTL = {
            "╔═══╤══",
            "║ R │  ",
            "╟───┘  "};
    String[] cornerNullTL = {
            "╔══════",
            "║      ",
            "║      "};
    String[] cornerNotNullTR = {
            "═══╤═══╗",
            "P  │ R ║",
            "   └───╢"};
    String[] cornerNullTR = {
            "═══════╗",
            "P      ║",
            "       ║"};
    String[] cornerNotNullBL = {
            "╟───┐  ",
            "║ R │  ",
            "╚═══╧══"};
    String[] cornerNullBL = {
            "║      ",
            "║      ",
            "╚══════"};
    String[] cornerNotNullBR = {
            "   ┌───╢",
            "M  │ R ║",
            "═══╧═══╝"};
    String[] cornerNullBR = {
            "       ║",
            "M      ║",
            "═══════╝"};
    String[] objectiveCard = {
            "╔═════════════╗",
            "║      P      ║",
            "║   ◄  o  ►   ║",
            "║      T      ║",
            "║      M      ║",
            "║      B      ║",
            "╚═════════════╝"};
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
    String nullNoCard = "               ";

    // private static List<String> chatMessages = new ArrayList<>();
    public CLIApplication() {
    }


    private static final String STARTING_FILE = "src/main/resources/cli/starting_page.txt";
    private static final String LOBBY_2_FILE = "src/main/resources/cli/lobby2_page.txt";
    private static final String LOBBY_3_FILE = "src/main/resources/cli/lobby3_page.txt";
    private static final String LOBBY_4_FILE = "src/main/resources/cli/lobby4_page.txt";
    private static final String END_1_FILE = "src/main/resources/cli/end1_page.txt";
    private static final String END_2_FILE = "src/main/resources/cli/end2_page.txt";

    public static void launch() {
        String[] startingPage = getStartingFile();
        // printContent(startingPage);
        // PLAY + USERNAME

        //// IF "QUIT" anytime => player disconnects
        //// IF MASTER => QUIT/STOP will stop the game

        //// IF SAVE anytime => will create a JSON with the state of the game

        //// IF GUI anytime => will open the GUI and load the game as it is now

        ////// IF this is the first User => send lobby creator message

        ////// ELSE => LOBBY
        ////IF 2 players => ("src/main/resources/CLI/lobby2_page.txt")
        ////IF 3 players => ("src/main/resources/CLI/lobby3_page.txt")
        ////IF 4 players => ("src/main/resources/CLI/lobby4_page.txt")
    }

    public static void printContent(String @NotNull [] content) {
        for (String line : content)
            System.out.println(line);
    }

    public static void printContent(@NotNull ArrayList<StringBuilder> content) {
        for (StringBuilder line : content) {
            System.out.println(line.toString());
        }
    }

    public static String @NotNull [] getStartingFile() {
        List<String> content = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(CLIApplication.STARTING_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                content.add(line);
            }
        } catch (IOException e) {
            System.err.println(STR."Error reading the file: \{e.getMessage()}");
        }
        return content.toArray(new String[0]);
    }

    // Order Cards by position (From Top to Bottom and from Left to Right)
    public @NotNull ArrayList<GameCard> sortCardsField(ArrayList<GameCard> unorderedField) {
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
    public @NotNull ArrayList<StringBuilder> drawCodexNaturalis(ArrayList<GameCard> field) {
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
                    if (orderedField.get(cardIndex).getX() == placingIndex) {
                        toString(orderedField, orderedField.get(cardIndex).getTLCorner(), orderedField.get(cardIndex).getTRCorner(), printingRow, printIndex, cardIndex, cornerNullTL, cornerNotNullTL, intersectionTL, intersectionTR, cornerNullTR, cornerNotNullTR);
                    } else printingRow.append(nullNoCard);
                    row = orderedField.get(cardIndex).getY();
                    heightDifference = cardIndex - fieldIndex;
                }
                printingRow.append("\n");
                printingField.add(printingRow);
            }

            // Middle
            printingRow = new StringBuilder();
            for (int placingIndex = minX, cardIndex = fieldIndex; cardIndex <= maxX && orderedField.get(cardIndex).getY() != row; cardIndex++, placingIndex++) { // Check if <= needed or < better
                if (orderedField.get(cardIndex).getId().length() == 2)
                    printingField.add(new StringBuilder(STR."║ x:\{orderedField.get(cardIndex).getX()}  \{orderedField.get(cardIndex).getId().charAt(0)}  y:\{orderedField.get(cardIndex).getY()} ║"));
                else
                    printingField.add(new StringBuilder(STR."║ x:\{orderedField.get(cardIndex).getX()} \{orderedField.get(cardIndex).getId().charAt(0)}¦\{orderedField.get(cardIndex).getId().charAt(1)} y:\{orderedField.get(cardIndex).getY()} ║"));
                row = orderedField.get(cardIndex).getY();
                heightDifference = cardIndex - fieldIndex;
            }
            printingRow.append("\n");
            printingField.add(printingRow);

            // Bottom
            for (int printIndex = 0; printIndex < 3; printIndex++) {
                printingRow = new StringBuilder();
                for (int placingIndex = minX, cardIndex = fieldIndex; cardIndex <= maxX && orderedField.get(cardIndex).getY() != row; cardIndex++, placingIndex++) { // Check if <= needed or < better
                    if (orderedField.get(cardIndex).getX() == placingIndex) {
                        toString(orderedField, orderedField.get(cardIndex).getBLCorner(), orderedField.get(cardIndex).getBRCorner(), printingRow, printIndex, cardIndex, cornerNullBL, cornerNotNullBL, intersectionBL, intersectionBR, cornerNullBR, cornerNotNullBR);
                    } else printingRow.append(nullNoCard);
                }
                printingRow.append("\n");
                printingField.add(printingRow);
            }

            fieldIndex += heightDifference;
        }
        return printingField;
    }

    public void toString(@NotNull ArrayList<? extends Card> orderedField, String cornerLeft, String cornerRight, @NotNull StringBuilder printingRow, int printIndex, int cardIndex, String[] cornerHorizontalNullLeft, String[] cornerHorizontalNotNullLeft, String[] intersectionLeft, String[] intersectionRight, String[] cornerHorizontalNullRight, String[] cornerHorizontalNotNullRight) {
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
                if (((GameCard) orderedField.get(cardIndex)).getTLCorner().length() == 1) {
                    if (printIndex == 2) {
                        printingRow.append(cornerHorizontalNotNullLeft[printIndex].replace("R", ((GameCard) orderedField.get(cardIndex)).getTLCorner()));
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
                            case 't':
                                if (orderedField.get(cardIndex).getFlipped()) {
                                    String terrainString = (orderedField.get(cardIndex) instanceof TerrainCard) ? ((TerrainCard) orderedField.get(cardIndex)).getTerrainToString() : invisibleChar;
                                    if (terrainString.length() > 1)
                                        printingRow.setLength(printingRow.length() - 1);
                                    printingRow.append(String.valueOf(cornerHorizontalNullRight[printIndex]).replace("P", terrainString));
                                } else
                                    printingRow.append(String.valueOf(cornerHorizontalNullRight[printIndex])
                                            .replace("P", invisibleChar));
                                break;

                        }
                    } else {
                        switch (orderedField.get(cardIndex).getMission().getRequirementsNumber()) {
                            case 0:
                                printingRow.append(cornerHorizontalNullRight[printIndex]
                                        .replace("M", invisibleChar));
                                break;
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
    }

    public void toStringObjective(@NotNull ArrayList<Card> cards, @NotNull StringBuilder printingRow, int printIndex, int cardIndex) {
        String invisibleChar = "\u200E";
        switch (printIndex) {
            case 1:
                printingRow.append(objectiveCard[printIndex].replace("P", String.valueOf(cards.get(cardIndex).getMission().getPoints())));
                break;
            case 3:
                //             "║      T      ║",
                if (cards.get(cardIndex).getMissionId().charAt(0) == 'h') {
                    switch (((HardPositionMission) cards.get(cardIndex).getMission()).getXFirstRequirementPosition()) {
                        case 1:
                            printingRow.append(objectiveCard[printIndex].replace("T", STR." \{((HardPositionMission) cards.get(cardIndex).getMission()).getFirstRequirementType()}"));
                            break;
                        case 0:
                            printingRow.append(objectiveCard[printIndex].replace('T', ((HardPositionMission) cards.get(cardIndex).getMission()).getFirstRequirementType()));
                            break;
                        case -1:
                            printingRow.setLength(printingRow.length() - 1);
                            printingRow.append(objectiveCard[printIndex].replace("T", STR."\{((HardPositionMission) cards.get(cardIndex).getMission()).getFirstRequirementType()}  "));
                            break;
                    }
                } else
                    printingRow.append(objectiveCard[printIndex].replace("T", invisibleChar));
                break;
            case 4:
                //             "║      M      ║",
                if (cards.get(cardIndex).getMissionId().charAt(0) == 'h')
                    printingRow.append(objectiveCard[printIndex].replace('M', ((HardPositionMission) cards.get(cardIndex).getMission()).getMiddle()));
                else {
                    printingRow.setLength(printingRow.length() - 1);
                    printingRow.append(objectiveCard[printIndex].replace("M", cards.get(cardIndex).getMission().toString()));

                }
                break;
            case 5:
                //             "║      B      ║",
                if (cards.get(cardIndex).getMissionId().charAt(0) == 'h') {
                    switch (((HardPositionMission) cards.get(cardIndex).getMission()).getXSecondRequirementPosition()) {
                        case 1:
                            printingRow.append(objectiveCard[printIndex].replace("B", STR." \{((HardPositionMission) cards.get(cardIndex).getMission()).getSecondRequirementType()}"));
                            break;
                        case 0:
                            printingRow.append(objectiveCard[printIndex].replace('B', ((HardPositionMission) cards.get(cardIndex).getMission()).getSecondRequirementType()));
                            break;
                        case -1:
                            printingRow.setLength(printingRow.length() - 1);
                            printingRow.append(objectiveCard[printIndex].replace("B", STR."\{((HardPositionMission) cards.get(cardIndex).getMission()).getSecondRequirementType()}  "));
                            break;
                    }

                } else
                    printingRow.append(objectiveCard[printIndex].replace("B", invisibleChar));
                break;
            default:
                printingRow.append(objectiveCard[printIndex]);
                break;
        }
    }

    public void replacerMissionPoints(@NotNull ArrayList<? extends Card> orderedField, String cornerRight, StringBuilder printingRow, int printIndex, int cardIndex, String[] intersectionRight, String[] cornerHorizontalNotNullRight, String invisibleChar) {
        if (printIndex == 2) {
            replacerHelper(orderedField, cornerRight, printingRow, printIndex, cardIndex, cornerHorizontalNotNullRight, invisibleChar);
            return;
        }
        printingRow.append(intersectionRight[printIndex]);
    }

    public void replacerHelper(@NotNull ArrayList<? extends Card> orderedField, String replacingString, StringBuilder printingRow, int printIndex, int cardIndex, String @NotNull [] cornerHorizontalRight, String invisibleChar) {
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
                case 't':
                    if (orderedField.get(cardIndex).getFlipped()) {
                        String terrainString = (orderedField.get(cardIndex) instanceof TerrainCard) ? ((TerrainCard) orderedField.get(cardIndex)).getTerrainToString() : "";
                        if (terrainString.length() > 1)
                            printingRow.setLength(printingRow.length() - 1);
                        printingRow.append(String.valueOf(cornerHorizontalRight[printIndex])
                                .replace("R", replacingString)
                                .replace("P", terrainString));
                    } else
                        printingRow.append(String.valueOf(cornerHorizontalRight[printIndex])
                                .replace("R", replacingString)
                                .replace("P", invisibleChar));
                    break;

            }
        } else {
            switch (orderedField.get(cardIndex).getMission().getRequirementsNumber()) {
                case 0:
                    printingRow.append(cornerHorizontalRight[printIndex]
                            .replace("R", replacingString)
                            .replace("M", invisibleChar));
                    break;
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

    public @NotNull ArrayList<StringBuilder> drawDrawDecks(@NotNull ArrayList<GameCard> resourcesDeck, @NotNull ArrayList<GameCard> flippedResources, @NotNull ArrayList<GameCard> goldDeck, @NotNull ArrayList<GameCard> flippedGolds) {
        ArrayList<StringBuilder> drawDecks = new ArrayList<>(7);
        StringBuilder printingRow;
        ArrayList<GameCard> drawCardDecks = new ArrayList<>() {{
            add(resourcesDeck.getFirst());
            add(flippedResources.getFirst());
            add(flippedResources.getLast());
            add(goldDeck.getFirst());
            add(flippedGolds.getFirst());
            add(flippedGolds.getLast());
        }};
        //Top
        for (int printIndex = 0; printIndex < 3; printIndex++) {
            printingRow = new StringBuilder();
            for (int cardIndex = 0; cardIndex < 3; cardIndex++)
                toString(drawCardDecks, drawCardDecks.get(cardIndex).getTLCorner(), drawCardDecks.get(cardIndex).getTRCorner(), printingRow, printIndex, cardIndex, cornerNullTL, cornerNotNullTL, intersectionTL, intersectionTR, cornerNullTR, cornerNotNullTR);
            printingRow.append(nullNoCard);
            for (int cardIndex = 3; cardIndex < 7; cardIndex++)
                toString(drawCardDecks, drawCardDecks.get(cardIndex).getTLCorner(), drawCardDecks.get(cardIndex).getTRCorner(), printingRow, printIndex, cardIndex, cornerNullTL, cornerNotNullTL, intersectionTL, intersectionTR, cornerNullTR, cornerNotNullTR);

            printingRow.append("\n");
            drawDecks.add(printingRow);
        }

        // Middle
        printingRow = new StringBuilder();
        for (int cardIndex = 0; cardIndex < 3; cardIndex++)
            drawDecks.add(new StringBuilder(STR."║ x:  \{drawCardDecks.get(cardIndex).getId().charAt(0)}¦\{drawCardDecks.get(cardIndex).getId().charAt(1)} y:  ║"));
        printingRow.append(nullNoCard);
        for (int cardIndex = 3; cardIndex < 7; cardIndex++)
            drawDecks.add(new StringBuilder(STR."║ x:  \{drawCardDecks.get(cardIndex).getId().charAt(0)}¦\{drawCardDecks.get(cardIndex).getId().charAt(1)} y:  ║"));

        printingRow.append("\n");
        drawDecks.add(printingRow);

        // Bottom
        for (int printIndex = 0; printIndex < 3; printIndex++) {
            printingRow = new StringBuilder();
            for (int cardIndex = 0; cardIndex < 3; cardIndex++)
                toString(drawCardDecks, drawCardDecks.get(cardIndex).getBLCorner(), drawCardDecks.get(cardIndex).getBRCorner(), printingRow, printIndex, cardIndex, cornerNullBL, cornerNotNullBL, intersectionBL, intersectionBR, cornerNullBR, cornerNotNullBR);
            printingRow.append(nullNoCard);
            for (int cardIndex = 3; cardIndex < 7; cardIndex++)
                toString(drawCardDecks, drawCardDecks.get(cardIndex).getBLCorner(), drawCardDecks.get(cardIndex).getBRCorner(), printingRow, printIndex, cardIndex, cornerNullBL, cornerNotNullBL, intersectionBL, intersectionBR, cornerNullBR, cornerNotNullBR);

            printingRow.append("\n");
            drawDecks.add(printingRow);
        }
        return drawDecks;
    }

    public @NotNull ArrayList<StringBuilder> drawHandAndObjectives(GameCard @NotNull [] objectives, @NotNull ArrayList<GameCard> hand, GameCard secretObjective) {
        ArrayList<StringBuilder> handAndObjectives = new ArrayList<>(7);
        StringBuilder printingRow;
        ArrayList<Card> drawCardDecks = new ArrayList<>() {{
            add(objectives[0]);
            add(objectives[1]);
            add(hand.get(0));
            add(hand.get(1));
            add(hand.getLast());
            add(secretObjective);
        }};
        //Top
        for (int printIndex = 0; printIndex < 3; printIndex++) {
            printingRow = new StringBuilder();
            for (int cardIndex = 0; cardIndex < 2; cardIndex++)
                toStringObjective(drawCardDecks, printingRow, printIndex, cardIndex);
            for (int cardIndex = 2; cardIndex < 5; cardIndex++)
                toString(drawCardDecks, ((GameCard) drawCardDecks.get(cardIndex)).getTLCorner(), ((GameCard) drawCardDecks.get(cardIndex)).getTRCorner(), printingRow, printIndex, cardIndex, cornerNullTL, cornerNotNullTL, intersectionTL, intersectionTR, cornerNullTR, cornerNotNullTR);
            toStringObjective(drawCardDecks, printingRow, printIndex, 6);
            printingRow.append("\n");
            handAndObjectives.add(printingRow);
        }

        // Middle
        printingRow = new StringBuilder();
        for (int cardIndex = 0; cardIndex < 2; cardIndex++)
            toStringObjective(drawCardDecks, printingRow, 3, cardIndex);
        for (int cardIndex = 2; cardIndex < 5; cardIndex++)
            handAndObjectives.add(new StringBuilder(STR."║ x:  \{drawCardDecks.get(cardIndex).getId().charAt(0)}¦\{drawCardDecks.get(cardIndex).getId().charAt(1)} y:  ║"));
        toStringObjective(drawCardDecks, printingRow, 3, 6);

        printingRow.append("\n");
        handAndObjectives.add(printingRow);

        // Bottom
        for (int printIndex = 0; printIndex < 3; printIndex++) {
            printingRow = new StringBuilder();
            for (int cardIndex = 0; cardIndex < 2; cardIndex++)
                toStringObjective(drawCardDecks, printingRow, printIndex, cardIndex);
            for (int cardIndex = 2; cardIndex < 5; cardIndex++)
                toString(drawCardDecks, ((GameCard) drawCardDecks.get(cardIndex)).getBLCorner(), ((GameCard) drawCardDecks.get(cardIndex)).getBRCorner(), printingRow, printIndex, cardIndex, cornerNullBL, cornerNotNullBL, intersectionBL, intersectionBR, cornerNullBR, cornerNotNullBR);
            toStringObjective(drawCardDecks, printingRow, printIndex, 6);

            printingRow.append("\n");
            handAndObjectives.add(printingRow);
        }
        return handAndObjectives;
    }


    /**
     * Draws the statistics board.
     *
     * @param hands         The hands of the players.
     * @param resourcesList The list of resources for each player.
     * @param usernames     The usernames of the players.
     * @return The statistics board as a list of string builders.
     */
    public static @NotNull ArrayList<StringBuilder> drawStatisticsBoard(ArrayList<ArrayList<GameCard>> hands, ArrayList<int[]> resourcesList, @NotNull ArrayList<String> usernames) {
        ArrayList<StringBuilder> statistics = new ArrayList<>();

        // Find the maximum length among usernames for alignment
        int maxUsernameLength = 0;
        for (String username : usernames) {
            maxUsernameLength = Math.max(maxUsernameLength, username.length());
        }

        // Add aligned usernames
        StringBuilder headerRow = new StringBuilder();
        for (String username : usernames) {
            headerRow.append(String.format(STR."%-\{maxUsernameLength + 2}s", username));
        }
        statistics.add(headerRow);

        // Add aligned resource statistics
        String[] resourceNames = {"M", "L", "W", "B", "Q", "P", "I"};
        for (String resourceName : resourceNames) {
            StringBuilder row = new StringBuilder();
            for (int playerIndex = 0; playerIndex < hands.size(); playerIndex++) {
                int[] resources = resourcesList.get(playerIndex);
                row.append(String.format("%-3s", STR."\{resourceName}: \{resources[getIndexFromResourceName(resourceName)]}"));
            }
            statistics.add(row);
        }

        // Add aligned player hands
        for (ArrayList<GameCard> hand : hands) {
            StringBuilder handRow = new StringBuilder();
            for (GameCard card : hand) {
                handRow.append(card.getId()).append(" ");
            }
            statistics.add(handRow);
        }

        return statistics;
    }

    /**
     * Gets the index of the resource from the resource name.
     *
     * @param resourceName The name of the resource.
     * @return The index of the resource.
     */
    private static int getIndexFromResourceName(@NotNull String resourceName) {
        return switch (resourceName) {
            case "M" -> 0;
            case "L" -> 1;
            case "W" -> 2;
            case "B" -> 3;
            case "Q" -> 4;
            case "P" -> 5;
            case "I" -> 6;
            default -> -1;
        };
    }

    public static ArrayList<StringBuilder> lobby(int numPlayers, ArrayList<String> usernames) {
        ArrayList<StringBuilder> lobbyContent = new ArrayList<>();

        // Choose lobby file based on number of players
        String lobbyFile;
        switch (numPlayers) {
            case 2:
                lobbyFile = LOBBY_2_FILE;
                break;
            case 3:
                lobbyFile = LOBBY_3_FILE;
                break;
            case 4:
                lobbyFile = LOBBY_4_FILE;
                break;
            default:
                // Handle invalid number of players
                System.err.println("Invalid number of players!");
                return lobbyContent;
        }

        // Read content from lobby file
        try (BufferedReader br = new BufferedReader(new FileReader(lobbyFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                lobbyContent.add(new StringBuilder(line));
            }
        } catch (IOException e) {
            System.err.println(STR."Error reading lobby file: \{e.getMessage()}");
        }

        // Replace usernames in lobby content
        for (int i = 0; i < usernames.size(); i++) {
            replaceUsernamePlaceholder(lobbyContent, STR."Username \{i + 1}", usernames.get(i));
        }

        return lobbyContent;
    }

    private static void replaceUsernamePlaceholder(@NotNull ArrayList<StringBuilder> content, String placeholder, String username) {
        for (StringBuilder line : content) {
            int index = line.indexOf(placeholder);
            if (index != -1) {
                line.replace(index, index + placeholder.length(), username);
            }
        }
    }

    // Method to update lobby file with current usernames
    public static void updateLobbyFile(int numPlayers, ArrayList<String> usernames) {
        ArrayList<StringBuilder> lobbyContent = lobby(numPlayers, usernames);
        String lobbyFile;
        switch (numPlayers) {
            case 2:
                lobbyFile = LOBBY_2_FILE;
                break;
            case 3:
                lobbyFile = LOBBY_3_FILE;
                break;
            case 4:
                lobbyFile = LOBBY_4_FILE;
                break;
            default:
                // Handle invalid number of players
                System.err.println("Invalid number of players!");
                return;
        }

        // Write content back to lobby file
        try (PrintWriter writer = new PrintWriter(new FileWriter(lobbyFile))) {
            for (StringBuilder line : lobbyContent) {
                writer.println(line.toString());
            }
        } catch (IOException e) {
            System.err.println(STR."Error updating lobby file: \{e.getMessage()}");
        }
    }

    // end page
    public static @NotNull ArrayList<StringBuilder> end(int numPlayers, ArrayList<String> usernames, ArrayList<Integer> points) {
        ArrayList<StringBuilder> endContent = new ArrayList<>();

        // Read and print content of first end file
        readAndPrintFileContent(END_1_FILE, endContent);
        endContent.add(new StringBuilder());

        // Calculate maximum width available for player information
        int maxWidth = 115; // Max width as per your requirement
        int maxUsernameWidth = 12; // Max width for usernames
        int maxScoreWidth = 2; // Max width for scores

        // Print player names and points
        for (int i = 0; i < numPlayers; i++) {
            String username = usernames.get(i);
            int score = points.get(i);

            // Calculate the actual width needed for username and score
            int usernameWidth = Math.min(username.length(), maxUsernameWidth);
            int scoreWidth = Math.min(String.valueOf(score).length(), maxScoreWidth);
            int totalWidth = usernameWidth + scoreWidth + 2; // 2 for ": "

            // Calculate padding for username and score
            int usernamePadding = Math.max((maxUsernameWidth - usernameWidth) / 2, 0);
            int scorePadding = Math.max(maxScoreWidth - scoreWidth, 0);
            int totalPadding = (maxWidth - totalWidth) / 2; // Calculate total padding for alignment

            // Construct formatted player info string
            StringBuilder playerInfo = new StringBuilder();
            playerInfo.append(" ".repeat(totalPadding));
            playerInfo.append(" ".repeat(usernamePadding));
            playerInfo.append(username.substring(0, usernameWidth)); // Ensure max width for username
            playerInfo.append(" : ");
            playerInfo.append(" ".repeat(scorePadding));
            playerInfo.append(score);

            // Add the formatted player info to the list
            endContent.add(playerInfo);
        }

        // Read and print content of second end file
        readAndPrintFileContent(END_2_FILE, endContent);

        return endContent;
    }


    private static void readAndPrintFileContent(String fileName, ArrayList<StringBuilder> content) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                content.add(new StringBuilder(line));
            }
        } catch (IOException e) {
            System.err.println(STR."Error reading file: \{fileName}, \{e.getMessage()}");
        }
    }

    // Method to center a string within a specified width
    private static @NotNull String centerString(@NotNull String text, int width) {
        if (text.length() >= width) {
            return text;
        }
        int padding = (width - text.length()) / 2;
        StringBuilder paddedText = new StringBuilder();
        paddedText.append(" ".repeat(padding));
        paddedText.append(text);
        paddedText.append(" ".repeat(padding));
        if (paddedText.length() < width) {
            paddedText.append(" ");
        }
        return paddedText.toString();
    }
}