package it.polimi.ingsw.client.view;


import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import it.polimi.ingsw.server.model.CodexNaturalis;
import it.polimi.ingsw.server.model.utils.card.Card;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import it.polimi.ingsw.server.model.utils.card.TerrainCard;
import it.polimi.ingsw.server.model.utils.mission.HardPositionMission;
import it.polimi.ingsw.server.model.utils.mission.ObjectMission;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("ALL")
public class CLIApplication implements View {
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
            "    ",
            "G   ",
            "════"};
    String nullNoCard = "                 ";
    private static final String STARTING_FILE = "src/main/resources/cli/starting_page.txt";
    private static final String LOBBY_2_FILE = "src/main/resources/cli/lobby2_page.txt";
    private static final String LOBBY_3_FILE = "src/main/resources/cli/lobby3_page.txt";
    private static final String LOBBY_4_FILE = "src/main/resources/cli/lobby4_page.txt";
    private static final String END_1_FILE = "src/main/resources/cli/end1_page.txt";
    private static final String END_2_FILE = "src/main/resources/cli/end2_page.txt";

    public CLIApplication() {
    }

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
        for (StringBuilder line : content)
            System.out.println(line.toString());
    }

    public static String @NotNull [] getStartingFile() {
        List<String> content = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(CLIApplication.STARTING_FILE))) {
            String line;
            while ((line = br.readLine()) != null)
                content.add(line);
        } catch (IOException e) {
            System.err.println("Error reading the file: " + e.getMessage());
        }
        return content.toArray(new String[0]);
    }

    // Order Cards by position (From Top to Bottom and from Left to Right)
    public @NotNull ArrayList<GameCard> sortCardsField(ArrayList<GameCard> unorderedField) {
        ArrayList<GameCard> orderedField = new ArrayList<>(unorderedField);
        orderedField.sort((card1, card2) -> {
            int compareY = Integer.compare(card2.getY(), card1.getY());
            if (compareY == 0)
                return Integer.compare(card1.getX(), card2.getX());
            return compareY;
        });
        return orderedField;
    }

    // Draw CodexNaturalis
    public @NotNull ArrayList<StringBuilder> drawCodexNaturalis(@NotNull CodexNaturalis codex) {
        ArrayList<GameCard> orderedField = sortCardsField(codex.getField());
        int maxX = 0;
        int minX = 0;
        int positionalY = 0;
        int maxY = orderedField.getLast().getY();
        int maxYField = 0;
        int compound;
        int secondYField = 0;
        int heightDifference = 0;
        StringBuilder printingRow;
        ArrayList<StringBuilder> printingField = new ArrayList<>(7);
        boolean maxYFound = false;
        for (GameCard card : orderedField) {
            if (card.getX() > maxX) maxX = card.getX();
            if (card.getX() < minX) {
                minX = card.getX();
                positionalY = card.getY();
            }

            if (!maxYFound && card.getY() == maxY) {
                maxYField = orderedField.indexOf(card);
                maxYFound = true;
            }
        }
        for (int fieldIndex = 0; fieldIndex < codex.getField().size(); fieldIndex++) {

            //Top
            for (int printIndex = 0; printIndex < 3; printIndex++) {
                compound = 0;
                printingRow = new StringBuilder();
                for (int placingIndex = minX, cardIndex = fieldIndex; placingIndex <= maxX; placingIndex++) {
                    if (cardIndex < orderedField.size() && orderedField.get(cardIndex).getX() == placingIndex && ((positionalY - orderedField.get(cardIndex).getY()) % 2) == 0) {
                        toString(orderedField, orderedField.get(cardIndex).getTLCorner(), orderedField.get(cardIndex).getTRCorner(), printingRow, printIndex, placingIndex, minX, cardIndex, cornerNullTL, cornerNotNullTL, cornerNullTR, cornerNotNullTR);
                        cardIndex++;
                    } else {
                        if (cardIndex == orderedField.size())
                            compound--;
                        GameCard cardAbove = codex.searchCardWithPosition("#" + placingIndex + "|" + (orderedField.get(cardIndex + compound).getY() + 1));
                        if (cardAbove != null) {
                            if (printingRow.length() >= 8 && printingRow.substring(printingRow.length() - 8).equals("        "))
                                if (placingIndex == minX + 1) // CHECK
                                    printingRow.setLength(printingRow.length() - 5);
                                else
                                    printingRow.setLength(printingRow.length() - 10);
                            int cardAboveIndex = orderedField.indexOf(cardAbove);
                            // CASE IF a CARD is right above
                            if (printingRow.length() >= 5 && printingRow.charAt(printingRow.length() - 1) == ' ') { // printingRow.length() >= 5 &&
                                switch (cardAbove.getBLCorner()) {
                                    case "N":
                                        printingRow.append(cornerNullBL[printIndex]);
                                        break;
                                    default:
                                        if (orderedField.get(cardAboveIndex).getTLCorner().length() == 1) {
                                            if (printIndex == 1) {
                                                printingRow.append(cornerNotNullBL[printIndex].replace("R", cardAbove.getBLCorner()));
                                                break;
                                            }
                                            printingRow.append(cornerNotNullBL[printIndex]);
                                        }
                                        break;
                                }
                            } else printingRow.append(intersectionTL[printIndex]);
                            if (codex.searchCardWithPosition("#" + (orderedField.get(cardAboveIndex).getX() + 1) + "|" + (orderedField.get(cardAboveIndex).getY() - 1)) == null) {
                                switch (cardAbove.getBRCorner()) {
                                    case "N":
                                        if (printIndex == 1) {
                                            if (cornerNullBR[printIndex].charAt(0) == 'G')
                                                cornerNullTopRightAndInterectionBottomRightHelper(orderedField, printingRow, printIndex, cardAboveIndex, cornerNullBR);
                                            else
                                                cornerNullRightAndTopRightAndCornerBottomRightHelper(orderedField, printingRow, printIndex, cardAboveIndex, cornerNullBR);
                                            break;
                                        }
                                        printingRow.append(cornerNullBR[printIndex]);
                                        break;
                                    default:
                                        replacerMissionPoints(orderedField, cardAbove.getBRCorner(), printingRow, printIndex, cardAboveIndex, cornerNotNullBR);
                                        break;
                                }
                            } else
                                cornerNullRightAndTopRightAndCornerBottomRightHelper(orderedField, printingRow, printIndex, cardAboveIndex, intersectionTR);
                        } else printingRow.append(nullNoCard);
                    }
                    heightDifference = cardIndex - fieldIndex;
                }
                if (!printingRow.toString().trim().isEmpty()) printingField.add(printingRow);
            }

            // Middle 1
            printingRow = new StringBuilder();
            for (int placingIndex = minX, cardIndex = fieldIndex; placingIndex <= maxX; placingIndex++) {
                if (cardIndex < orderedField.size() && orderedField.get(cardIndex).getX() == placingIndex && ((positionalY - orderedField.get(cardIndex).getY()) % 2) == 0) {
                    if (printingRow.length() >= 8 && printingRow.substring(printingRow.length() - 8).equals("        "))
                        printingRow.setLength(printingRow.length() - 10);
                    String sb = middleHelper(orderedField, cardIndex);
                    printingRow.append(sb);
                    cardIndex++;
                } else printingRow.append(nullNoCard);
                heightDifference = cardIndex - fieldIndex;
            }
            if (!printingRow.toString().trim().isEmpty()) printingField.add(printingRow);

            // Bottom
            for (int printIndex = 0; printIndex < 3; printIndex++) {
                compound = 0;
                printingRow = new StringBuilder();
                for (int placingIndex = minX, cardIndex = fieldIndex; placingIndex <= maxX; placingIndex++) {
                    if (cardIndex >= orderedField.size()) {
                        printingRow.append(nullNoCard);
                        continue;
                    }
                    if (orderedField.get(cardIndex).getX() == placingIndex && ((positionalY - orderedField.get(cardIndex).getY()) % 2) == 0) {
                        toString(orderedField, orderedField.get(cardIndex).getBLCorner(), orderedField.get(cardIndex).getBRCorner(), printingRow, printIndex, placingIndex, minX, cardIndex, cornerNullBL, cornerNotNullBL, cornerNullBR, cornerNotNullBR);
                        cardIndex++;
                    } else {
                        if (cardIndex < orderedField.size() - 1 &&
                                orderedField.get(cardIndex + 1).getY() == orderedField.get(cardIndex).getY() - 1 &&
                                codex.searchCardWithPosition(GameCard.updatePosition("#" + placingIndex + "|" + orderedField.get(cardIndex).getY(), 0, 0)) != null &&
                                codex.searchCardWithPosition(GameCard.updatePosition("#" + placingIndex + "|" + orderedField.get(cardIndex).getY(), 0, -1)) == null)
                            compound++;
                        else if (cardIndex == orderedField.size() - 1)
                            compound++;
                        //      else if (cardIndex < orderedField.size() - 1 && ) // FIX
                        //          compound++;
                        GameCard cardUnder = codex.searchCardWithPosition("#" + placingIndex + "|" + (orderedField.get(cardIndex).getY() - 1 + compound));
                        if (printingRow.length() > 1 && cardUnder != null) {
                            int cardUnderIndex = orderedField.indexOf(cardUnder);
                            if (printingRow.length() >= 8 && printingRow.substring(printingRow.length() - 8).equals("        "))
                                if (placingIndex == minX + 1) // CHECK
                                    printingRow.setLength(printingRow.length() - 5);
                                else
                                    printingRow.setLength(printingRow.length() - 10);
                            // CASE IF a CARD is right under
                            if (printingRow.length() >= 5 && printingRow.charAt(printingRow.length() - 1) == ' ') { // printingRow.length() >= 5 &&
                                switch (cardUnder.getTLCorner()) {
                                    case "N":
                                        printingRow.append(cornerNullTL[printIndex]);
                                        break;
                                    default:
                                        if (orderedField.get(cardUnderIndex).getTLCorner().length() == 1) {
                                            if (printIndex == 1) {
                                                printingRow.append(cornerNotNullTL[printIndex].replace("R", cardUnder.getTLCorner()));
                                                break;
                                            }
                                            printingRow.append(cornerNotNullTL[printIndex]);
                                        }
                                        break;
                                }
                            } else printingRow.append(intersectionBL[printIndex]);
                            // if card on the right is not null
                            if (codex.searchCardWithPosition("#" + (orderedField.get(cardUnderIndex).getX() + 1) + "|" + (orderedField.get(cardUnderIndex).getY() + 1)) == null) {
                                switch (cardUnder.getTRCorner()) {
                                    case "N":
                                        if (printIndex == 1) {
                                            if (cornerNullTR[printIndex].charAt(0) == 'S')
                                                cornerNullTopRightAndInterectionBottomRightHelper(orderedField, printingRow, printIndex, cardUnderIndex, cornerNullTR);
                                            else
                                                cornerNullRightAndTopRightAndCornerBottomRightHelper(orderedField, printingRow, printIndex, cardUnderIndex, cornerNullTR);
                                            break;
                                        }
                                        printingRow.append(cornerNullTR[printIndex]);
                                        break;
                                    default:
                                        replacerMissionPoints(orderedField, cardUnder.getBRCorner(), printingRow, printIndex, cardUnderIndex, cornerNotNullTR);
                                        break;
                                }
                            } else
                                cornerNullTopRightAndInterectionBottomRightHelper(orderedField, printingRow, printIndex, cardUnderIndex, intersectionBR);
                        } else printingRow.append(nullNoCard);
                    }
                }
                printingField.add(printingRow);
            }
            fieldIndex += heightDifference;
            if (fieldIndex == orderedField.size()) break;

            // Middle 2
            printingRow = new StringBuilder();
            for (int placingIndex = minX, cardIndex = fieldIndex; placingIndex <= maxX; placingIndex++) {
                //       if(cardIndex == orderedField.size() - 1 &&){}
                // if (cardIndex == orderedField.size() - 1 && orderedField.get(cardIndex).getX() == maxX) break;

                if (orderedField.get(cardIndex).getX() == placingIndex) {
                    if (printingRow.length() >= 8 && printingRow.substring(printingRow.length() - 8).trim().isEmpty())
                        printingRow.setLength(printingRow.length() - 5);
                    String sb = middleHelper(orderedField, cardIndex);
                    printingRow.append(sb);
                    cardIndex++;
                } else printingRow.append(nullNoCard);
                if (cardIndex >= orderedField.size()) {
                    printingField.add(printingRow);
                    lastBottomDraw(orderedField, printingField, maxY, minX, maxYField, printingRow, codex);
                    return printingField;
                }
            }
            printingField.add(printingRow);
        }
        return printingField;
    }

    private void lastBottomDraw(@NotNull ArrayList<GameCard> orderedField, ArrayList<StringBuilder> printingField, int maxY, int minX, int cardIndex, StringBuilder printingRow, CodexNaturalis codex) {
        int maxX = orderedField.getLast().getX();
        for (int printIndex = 0; printIndex < 3; printIndex++) {
            printingRow = new StringBuilder();
            for (int placingIndex = minX; placingIndex <= maxX; placingIndex++) {
                if (orderedField.get(cardIndex).getX() == placingIndex) {
                    toString(orderedField, orderedField.get(cardIndex).getBLCorner(), orderedField.get(cardIndex).getBRCorner(), printingRow, printIndex, placingIndex, minX, cardIndex, cornerNullBL, cornerNotNullBL, cornerNullBR, cornerNotNullBR);
                    if (orderedField.get(cardIndex).getX() < maxX)
                        cardIndex++;
                } else printingRow.append(nullNoCard);
            }
            printingField.add(printingRow);
        }
    }

    private void cornerNullTopRightAndInterectionBottomRightHelper(@NotNull ArrayList<GameCard> orderedField, StringBuilder printingRow, int printIndex, int cardIndex, String[] appendString) {
        if (printIndex == 1)
            switch (orderedField.get(cardIndex).getMissionId().charAt(0)) {
                case 's':
                    if (orderedField.get(cardIndex).getId().charAt(0) == 't')
                        terrainHelper(orderedField, printingRow, printIndex, cardIndex, appendString);
                    else
                        printingRow.append(appendString[printIndex]
                                .replace("S", orderedField.get(cardIndex).getMission().getPoints() == 0 ? " " : String.valueOf(orderedField.get(cardIndex).getMission().getPoints())));
                    break;
                case 'o':
                    printingRow.setLength(printingRow.length() - 1);
                    printingRow.append(appendString[printIndex]
                            .replace("S ", orderedField.get(cardIndex).getMission().getPoints() + "x" + ((ObjectMission) orderedField.get(cardIndex).getMission()).getSimpleSeed()));
                    break;
                case 'p':
                    printingRow.setLength(printingRow.length() - 1);
                    printingRow.append(appendString[printIndex]
                            .replace("S ", orderedField.get(cardIndex).getMission().getPoints() + "x©"));
                    break;
                default:
                    System.err.println("Invalid mission Id!");
                    break;
            }
        else printingRow.append(appendString[printIndex]);
    }

    @NotNull
    private static String middleHelper(@NotNull ArrayList<GameCard> orderedField, int cardIndex) {
        String middleString;
        if (orderedField.get(cardIndex).getId().length() == 2)
            middleString = "║ " + (orderedField.get(cardIndex).getX() < 0 ? "x:" : "x: ") + orderedField.get(cardIndex).getX() + " ⌠" + orderedField.get(cardIndex).getId().charAt(0) + "⌡ y:" + (orderedField.get(cardIndex).getY() < 0 ? "" : " ") + orderedField.get(cardIndex).getY() + " ║";
        else
            middleString = "║ " + (orderedField.get(cardIndex).getX() < 0 ? "x:" : "x: ") + orderedField.get(cardIndex).getX() + " " + orderedField.get(cardIndex).getId().charAt(0) + "¦" + orderedField.get(cardIndex).getId().charAt(1) + (orderedField.get(cardIndex).getY() < 0 ? " y:" : " y: ") + orderedField.get(cardIndex).getY() + " ║";
        return middleString;
    }

    public void toString(@NotNull ArrayList<? extends Card> orderedField, String cornerLeft, String cornerRight, @NotNull StringBuilder printingRow, int printIndex, int placingIndex, int minX, int cardIndex, String[] cornerNullLeft, String[] cornerNotNullLeft, String[] cornerNullRightTopRight, String[] cornerNotNullRight) {
        if (printingRow.length() >= 8 && printingRow.substring(printingRow.length() - 8).equals("        "))
            if (placingIndex == minX + 1)
                printingRow.setLength(printingRow.length() - 5);
            else
                printingRow.setLength(printingRow.length() - 10);
        // LEFT CORNER
        switch (cornerLeft) {
            case "N":
                printingRow.append(cornerNullLeft[printIndex]);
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
                    if (cornerNullRightTopRight[printIndex].charAt(0) == 'S') {
                        switch (orderedField.get(cardIndex).getMissionId().charAt(0)) {
                            case 's':
                                if (orderedField.get(cardIndex).getId().charAt(0) == 't')
                                    terrainHelper(orderedField, printingRow, printIndex, cardIndex, cornerNullRightTopRight);
                                else
                                    printingRow.append(cornerNullRightTopRight[printIndex]
                                            .replace("S", orderedField.get(cardIndex).getMission().getPoints() == 0 ? " " : String.valueOf(orderedField.get(cardIndex).getMission().getPoints())));
                                break;
                            case 'o':
                                printingRow.setLength(printingRow.length() - 1);
                                printingRow.append(cornerNullRightTopRight[printIndex]
                                        .replace("S ", orderedField.get(cardIndex).getMission().getPoints() + "x" + ((ObjectMission) orderedField.get(cardIndex).getMission()).getSimpleSeed()));
                                break;
                            case 'p':
                                printingRow.setLength(printingRow.length() - 1);
                                printingRow.append(cornerNullRightTopRight[printIndex]
                                        .replace("S ", orderedField.get(cardIndex).getMission().getPoints() + "x©"));
                                break;
                            default:
                                System.err.println("Invalid mission Id!");
                                break;
                        }
                    } else {
                        cornerNullRightAndTopRightAndCornerBottomRightHelper(orderedField, printingRow, printIndex, cardIndex, cornerNullRightTopRight);
                    }
                    break;
                }
                printingRow.append(cornerNullRightTopRight[printIndex]);
                break;
            default:
                replacerMissionPoints(orderedField, cornerRight, printingRow, printIndex, cardIndex, cornerNotNullRight);
                break;
        }
    }

    private void cornerNullRightAndTopRightAndCornerBottomRightHelper(@NotNull ArrayList<? extends Card> orderedField, @NotNull StringBuilder printingRow, int printIndex, int cardIndex, String[] cornerNullROrTROrBR) {
        if (printingRow.length() >= 8 && printingRow.substring(printingRow.length() - 8).equals("        "))
            printingRow.setLength(printingRow.length() - 5);
        if (printIndex == 1)
            switch (orderedField.get(cardIndex).getMission().getRequirementsNumber()) {
                case 0:
                    printingRow.append(cornerNullROrTROrBR[printIndex]
                            .replace("G", " "));
                    break;
                case 3:
                    printingRow.setLength(printingRow.length() - 1);
                    printingRow.append(cornerNullROrTROrBR[printIndex]
                            .replace("G ", orderedField.get(cardIndex).getMission().getRequirementsToString()));
                    break;
                default: // 4 and 5
                    printingRow.setLength(printingRow.length() - 2);
                    printingRow.append(cornerNullROrTROrBR[printIndex]
                            .replace("G  ", orderedField.get(cardIndex).getMission().getRequirementsToString()));
                    break;
            }
        else printingRow.append(cornerNullROrTROrBR[printIndex]);
    }

    private void terrainHelper(@NotNull ArrayList<? extends Card> orderedField, @NotNull StringBuilder printingRow, int printIndex, int cardIndex, String[] cornerNullROrTROrBR) {
        String terrainString = ((TerrainCard) orderedField.get(cardIndex)).getTerrainToString();
        if (terrainString.length() == 1)
            printingRow.append(String.valueOf(cornerNullROrTROrBR[printIndex]).replace("S", terrainString));
        else if (terrainString.length() == 2 || terrainString.length() == 3) {
            printingRow.setLength(printingRow.length() - 1);
            printingRow.append(String.valueOf(cornerNullROrTROrBR[printIndex]).replace("S ", terrainString));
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
                    if (((HardPositionMission) cards.get(cardIndex).getMission()).getXFirstRequirementPosition() == -1) {
                        printingRow.setLength(printingRow.length() - 1);
                        printingRow.append(objectiveCard[printIndex].replace("T", ((HardPositionMission) cards.get(cardIndex).getMission()).getFirstRequirementType() + "  "));
                    } else // 1 and 0
                        printingRow.append(objectiveCard[printIndex].replace('T', ((HardPositionMission) cards.get(cardIndex).getMission()).getFirstRequirementType()));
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
                    if (((HardPositionMission) cards.get(cardIndex).getMission()).getXSecondRequirementPosition() == -1) {
                        printingRow.setLength(printingRow.length() - 1);
                        printingRow.append(objectiveCard[printIndex].replace("B", ((HardPositionMission) cards.get(cardIndex).getMission()).getSecondRequirementType() + "  "));
                    } else // 1 and 0
                        printingRow.append(objectiveCard[printIndex].replace('B', ((HardPositionMission) cards.get(cardIndex).getMission()).getSecondRequirementType()));
                } else
                    printingRow.append(objectiveCard[printIndex].replace("B", " "));
                break;
            default: // 0 and 2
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
        if (cornerRight[printIndex].charAt(0) == 'S')
            switch (orderedField.get(cardIndex).getMissionId().charAt(0)) {
                case 's':
                    if (orderedField.get(cardIndex).getId().charAt(0) == 't') {
                        String terrainString = ((TerrainCard) orderedField.get(cardIndex)).getTerrainToString();
                        if (terrainString.length() == 1)
                            replacer(printingRow, cornerRight[printIndex], "S", terrainString, replacingString);
                        else
                            replacerLength(1, printingRow, cornerRight[printIndex], "S ", terrainString, replacingString);
                    } else
                        replacer(printingRow, cornerRight[printIndex], "S", orderedField.get(cardIndex).getMission().getPoints() == 0 ? " " : String.valueOf(orderedField.get(cardIndex).getMission().getPoints()), replacingString);
                    break;
                case 'o':
                    replacerLength(1, printingRow, cornerRight[printIndex], "S ", orderedField.get(cardIndex).getMission().getPoints() + "x" + ((ObjectMission) orderedField.get(cardIndex).getMission()).getSimpleSeed(), replacingString);
                    break;
                case 'p':
                    replacerLength(1, printingRow, cornerRight[printIndex], "S ", orderedField.get(cardIndex).getMission().getPoints() + "x©", replacingString);
                    break;
                default: // CHECK
                    System.err.println("Invalid mission Id!");
                    break;
            }
        else
            switch (orderedField.get(cardIndex).getMission().getRequirementsNumber()) {
                case 0:
                    replacer(printingRow, cornerRight[printIndex], "G", " ", replacingString);
                    break;
                case 3:
                    replacerLength(1, printingRow, cornerRight[printIndex], "G ", orderedField.get(cardIndex).getMission().getRequirementsToString(), replacingString);
                    break;
                default: // 4 and 5
                    replacerLength(2, printingRow, cornerRight[printIndex], "G  ", orderedField.get(cardIndex).getMission().getRequirementsToString(), replacingString);
                    break;
            }
    }

    public void replacer(@NotNull StringBuilder printingRow, @NotNull String appendingString, String replacingString1, String replacementString1, String replacementString2) {
        printingRow.append(appendingString
                .replace(replacingString1, replacementString1)
                .replace("R", replacementString2));
    }

    public void replacerLength(int length, @NotNull StringBuilder printingRow, @NotNull String appendingString, String replacingString1, String replacementString1, String replacementString2) {
        printingRow.setLength(printingRow.length() - length);
        printingRow.append(appendingString
                .replace(replacingString1, replacementString1)
                .replace("R", replacementString2));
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
/*
        //Top
        for (int printIndex = 0; printIndex < 3; printIndex++) {
            printingRow = new StringBuilder();
            for (int cardIndex = 0; cardIndex < 3; cardIndex++)
                toString(drawCardDecks, drawCardDecks.get(cardIndex).getTLCorner(), drawCardDecks.get(cardIndex).getTRCorner(), printingRow, printIndex, placingIndex,  minX, cardIndex, cornerNullTL, cornerNotNullTL, cornerNullTR, cornerNotNullTR);
            printingRow.append(nullNoCard);
            for (int cardIndex = 3; cardIndex < 7; cardIndex++)
                toString(drawCardDecks, drawCardDecks.get(cardIndex).getTLCorner(), drawCardDecks.get(cardIndex).getTRCorner(), printingRow, printIndex, placingIndex,  minX, cardIndex, cornerNullTL, cornerNotNullTL, cornerNullTR, cornerNotNullTR);
            drawDecks.add(printingRow);
        }



        // Middle
        printingRow = new StringBuilder();
        for (int cardIndex = 0; cardIndex < 3; cardIndex++)
            drawDecks.add(new StringBuilder("║ x: ⌠" + drawCardDecks.get(cardIndex).getId().charAt(0) + "¦" + drawCardDecks.get(cardIndex).getId().charAt(1) + "⌡y:  ║"));
        printingRow.append(nullNoCard);
        for (int cardIndex = 3; cardIndex < 7; cardIndex++)
            drawDecks.add(new StringBuilder("║ x:  " + drawCardDecks.get(cardIndex).getId().charAt(0) + "¦" + drawCardDecks.get(cardIndex).getId().charAt(1) + " y:  ║"));
        drawDecks.add(printingRow);

        // Bottom
        for (int printIndex = 0; printIndex < 3; printIndex++) {
            printingRow = new StringBuilder();
            for (int cardIndex = 0; cardIndex < 3; cardIndex++)
                toString(drawCardDecks, drawCardDecks.get(cardIndex).getBLCorner(), drawCardDecks.get(cardIndex).getBRCorner(), printingRow, printIndex, placingIndex,  minX,, cardIndex, cornerNullBL, cornerNotNullBL, cornerNullBR, cornerNotNullBR);
            printingRow.append(nullNoCard);
            for (int cardIndex = 3; cardIndex < 7; cardIndex++)
                toString(drawCardDecks, drawCardDecks.get(cardIndex).getBLCorner(), drawCardDecks.get(cardIndex).getBRCorner(), printingRow, printIndex, placingIndex,  minX,, cardIndex, cornerNullBL, cornerNotNullBL, cornerNullBR, cornerNotNullBR);
            drawDecks.add(printingRow);
        }

 */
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
/*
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
            handAndObjectives.add(new StringBuilder("║ x:  " + drawCardDecks.get(cardIndex).getId().charAt(0) + "¦" + drawCardDecks.get(cardIndex).getId().charAt(1) + " y:  ║"));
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

 */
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
            headerRow.append(String.format("%-" + (maxUsernameLength + 2) + "s", username));
        }
        statistics.add(headerRow);
        // Add aligned resource statistics
        String[] resourceNames = {"M", "L", "W", "B", "Q", "P", "I"};
        for (String resourceName : resourceNames) {
            StringBuilder row = new StringBuilder();
            for (int playerIndex = 0; playerIndex < hands.size(); playerIndex++) {
                int[] resources = resourcesList.get(playerIndex);
                row.append(String.format("%-3s", resourceName + ": " + resources[getIndexFromResourceName(resourceName)]));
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
            default -> throw new IllegalStateException("Invalid resource Index!");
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
            default: // Handle invalid number of players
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
            System.err.println("Error reading lobby file: " + e.getMessage());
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
            System.err.println("Error reading file: " + fileName + ", " + e.getMessage());
        }
    }
}