package it.polimi.ingsw.client.view;

import it.polimi.ingsw.client.ClientCLI;
import it.polimi.ingsw.server.model.CodexNaturalis;
import it.polimi.ingsw.server.model.Lobby;
import it.polimi.ingsw.server.model.utils.card.Card;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import it.polimi.ingsw.server.model.utils.card.ObjectiveCard;
import it.polimi.ingsw.server.model.utils.card.TerrainCard;
import it.polimi.ingsw.server.model.utils.mission.HardPositionMission;
import it.polimi.ingsw.server.model.utils.mission.ObjectMission;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;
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
    static ClientCLI client;

    public CLIApplication() {
    }

    public static void main(String[] args) throws IOException, InterruptedException {
        start(args);
    }

    /**
     * Launches the CLI application.
     * Displays the starting page and handles user input for various commands like PLAY, QUIT and SAVE.
     */
    public static void start(String[] args) throws IOException, InterruptedException {
        printContent(getStartingFile());
        client.sendMessages("ASKIFEMPTYLOBBY");
        String username = "user";
        String mode = "join";
        int numberOfPlayers = 2;
        Scanner scanner = new Scanner(System.in);
        while (scanner.hasNextLine()) {
            String input = scanner.nextLine().trim();
            if (input.toLowerCase().startsWith("load ")) { // Default mode if no specific command is given
                mode = "load";
                username = input.substring(5);
            } else if (input.toLowerCase().startsWith("play ")) {
                mode = "join";
                username = input.substring(5);
            } else if (input.toLowerCase().startsWith("quit")) {
                mode = "quit";
                break; // Exit the loop if the command is quit
            } else
                username = input;
            if (!username.isEmpty() && Character.isDigit(username.charAt(username.length() - 1))) { // Extract the last character to check for number of players
                numberOfPlayers = Character.getNumericValue(username.charAt(username.length() - 1));
                username = username.substring(0, username.length() - 1).trim();
            }
            if (numberOfPlayers < 2 || numberOfPlayers > 4) {  // Validate number of players
                System.out.println("Please enter a valid Lobby dimension (2-4 players)!");
                continue;
            }
            if (!username.matches("^[a-zA-Z0-9_-]{3,12}$")) // Validate username
                System.out.println("Please enter a valid username (3-12 characters, letters, digits, underscores, hyphens)!");
            else break;
        }
        client.sendMessages("JOINLOBBY", username, mode, numberOfPlayers);
        client.sendMessages("PRINTLOBBYREQUEST");
    }

    public void end(@NotNull Scanner scanner) { // TODO
        scanner.close();
    }

    public static void clearTerminal() throws IOException, InterruptedException {
        if (hasPermission())
            clear();
        else
            for (int i = 0; i < 50; i++)
                System.out.println();
    }

    private static boolean hasPermission() throws IOException {
        Process process = new ProcessBuilder("id", "-u").start();
        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        String userId = reader.readLine();
        int uid = Integer.parseInt(userId.trim());
        return uid == 0;
    }

    private static void clear() throws IOException, InterruptedException {
        if (System.getProperty("os.name").contains("Windows"))
            new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
        else {
            System.out.print("\033[H\033[2J");
            System.out.flush();
        }
    }

    /**
     * Prints the content of a String array to the console with colorization.
     *
     * @param content the array of strings to print
     */
    public static void printContent(String @NotNull [] content) throws IOException, InterruptedException {
        clearTerminal();
        for (String line : content)
            System.out.println(TextColorizer.colorizeString(line)); // Apply coloring before printing
    }

    /**
     * Prints the content of an ArrayList of StringBuilder to the console with colorization.
     *
     * @param content the ArrayList of StringBuilder to print
     */
    public static void printContent(@NotNull ArrayList<StringBuilder> content) throws IOException, InterruptedException {
        clearTerminal();
        System.out.println("sosz4");
        for (StringBuilder line : content)
            System.out.println(TextColorizer.colorizeString(line.toString())); // Apply coloring before printing
    }

    /**
     * Reads the starting page file and returns its content as a String array.
     *
     * @return a String array containing the content of the starting page file
     */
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


    /**
     * Draws the starting secret objectives and returns their string representation.
     *
     * @param secretObjectives the list of secret objective cards
     * @return an ArrayList of StringBuilder representing the drawn secret objectives
     */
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

    /**
     * Draws the CodexNaturalis game board and prints it to the console.
     *
     * @param codex the CodexNaturalis game instance
     */
    public void drawCodexNaturalis(@NotNull CodexNaturalis codex) throws IOException, InterruptedException { // Draw CodexNaturalis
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
        printContent(printingField);
    }

    /**
     * Sorts a list of GameCards by their position, ordering them from top to bottom and from left to right.
     *
     * @param unorderedField the list of unordered GameCards
     * @return a new ArrayList containing the sorted GameCards
     */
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

    /**
     * Finds the index of the first GameCard with an odd Y-coordinate after a given index in a sorted list.
     *
     * @param orderedField      the sorted list of GameCards
     * @param indexCurrentEvenY the index to start the search from
     * @return the index of the first GameCard with an odd Y-coordinate
     * @throws NoSuchElementException if no GameCard with an odd Y-coordinate is found after the given index
     */
    private int indexCurrentOddY(@NotNull ArrayList<GameCard> orderedField, int indexCurrentEvenY) {
        return IntStream.range(indexCurrentEvenY + 1, orderedField.size())
                .filter(i -> orderedField.get(i).getY() % 2 != 0)
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("No odd Y value found after index " + indexCurrentEvenY));
    }

    /**
     * Adjusts the printing row by trimming specified length and appending the provided string if certain conditions are met.
     *
     * @param printingRow the StringBuilder representing the current printing row
     * @param currentX    the current X-coordinate
     * @param minX        the minimum X-coordinate
     * @param length      the length to check for trimming
     * @param str         the string to append if conditions are met
     */
    private void adjustPrintingRow(@NotNull StringBuilder printingRow, int currentX, int minX, int length, String str) {
        if (printingRow.length() >= length && printingRow.substring(printingRow.length() - length).equals(str)) {
            printingRow.setLength(printingRow.length() - 5);
            if (currentX == minX + 1)
                return;
            printingRow.setLength(printingRow.length() - 5);
        }
    }

    /**
     * Checks if the given StringBuilder has a specific pattern.
     * The method checks for at least 22 trailing spaces and the presence of certain characters.
     *
     * @param printingRow the StringBuilder to check
     * @return true if the pattern is found, false otherwise
     */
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

    /**
     * Processes a printing row by trimming it and appending the null card representation if necessary.
     * This method adjusts the printing row based on its content and specific patterns.
     *
     * @param printingRow the StringBuilder to process
     * @param isTrimmed   an array indicating if the row has been trimmed
     */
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

    /**
     * Draws the top even and bottom odd rows of the CodexNaturalis game board.
     *
     * @param codex         the CodexNaturalis game instance
     * @param orderedField  the ordered list of game cards
     * @param printingField the list to store the printed rows
     * @param minX          the minimum X coordinate
     * @param maxX          the maximum X coordinate
     * @param currentY      the current Y coordinate
     * @param indexCurrentY the index of the current Y coordinate
     */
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

    /**
     * Draws the middle rows of the CodexNaturalis game board.
     *
     * @param orderedField  the ordered list of game cards
     * @param printingField the list to store the printed rows
     * @param minX          the minimum X coordinate
     * @param maxX          the maximum X coordinate
     * @param currentY      the current Y coordinate
     * @param indexCurrentY the index of the current Y coordinate
     */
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

    /**
     * Draws the bottom even and top odd rows of the CodexNaturalis game board.
     * Iterates through the ordered field of game cards to construct and print each row.
     *
     * @param codex         the CodexNaturalis game instance
     * @param orderedField  the ordered list of game cards
     * @param printingField the list to store the StringBuilder rows
     * @param minX          the minimum X-coordinate
     * @param maxX          the maximum X-coordinate
     * @param currentY      the current Y-coordinate
     * @param indexCurrentY the current index in the ordered field
     */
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

    /**
     * Handles the drawing of the left side of a GameCard.
     *
     * @param cardLeft      the GameCard to the left
     * @param cornerNull    the array of corner strings to use if the corner is null
     * @param cornerNotNull the array of corner strings to use if the corner is not null
     * @param intersection1 the array of intersection strings to use for the first intersection type
     * @param intersection2 the array of intersection strings to use for the second intersection type
     * @param orderedField  the ordered list of GameCards
     * @param printingRow   the current row being printed
     * @param corner        the corner string
     * @param printIndex    the current print index
     */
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

    /**
     * Handles the drawing of the right side of a GameCard.
     *
     * @param cardRight     the GameCard to the right
     * @param cornerNull    the array of corner strings to use if the corner is null
     * @param cornerNotNull the array of corner strings to use if the corner is not null
     * @param intersection1 the array of intersection strings to use for the first intersection type
     * @param intersection2 the array of intersection strings to use for the second intersection type
     * @param orderedField  the ordered list of GameCards
     * @param printingRow   the current row being printed
     * @param corner        the corner string
     * @param printIndex    the current print index
     * @param cardIndex     the index of the current card
     */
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

    /**
     * Draws the top part of the CodexNaturalis field for the first row of cards.
     *
     * @param codex         the CodexNaturalis object
     * @param orderedField  the ordered list of GameCards
     * @param printingField the list of rows being printed
     * @param minX          the minimum X-coordinate
     * @param maxX          the maximum X-coordinate
     * @param y             the Y-coordinate of the row
     */
    private void firstTopDraw(@NotNull CodexNaturalis codex, ArrayList<GameCard> orderedField, ArrayList<StringBuilder> printingField, int minX, int maxX, int y) {
        drawCodexCardsTopEvenAndBottomOdd(codex, orderedField, printingField, minX, maxX, y, 0);
        drawCodexCardsMiddle(orderedField, printingField, minX, maxX, y, 0);
    }

    /**
     * Draws the bottom part of the CodexNaturalis field for the last row of cards.
     *
     * @param codex         the CodexNaturalis object
     * @param orderedField  the ordered list of GameCards
     * @param printingField the list of rows being printed
     * @param minX          the minimum X-coordinate
     * @param maxX          the maximum X-coordinate
     * @param y             the Y-coordinate of the row
     * @param indexY        the index of the current Y-coordinate
     */
    private void lastBottomDraw(@NotNull CodexNaturalis codex, ArrayList<GameCard> orderedField, ArrayList<StringBuilder> printingField, int minX, int maxX, int y, int indexY) {
        drawCodexCardsMiddle(orderedField, printingField, minX, maxX, y, indexY);
        drawCodexCardsBottomEvenAndTopOdd(codex, orderedField, printingField, minX, maxX, y, indexY);
    }

    /**
     * Generates the string representation of a GameCard for the middle row.
     *
     * @param orderedField the ordered list of GameCards
     * @param cardIndex    the index of the current card
     * @return the string representation of the card for the middle row
     */
    @NotNull
    private String middleHelper(@NotNull ArrayList<GameCard> orderedField, int cardIndex) {
        return "║" + ((orderedField.get(cardIndex).getX() < -9) ? "" : " ") + ((orderedField.get(cardIndex).getX() < 0 || orderedField.get(cardIndex).getX() > 9) ? "x:" : "x: ") + orderedField.get(cardIndex).getX() + " " + ((orderedField.get(cardIndex).getType() == 't') ? "⌠" + orderedField.get(cardIndex).getType() + "⌡" : orderedField.get(cardIndex).getType() + "¦" + orderedField.get(cardIndex).getSeed()) + " y:" + ((orderedField.get(cardIndex).getY() < 0 || orderedField.get(cardIndex).getY() > 9) ? "" : " ") + orderedField.get(cardIndex).getY() + ((orderedField.get(cardIndex).getY() < -9) ? "" : " ") + "║";
    }

    /**
     * Draws the left corner of a GameCard.
     *
     * @param cornerLeft        the string representing the left corner
     * @param printingRow       the current row being printed
     * @param printIndex        the current print index
     * @param cornerNullLeft    the array of strings to use if the corner is null
     * @param cornerNotNullLeft the array of strings to use if the corner is not null
     */
    private void cardDrawerLeft(@NotNull String cornerLeft, @NotNull StringBuilder printingRow, int printIndex, String[] cornerNullLeft, String[] cornerNotNullLeft) {
        if (cornerLeft.equals("N"))// LEFT CORNER
            printingRow.append(cornerNullLeft[printIndex]);
        else if (printIndex == 1)
            printingRow.append(cornerNotNullLeft[printIndex].replace("R", cornerLeft));
        else printingRow.append(cornerNotNullLeft[printIndex]);
    }

    /**
     * Draws the right corner of a GameCard.
     *
     * @param orderedField       the ordered list of cards
     * @param cornerRight        the string representing the right corner
     * @param printingRow        the current row being printed
     * @param printIndex         the current print index
     * @param cardIndex          the index of the current card
     * @param cornerNullRight    the array of strings to use if the corner is null
     * @param cornerNotNullRight the array of strings to use if the corner is not null
     */
    private void cardDrawerRight(@NotNull ArrayList<? extends Card> orderedField, @NotNull String cornerRight, @NotNull StringBuilder printingRow, int printIndex, int cardIndex, String[] cornerNullRight, String[] cornerNotNullRight) {
        if (cornerRight.equals("N")) // RIGHT CORNER
            replacerHelper(orderedField, "", printingRow, printIndex, cardIndex, cornerNullRight);
        else
            replacerHelper(orderedField, cornerRight, printingRow, printIndex, cardIndex, cornerNotNullRight);
    }

    /**
     * Helper method to draw an even-positioned GameCard.
     *
     * @param orderedField       the ordered list of cards
     * @param cornerLeft         the string representing the left corner
     * @param cornerRight        the string representing the right corner
     * @param printingRow        the current row being printed
     * @param printIndex         the current print index
     * @param currentX           the current X-coordinate
     * @param minX               the minimum X-coordinate
     * @param cardIndex          the index of the current card
     * @param cornerNullLeft     the array of strings to use if the left corner is null
     * @param cornerNotNullLeft  the array of strings to use if the left corner is not null
     * @param cornerNullRight    the array of strings to use if the right corner is null
     * @param cornerNotNullRight the array of strings to use if the right corner is not null
     */
    private void codexHelperEvenCard(@NotNull ArrayList<? extends Card> orderedField, @NotNull String cornerLeft, String cornerRight, @NotNull StringBuilder printingRow, int printIndex, int currentX, int minX, int cardIndex, String[] cornerNullLeft, String[] cornerNotNullLeft, String[] cornerNullRight, String[] cornerNotNullRight) {
        adjustPrintingRow(printingRow, currentX, minX, 17, "                 ");
        if (cornerLeft.length() == 1)
            cardDrawerLeft(cornerLeft, printingRow, printIndex, cornerNullLeft, cornerNotNullLeft);
        if (cornerRight.length() == 1)
            cardDrawerRight(orderedField, cornerRight, printingRow, printIndex, cardIndex, cornerNullRight, cornerNotNullRight);
    }

    /**
     * Helper method to draw an odd-positioned GameCard.
     *
     * @param codex              the CodexNaturalis object
     * @param currentX           the current X-coordinate
     * @param currentY           the current Y-coordinate
     * @param card               the current GameCard
     * @param minX               the minimum X-coordinate
     * @param printIndex         the current print index
     * @param orderedField       the ordered list of GameCards
     * @param printingRow        the current row being printed
     * @param cornerLeft         the string representing the left corner
     * @param cornerRight        the string representing the right corner
     * @param cornerNullLeft     the array of strings to use if the left corner is null
     * @param cornerNullRight    the array of strings to use if the right corner is null
     * @param cornerNotNullLeft  the array of strings to use if the left corner is not null
     * @param cornerNotNullRight the array of strings to use if the right corner is not null
     * @param intersectionRight1 the array of strings to use for the first intersection type on the right
     * @param intersectionLeft1  the array of strings to use for the first intersection type on the left
     * @param intersectionLeft2  the array of strings to use for the second intersection type on the left
     * @param intersectionRight2 the array of strings to use for the second intersection type on the right
     */
    private void codexHelperOddCard(@NotNull CodexNaturalis codex, int currentX, int currentY, GameCard card, int minX, int printIndex, @NotNull ArrayList<GameCard> orderedField, @NotNull StringBuilder printingRow, String cornerLeft, String cornerRight, String[] cornerNullLeft, String[] cornerNullRight, String[] cornerNotNullLeft, String[] cornerNotNullRight, String[] intersectionRight1, String[] intersectionLeft1, String[] intersectionLeft2, String[] intersectionRight2) {
        int cardAboveIndex = orderedField.indexOf(card);
        GameCard cardRight = codex.searchCardWithPosition("#" + (currentX + 1) + "|" + currentY);
        GameCard cardLeft = codex.searchCardWithPosition("#" + (currentX - 1) + "|" + currentY);
        adjustPrintingRow(printingRow, currentX, minX, 8, "        ");
        leftHelper(cardLeft, cornerNullLeft, cornerNotNullLeft, intersectionRight1, intersectionLeft1, orderedField, printingRow, cornerLeft, printIndex);
        rightHelper(cardRight, cornerNullRight, cornerNotNullRight, intersectionLeft2, intersectionRight2, orderedField, printingRow, cornerRight, printIndex, cardAboveIndex);
    }

    /**
     * Helper method to replace parts of the printing row with specific strings.
     *
     * @param orderedField    the ordered list of cards
     * @param replacingString the string to replace with
     * @param printingRow     the current row being printed
     * @param printIndex      the current print index
     * @param cardIndex       the index of the current card
     * @param cornerRight     the array of strings to use for the right corner
     */
    private void replacerHelper(@NotNull ArrayList<? extends Card> orderedField, String replacingString, StringBuilder printingRow, int printIndex, int cardIndex, String @NotNull [] cornerRight) {
        if (printIndex == 1)
            if (cornerRight[printIndex].charAt(0) == 'S')
                scoreHelper(orderedField, printingRow, printIndex, cardIndex, cornerRight, replacingString);
            else
                missionHelper(orderedField, printingRow, printIndex, cardIndex, cornerRight, replacingString);
        else printingRow.append(cornerRight[printIndex]);
    }

    /**
     * Helps draw the score part of a card.
     *
     * @param orderedField    the ordered list of cards
     * @param printingRow     the current row being printed
     * @param printIndex      the current print index
     * @param cardIndex       the index of the current card
     * @param cornerRight     the array of strings to use for the right corner
     * @param replacingString the string to replace with
     */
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

    /**
     * Helps draw the mission part of a card.
     *
     * @param orderedField    the ordered list of cards
     * @param printingRow     the current row being printed
     * @param printIndex      the current print index
     * @param cardIndex       the index of the current card
     * @param cornerRight     the array of strings to use for the right corner
     * @param replacingString the string to replace with
     */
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

    /**
     * Replaces parts of a string with specific strings.
     *
     * @param printingRow        the current row being printed
     * @param appendingString    the string to append
     * @param replacingString1   the string to replace
     * @param replacementString1 the replacement string
     * @param replacementString2 the replacement string
     */
    private void resourceReplacer(@NotNull StringBuilder printingRow, @NotNull String appendingString, String replacingString1, String replacementString1, String replacementString2) {
        printingRow.append(appendingString
                .replace(replacingString1, replacementString1)
                .replace("R", replacementString2));
    }

    /**
     * Replaces parts of a string with specific strings, trimming the string by a given length.
     *
     * @param length             the length to trim
     * @param printingRow        the current row being printed
     * @param appendingString    the string to append
     * @param replacingString1   the string to replace
     * @param replacementString1 the replacement string
     * @param replacementString2 the replacement string
     */
    private void resourceReplacer(int length, @NotNull StringBuilder printingRow, @NotNull String appendingString, String replacingString1, String replacementString1, String replacementString2) {
        printingRow.setLength(printingRow.length() - length);
        printingRow.append(appendingString
                .replace(replacingString1, replacementString1)
                .replace("R", replacementString2));
    }

    /**
     * Draws the draw decks for the top part.
     */
    public @NotNull ArrayList<StringBuilder> drawDrawDecks(@NotNull ArrayList<GameCard> resourcesDeck, @NotNull ArrayList<GameCard> flippedResources, @NotNull ArrayList<GameCard> goldDeck, @NotNull ArrayList<GameCard> flippedGolds) {
        ArrayList<StringBuilder> drawDecks = new ArrayList<>(7);
        ArrayList<GameCard> drawCardDecks = createDrawCardDecks(resourcesDeck, flippedResources, goldDeck, flippedGolds);
        drawTop(drawDecks, drawCardDecks);
        drawMiddle(drawDecks, drawCardDecks);
        drawBottom(drawDecks, drawCardDecks);
        return drawDecks;
    }

    /**
     * Creates the list of draw card decks.
     *
     * @param resourcesDeck    the deck of resource cards
     * @param flippedResources the flipped resource cards
     * @param goldDeck         the deck of gold cards
     * @param flippedGolds     the flipped gold cards
     * @return the list of draw card decks
     */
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

    /**
     * Draws the top part of the draw decks.
     *
     * @param drawDecks     the list of draw decks
     * @param drawCardDecks the list of cards for drawing
     */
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

    /**
     * Draws the top cards for the draw decks.
     *
     * @param printingRow   the current row being printed
     * @param drawCardDecks the list of cards for drawing
     * @param printIndex    the current print index
     * @param start         the starting index for drawing cards
     * @param end           the ending index for drawing cards
     */
    private void drawTopCards(StringBuilder printingRow, ArrayList<GameCard> drawCardDecks, int printIndex, int start, int end) {
        for (int cardIndex = start; cardIndex < end; cardIndex++) {
            GameCard card = drawCardDecks.get(cardIndex);
            cardDrawerLeft(card.getTLCorner(), printingRow, printIndex, cornerNullTL, cornerNotNullTL);
            cardDrawerRight(drawCardDecks, card.getTRCorner(), printingRow, printIndex, cardIndex, cornerNullTR, cornerNotNullTR);
        }
    }

    /**
     * Draws the middle part of the draw decks.
     *
     * @param drawDecks     the list of draw decks
     * @param drawCardDecks the list of cards for drawing
     */
    private void drawMiddle(@NotNull ArrayList<StringBuilder> drawDecks, ArrayList<GameCard> drawCardDecks) {
        StringBuilder printingRow = new StringBuilder();
        drawMiddleCards(printingRow, drawCardDecks, 0, 3);
        printingRow.append(nullNoCard).append(nullNoCard);
        drawMiddleCards(printingRow, drawCardDecks, 3, 6);
        drawDecks.add(printingRow);
    }

    /**
     * Draws the middle cards for the draw decks.
     *
     * @param printingRow   the current row being printed
     * @param drawCardDecks the list of cards for drawing
     * @param start         the starting index for drawing cards
     * @param end           the ending index for drawing cards
     */
    private void drawMiddleCards(StringBuilder printingRow, ArrayList<GameCard> drawCardDecks, int start, int end) {
        for (int cardIndex = start; cardIndex < end; cardIndex++)
            printingRow.append("║  x:- ").append(drawCardDecks.get(cardIndex).getType()).append("¦").append(drawCardDecks.get(cardIndex).getSeed()).append(" y:-  ║");
    }

    /**
     * Draws the bottom part of the draw decks.
     *
     * @param drawDecks     the list of draw decks
     * @param drawCardDecks the list of cards for drawing
     */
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

    /**
     * Draws the bottom cards for the draw decks.
     *
     * @param printingRow   the current row being printed
     * @param drawCardDecks the list of cards for drawing
     * @param printIndex    the current print index
     * @param start         the starting index for drawing cards
     * @param end           the ending index for drawing cards
     */
    private void drawBottomCards(StringBuilder printingRow, ArrayList<GameCard> drawCardDecks, int printIndex, int start, int end) {
        for (int cardIndex = start; cardIndex < end; cardIndex++) {
            GameCard card = drawCardDecks.get(cardIndex);
            cardDrawerLeft(card.getBLCorner(), printingRow, printIndex, cornerNullBL, cornerNotNullBL);
            cardDrawerRight(drawCardDecks, card.getBRCorner(), printingRow, printIndex, cardIndex, cornerNullBR, cornerNotNullBR);
        }
    }

    /**
     * Draws a card deck.
     *
     * @param cornerLeftNotNull  the array of strings for the left corner
     * @param cornerRightNotNull the array of strings for the right corner
     * @param printingRow        the current row being printed
     * @param printIndex         the current print index
     * @param target             the target string
     */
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

    /**
     * Draws the hand and objectives layout.
     *
     * @param objectives      the array of objective cards
     * @param hand            the list of cards in the hand
     * @param secretObjective the secret objective card
     * @return the list of strings representing the drawn hand and objectives
     */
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

    /**
     * Helper method for drawing objectives based on the print index.
     *
     * @param printingRow the current row being printed
     * @param printIndex  the current print index
     * @param card        the card to print
     */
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

    /**
     * Prints the first requirement of the card mission.
     *
     * @param printingRow the current row being printed
     * @param card        the card
     */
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

    /**
     * Prints the middle part of the card.
     *
     * @param printingRow the current row being printed
     * @param card        the card
     */
    private void printMiddle(@NotNull StringBuilder printingRow, @NotNull Card card) {
        if (card.getMission().getType() == 'h')
            printingRow.append(objectiveCard[4].replace('G', ((HardPositionMission) card.getMission()).getMiddle()));
        else
            printingRow.append(objectiveCard[4].replace(" G ", ((ObjectMission) card.getMission()).getSeedsToString()));
    }

    /**
     * Prints the second requirement of the card mission.
     *
     * @param printingRow the current row being printed
     * @param card        the card
     */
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

    /**
     * Draws the statistics board.
     *
     * @param hands         the list of hands for each player
     * @param resourcesList the list of resources for each player
     * @param usernames     the list of usernames
     * @param secrets       the list of secret objectives for each player
     * @return the list of strings representing the drawn statistics board
     */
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

    /**
     * Finds the maximum length among the usernames.
     *
     * @param usernames the list of usernames
     * @return the maximum length among the usernames
     */
    private int findMaxUsernameLength(@NotNull ArrayList<String> usernames) {
        int maxUsernameLength = 0;
        for (String username : usernames) maxUsernameLength = Math.max(maxUsernameLength, username.length());
        return maxUsernameLength;
    }

    /**
     * Calculates the column padding based on the maximum username length.
     *
     * @param maxUsernameLength the maximum length among the usernames
     * @return the calculated column padding
     */
    private int calculateColumnPadding(int maxUsernameLength) {
        return Math.max(1, nullNoCard.length() - maxUsernameLength - 2);
    }

    /**
     * Adds aligned usernames to the statistics board.
     *
     * @param statistics        the list of strings representing the statistics board
     * @param maxUsernameLength the maximum length among the usernames
     * @param columnPadding     the calculated column padding
     * @param usernames         the list of usernames
     */
    private void addAlignedUsernames(ArrayList<StringBuilder> statistics, int maxUsernameLength, int columnPadding, @NotNull ArrayList<String> usernames) {
        StringBuilder headerRow = new StringBuilder();
        for (String username : usernames)
            headerRow.append(String.format("%-" + (maxUsernameLength + columnPadding + 2) + "s", username));
        statistics.add(headerRow);
    }

    /**
     * Adds an empty line to the statistics board.
     *
     * @param statistics the list of strings representing the statistics board
     */
    private void addEmptyLine(@NotNull ArrayList<StringBuilder> statistics) {
        statistics.add(new StringBuilder());
    }

    /**
     * Adds resource labels to the statistics board.
     *
     * @param statistics        the list of strings representing the statistics board
     * @param maxUsernameLength the maximum length among the usernames
     * @param columnPadding     the calculated column padding
     * @param usernamesSize     the number of usernames
     */
    private void addResourcesLabels(@NotNull ArrayList<StringBuilder> statistics, int maxUsernameLength, int columnPadding, int usernamesSize) {
        StringBuilder resourcesLabelRow = new StringBuilder();
        resourcesLabelRow.append(String.format("%-" + (maxUsernameLength + columnPadding + 2) + "s", "Resources:").repeat(usernamesSize));
        statistics.add(resourcesLabelRow);
    }

    /**
     * Adds resource statistics to the statistics board.
     *
     * @param statistics        the list of strings representing the statistics board
     * @param maxUsernameLength the maximum length among the usernames
     * @param columnPadding     the calculated column padding
     * @param resourcesList     the list of resource statistics for each player
     */
    private void addResourceStatistics(ArrayList<StringBuilder> statistics, int maxUsernameLength, int columnPadding, ArrayList<int[]> resourcesList) {
        String[] resourceNames = {"M", "L", "W", "B", "Q", "P", "I"};
        for (String resourceName : resourceNames) {
            StringBuilder row = new StringBuilder();
            for (int[] ints : resourcesList)
                row.append(String.format("%-" + (maxUsernameLength + columnPadding + 2) + "s", resourceName + ": " + ints[getIndexFromResourceName(resourceName)]));
            statistics.add(row);
        }
    }

    /**
     * Adds hand labels to the statistics board.
     *
     * @param statistics        the list of strings representing the statistics board
     * @param maxUsernameLength the maximum length among the usernames
     * @param columnPadding     the calculated column padding
     * @param usernamesSize     the number of usernames
     */
    private void addHandLabels(@NotNull ArrayList<StringBuilder> statistics, int maxUsernameLength, int columnPadding, int usernamesSize) {
        StringBuilder handLabelRow = new StringBuilder();
        handLabelRow.append(String.format("%-" + (maxUsernameLength + columnPadding + 2) + "s", "Hand:").repeat(usernamesSize));
        statistics.add(handLabelRow);
    }

    /**
     * Adds player hands to the statistics board.
     *
     * @param statistics        the list of strings representing the statistics board
     * @param hands             the list of hands for each player
     * @param maxUsernameLength the maximum length among the usernames
     * @param columnPadding     the calculated column padding
     */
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

    /**
     * Adds secret labels to the statistics board.
     *
     * @param statistics        the list of strings representing the statistics board
     * @param maxUsernameLength the maximum length among the usernames
     * @param columnPadding     the calculated column padding
     * @param usernamesSize     the number of usernames
     */
    private void addSecretLabels(@NotNull ArrayList<StringBuilder> statistics, int maxUsernameLength, int columnPadding, int usernamesSize) {
        StringBuilder secretLabelRow = new StringBuilder();
        secretLabelRow.append(String.format("%-" + (maxUsernameLength + columnPadding + 2) + "s", "Secret Back:").repeat(usernamesSize));
        statistics.add(secretLabelRow);
    }

    /**
     * Adds secret backs to the statistics board.
     *
     * @param statistics        the list of strings representing the statistics board
     * @param secrets           the list of secret objectives for each player
     * @param maxUsernameLength the maximum length among the usernames
     * @param columnPadding     the calculated column padding
     */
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

    /**
     * Finds the index of the resource from its name.
     *
     * @param resourceName the name of the resource
     * @return the index of the resource
     * @throws IllegalStateException if the resource name is invalid
     */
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

    /**
     * Draws the lobby based on the number of players and usernames.
     *
     * @param numPlayers the number of players
     * @param usernames  the list of usernames
     * @return the list of strings representing the drawn lobby
     */
    public ArrayList<StringBuilder> drawLobby(int numPlayers, ArrayList<String> usernames) {
        ArrayList<StringBuilder> lobbyContent = new ArrayList<>();
        System.out.println("sozfin");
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

    /**
     * Centers text within a StringBuilder.
     *
     * @param sb      the StringBuilder containing the text
     * @param oldName the old text to be replaced
     * @param newName the new text to be inserted
     */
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

    /**
     * Updates the lobby file with current usernames.
     *
     * @param printedLobby the printed lobby content
     * @param numPlayers   the number of players
     * @param usernames    the list of usernames
     */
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

    /**
     * Gets the username from the list of usernames at the specified index.
     *
     * @param usernames the list of usernames
     * @param index     the index
     * @return the username at the specified index, or null if the index is out of bounds
     */
    private @Nullable String getUsername(@NotNull ArrayList<String> usernames, int index) {
        return index < usernames.size() ? usernames.get(index) : null;
    }

    /**
     * Draws the end content.
     *
     * @param numPlayers the number of players
     * @param usernames  the list of usernames
     * @param points     the list of points
     * @return the list of strings representing the end content
     */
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

    /**
     * Reads and prints file content into the list of strings.
     *
     * @param fileName the name of the file
     * @param content  the list of strings to store the file content
     */
    private void readAndPrintFileContent(String fileName, ArrayList<StringBuilder> content) {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(Objects.requireNonNull(ClassLoader.getSystemResourceAsStream(fileName))))) {
            String line;
            while ((line = br.readLine()) != null)
                content.add(new StringBuilder(line));
        } catch (IOException e) {
            System.err.println("Error reading file: " + fileName + ", " + e.getMessage());
        }
    }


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

        /**
         * Colorizes the input string based on predefined patterns.
         *
         * @param str the input string
         * @return the colorized string
         */
        public static @NotNull String colorizeString(String str) {
            str = applyPrecedenceSubstitutions(str);  // Apply substitutions with precedence
            str = applyRemainingSubstitutions(str); // Apply remaining substitutions and Easter Eggs
            return str;
        }

        /**
         * Applies remaining substitutions to the input string based on predefined patterns.
         *
         * @param str the input string to apply substitutions to
         * @return the string with remaining substitutions applied
         */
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

        /**
         * Applies precedence-based substitutions to the input string based on predefined patterns.
         * This method applies substitutions with higher precedence over the remaining substitutions.
         *
         * @param str the input string to apply substitutions to
         * @return the string with precedence-based substitutions applied
         */
        private static @NotNull String applyPrecedenceSubstitutions(String str) {
            // Apply remaining substitutions
            str = str.replaceAll("(?i)(mushroom|m)", RED + "$1" + RESET);
            str = str.replaceAll("(?i)(butterfly|b)", LIGHT_PURPLE + "$1" + RESET);
            str = str.replaceAll("(?i)(leaf|l)", GREEN + "$1" + RESET);
            str = str.replaceAll("(?i)(wolf|w)", BLUE + "$1" + RESET);
            str = str.replaceAll("(?i)(gold|g)", GOLD + "$1" + RESET);
            str = str.replaceAll("(?i)(terrain|initial|t)", SAND + "$1" + RESET);
            str = str.replaceAll("(?i)(resources|resource|r)", SILVER + "$1" + RESET);
            str = str.replaceAll("(?i)(ink|i)", PURPLE + "$1" + RESET);
            str = str.replaceAll("(?i)(parchment|p)", YELLOW_OCHRE + "$1" + RESET);
            str = str.replaceAll("(?i)(quill|q)", SILVER + "$1" + RESET);
            str = str.replace("©", DARK_GRAY + "©" + RESET);
            return str;
        }
    }

    public void drawPlayers() {
        //TODO
    }

    public void myTurn(boolean isEnding) {
        if (isEnding)
            System.out.println("IT'S YOUR TURN! (LAST TURN)");
        else
            System.out.println("IT'S YOUR TURN!");
    }

    public void waitYourTurn(@NotNull String username) {
        System.out.println("IT'S " + username.toUpperCase() + "'S TURN");
    }

    public static void setClient(ClientCLI clientParam) {
        client = clientParam;
    }

    public static Lobby getLobby() {
        return client.getLobby();
    }

}