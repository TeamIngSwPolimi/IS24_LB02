package it.polimi.ingsw.client.view;

import it.polimi.ingsw.server.model.utils.card.ObjectiveCard;
import org.jetbrains.annotations.Contract;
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
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.regex.Pattern;
import java.util.stream.IntStream;

@SuppressWarnings("SpellCheckingInspection")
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

    public static class TextColorizer {
        private static final String RESET = "\u001B[0m";
        private static final String PURPLE = "\u001B[35m"; // Purple
        private static final String LIGHT_PURPLE = "\u001B[95m"; // Light Purple
        private static final String GREEN = "\u001B[32m"; // Green
        private static final String BLUE = "\u001B[34m"; // Blue
        private static final String RED = "\u001B[31m"; // Red
        private static final String DARK_GRAY = "\u001B[90m"; // Dark Gray
        private static final String LIGHT_GRAY = "\u001B[37m"; // Light Gray
        private static final String YELLOW_OCHRE = "\u001B[38;5;95m"; // Yellow Ochre
        private static final String GOLD = "\u001B[33m"; // Gold
        private static final String SAND = "\u001B[38;2;210;180;140m"; // Sand
        private static final String SILVER = "\u001B[37m"; // Silver
        private static final String TURQUOISE = "\u001B[38;2;0;255;255m"; // Turquoise
        private static final String CYAN = "\u001B[36m"; // Cyan
        private static final String MIDNIGHT_BLUE = "\u001B[34;1m"; // Midnight Blue
        private static final String RED_BOLD = "\u001B[31;1m"; // Bold Red

        public static @NotNull String colorizeString(String str) {
            str = applyPrecedenceSubstitutions(str);  // Apply substitutions with precedence
            str = applyRemainingSubstitutions(str); // Apply remaining substitutions and Easter Eggs
            return str;
        }

        private static @NotNull String applyRemainingSubstitutions(String str) {
            str = str.replaceAll("(?i)(sascha|sas)", MIDNIGHT_BLUE + "$1" + RESET);
          /*  str = str.replaceAll("(?i)(" + Pattern.quote("a" + GREEN + "l" + RESET + "e") + "|" // Alessandro
                    + Pattern.quote("a" + GREEN + "l" + RESET + "essand" + SILVER + "r" + RESET + "o") + "|"
                    + Pattern.quote(RED + "m" + RESET + "a" + SILVER + "r" + RESET + PURPLE + "i" + RESET + "na"), MIDNIGHT_BLUE + "$1" + RESET);

           */

            str = str.replaceAll("(?i)(ash|singh|ses)", TURQUOISE + "$1" + RESET);
         /*   str = str.replaceAll("(?i)(" + Pattern.quote("ash") + "|"  // Ashvinder
                    + Pattern.quote("ashvinde" + SILVER + "r" + RESET) + "|"
                    + Pattern.quote("so" + RED + "m" + RESET + "esh"), TURQUOISE + "$1" + RESET);

          */

            str = str.replaceAll("(?i)(sus)", CYAN + "$1" + RESET);
         /*   str = str.replaceAll("(?i)(" + Pattern.quote(RED + "m" + RESET + "a" + SILVER + "r" + RESET + "co") + "|" // Marco
                    + Pattern.quote(YELLOW_OCHRE + "p" + RESET + "a" + SILVER + "r" + RESET + "co") + "|"
                    + Pattern.quote(YELLOW_OCHRE + "p" + RESET + "a" + GREEN + "l" + RESET + "ese") + "|"
                    + Pattern.quote(RED + "m" + RESET + "a" + GREEN + "l" + RESET + "ese"), CYAN + "$1" + RESET);

          */

            str = str.replaceAll("(?i)(soscaso|sosca|sos)", RED_BOLD + "$1" + RESET);
           /* str = str.replaceAll("(?i)(" + Pattern.quote(SAND + "t" + RESET + "o" + RED + "m" + RESET + RED + "m" + RESET + "aso") + "|" // Tommaso
                    + Pattern.quote(SAND + "t" + RESET + "o" + RED + "m" + RESET + RED + "m" + RESET + "y") + "|"
                    + Pattern.quote(SAND + "t" + RESET + "osca"), RED_BOLD + "$1" + RESET);

            */

            str = str.replace("aa" + RED + "m" + RESET + SAND + "t" + RESET, MIDNIGHT_BLUE + "a" + TURQUOISE + "a" + CYAN + "m" + RED_BOLD + "t" + RESET);
            str = str.replace("o" + LIGHT_PURPLE + "b" + RESET, LIGHT_GRAY + "ob" + RESET);

            return str;
        }

        private static @NotNull String applyPrecedenceSubstitutions(String str) {
            // Apply remaining substitutions
            str = str.replaceAll("(?i)(m|mushroom)", RED + "$1" + RESET);
            str = str.replaceAll("(?i)(b|butterfly)", LIGHT_PURPLE + "$1" + RESET);
            str = str.replaceAll("(?i)(l|leaf)", GREEN + "$1" + RESET);
            str = str.replaceAll("(?i)(w|wolf)", BLUE + "$1" + RESET);
            str = str.replaceAll("(?i)(g|gold)", GOLD + "$1" + RESET);
            str = str.replaceAll("(?i)(t|terrain|initial)", SAND + "$1" + RESET);
            str = str.replaceAll("(?i)(r|resource|resources)", SILVER + "$1" + RESET);
            str = str.replaceAll("(?i)(i|ink)", PURPLE + "$1" + RESET);
            str = str.replaceAll("(?i)(p|parchment)", YELLOW_OCHRE + "$1" + RESET);
            str = str.replaceAll("(?i)(q|quill)", SILVER + "$1" + RESET);
            str = str.replace("©", DARK_GRAY + "©" + RESET);
            return str;
        }
    }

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

        ////// IF this is the first User => send lobbyDraw creator message

        ////// ELSE => LOBBY

    }

    // Method to print content of String array
    public static void printContent(String @NotNull [] content) {
        for (String line : content) {
            // Apply coloring before printing
            line = TextColorizer.colorizeString(line);
            System.out.println(line);
        }
    }

    // Method to print content of ArrayList of StringBuilder
    public static void printContent(@NotNull ArrayList<StringBuilder> content) {
        for (StringBuilder line : content) {
            // Apply coloring before printing
            String coloredLine = TextColorizer.colorizeString(line.toString());
            System.out.println(coloredLine);
        }
    }

    private static String @NotNull [] getStartingFile() {
        List<String> content = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(Objects.requireNonNull(ClassLoader.getSystemResourceAsStream("cli/starting_page.txt"))))) {
            String line;
            while ((line = br.readLine()) != null)
                content.add(line);
        } catch (IOException e) {
            System.err.println("Error reading the file: " + e.getMessage());
        }
        return content.toArray(new String[0]);
    }

    public @NotNull ArrayList<StringBuilder> drawStartingSecretObjectives(ArrayList<ObjectiveCard> secretObjectives) {
        ArrayList<StringBuilder> secretObjectivesString = new ArrayList<>(7);
        StringBuilder printingRow;
        for (int printIndex = 0; printIndex < 3; printIndex++) {  // Top
            printingRow = new StringBuilder();
            for (int cardIndex = 0; cardIndex < 2; cardIndex++)
                objectiveHelper(printingRow, printIndex, secretObjectives.get(cardIndex));
            secretObjectivesString.add(printingRow);
        }
        printingRow = new StringBuilder();   // Middle
        for (int cardIndex = 0; cardIndex < 2; cardIndex++)
            objectiveHelper(printingRow, 3, secretObjectives.get(cardIndex));
        secretObjectivesString.add(printingRow);
        for (int printIndex = 4; printIndex < 7; printIndex++) {    // Bottom
            printingRow = new StringBuilder();
            for (int cardIndex = 0; cardIndex < 2; cardIndex++)
                objectiveHelper(printingRow, printIndex, secretObjectives.get(cardIndex));
            secretObjectivesString.add(printingRow);
        }
        return secretObjectivesString;
    }

    public @NotNull ArrayList<StringBuilder> drawCodexNaturalis(@NotNull CodexNaturalis codex) { // Draw CodexNaturalis
        ArrayList<GameCard> orderedField = sortCardsField(codex.getField());
        ArrayList<StringBuilder> printingField = new ArrayList<>(7);
        ArrayList<Integer> indexEvenY = new ArrayList<>();
        int currentY;
        boolean maxYFound = false;
        int maxX = 0;
        int maxY = orderedField.getLast().getY();
        int minX = 0;
        boolean lastBottomNeeded = orderedField.getLast().getY() % 2 != 0;
        boolean firstTopNeeded = false;
        int previousEvenY = orderedField.getFirst().getY();
        if (previousEvenY % 2 != 0) firstTopNeeded = true;
        else indexEvenY.add(0);
        for (int i = 0; i < orderedField.size(); i++) {
            GameCard card = orderedField.get(i);
            currentY = card.getY();
            if (card.getX() > maxX) maxX = card.getX();
            if (card.getX() < minX) minX = card.getX();
            if (currentY % 2 == 0 && currentY != previousEvenY) {
                indexEvenY.add(i);
                previousEvenY = currentY;
            }
            if (!maxYFound && card.getY() == maxY) {
                maxY = i;
                maxYFound = true;
            }
        }
        if (firstTopNeeded) // FIRST TOP
            firstTopDraw(codex, orderedField, printingField, minX, maxX, orderedField.getFirst().getY());
        for (int fieldIndex = 0; fieldIndex < indexEvenY.size(); fieldIndex++) {
            int indexCurrentEvenY = indexEvenY.get(fieldIndex);
            currentY = orderedField.get(indexCurrentEvenY).getY();
            drawCodexCardsTopEvenAndBottomOdd(codex, orderedField, printingField, minX, maxX, currentY, indexCurrentEvenY); // TOP EVEN + BOTTOM ODD
            drawCodexCardsMiddle(orderedField, printingField, minX, maxX, currentY, indexCurrentEvenY); // MIDDLE EVEN
            drawCodexCardsBottomEvenAndTopOdd(codex, orderedField, printingField, minX, maxX, currentY, indexCurrentEvenY);  // BOTTOM EVEN + TOP ODD
            if (fieldIndex == indexEvenY.size() - 1) break;
            drawCodexCardsMiddle(orderedField, printingField, minX, maxX, currentY - 1, indexCurrentOddY(orderedField, indexCurrentEvenY));  // MIDDLE ODD
        }
        if (lastBottomNeeded) // LAST BOTTOM
            lastBottomDraw(codex, orderedField, printingField, minX, maxX, orderedField.getLast().getY(), maxY);
        return printingField;
    }

    private @NotNull ArrayList<GameCard> sortCardsField(ArrayList<GameCard> unorderedField) {  // Order Cards by position (From Top to Bottom and from Left to Right)
        ArrayList<GameCard> orderedField = new ArrayList<>(unorderedField);
        orderedField.sort((card1, card2) -> {
            int compareY = Integer.compare(card2.getY(), card1.getY());
            if (compareY == 0)
                return Integer.compare(card1.getX(), card2.getX());
            return compareY;
        });
        return orderedField;
    }

    private int indexCurrentOddY(@NotNull ArrayList<GameCard> orderedField, int indexCurrentEvenY) {
        return IntStream.range(indexCurrentEvenY + 1, orderedField.size())
                .filter(i -> orderedField.get(i).getY() % 2 != 0)
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("No odd Y value found after index " + indexCurrentEvenY));
    }

    private void adjustPrintingRow(@NotNull StringBuilder printingRow, int currentX, int minX, int length, String str) {
        if (printingRow.length() >= length && printingRow.substring(printingRow.length() - length).equals(str)) {
            printingRow.setLength(printingRow.length() - 5);
            if (currentX == minX + 1)
                return;
            printingRow.setLength(printingRow.length() - 5);
        }
    }

    private boolean checkPattern(@NotNull StringBuilder printingRow) {
        int endIndex = printingRow.length() - 1; // Check if the string has at least 22 trailing space characters
        int trailingSpaces = 0;
        for (int i = endIndex; i >= 0; i--)
            if (printingRow.charAt(i) == ' ')
                trailingSpaces++;
            else
                break; // Stop counting if a non-space character is encountered
        if (trailingSpaces < 22)
            return false; // If less than 22 trailing spaces, pattern cannot be found
        for (int i = endIndex; i >= 0; i--) { // Iterate through each character until the specified characters are found
            char currentChar = printingRow.charAt(i);
            if (currentChar == '║' || currentChar == '╗' || currentChar == '╢' || currentChar == '╝')
                return true;
        }
        return false; // If specified characters are not found, return false
    }

    private void processPrintingRow(@NotNull StringBuilder printingRow, boolean[] isTrimmed) {
        if (printingRow.length() >= 17 && printingRow.substring(printingRow.length() - 17).trim().isEmpty()) {
            if (!isTrimmed[0]) {
                printingRow.append("     ");
                isTrimmed[0] = true;
            }
            if (checkPattern(printingRow)) {
                printingRow.setLength(printingRow.length() - 5);
                isTrimmed[0] = false;
            }
            printingRow.setLength(printingRow.length() - 5);
        }
        printingRow.append(nullNoCard);
    }

    private void drawCodexCardsTopEvenAndBottomOdd(@NotNull CodexNaturalis codex, ArrayList<GameCard> orderedField, ArrayList<StringBuilder> printingField, int minX, int maxX, int currentY, int indexCurrentY) {
        for (int printIndex = 0; printIndex < 3; printIndex++) {
            GameCard card = null;
            boolean isCardIndexSmallEnough = true;
            boolean[] isTrimmed = {false};
            StringBuilder printingRow = new StringBuilder();
            for (int currentX = minX, cardIndex = indexCurrentY; currentX <= maxX; currentX++) {
                if (cardIndex >= orderedField.size()) isCardIndexSmallEnough = false;
                else card = orderedField.get(cardIndex);
                if (isCardIndexSmallEnough && card.getX() == currentX && card.getY() == currentY) {
                    codexHelperEvenCard(orderedField, card.getTLCorner(), card.getTRCorner(), printingRow, printIndex, currentX, minX, cardIndex, cornerNullTL, cornerNotNullTL, cornerNullTR, cornerNotNullTR);
                    cardIndex++;
                } else {
                    GameCard cardAbove = codex.searchCardWithPosition("#" + currentX + "|" + (currentY + 1));
                    if (cardAbove != null)
                        codexHelperOddCard(codex, currentX, currentY, cardAbove, minX, printIndex, orderedField, printingRow, cardAbove.getBLCorner(), cardAbove.getBRCorner(), cornerNullBL, cornerNullBR, cornerNotNullBL, cornerNotNullBR, intersectionBR, intersectionTL, intersectionBL, intersectionTR);
                    else processPrintingRow(printingRow, isTrimmed);
                }
            }
            printingField.add(printingRow);
        }
    }

    private void drawCodexCardsMiddle(ArrayList<GameCard> orderedField, ArrayList<StringBuilder> printingField, int minX, int maxX, int currentY, int indexCurrentY) {
        StringBuilder printingRow = new StringBuilder();
        boolean[] isTrimmed = {false};
        for (int currentX = minX, cardIndex = indexCurrentY; currentX <= maxX; currentX++) {
            if (cardIndex < orderedField.size() && orderedField.get(cardIndex).getX() == currentX && orderedField.get(cardIndex).getY() == currentY) {
                adjustPrintingRow(printingRow, currentX, minX, 8, "        ");
                String sb = middleHelper(orderedField, cardIndex);
                printingRow.append(sb);
                cardIndex++;
            } else
                processPrintingRow(printingRow, isTrimmed);
        }
        printingField.add(printingRow);
    }

    private void drawCodexCardsBottomEvenAndTopOdd(CodexNaturalis codex, ArrayList<GameCard> orderedField, ArrayList<StringBuilder> printingField, int minX, int maxX, int currentY, int indexCurrentY) {
        for (int printIndex = 0; printIndex < 3; printIndex++) {
            GameCard card = null;
            boolean isCardIndexSmallEnough = true;
            boolean[] isTrimmed = {false};
            StringBuilder printingRow = new StringBuilder();
            for (int currentX = minX, cardIndex = indexCurrentY; currentX <= maxX; currentX++) {
                if (cardIndex >= orderedField.size()) isCardIndexSmallEnough = false;
                else card = orderedField.get(cardIndex);
                if (isCardIndexSmallEnough && card.getX() == currentX && card.getY() == currentY) {
                    codexHelperEvenCard(orderedField, orderedField.get(cardIndex).getBLCorner(), orderedField.get(cardIndex).getBRCorner(), printingRow, printIndex, currentX, minX, cardIndex, cornerNullBL, cornerNotNullBL, cornerNullBR, cornerNotNullBR);
                    cardIndex++;
                } else {
                    GameCard cardUnder = codex.searchCardWithPosition("#" + currentX + "|" + (currentY - 1));
                    if (cardUnder != null)
                        codexHelperOddCard(codex, currentX, currentY, cardUnder, minX, printIndex, orderedField, printingRow, cardUnder.getTLCorner(), cardUnder.getTRCorner(), cornerNullTL, cornerNullTR, cornerNotNullTL, cornerNotNullTR, intersectionTR, intersectionBL, intersectionTL, intersectionBR);
                    else processPrintingRow(printingRow, isTrimmed);
                }
            }
            printingField.add(printingRow);
        }
    }

    private void leftHelper(GameCard cardLeft, String[] cornerNull, String[] cornerNotNull, String[] intersection1, String[] intersection2, ArrayList<GameCard> orderedField, StringBuilder printingRow, String corner, int printIndex) {
        if (cardLeft == null)
            cardDrawerLeft(corner, printingRow, printIndex, cornerNull, cornerNotNull);
        else {
            int cardLeftIndex = orderedField.indexOf(cardLeft);
            if (corner.length() == 1) {
                replacerHelper(orderedField, "", printingRow, printIndex, cardLeftIndex, intersection1);
                cardDrawerLeft(corner, printingRow, printIndex, cornerNull, cornerNotNull);
            } else
                printingRow.append(intersection2[printIndex]);
        }
    }

    private void rightHelper(GameCard cardRight, String[] cornerNull, String[] cornerNotNull, String[] intersection1, String[] intersection2, ArrayList<GameCard> orderedField, StringBuilder printingRow, String corner, int printIndex, int cardIndex) {
        if (cardRight == null)
            cardDrawerRight(orderedField, corner, printingRow, printIndex, cardIndex, cornerNull, cornerNotNull);
        else {
            if (corner.length() == 1) {
                cardDrawerRight(orderedField, corner, printingRow, printIndex, cardIndex, cornerNull, cornerNotNull);
                printingRow.append(intersection1[printIndex]);
            } else
                replacerHelper(orderedField, "", printingRow, printIndex, cardIndex, intersection2);
        }
    }

    private void firstTopDraw(@NotNull CodexNaturalis codex, ArrayList<GameCard> orderedField, ArrayList<StringBuilder> printingField, int minX, int maxX, int y) {
        drawCodexCardsTopEvenAndBottomOdd(codex, orderedField, printingField, minX, maxX, y, 0);
        drawCodexCardsMiddle(orderedField, printingField, minX, maxX, y, 0);
    }

    private void lastBottomDraw(@NotNull CodexNaturalis codex, ArrayList<GameCard> orderedField, ArrayList<StringBuilder> printingField, int minX, int maxX, int y, int indexY) {
        drawCodexCardsMiddle(orderedField, printingField, minX, maxX, y, indexY);
        drawCodexCardsBottomEvenAndTopOdd(codex, orderedField, printingField, minX, maxX, y, indexY);
    }

    @NotNull
    private String middleHelper(@NotNull ArrayList<GameCard> orderedField, int cardIndex) {
        String middleString;
        if (orderedField.get(cardIndex).getType() == 't')
            middleString = "║ " + (orderedField.get(cardIndex).getX() < 0 ? "x:" : "x: ") + orderedField.get(cardIndex).getX() + " ⌠" + orderedField.get(cardIndex).getType() + "⌡ y:" + (orderedField.get(cardIndex).getY() < 0 ? "" : " ") + orderedField.get(cardIndex).getY() + " ║";
        else
            middleString = "║ " + (orderedField.get(cardIndex).getX() < 0 ? "x:" : "x: ") + orderedField.get(cardIndex).getX() + " " + orderedField.get(cardIndex).getType() + "¦" + orderedField.get(cardIndex).getSeed() + (orderedField.get(cardIndex).getY() < 0 ? " y:" : " y: ") + orderedField.get(cardIndex).getY() + " ║";
        return middleString;
    }

    private void cardDrawerLeft(@NotNull String cornerLeft, @NotNull StringBuilder printingRow, int printIndex, String[] cornerNullLeft, String[] cornerNotNullLeft) {
        if (cornerLeft.equals("N"))// LEFT CORNER
            printingRow.append(cornerNullLeft[printIndex]);
        else if (printIndex == 1)
            printingRow.append(cornerNotNullLeft[printIndex].replace("R", cornerLeft));
        else printingRow.append(cornerNotNullLeft[printIndex]);
    }

    private void cardDrawerRight(@NotNull ArrayList<? extends Card> orderedField, @NotNull String cornerRight, @NotNull StringBuilder printingRow, int printIndex, int cardIndex, String[] cornerNullRight, String[] cornerNotNullRight) {
        if (cornerRight.equals("N")) // RIGHT CORNER
            replacerHelper(orderedField, "", printingRow, printIndex, cardIndex, cornerNullRight);
        else
            replacerHelper(orderedField, cornerRight, printingRow, printIndex, cardIndex, cornerNotNullRight);
    }

    private void codexHelperEvenCard(@NotNull ArrayList<? extends Card> orderedField, @NotNull String cornerLeft, String cornerRight, @NotNull StringBuilder printingRow, int printIndex, int currentX, int minX, int cardIndex, String[] cornerNullLeft, String[] cornerNotNullLeft, String[] cornerNullRight, String[] cornerNotNullRight) {
        adjustPrintingRow(printingRow, currentX, minX, 17, "                 ");
        if (cornerLeft.length() == 1)
            cardDrawerLeft(cornerLeft, printingRow, printIndex, cornerNullLeft, cornerNotNullLeft);
        if (cornerRight.length() == 1)
            cardDrawerRight(orderedField, cornerRight, printingRow, printIndex, cardIndex, cornerNullRight, cornerNotNullRight);
    }

    private void codexHelperOddCard(@NotNull CodexNaturalis codex, int currentX, int currentY, GameCard card, int minX, int printIndex, @NotNull ArrayList<GameCard> orderedField, @NotNull StringBuilder printingRow, String cornerLeft, String cornerRight, String[] cornerNullLeft, String[] cornerNullRight, String[] cornerNotNullLeft, String[] cornerNotNullRight, String[] intersectionRight1, String[] intersectionLeft1, String[] intersectionLeft2, String[] intersectionRight2) {
        int cardAboveIndex = orderedField.indexOf(card);
        GameCard cardRight = codex.searchCardWithPosition("#" + (currentX + 1) + "|" + currentY);
        GameCard cardLeft = codex.searchCardWithPosition("#" + (currentX - 1) + "|" + currentY);
        adjustPrintingRow(printingRow, currentX, minX, 8, "        ");
        leftHelper(cardLeft, cornerNullLeft, cornerNotNullLeft, intersectionRight1, intersectionLeft1, orderedField, printingRow, cornerLeft, printIndex);
        rightHelper(cardRight, cornerNullRight, cornerNotNullRight, intersectionLeft2, intersectionRight2, orderedField, printingRow, cornerRight, printIndex, cardAboveIndex);
    }

    private void replacerHelper(@NotNull ArrayList<? extends Card> orderedField, String replacingString, StringBuilder printingRow, int printIndex, int cardIndex, String @NotNull [] cornerRight) {
        if (printIndex == 1)
            if (cornerRight[printIndex].charAt(0) == 'S')
                scoreHelper(orderedField, printingRow, printIndex, cardIndex, cornerRight, replacingString);
            else
                missionHelper(orderedField, printingRow, printIndex, cardIndex, cornerRight, replacingString);
        else printingRow.append(cornerRight[printIndex]);
    }

    private void scoreHelper(@NotNull ArrayList<? extends Card> orderedField, StringBuilder printingRow, int printIndex, int cardIndex, String @NotNull [] cornerRight, String replacingString) {
        String cornerRightSelected = cornerRight[printIndex];
        int missionPoints = orderedField.get(cardIndex).getMission().getPoints();
        switch (orderedField.get(cardIndex).getMission().getType()) {
            case 'o':
                resourceReplacer(1, printingRow, cornerRightSelected, "S ", missionPoints + "x" + ((ObjectMission) orderedField.get(cardIndex).getMission()).getSimpleSeed(), replacingString);
                break;
            case 'p':
                resourceReplacer(1, printingRow, cornerRightSelected, "S ", missionPoints + "x©", replacingString);
                break;
            default: // 's'
                if (orderedField.get(cardIndex).getType() == 't') {
                    String terrainString = ((TerrainCard) orderedField.get(cardIndex)).getTerrainToString();
                    if (terrainString.length() == 1)
                        resourceReplacer(printingRow, cornerRightSelected, "S", terrainString, replacingString);
                    else
                        resourceReplacer(1, printingRow, cornerRightSelected, "S ", terrainString, replacingString);
                } else
                    resourceReplacer(printingRow, cornerRightSelected, "S", missionPoints == 0 ? " " : String.valueOf(missionPoints), replacingString);
                break;
        }
    }

    private void missionHelper(@NotNull ArrayList<? extends Card> orderedField, @NotNull StringBuilder printingRow, int printIndex, int cardIndex, String @NotNull [] cornerRight, String replacingString) {
        String cornerRightSelected = cornerRight[printIndex];
        String missionString = orderedField.get(cardIndex).getMission().getRequirementsToString();
        switch (missionString.length()) {
            case 1:
                resourceReplacer(printingRow, cornerRightSelected, "G", missionString, replacingString);
                break;
            case 3:
                resourceReplacer(1, printingRow, cornerRightSelected, "G ", missionString, replacingString);
                break;
            default: // 4 and 5
                resourceReplacer(2, printingRow, cornerRightSelected, "G  ", missionString, replacingString);
                break;
        }
    }

    private void resourceReplacer(@NotNull StringBuilder printingRow, @NotNull String appendingString, String replacingString1, String replacementString1, String replacementString2) {
        printingRow.append(appendingString
                .replace(replacingString1, replacementString1)
                .replace("R", replacementString2));
    }

    private void resourceReplacer(int length, @NotNull StringBuilder printingRow, @NotNull String appendingString, String replacingString1, String replacementString1, String replacementString2) {
        printingRow.setLength(printingRow.length() - length);
        printingRow.append(appendingString
                .replace(replacingString1, replacementString1)
                .replace("R", replacementString2));
    }

    public @NotNull ArrayList<StringBuilder> drawDrawDecks(@NotNull ArrayList<GameCard> resourcesDeck, @NotNull ArrayList<GameCard> flippedResources, @NotNull ArrayList<GameCard> goldDeck, @NotNull ArrayList<GameCard> flippedGolds) {
        ArrayList<StringBuilder> drawDecks = new ArrayList<>(7);
        ArrayList<GameCard> drawCardDecks = createDrawCardDecks(resourcesDeck, flippedResources, goldDeck, flippedGolds);
        drawTop(drawDecks, drawCardDecks);
        drawMiddle(drawDecks, drawCardDecks);
        drawBottom(drawDecks, drawCardDecks);
        return drawDecks;
    }

    @Contract("_, _, _, _ -> new")
    private @NotNull ArrayList<GameCard> createDrawCardDecks(@NotNull ArrayList<GameCard> resourcesDeck, @NotNull ArrayList<GameCard> flippedResources, @NotNull ArrayList<GameCard> goldDeck, @NotNull ArrayList<GameCard> flippedGolds) {
        return new ArrayList<>() {{
            add(resourcesDeck.getFirst());
            add(flippedResources.getFirst());
            add(flippedResources.getLast());
            add(goldDeck.getFirst());
            add(flippedGolds.getFirst());
            add(flippedGolds.getLast());
        }};
    }

    private void drawTop(ArrayList<StringBuilder> drawDecks, ArrayList<GameCard> drawCardDecks) {
        for (int printIndex = 0; printIndex < 3; printIndex++) {
            StringBuilder printingRow = new StringBuilder();
            deckCardDraw(cornerNotNullTL, cornerNotNullTR, printingRow, printIndex, "S");
            drawTopCards(printingRow, drawCardDecks, printIndex, 1, 3);
            printingRow.append(nullNoCard).append(nullNoCard);
            deckCardDraw(cornerNotNullTL, cornerNotNullTR, printingRow, printIndex, "S");
            drawTopCards(printingRow, drawCardDecks, printIndex, 4, 6);
            drawDecks.add(printingRow);
        }
    }

    private void drawTopCards(StringBuilder printingRow, ArrayList<GameCard> drawCardDecks, int printIndex, int start, int end) {
        for (int cardIndex = start; cardIndex < end; cardIndex++) {
            GameCard card = drawCardDecks.get(cardIndex);
            cardDrawerLeft(card.getTLCorner(), printingRow, printIndex, cornerNullTL, cornerNotNullTL);
            cardDrawerRight(drawCardDecks, card.getTRCorner(), printingRow, printIndex, cardIndex, cornerNullTR, cornerNotNullTR);
        }
    }

    private void drawMiddle(@NotNull ArrayList<StringBuilder> drawDecks, ArrayList<GameCard> drawCardDecks) {
        StringBuilder printingRow = new StringBuilder();
        drawMiddleCards(printingRow, drawCardDecks, 0, 3);
        printingRow.append(nullNoCard).append(nullNoCard);
        drawMiddleCards(printingRow, drawCardDecks, 3, 6);
        drawDecks.add(printingRow);
    }

    private void drawMiddleCards(StringBuilder printingRow, ArrayList<GameCard> drawCardDecks, int start, int end) {
        for (int cardIndex = start; cardIndex < end; cardIndex++)
            printingRow.append("║  x:- ").append(drawCardDecks.get(cardIndex).getType()).append("¦").append(drawCardDecks.get(cardIndex).getSeed()).append(" y:-  ║");
    }

    private void drawBottom(ArrayList<StringBuilder> drawDecks, ArrayList<GameCard> drawCardDecks) {
        for (int printIndex = 0; printIndex < 3; printIndex++) {
            StringBuilder printingRow = new StringBuilder();
            deckCardDraw(cornerNotNullBL, cornerNotNullBR, printingRow, printIndex, "G");
            drawBottomCards(printingRow, drawCardDecks, printIndex, 1, 3);
            printingRow.append(nullNoCard).append(nullNoCard);
            deckCardDraw(cornerNotNullBL, cornerNotNullBR, printingRow, printIndex, "G");
            drawBottomCards(printingRow, drawCardDecks, printIndex, 4, 6);
            drawDecks.add(printingRow);
        }
    }

    private void drawBottomCards(StringBuilder printingRow, ArrayList<GameCard> drawCardDecks, int printIndex, int start, int end) {
        for (int cardIndex = start; cardIndex < end; cardIndex++) {
            GameCard card = drawCardDecks.get(cardIndex);
            cardDrawerLeft(card.getBLCorner(), printingRow, printIndex, cornerNullBL, cornerNotNullBL);
            cardDrawerRight(drawCardDecks, card.getBRCorner(), printingRow, printIndex, cardIndex, cornerNullBR, cornerNotNullBR);
        }
    }

    private void deckCardDraw(String[] cornerLeftNotNull, String[] cornerRightNotNull, StringBuilder printingRow, int printIndex, String target) {
        if (printIndex == 1)
            printingRow.append(cornerLeftNotNull[printIndex].replace("R", " "));
        else
            printingRow.append(cornerLeftNotNull[printIndex]);
        if (printIndex == 1)
            printingRow.append(cornerRightNotNull[printIndex].replace("R", " ").replace(target, " "));
        else
            printingRow.append(cornerRightNotNull[printIndex]);
    }

    public @NotNull ArrayList<StringBuilder> drawHandAndObjectives(ObjectiveCard @NotNull [] objectives, @NotNull ArrayList<GameCard> hand, ObjectiveCard secretObjective) {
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
        for (int printIndex = 0; printIndex < 3; printIndex++) {        //Top
            printingRow = new StringBuilder();
            for (int cardIndex = 0; cardIndex < 2; cardIndex++)
                objectiveHelper(printingRow, printIndex, drawCardDecks.get(cardIndex));
            printingRow.append(nullNoCard);
            for (int cardIndex = 2; cardIndex < 5; cardIndex++) {
                GameCard card = (GameCard) drawCardDecks.get(cardIndex);
                cardDrawerLeft(card.getTLCorner(), printingRow, printIndex, cornerNullTL, cornerNotNullTL);
                cardDrawerRight(drawCardDecks, card.getTRCorner(), printingRow, printIndex, cardIndex, cornerNullTR, cornerNotNullTR);
            }
            printingRow.append(nullNoCard);
            objectiveHelper(printingRow, printIndex, drawCardDecks.get(5));
            handAndObjectives.add(printingRow);
        }
        printingRow = new StringBuilder();   // Middle
        for (int cardIndex = 0; cardIndex < 2; cardIndex++)
            objectiveHelper(printingRow, 3, drawCardDecks.get(cardIndex));
        printingRow.append(nullNoCard);
        for (int cardIndex = 2; cardIndex < 5; cardIndex++)
            printingRow.append("║  x:  ").append(drawCardDecks.get(cardIndex).getType()).append("¦").append(drawCardDecks.get(cardIndex).getId().charAt(1)).append("  y:  ║");
        printingRow.append(nullNoCard);
        objectiveHelper(printingRow, 3, drawCardDecks.get(5));
        handAndObjectives.add(printingRow);
        for (int printIndex = 4; printIndex < 7; printIndex++) {    // Bottom
            printingRow = new StringBuilder();
            for (int cardIndex = 0; cardIndex < 2; cardIndex++)
                objectiveHelper(printingRow, printIndex, drawCardDecks.get(cardIndex));
            printingRow.append(nullNoCard);
            for (int cardIndex = 2; cardIndex < 5; cardIndex++) {
                GameCard card = (GameCard) drawCardDecks.get(cardIndex);
                cardDrawerLeft(card.getBLCorner(), printingRow, printIndex - 4, cornerNullBL, cornerNotNullBL);
                cardDrawerRight(drawCardDecks, card.getBRCorner(), printingRow, printIndex - 4, cardIndex, cornerNullBR, cornerNotNullBR);
            }
            printingRow.append(nullNoCard);
            objectiveHelper(printingRow, printIndex, drawCardDecks.get(5));
            handAndObjectives.add(printingRow);
        }
        return handAndObjectives;
    }

    public void objectiveHelper(@NotNull StringBuilder printingRow, int printIndex, @NotNull Card card) {
        switch (printIndex) {
            case 1:
                printingRow.append(objectiveCard[1].replace("S", String.valueOf(card.getMission().getPoints())));
                break;
            case 3:
                printFirstRequirement(printingRow, card);
                break;
            case 4:
                printMiddle(printingRow, card);
                break;
            case 5:
                printSecondRequirement(printingRow, card);
                break;
            default:
                printingRow.append(objectiveCard[printIndex]);
                break;
        }
    }

    private void printFirstRequirement(@NotNull StringBuilder printingRow, @NotNull Card card) {
        if (card.getMission().getType() == 'h') {
            HardPositionMission mission = (HardPositionMission) card.getMission();
            switch (mission.getXFirstRequirementPosition()) {
                case -1:
                    printingRow.append(objectiveCard[3].replace("  T", mission.getFirstRequirementType() + "  "));
                    break;
                case 1:
                    printingRow.append(objectiveCard[3].replace("T  ", "  " + mission.getFirstRequirementType()));
                    break;
                default:
                    printingRow.append(objectiveCard[3].replace('T', mission.getFirstRequirementType()));
                    break;
            }
        } else
            printingRow.append(objectiveCard[3].replace("T", " "));

    }

    private void printMiddle(@NotNull StringBuilder printingRow, @NotNull Card card) {
        if (card.getMission().getType() == 'h') {
            HardPositionMission mission = (HardPositionMission) card.getMission();
            printingRow.append(objectiveCard[4].replace('G', mission.getMiddle()));
        } else
            printingRow.append(objectiveCard[4].replace(" G ", card.getMission().getRequirementsToString()));
    }

    private void printSecondRequirement(@NotNull StringBuilder printingRow, @NotNull Card card) {
        if (card.getMission().getType() == 'h') {
            HardPositionMission mission = (HardPositionMission) card.getMission();
            switch (mission.getXSecondRequirementPosition()) {
                case -1:
                    printingRow.append(objectiveCard[5].replace("  U", mission.getSecondRequirementType() + "  "));
                    break;
                case 1:
                    printingRow.append(objectiveCard[5].replace("U  ", "  " + mission.getSecondRequirementType()));
                    break;
                default:
                    printingRow.append(objectiveCard[5].replace('U', mission.getSecondRequirementType()));
                    break;
            }
        } else
            printingRow.append(objectiveCard[5].replace("U", " "));
    }


    public @NotNull ArrayList<StringBuilder> drawStatisticsBoard(ArrayList<ArrayList<GameCard>> hands, ArrayList<int[]> resourcesList, @NotNull ArrayList<String> usernames, ArrayList<ObjectiveCard> secrets) {
        ArrayList<StringBuilder> statistics = new ArrayList<>();
        int maxUsernameLength = findMaxUsernameLength(usernames);
        int columnPadding = calculateColumnPadding(maxUsernameLength);
        addAlignedUsernames(statistics, maxUsernameLength, columnPadding, usernames);
        addEmptyLine(statistics);
        addResourcesLabels(statistics, maxUsernameLength, columnPadding, usernames.size());
        addResourceStatistics(statistics, maxUsernameLength, columnPadding, resourcesList);
        addEmptyLine(statistics);
        addHandLabels(statistics, maxUsernameLength, columnPadding, usernames.size());
        addPlayerHands(statistics, hands, maxUsernameLength, columnPadding);
        addEmptyLine(statistics);
        addSecretLabels(statistics, maxUsernameLength, columnPadding, usernames.size());
        addSecretBacks(statistics, secrets, maxUsernameLength, columnPadding);
        return statistics;
    }

    private int findMaxUsernameLength(@NotNull ArrayList<String> usernames) {
        int maxUsernameLength = 0;
        for (String username : usernames) maxUsernameLength = Math.max(maxUsernameLength, username.length());
        return maxUsernameLength;
    }

    private int calculateColumnPadding(int maxUsernameLength) {
        return Math.max(1, nullNoCard.length() - maxUsernameLength - 2);
    }

    private void addAlignedUsernames(ArrayList<StringBuilder> statistics, int maxUsernameLength, int columnPadding, @NotNull ArrayList<String> usernames) {
        StringBuilder headerRow = new StringBuilder();
        for (String username : usernames)
            headerRow.append(String.format("%-" + (maxUsernameLength + columnPadding + 2) + "s", username));
        statistics.add(headerRow);
    }

    private void addEmptyLine(@NotNull ArrayList<StringBuilder> statistics) {
        statistics.add(new StringBuilder());
    }

    private void addResourcesLabels(@NotNull ArrayList<StringBuilder> statistics, int maxUsernameLength, int columnPadding, int usernamesSize) {
        StringBuilder resourcesLabelRow = new StringBuilder();
        resourcesLabelRow.append(String.format("%-" + (maxUsernameLength + columnPadding + 2) + "s", "Resources:").repeat(usernamesSize));
        statistics.add(resourcesLabelRow);
    }

    private void addResourceStatistics(ArrayList<StringBuilder> statistics, int maxUsernameLength, int columnPadding, ArrayList<int[]> resourcesList) {
        String[] resourceNames = {"M", "L", "W", "B", "Q", "P", "I"};
        for (String resourceName : resourceNames) {
            StringBuilder row = new StringBuilder();
            for (int[] ints : resourcesList)
                row.append(String.format("%-" + (maxUsernameLength + columnPadding + 2) + "s", resourceName + ": " + ints[getIndexFromResourceName(resourceName)]));
            statistics.add(row);
        }
    }

    private void addHandLabels(@NotNull ArrayList<StringBuilder> statistics, int maxUsernameLength, int columnPadding, int usernamesSize) {
        StringBuilder handLabelRow = new StringBuilder();
        handLabelRow.append(String.format("%-" + (maxUsernameLength + columnPadding + 2) + "s", "Hand:").repeat(usernamesSize));
        statistics.add(handLabelRow);
    }

    private void addPlayerHands(ArrayList<StringBuilder> statistics, @NotNull ArrayList<ArrayList<GameCard>> hands, int maxUsernameLength, int columnPadding) {
        int maxHandSize = hands.stream().mapToInt(ArrayList::size).max().orElse(0);
        for (int i = 0; i < maxHandSize; i++) {
            StringBuilder handRow = new StringBuilder();
            for (ArrayList<GameCard> hand : hands) {
                if (i < hand.size()) {
                    String backUrl = hand.get(i).getBackUrl();
                    handRow.append(String.format("%-" + (maxUsernameLength + columnPadding + 2) + "s", backUrl.substring(backUrl.length() - 7, backUrl.length() - 5)));
                } else handRow.append(nullNoCard);
            }
            statistics.add(handRow);
        }
    }

    private void addSecretLabels(@NotNull ArrayList<StringBuilder> statistics, int maxUsernameLength, int columnPadding, int usernamesSize) {
        StringBuilder secretLabelRow = new StringBuilder();
        secretLabelRow.append(String.format("%-" + (maxUsernameLength + columnPadding + 2) + "s", "Secret Back:").repeat(usernamesSize));
        statistics.add(secretLabelRow);
    }

    private void addSecretBacks(ArrayList<StringBuilder> statistics, @NotNull ArrayList<ObjectiveCard> secrets, int maxUsernameLength, int columnPadding) {
        StringBuilder secretRow = new StringBuilder();
        for (ObjectiveCard secret : secrets) {
            String backUrl = secret.getBackUrl();
            if (backUrl.charAt(backUrl.length() - 7) != 'o')
                secretRow.append(String.format("%-" + (maxUsernameLength + columnPadding + 2) + "s", backUrl.substring(backUrl.lastIndexOf('/') + 1, backUrl.indexOf('.'))));
            else secretRow.append(String.format("%-" + (maxUsernameLength + columnPadding + 2) + "s", "ob"));
        }
        statistics.add(secretRow);
    }

    private int getIndexFromResourceName(@NotNull String resourceName) {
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

    public ArrayList<StringBuilder> drawLobby(int numPlayers, ArrayList<String> usernames) {
        ArrayList<StringBuilder> lobbyContent = new ArrayList<>();
        String lobbyFile;
        String LOBBY_2_FILE = "src/main/resources/cli/lobby2_page.txt";
        String LOBBY_3_FILE = "src/main/resources/cli/lobby3_page.txt";
        String LOBBY_4_FILE = "src/main/resources/cli/lobby4_page.txt";
        switch (numPlayers) {  // Choose lobbyDraw file based on number of players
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
        try (BufferedReader br = new BufferedReader(new FileReader(lobbyFile))) { // Read content from lobbyDraw file
            String line;
            while ((line = br.readLine()) != null) {
                StringBuilder sb = new StringBuilder(line);
                lobbyContent.add(sb);
            }
        } catch (IOException e) {
            System.err.println("Error reading lobbyDraw file: " + e.getMessage());
        }
        updateLobbyFile(lobbyContent, numPlayers, usernames);
        return lobbyContent;
    }

    private void centerText(@NotNull StringBuilder sb, String oldName, String newName) {  // Method to center text within a StringBuilder
        int index = sb.indexOf(oldName);
        if (index != -1) {
            int oldNameLength = oldName.length();
            int newNameLength = newName.length();
            int paddingLength = Math.max(0, (oldNameLength - newNameLength) / 2);
            String padding = " ".repeat(paddingLength);
            sb.replace(index, index + oldNameLength, padding + newName + padding);
        }
    }

    public void updateLobbyFile(@NotNull ArrayList<StringBuilder> printedLobby, int numPlayers, ArrayList<String> usernames) {     // Method to update lobbyDraw file with current usernames
        if (getUsername(usernames, 0) != null)
            centerText(printedLobby.get(21), "Player 1", getUsername(usernames, 0));
        if (getUsername(usernames, 1) != null)
            centerText(printedLobby.get(21), "Player 2", getUsername(usernames, 1));
        if (numPlayers >= 3 && getUsername(usernames, 2) != null)
            centerText(printedLobby.get(42), "Player 3", getUsername(usernames, 2));
        if (numPlayers == 4 && getUsername(usernames, 3) != null)
            centerText(printedLobby.get(42), "Player 4", getUsername(usernames, 3));
    }

    private @Nullable String getUsername(@NotNull ArrayList<String> usernames, int index) {
        return index < usernames.size() ? usernames.get(index) : null;
    }

    public @NotNull ArrayList<StringBuilder> drawEnd(int numPlayers, ArrayList<String> usernames, ArrayList<Integer> points) {
        ArrayList<StringBuilder> endContent = new ArrayList<>();
        String END_1_FILE = "cli/end1_page.txt";
        readAndPrintFileContent(END_1_FILE, endContent);    // Read and print content of first endDraw file
        endContent.add(new StringBuilder());
        int maxWidth = 115; // Max width as per your requirement
        int maxUsernameWidth = 12; // Max width for usernames
        int maxScoreWidth = 2; // Max width for scores
        for (int i = 0; i < numPlayers; i++) {// Print player names and points
            String username = usernames.get(i);
            int score = points.get(i);
            int usernameWidth = Math.min(username.length(), maxUsernameWidth);    // Calculate the actual width needed for username and score
            int scoreWidth = Math.min(String.valueOf(score).length(), maxScoreWidth);
            int totalWidth = usernameWidth + scoreWidth + 2; // 2 for ": "
            int usernamePadding = Math.max((maxUsernameWidth - usernameWidth) / 2, 0);  // Calculate padding for username and score
            int scorePadding = Math.max(maxScoreWidth - scoreWidth, 0);
            int totalPadding = (maxWidth - totalWidth) / 2; // Calculate total padding for alignment
            StringBuilder playerInfo = new StringBuilder(); // Construct formatted player info string
            playerInfo.append(" ".repeat(totalPadding));
            playerInfo.append(" ".repeat(usernamePadding));
            playerInfo.append(username, 0, usernameWidth); // Ensure max width for username
            playerInfo.append(" : ");
            playerInfo.append(" ".repeat(scorePadding));
            playerInfo.append(score);
            endContent.add(playerInfo); // Add the formatted player info to the list
        }
        String END_2_FILE = "cli/end2_page.txt";
        readAndPrintFileContent(END_2_FILE, endContent); // Read and print content of second endDraw file
        return endContent;
    }

    private void readAndPrintFileContent(String fileName, ArrayList<StringBuilder> content) {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(Objects.requireNonNull(ClassLoader.getSystemResourceAsStream(fileName))))) {
            String line;
            while ((line = br.readLine()) != null) {
                content.add(new StringBuilder(line));
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + fileName + ", " + e.getMessage());
        }
    }
}