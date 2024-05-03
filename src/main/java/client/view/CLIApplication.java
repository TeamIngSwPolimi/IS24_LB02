package client.view;


import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import server.model.CodexNaturalis;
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
    ╔═══╤═══════╤═══╗
    ║   │       │   ║
    ╟───┘       └───╢
    ║      m¦g      ║ // m = Mushroom && g = Gold
    ╟───┐       ┌───╢
    ║   │       │   ║
    ╚═══╧═══════╧═══╝
    //// RESOURCE CARD
    ╔═══╤═══════╤═══╗
    ║ W │       │ L ║
    ╟───┘       └───╢
    ║ x: 0 m¦g y: 1 ║ // m = Mushroom && g = Gold
    ╟───┐       ┌───╢
    ║ B │       │ M ║
    ╚═══╧═══════╧═══╝

    //// GOLD CARD
    // Static Missions
    ╔═══╤═══════╤═══╗
    ║ W │   5   │ L ║
    ╟───┘       └───╢
    ║ x: 0 m¦g y: 1 ║ // m = Mushroom && g = Gold
    ╟───┐       ┌───╢
    ║ B │ MMMMM │ M ║
    ╚═══╧═══════╧═══╝

    ╔═══╤═══════╤═══╗
    ║ W │   3   │ L ║
    ╟───┘       └───╢
    ║ x: 0 m¦g y: 1 ║ // m = Mushroom && g = Gold
    ╟───┐       ┌───╢
    ║ B │  MMM  │ M ║
    ╚═══╧═══════╧═══╝

    // Simple Positional Missions
    ╔═══╤═══════╤═══╗
    ║ W │  2x©  │ L ║
    ╟───┘       └───╢
    ║ x: 0 m¦g y: 1 ║ // m = Mushroom && g = Gold
    ╟───┐       ┌───╢
    ║ B │ MM MM │ M ║
    ╚═══╧═══════╧═══╝

    // Object Missions
    ╔═══╤═══════╤═══╗
    ║ W │  1xQ  │ L ║
    ╟───┘       └───╢
    ║ x: 0 m¦g y: 1 ║ // m = Mushroom && g = Gold
    ╟───┐       ┌───╢
    ║ B │  BBL  │ M ║
    ╚═══╧═══════╧═══╝

    //// OBJECTIVE CARD
    // BACK OBJECTIVE
    ╔═══════════════╗
    ║               ║
    ║   ◄   o   ►   ║ // o = Objective
    ║               ║
    ║               ║
    ║               ║
    ╚═══════════════╝
    // Static Missions
    ╔═══════════════╗
    ║       2       ║
    ║    ◄  o  ►    ║ // o = Objective
    ║               ║
    ║      MMM      ║
    ║               ║
    ╚═══════════════╝
    // Hard Positional Missions
    ╔═══════════════╗
    ║       3       ║
    ║    ◄  o  ►    ║ // o = Objective
    ║         M     ║
    ║       W       ║
    ║       W       ║
    ╚═══════════════╝


    //// INTERSECTION TL
    ╔═══╤═══════╤═══╗
    ║ W │  1xQ  │ L ║
    ╟───┘       └───╢
    ║ x: 0 m¦g y: 1 ║
    ╟───┐       ┌───╢═══════╤═══╗
    ║ B │  BBL  │ M ║  1xQ  │ L ║
    ╚═══╧═══════╧═══╝       └───╢
                ║ x: 1 m¦g y: 0 ║
                ╟───┐       ┌───╢
                ║ B │  BBL  │ M ║
                ╚═══╧═══════╧═══╝

// INTERSECTION TR
                ╔═══╤═══════╤═══╗
                ║ W │  1xQ  │ L ║
                ╟───┘       └───╢
                ║ x: 0 m¦g y: 1 ║
    ╔═══╤═══════╟───┐       ┌───╢
    ║ W │  1xQ  ║ B │  BBL  │ M ║
    ╟───┘       ╚═══╧═══════╧═══╝
    ║ x: 0 m¦g y: 1 ║
    ╟───┐       ┌───╢
    ║ B │  BBL  │ M ║
    ╚═══╧═══════╧═══╝

    // INTERSECTION BL
                ╔═══╤═══════╤═══╗
                ║ W │  1xQ  │ L ║
                ╟───┘       └───╢
                ║ x: 0 m¦g y: 1 ║
    ╔═══╤═══════╤═══╗       ┌───╢
    ║ W │  1xQ  │ L ║  BBL  │ M ║
    ╟───┘       └───╢═══════╧═══╝
    ║ x: 0 m¦g y: 1 ║
    ╟───┐       ┌───╢
    ║ B │  BBL  │ M ║
    ╚═══╧═══════╧═══╝

    // INTERSECTION BR
    ╔═══╤═══════╤═══╗
    ║ W │  1xQ  │ L ║
    ╟───┘       └───╢
    ║ x: 0 m¦g y: 1 ║
    ╟───┐       ╔═══╤═══════╤═══╗
    ║ B │  BBL  ║ W │  1xQ  │ L ║
    ╚═══╧═══════╟───┘       └───╢
                ║ x: 1 m¦g y: 0 ║
                ╟───┐       ┌───╢
                ║ B │  BBL  │ M ║
                ╚═══╧═══════╧═══╝
    */
    String[] cornerNotNullTL = {
            "╔═══╤═══",
            "║ R │   ",
            "╟───┘   "};
    String[] cornerNullTL = {
            "╔═══════",
            "║       ",
            "║       "};
    String[] cornerNotNullTR = {
            "════╤═══╗",
            "S   │ R ║",
            "    └───╢"};
    String[] cornerNullTR = {
            "════════╗",
            "S       ║",
            "        ║"};
    String[] cornerNotNullBL = {
            "╟───┐   ",
            "║ R │   ",
            "╚═══╧═══"};
    String[] cornerNullBL = {
            "║       ",
            "║       ",
            "╚═══════"};
    String[] cornerNotNullBR = {
            "    ┌───╢",
            "G   │ R ║",
            "════╧═══╝"};
    String[] cornerNullBR = {
            "        ║",
            "G       ║",
            "════════╝"};
    String[] objectiveCard = {
            "╔═══════════════╗",
            "║       S       ║",
            "║    ◄  o  ►    ║",
            "║       T       ║",
            "║       G       ║",
            "║       U       ║",
            "╚═══════════════╝"};
    String[] intersectionBL = {
            "═══",
            "   ",
            "   "};
    String[] intersectionBR = {
            "════",
            "S   ",
            "    "};
    String[] intersectionTL = {
            "   ",
            "   ",
            "═══"};
    String[] intersectionTR = {
            "     ", // FIX WHERE UTILIZED
            "G   ",
            "════"};
    String nullNoCard = "                 ";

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
        printContent(startingPage);
        // PLAY + USERNAME

        //// IF "QUIT" anytime => player disconnects
        //// IF MASTER => QUIT/STOP will stop the game

        //// IF SAVE anytime => will create a JSON with the state of the game

        //// IF GUI anytime => will open the GUI and load the game as it is now

        ////// IF this is the first User => send lobby creator message

        ////// ELSE => LOBBY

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
    public @NotNull ArrayList<StringBuilder> drawCodexNaturalis(@NotNull CodexNaturalis codex) {
        ArrayList<GameCard> orderedField = sortCardsField(codex.getField());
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
        for (int fieldIndex = 0; fieldIndex < codex.getField().size(); fieldIndex++) {
            //Top
            for (int printIndex = 0; printIndex < 3; printIndex++) {
                printingRow = new StringBuilder();

                for (int placingIndex = minX, cardIndex = fieldIndex; placingIndex <= maxX; placingIndex++) {
                    if (orderedField.get(cardIndex).getX() == placingIndex) {
                        toString(orderedField, orderedField.get(cardIndex).getTLCorner(), orderedField.get(cardIndex).getTRCorner(), printingRow, printIndex, cardIndex, cornerNullTL, cornerNotNullTL, cornerNullTR, cornerNotNullTR);
                        cardIndex++;
                    } else if (codex.searchCardWithPosition(GameCard.updatePosition(STR."#\{placingIndex}|\{orderedField.get(cardIndex).getY()}", 0, 1)) != null) {
                        // CASE IF a CARD is right above

                        if (printingRow.length() >= 5 && printingRow.charAt(printingRow.length() - 1) == ' ') {
                            switch (codex.searchCardWithPosition(GameCard.updatePosition(STR."#\{placingIndex}|\{orderedField.get(cardIndex).getY()}", 0, 1)) .getBLCorner()) {
                                case "N":
                                    printingRow.append(cornerNullBL[printIndex]);
                                    break;
                                case "V":
                                    if (printIndex == 1) {
                                        printingRow.append(cornerNotNullBL[printIndex].replace("R", " "));
                                        break;
                                    }
                                    printingRow.append(cornerNotNullBL[printIndex]);
                                    break;
                                default:
                                    if (orderedField.get(cardIndex).getTLCorner().length() == 1) {
                                        if (printIndex == 1) {
                                            printingRow.append(cornerNotNullBL[printIndex].replace("R", codex.searchCardWithPosition(GameCard.updatePosition(STR."#\{placingIndex}|\{orderedField.get(cardIndex).getY()}", 0, 1)) .getBLCorner()));
                                            break;
                                        }
                                        printingRow.append(cornerNotNullBL[printIndex]);
                                    }
                                    break;
                            }
                        }
                        else printingRow.append(intersectionTL[printIndex]);

                        if(codex.searchCardWithPosition(STR."#\{orderedField.get(cardIndex).getX()}|\{orderedField.get(cardIndex).getY()}") == null) {
                            switch (codex.searchCardWithPosition(GameCard.updatePosition(STR."#\{placingIndex}|\{orderedField.get(cardIndex).getY()}", 0, 1)).getBRCorner()) {
                                case "N":
                                    if (printIndex == 1) {
                                        if (cornerNullBR[printIndex].charAt(0) == 'S') {
                                            switch (orderedField.get(cardIndex).getMissionId().charAt(0)) {
                                                case 's':
                                                    if (orderedField.get(cardIndex).getId().charAt(0) == 't') {
                                                        if (orderedField.get(cardIndex).getFlipped()) {
                                                            System.out.println("?");
                                                            String terrainString = (orderedField.get(cardIndex) instanceof TerrainCard) ? ((TerrainCard) orderedField.get(cardIndex)).getTerrainToString() : " ";
                                                            if (terrainString.length() == 1)
                                                                printingRow.append(String.valueOf(cornerNullBR[printIndex]).replace("S", terrainString));
                                                            else if (terrainString.length() == 2 || terrainString.length() == 3) {
                                                                printingRow.setLength(printingRow.length() - 1);
                                                                printingRow.append(String.valueOf(cornerNullBR[printIndex]).replace("S ", terrainString));
                                                            }
                                                        } else
                                                            printingRow.append(String.valueOf(cornerNullBR[printIndex])
                                                                    .replace("S", " "));
                                                    } else
                                                        printingRow.append(cornerNullBR[printIndex]
                                                                .replace("S", orderedField.get(cardIndex).getMission().getPoints() == 0 ? " " : String.valueOf(orderedField.get(cardIndex).getMission().getPoints())));
                                                    break;
                                                case 'o':
                                                    printingRow.setLength(printingRow.length() - 1);
                                                    printingRow.append(cornerNullBR[printIndex]
                                                            .replace("S ", STR."\{orderedField.get(cardIndex).getMission().getPoints()}x\{((ObjectMission) orderedField.get(cardIndex).getMission()).getSimpleSeed()}"));
                                                    break;
                                                case 'p':
                                                    printingRow.setLength(printingRow.length() - 1);
                                                    printingRow.append(cornerNullBR[printIndex]
                                                            .replace("S ", STR."\{orderedField.get(cardIndex).getMission().getPoints()}x©"));
                                                    break;
                                            }
                                        } else {
                                            switch (orderedField.get(cardIndex).getMission().getRequirementsNumber()) {
                                                case 0:
                                                    printingRow.append(cornerNullBR[printIndex]
                                                            .replace("G", " "));
                                                    break;
                                                case 3:
                                                    printingRow.setLength(printingRow.length() - 1);
                                                    printingRow.append(cornerNullBR[printIndex]
                                                            .replace("G ", orderedField.get(cardIndex).getMission().getRequirementsToString()));
                                                    break;
                                                case 4:
                                                case 5:
                                                    printingRow.setLength(printingRow.length() - 2);
                                                    printingRow.append(cornerNullBR[printIndex]
                                                            .replace("G  ", orderedField.get(cardIndex).getMission().getRequirementsToString()));
                                                    break;
                                            }

                                        }
                                        break;
                                    }
                                    printingRow.append(cornerNullBR[printIndex]);
                                    break;
                                case "V":
                                    if (printIndex == 1) {
                                        replacerHelper(orderedField, " ", printingRow, printIndex, cardIndex, cornerNotNullBR);
                                        break;
                                    }
                                    printingRow.append(cornerNotNullBR[printIndex]);
                                    break;
                                default:
                                    replacerMissionPoints(orderedField, codex.searchCardWithPosition(GameCard.updatePosition(STR."#\{placingIndex}|\{orderedField.get(cardIndex).getY()}", 0, 1)).getBRCorner(), printingRow, printIndex, cardIndex, cornerNotNullBR);

                                    break;
                            }
                        }else {
                            switch (orderedField.get(cardIndex).getMission().getRequirementsNumber()) {
                                case 0:
                                    printingRow.append(intersectionTR[printIndex]
                                            .replace("G", " "));
                                    break;
                                case 3:
                                    printingRow.setLength(printingRow.length() - 1);
                                    printingRow.append(intersectionTR[printIndex]
                                            .replace("G ", orderedField.get(cardIndex).getMission().getRequirementsToString()));
                                    break;
                                case 4:
                                case 5:
                                    printingRow.setLength(printingRow.length() - 2);
                                    printingRow.append(intersectionTR[printIndex]
                                            .replace("G  ", orderedField.get(cardIndex).getMission().getRequirementsToString()));
                                    break;
                            }
                        } // MODIFY


                        //cardIndex++; // ?
                    } else printingRow.append(nullNoCard);
                    heightDifference = cardIndex - fieldIndex;
                }
                printingField.add(printingRow);
            }

            // Middle 1
            printingRow = new StringBuilder();
            for (int placingIndex = minX, cardIndex = fieldIndex; placingIndex <= maxX; placingIndex++) {
                if (orderedField.get(cardIndex).getX() == placingIndex) {
                    if (printingRow.length() >= 8 && printingRow.substring(printingRow.length() - 8).equals("        "))
                        printingRow.setLength(printingRow.length() - 10);
                    String sb = middleHelper(orderedField, cardIndex);
                    printingRow.append(sb);
                    cardIndex++;
                } else printingRow.append(nullNoCard);
                heightDifference = cardIndex - fieldIndex;
            }
            printingField.add(printingRow);

            // Bottom
            for (int printIndex = 0; printIndex < 3; printIndex++) {
                printingRow = new StringBuilder();
                for (int placingIndex = minX, cardIndex = fieldIndex; placingIndex <= maxX; placingIndex++) {
                    if (orderedField.get(cardIndex).getX() == placingIndex) {
                        toString(orderedField, orderedField.get(cardIndex).getBLCorner(), orderedField.get(cardIndex).getBRCorner(), printingRow, printIndex, cardIndex, cornerNullBL, cornerNotNullBL, cornerNullBR, cornerNotNullBR);
                        cardIndex++;
                    } else if (codex.searchCardWithPosition(GameCard.updatePosition(STR."#\{placingIndex}|\{orderedField.get(cardIndex).getY()}", 0, -1)) != null) {
                        // CASE IF a CARD is right under


                        if (printingRow.length() >= 5 && printingRow.charAt(printingRow.length() - 1) == ' ') {
                            switch (codex.searchCardWithPosition(GameCard.updatePosition(STR."#\{placingIndex}|\{orderedField.get(cardIndex).getY()}", 0, 1)).getTLCorner()) {
                                case "N":
                                    printingRow.append(cornerNullBL[printIndex]);
                                    break;
                                case "V":
                                    if (printIndex == 1) {
                                        printingRow.append(cornerNotNullBL[printIndex].replace("R", " "));
                                        break;
                                    }
                                    printingRow.append(cornerNotNullBL[printIndex]);
                                    break;
                                default:
                                    if (orderedField.get(cardIndex).getTLCorner().length() == 1) {
                                        if (printIndex == 1) {
                                            printingRow.append(cornerNotNullBL[printIndex].replace("R", codex.searchCardWithPosition(GameCard.updatePosition(STR."#\{placingIndex}|\{orderedField.get(cardIndex).getY()}", 0, 1)).getTLCorner()));
                                            break;
                                        }
                                        printingRow.append(cornerNotNullBL[printIndex]);
                                    }
                                    break;
                            }
                        } else printingRow.append(intersectionBL[printIndex]);

                        // if card on the right is not null
                        if (codex.searchCardWithPosition(STR."#\{orderedField.get(cardIndex).getX()}|\{orderedField.get(cardIndex).getY()}") == null) {

                        switch (codex.searchCardWithPosition(GameCard.updatePosition(STR."#\{placingIndex}|\{orderedField.get(cardIndex).getY()}", 0, 1)).getTRCorner()) {
                            case "N":
                                if (printIndex == 1) {
                                    if (cornerNullTR[printIndex].charAt(0) == 'S') {
                                        switch (orderedField.get(cardIndex).getMissionId().charAt(0)) {
                                            case 's':
                                                if (orderedField.get(cardIndex).getId().charAt(0) == 't') {
                                                    if (orderedField.get(cardIndex).getFlipped()) {
                                                        System.out.println("?");
                                                        String terrainString = (orderedField.get(cardIndex) instanceof TerrainCard) ? ((TerrainCard) orderedField.get(cardIndex)).getTerrainToString() : " ";
                                                        if (terrainString.length() == 1)
                                                            printingRow.append(String.valueOf(cornerNullTR[printIndex]).replace("S", terrainString));
                                                        else if (terrainString.length() == 2 || terrainString.length() == 3) {
                                                            printingRow.setLength(printingRow.length() - 1);
                                                            printingRow.append(String.valueOf(cornerNullTR[printIndex]).replace("S ", terrainString));
                                                        }
                                                    } else
                                                        printingRow.append(String.valueOf(cornerNullTR[printIndex])
                                                                .replace("S", " "));
                                                } else
                                                    printingRow.append(cornerNullTR[printIndex]
                                                            .replace("S", orderedField.get(cardIndex).getMission().getPoints() == 0 ? " " : String.valueOf(orderedField.get(cardIndex).getMission().getPoints())));
                                                break;
                                            case 'o':
                                                printingRow.setLength(printingRow.length() - 1);
                                                printingRow.append(cornerNullTR[printIndex]
                                                        .replace("S ", STR."\{orderedField.get(cardIndex).getMission().getPoints()}x\{((ObjectMission) orderedField.get(cardIndex).getMission()).getSimpleSeed()}"));
                                                break;
                                            case 'p':
                                                printingRow.setLength(printingRow.length() - 1);
                                                printingRow.append(cornerNullTR[printIndex]
                                                        .replace("S ", STR."\{orderedField.get(cardIndex).getMission().getPoints()}x©"));
                                                break;
                                        }
                                    } else {
                                        switch (orderedField.get(cardIndex).getMission().getRequirementsNumber()) {
                                            case 0:
                                                printingRow.append(cornerNullTR[printIndex]
                                                        .replace("G", " "));
                                                break;
                                            case 3:
                                                printingRow.setLength(printingRow.length() - 1);
                                                printingRow.append(cornerNullTR[printIndex]
                                                        .replace("G ", orderedField.get(cardIndex).getMission().getRequirementsToString()));
                                                break;
                                            case 4:
                                            case 5:
                                                printingRow.setLength(printingRow.length() - 2);
                                                printingRow.append(cornerNullTR[printIndex]
                                                        .replace("G  ", orderedField.get(cardIndex).getMission().getRequirementsToString()));
                                                break;
                                        }

                                    }
                                    break;
                                }
                                printingRow.append(cornerNullTR[printIndex]);
                                break;
                            case "V":
                                if (printIndex == 1) {
                                    replacerHelper(orderedField, " ", printingRow, printIndex, cardIndex, cornerNotNullTR);
                                    break;
                                }
                                printingRow.append(cornerNotNullTR[printIndex]);
                                break;
                            default:
                                replacerMissionPoints(orderedField, codex.searchCardWithPosition(GameCard.updatePosition(STR."#\{placingIndex}|\{orderedField.get(cardIndex).getY()}", 0, 1)).getBRCorner(), printingRow, printIndex, cardIndex, cornerNotNullBR);

                                break;
                        }
                    }   else {
                            switch (orderedField.get(cardIndex).getMissionId().charAt(0)) {
                                case 's':
                                    if (orderedField.get(cardIndex).getId().charAt(0) == 't') {
                                        if (orderedField.get(cardIndex).getFlipped()) {
                                            System.out.println("?");
                                            String terrainString = (orderedField.get(cardIndex) instanceof TerrainCard) ? ((TerrainCard) orderedField.get(cardIndex)).getTerrainToString() : " ";
                                            if (terrainString.length() == 1)
                                                printingRow.append(String.valueOf(intersectionBR[printIndex]).replace("S", terrainString));
                                            else if (terrainString.length() == 2 || terrainString.length() == 3) {
                                                printingRow.setLength(printingRow.length() - 1);
                                                printingRow.append(String.valueOf(intersectionBR[printIndex]).replace("S ", terrainString));
                                            }
                                        } else
                                            printingRow.append(String.valueOf(intersectionBR[printIndex])
                                                    .replace("S", " "));
                                    } else
                                        printingRow.append(intersectionBR[printIndex]
                                                .replace("S", orderedField.get(cardIndex).getMission().getPoints() == 0 ? " " : String.valueOf(orderedField.get(cardIndex).getMission().getPoints())));
                                    break;
                                case 'o':
                                    printingRow.setLength(printingRow.length() - 1);
                                    printingRow.append(intersectionBR[printIndex]
                                            .replace("S ", STR."\{orderedField.get(cardIndex).getMission().getPoints()}x\{((ObjectMission) orderedField.get(cardIndex).getMission()).getSimpleSeed()}"));
                                    break;
                                case 'p':
                                    printingRow.setLength(printingRow.length() - 1);
                                    printingRow.append(intersectionBR[printIndex]
                                            .replace("S ", STR."\{orderedField.get(cardIndex).getMission().getPoints()}x©"));
                                    break;
                            }
                        }
                    } else printingRow.append(nullNoCard);
                }
                printingField.add(printingRow);
            }

            fieldIndex += heightDifference;
            if(fieldIndex == orderedField.size()) break;
            // Middle 2

            printingRow = new StringBuilder();
            for (int placingIndex = minX, cardIndex = fieldIndex; placingIndex <= maxX; placingIndex++) {
                if (orderedField.get(cardIndex).getX() == placingIndex) {
                    if (printingRow.length() >= 8 && printingRow.substring(printingRow.length() - 8).trim().isEmpty())
                        printingRow.setLength(printingRow.length() - 5);

                    String sb = middleHelper(orderedField, cardIndex);
                    printingRow.append(sb);
                    cardIndex++;
                } else printingRow.append(nullNoCard);
             }
            printingField.add(printingRow);
        }
        return printingField;
    }

    @NotNull
    private static String middleHelper(@NotNull ArrayList<GameCard> orderedField, int cardIndex) {
        String middleString;
        if (orderedField.get(cardIndex).getId().length() == 2)
            middleString = STR."║ \{orderedField.get(cardIndex).getX() < 0 ? "x:" : "x: "}\{orderedField.get(cardIndex).getX()} ⌠\{orderedField.get(cardIndex).getId().charAt(0)}⌡ y:\{orderedField.get(cardIndex).getY() < 0 ? "" : " "}\{orderedField.get(cardIndex).getY()} ║";
        else
            middleString = STR."║ \{orderedField.get(cardIndex).getX() < 0 ? "x:" : "x: "}\{orderedField.get(cardIndex).getX()} \{orderedField.get(cardIndex).getId().charAt(0)}¦\{orderedField.get(cardIndex).getId().charAt(1)}\{orderedField.get(cardIndex).getY() < 0 ? " y:" : " y: "}\{orderedField.get(cardIndex).getY()} ║";
        return middleString;
    }

    public void toString(@NotNull ArrayList<? extends Card> orderedField, String cornerLeft, String cornerRight, @NotNull StringBuilder printingRow, int printIndex, int cardIndex, String[] cornerNullLeft, String[] cornerNotNullLeft, String[] cornerNullRight, String[] cornerNotNullRight) {
        if (printingRow.length() >= 8 && printingRow.substring(printingRow.length() - 8).equals("        "))
            printingRow.setLength(printingRow.length() - 10);
        // LEFT CORNER
        switch (cornerLeft) {
            case "N":
                printingRow.append(cornerNullLeft[printIndex]);
                break;
            case "V":
                if (printIndex == 1) {
                    printingRow.append(cornerNotNullLeft[printIndex].replace("R", " "));
                    break;
                }
                printingRow.append(cornerNotNullLeft[printIndex]);
                break;
            default:
                if (((GameCard) orderedField.get(cardIndex)).getTLCorner().length() == 1) {
                    if (printIndex == 1) {
                        printingRow.append(cornerNotNullLeft[printIndex].replace("R", cornerLeft));
                        break;
                    }
                    printingRow.append(cornerNotNullLeft[printIndex]);
                }
                break;
        }
        // RIGHT CORNER
        switch (cornerRight) {
            case "N":
                if (printIndex == 1) {
                    if (cornerNullRight[printIndex].charAt(0) == 'S') {
                        switch (orderedField.get(cardIndex).getMissionId().charAt(0)) {
                            case 's':
                                if (orderedField.get(cardIndex).getId().charAt(0) == 't') {
                                    if (orderedField.get(cardIndex).getFlipped()) {
                                        System.out.println("?");
                                        String terrainString = (orderedField.get(cardIndex) instanceof TerrainCard) ? ((TerrainCard) orderedField.get(cardIndex)).getTerrainToString() : " ";
                                        if (terrainString.length() == 1)
                                            printingRow.append(String.valueOf(cornerNullRight[printIndex]).replace("S", terrainString));
                                        else if (terrainString.length() == 2 || terrainString.length() == 3) {
                                            printingRow.setLength(printingRow.length() - 1);
                                            printingRow.append(String.valueOf(cornerNullRight[printIndex]).replace("S ", terrainString));
                                        }
                                    } else
                                        printingRow.append(String.valueOf(cornerNullRight[printIndex])
                                                .replace("S", " "));
                                } else
                                    printingRow.append(cornerNullRight[printIndex]
                                            .replace("S", orderedField.get(cardIndex).getMission().getPoints() == 0 ? " " : String.valueOf(orderedField.get(cardIndex).getMission().getPoints())));
                                break;
                            case 'o':
                                printingRow.setLength(printingRow.length() - 1);
                                printingRow.append(cornerNullRight[printIndex]
                                        .replace("S ", STR."\{orderedField.get(cardIndex).getMission().getPoints()}x\{((ObjectMission) orderedField.get(cardIndex).getMission()).getSimpleSeed()}"));
                                break;
                            case 'p':
                                printingRow.setLength(printingRow.length() - 1);
                                printingRow.append(cornerNullRight[printIndex]
                                        .replace("S ", STR."\{orderedField.get(cardIndex).getMission().getPoints()}x©"));
                                break;
                        }
                    } else {
                        switch (orderedField.get(cardIndex).getMission().getRequirementsNumber()) {
                            case 0:
                                printingRow.append(cornerNullRight[printIndex]
                                        .replace("G", " "));
                                break;
                            case 3:
                                printingRow.setLength(printingRow.length() - 1);
                                printingRow.append(cornerNullRight[printIndex]
                                        .replace("G ", orderedField.get(cardIndex).getMission().getRequirementsToString()));
                                break;
                            case 4:
                            case 5:
                                printingRow.setLength(printingRow.length() - 2);
                                printingRow.append(cornerNullRight[printIndex]
                                        .replace("G  ", orderedField.get(cardIndex).getMission().getRequirementsToString()));
                                break;
                        }

                    }
                    break;
                }
                printingRow.append(cornerNullRight[printIndex]);
                break;
            case "V":
                if (printIndex == 1) {
                    replacerHelper(orderedField, " ", printingRow, printIndex, cardIndex, cornerNotNullRight);
                    break;
                }
                printingRow.append(cornerNotNullRight[printIndex]);
                break;
            default:
                replacerMissionPoints(orderedField, cornerRight, printingRow, printIndex, cardIndex, cornerNotNullRight);

                break;
        }
    }

    public void toStringObjective(@NotNull ArrayList<Card> cards, @NotNull StringBuilder printingRow, int printIndex, int cardIndex) {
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
                    printingRow.append(objectiveCard[printIndex].replace("T", " "));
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
                    printingRow.append(objectiveCard[printIndex].replace("B", " "));
                break;
            default:
                printingRow.append(objectiveCard[printIndex]);
                break;
        }
    }

    public void replacerMissionPoints(@NotNull ArrayList<? extends Card> orderedField, String replacingString, StringBuilder printingRow, int printIndex, int cardIndex, String[] cornerNotNullRight) {
        if (printIndex == 1) {
            replacerHelper(orderedField, replacingString, printingRow, printIndex, cardIndex, cornerNotNullRight);
            return;
        }
        printingRow.append(cornerNotNullRight[printIndex]);
    }

    public void replacerHelper(@NotNull ArrayList<? extends Card> orderedField, String replacingString, StringBuilder printingRow, int printIndex, int cardIndex, String @NotNull [] cornerRight) {
        if (cornerRight[printIndex].charAt(0) == 'S') {
            switch (orderedField.get(cardIndex).getMissionId().charAt(0)) {
                case 's':
                    if (orderedField.get(cardIndex).getId().charAt(0) == 't') {
                        if (orderedField.get(cardIndex).getFlipped()) {
                            String terrainString = (orderedField.get(cardIndex) instanceof TerrainCard) ? ((TerrainCard) orderedField.get(cardIndex)).getTerrainToString() : "";
                            if (terrainString.length() == 1) {
                                printingRow.append(String.valueOf(cornerRight[printIndex]).replace("S", terrainString).replace("R", replacingString));
                            } else if (terrainString.length() == 2 || terrainString.length() == 3) {
                                printingRow.setLength(printingRow.length() - 1);
                                printingRow.append(String.valueOf(cornerRight[printIndex]).replace("S ", terrainString).replace("R", replacingString));
                            }
                        } else
                            printingRow.append(String.valueOf(cornerRight[printIndex])
                                    .replace("S", " ")
                                    .replace("R", replacingString));
                    } else
                        printingRow.append(cornerRight[printIndex]
                                .replace("S", orderedField.get(cardIndex).getMission().getPoints() == 0 ? " " : String.valueOf(orderedField.get(cardIndex).getMission().getPoints()))
                                .replace("R", replacingString));
                    break;
                case 'o':
                    printingRow.setLength(printingRow.length() - 1);
                    printingRow.append(cornerRight[printIndex]
                            .replace("S ", STR."\{orderedField.get(cardIndex).getMission().getPoints()}x\{((ObjectMission) orderedField.get(cardIndex).getMission()).getSimpleSeed()}")
                            .replace("R", replacingString));
                    break;
                case 'p':
                    printingRow.setLength(printingRow.length() - 1);
                    printingRow.append(cornerRight[printIndex]
                            .replace("S ", STR."\{orderedField.get(cardIndex).getMission().getPoints()}x©")
                            .replace("R", replacingString));
                    break;
            }
        } else {
            switch (orderedField.get(cardIndex).getMission().getRequirementsNumber()) {
                case 0:
                    printingRow.append(cornerRight[printIndex]
                            .replace("G", " ")
                            .replace("R", replacingString));
                    break;
                case 3:
                    printingRow.setLength(printingRow.length() - 1);
                    printingRow.append(cornerRight[printIndex]
                            .replace("G ", orderedField.get(cardIndex).getMission().getRequirementsToString())
                            .replace("R", replacingString));
                    break;
                case 4:
                case 5:
                    printingRow.setLength(printingRow.length() - 2);
                    printingRow.append(cornerRight[printIndex]
                            .replace("G  ", orderedField.get(cardIndex).getMission().getRequirementsToString())
                            .replace("R", replacingString));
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
                toString(drawCardDecks, drawCardDecks.get(cardIndex).getTLCorner(), drawCardDecks.get(cardIndex).getTRCorner(), printingRow, printIndex, cardIndex, cornerNullTL, cornerNotNullTL, cornerNullTR, cornerNotNullTR);
            printingRow.append(nullNoCard);
            for (int cardIndex = 3; cardIndex < 7; cardIndex++)
                toString(drawCardDecks, drawCardDecks.get(cardIndex).getTLCorner(), drawCardDecks.get(cardIndex).getTRCorner(), printingRow, printIndex, cardIndex, cornerNullTL, cornerNotNullTL, cornerNullTR, cornerNotNullTR);


            drawDecks.add(printingRow);
        }

        // Middle
        printingRow = new StringBuilder();
        for (int cardIndex = 0; cardIndex < 3; cardIndex++)
            drawDecks.add(new StringBuilder(STR."║ x: ⌠\{drawCardDecks.get(cardIndex).getId().charAt(0)}¦\{drawCardDecks.get(cardIndex).getId().charAt(1)}⌡y:  ║"));
        printingRow.append(nullNoCard);
        for (int cardIndex = 3; cardIndex < 7; cardIndex++)
            drawDecks.add(new StringBuilder(STR."║ x:  \{drawCardDecks.get(cardIndex).getId().charAt(0)}¦\{drawCardDecks.get(cardIndex).getId().charAt(1)} y:  ║"));


        drawDecks.add(printingRow);

        // Bottom
        for (int printIndex = 0; printIndex < 3; printIndex++) {
            printingRow = new StringBuilder();
            for (int cardIndex = 0; cardIndex < 3; cardIndex++)
                toString(drawCardDecks, drawCardDecks.get(cardIndex).getBLCorner(), drawCardDecks.get(cardIndex).getBRCorner(), printingRow, printIndex, cardIndex, cornerNullBL, cornerNotNullBL, cornerNullBR, cornerNotNullBR);
            printingRow.append(nullNoCard);
            for (int cardIndex = 3; cardIndex < 7; cardIndex++)
                toString(drawCardDecks, drawCardDecks.get(cardIndex).getBLCorner(), drawCardDecks.get(cardIndex).getBRCorner(), printingRow, printIndex, cardIndex, cornerNullBL, cornerNotNullBL, cornerNullBR, cornerNotNullBR);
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
                toString(drawCardDecks, ((GameCard) drawCardDecks.get(cardIndex)).getTLCorner(), ((GameCard) drawCardDecks.get(cardIndex)).getTRCorner(), printingRow, printIndex, cardIndex, cornerNullTL, cornerNotNullTL, cornerNullTR, cornerNotNullTR);
            toStringObjective(drawCardDecks, printingRow, printIndex, 6);

            handAndObjectives.add(printingRow);
        }

        // Middle
        printingRow = new StringBuilder();
        for (int cardIndex = 0; cardIndex < 2; cardIndex++)
            toStringObjective(drawCardDecks, printingRow, 3, cardIndex);
        for (int cardIndex = 2; cardIndex < 5; cardIndex++)
            handAndObjectives.add(new StringBuilder(STR."║ x:  \{drawCardDecks.get(cardIndex).getId().charAt(0)}¦\{drawCardDecks.get(cardIndex).getId().charAt(1)} y:  ║"));
        toStringObjective(drawCardDecks, printingRow, 3, 6);


        handAndObjectives.add(printingRow);

        // Bottom
        for (int printIndex = 0; printIndex < 3; printIndex++) {
            printingRow = new StringBuilder();
            for (int cardIndex = 0; cardIndex < 2; cardIndex++)
                toStringObjective(drawCardDecks, printingRow, printIndex, cardIndex);
            for (int cardIndex = 2; cardIndex < 5; cardIndex++)
                toString(drawCardDecks, ((GameCard) drawCardDecks.get(cardIndex)).getBLCorner(), ((GameCard) drawCardDecks.get(cardIndex)).getBRCorner(), printingRow, printIndex, cardIndex, cornerNullBL, cornerNotNullBL, cornerNullBR, cornerNotNullBR);
            toStringObjective(drawCardDecks, printingRow, printIndex, 6);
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
                StringBuilder sb = new StringBuilder(line);
                lobbyContent.add(sb);
            }
        } catch (IOException e) {
            System.err.println(STR."Error reading lobby file: \{e.getMessage()}");
        }
        updateLobbyFile(lobbyContent, numPlayers, usernames);
        return lobbyContent;
    }

    // Method to center text within a StringBuilder
    private static void centerText(@NotNull StringBuilder sb, String oldName, String newName) {
        int index = sb.indexOf(oldName);
        if (index != -1) {
            int oldNameLength = oldName.length();
            int newNameLength = newName.length();
            int paddingLength = Math.max(0, (oldNameLength - newNameLength) / 2);
            String padding = " ".repeat(paddingLength);
            sb.replace(index, index + oldNameLength, padding + newName + padding);
        }
    }

    // Method to update lobby file with current usernames
    public static void updateLobbyFile(@NotNull ArrayList<StringBuilder> printedLobby, int numPlayers, ArrayList<String> usernames) {
        if (getUsername(usernames, 0) != null)
            centerText(printedLobby.get(21), "Player 1", getUsername(usernames, 0));
        if (getUsername(usernames, 1) != null)
            centerText(printedLobby.get(21), "Player 2", getUsername(usernames, 1));
        if (numPlayers >= 3 && getUsername(usernames, 2) != null)
            centerText(printedLobby.get(42), "Player 3", getUsername(usernames, 2));
        if (numPlayers == 4 && getUsername(usernames, 3) != null)
            centerText(printedLobby.get(42), "Player 4", getUsername(usernames, 3));
    }

    private static @Nullable String getUsername(@NotNull ArrayList<String> usernames, int index) {
        return index < usernames.size() ? usernames.get(index) : null;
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
            playerInfo.append(username, 0, usernameWidth); // Ensure max width for username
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
}