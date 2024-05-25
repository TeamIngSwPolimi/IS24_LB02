package it.polimi.ingsw.client;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import it.polimi.ingsw.client.view.CLIApplication;
import it.polimi.ingsw.server.ConnectionUtil;
import it.polimi.ingsw.server.model.Lobby;
import it.polimi.ingsw.server.model.User;
import it.polimi.ingsw.server.model.utils.Board;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.io.*;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;


public class ClientCLI extends Client implements Runnable {
    private static Terminal terminal;
    private static Screen screen;
    private static TextGraphics textGraphics;
    private final CLIApplication cliApplication;
    private ArrayList<StringBuilder> printedLobby;
    private boolean isLobbyClosed;

    public ClientCLI(@NotNull Socket socket) throws IOException {
        this.cliApplication = new CLIApplication();
        this.disconnection = false;
        player = new User();
        this.socket = socket;
        out = new ObjectOutputStream(socket.getOutputStream());
        in = new ObjectInputStream(socket.getInputStream());
        printedLobby = null;
        isLobbyClosed = false;
    }

    public static void launch(String[] args) throws IOException, InterruptedException {
        conn = new ConnectionUtil();
        Socket socket = new Socket(conn.host, conn.port);
        ClientCLI client = new ClientCLI(socket);
        client.sendMessages("CONNECTION");
        initializeTerminal();
        Thread thread = new Thread(client);
        thread.start();
        CLIApplication.setClient(client);
        CLIApplication.main(args);
    }

    @Override
    public void handleResponse(@NotNull List<Object> streamObjects) throws IOException, ClassNotFoundException, InterruptedException {

        //// IF "QUIT" anytime => player disconnects
        //// IF MASTER => QUIT/STOP will stop the game
        //// IF SAVE anytime => will create a JSON with the state of the game
        ////// ELSE => LOBBY
        // System.out.println(streamObjects.getFirst().toString());
        switch (streamObjects.getFirst().toString()) {
            case "PING":
                pongServer();
                break;
            case "RESPONSELOBBYEMPTY":
                if (lobby != null)
                    responseLobbyEmpty((boolean) streamObjects.get(1));
                break;
            case "UPDATEBOARD":
                if (lobby.getPlayers().contains(player))
                    updateBoard((Board) streamObjects.get(1));
                break;
            case "UPDATELOBBY":
                updateLobbyChangeScene((Lobby) streamObjects.get(1));
                break;
            case "USERNAMETAKEN":
                Scanner scanner = new Scanner(System.in);
                String[] userInputs = startingInputs();
                scanner.close();
                sendMessages("JOINLOBBY", userInputs[0], userInputs[1], Integer.parseInt(userInputs[2]));
                break;
            case "LOBBYCLOSED":
                showLobbyClosed();
                break;
            case "FINALUPDATELOBBY":
                //  if (lobby.getPlayers().contains(player))
                updateLobby((Lobby) streamObjects.get(1));
                break;
            case "PRINTSTATISTICS":
                if (lobby.getPlayers().contains(player))
                    printStatistics();
                break;
            case "UPDATEPLAYER":
                updatePlayer((User) streamObjects.get(1));
                break;
            case "UPDATEPLAYERFROMLOBBY":
                updatePlayerFromLobby((Lobby) streamObjects.get(1));
                break;
            case "SHOWALERT":
                if (lobby.getPlayers().contains(player))
                    showAlert((String) streamObjects.get(1));
                break;
            case "STARTGAME":
                if (lobby.getPlayers().contains(player))
                    startGame();
            case "SHOWBACKSECRETOBJECTIVE":

                //  if (lobby.getPlayers().contains(player))
                //cliApplication.drawStartingSecretObjectives(); TODO
                break;
            case "STARTTURN":
                if (lobby.getPlayers().contains(player))
                    startTurn((String) streamObjects.get(1), (boolean) streamObjects.get(2));
                break;
            case "HANDCARDFLIPPEDRESPONSE":
                if (lobby.getPlayers().contains(player))
                    handCardFlippedResponse((GameCard) streamObjects.get(1), (int) streamObjects.get(2));
                break;
            case "DRAWCARD":
                if (lobby.getPlayers().contains(player))
                    drawCard();
                break;
            case "RESOURCEDECKEMPTY":
                //if (lobby.getPlayers().contains(player))
                //resourceDeckEmpty();
                break;
            case "GOLDDECKEMPTY":
                // if (lobby.getPlayers().contains(player))
                //goldDeckEmpty();
                break;
            case "MAKEFLIPPEDRESOURCECARDINVISIBLE":
                break;
            case "MAKEFLIPPEDGOLDCARDINVISIBLE":
                break;
            case "ENDGAME":
                if (lobby.getPlayers().contains(player))
                    endGame();
                break;
            case "GOTORESULTSCREEN":
                if (lobby.getPlayers().contains(player))
                    goToResultScreen();
                break;
            case "CLOSE":
                closeTerminal();
                close();
                break;

            default:
                break;
        }
    }

    private void showLobbyClosed() throws IOException, InterruptedException {
        sendMessages("UPDATELOBBYREQUEST");
        isLobbyClosed = true;
    }

    public static void initializeTerminal() throws IOException {
        DefaultTerminalFactory terminalFactory = new DefaultTerminalFactory();
        terminal = terminalFactory.createTerminal();
        screen = terminalFactory.createScreen();
        screen.startScreen();
        textGraphics = screen.newTextGraphics();
        terminal.addResizeListener((terminal, newSize) -> {
            screen.doResizeIfNecessary();
            try {
                screen.refresh();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
    }

    public void closeTerminal() throws IOException {
        if (screen != null)
            screen.stopScreen();
        if (terminal != null)
            terminal.close();
    }

    private void responseLobbyEmpty(boolean lobbyAlreadyExists) throws IOException, InterruptedException {

        screen.clear(); // Clear the screen

        if (!lobby.getPlayers().contains(player)) {

            printContent(getStartingFile()); // Print content

            if (lobbyAlreadyExists) {   // Print messages
                textGraphics.putString(0, 0, "A lobby already exists, join it!");
            } else if (isLobbyClosed && lobby.getPlayers().contains(player)) {
                textGraphics.putString(0, 0, "The lobby has been closed by the master, create a new lobby!");
                isLobbyClosed = false;
            } else {
                textGraphics.putString(0, 0, "A lobby doesn't exist yet, create one!");
            }
        }


        screen.refresh();    // Refresh the screen to show changes
    }

    /**
     * show alert into TUI
     */
    public void showAlert(String alert) {
        if (!(Objects.equals(alert, "a lobby has just been created") && player.isMaster()))
            System.out.println(alert);
    }

    public void startGame() throws IOException, InterruptedException {
        sendMessages("UPDATEPLAYERONCLIENTHANDLER", player);
        cliApplication.drawPlayers();
        for (int i = 0; i < 5; i++)
            System.out.println();
        printContent(cliApplication.drawDrawDecks(board.getResourceDeck(), board.getFlippedResourceCards(), board.getGoldDeck(), board.getFlippedGoldCards()));
        cliApplication.drawCodexNaturalis(player.getCodex());
        //cliApplication.drawHandAndObjectives(board.getObjectiveCards(), player.getHand(),null); TODO case no secret objective

    }

    public void startTurn(String currentPlayerUsername, boolean isEnding) {
        if (Objects.equals(player.getUsername(), currentPlayerUsername))
            cliApplication.myTurn(isEnding);
        else
            cliApplication.waitYourTurn(currentPlayerUsername);
    }

    public void handCardFlippedResponse(@NotNull GameCard handCard, int index) {
        player.getHand().get(index).setFlip(handCard.isFlipped());
        player.getHand().get(index).setPlaceable(handCard.isPlaceable());
        // TODO
        //mainGameController.handPlayerPreparation();
    }


    public void printStatistics() {
        cliApplication.drawStatisticsBoard(lobby.getAllHands(), lobby.getAllResources(), lobby.getPlayersUsernames(), lobby.getAllSecretsBack());
    }

    @Override
    public void drawCard() {
        // TODO
    }

    @Override
    public void endGame() {
        System.out.println("CALCULATING OBJECTIVE POINTS...");
    }

    @Override
    public void goToResultScreen() {
        CLIApplication.setClient(this);
        System.out.println("GAME ENDED");
        System.out.println("go to result screen");
        // aspetto il comando da decidere per andare in result screen
    }

    @Override
    public void updateLobby(Lobby lobbyParam) {
        lobby = lobbyParam;
    }

    @Override
    public void updateLobbyChangeScene(Lobby lobby) throws IOException, InterruptedException {
        updateLobby(lobby);
        if (lobby.isWaiting() && lobby.getPlayers().contains(player)) {
            screen.clear(); // Clear the screen using Lanterna
            if (printedLobby != null) {  // Print the content using Lanterna
                printContent(cliApplication.updateLobbyFile(printedLobby, lobby.getNumOfPlayers(), lobby.getPlayersUsernames()));
                printedLobby = null;
            } else {
                printedLobby = cliApplication.drawLobby(lobby.getLobbySize(), lobby.getPlayersUsernames());
                printContent(printedLobby);
            }
            screen.refresh();  // Refresh the screen to show changes
            waitingRoomInputs();
        }
    }

    public void updatePlayer(User playerParam) {
        player = playerParam;
    }

    public void updateBoard(Board boardParam) {
        board = boardParam;
        //cliApplication.drawDrawDecks(board.getResourceDeck(),board.getFlippedResourceCards(),board.getGoldDeck(),board.getFlippedGoldCards());
    }

    @Contract(" -> new")
    public static String @NotNull [] startingInputs() throws IOException {
        String username = "user";
        String mode = "join";
        int numberOfPlayers = 2;

        while (true) {
            terminal.clearScreen();
            terminal.setCursorPosition(0, 0);
            terminal.flush();

            terminal.putString("Type  'play' and insert a username and the lobby size (2-4 players) if you want to start a game or join one.");
            terminal.flush();
            terminal.putString(" * Name must be alphanumerical (3-12 characters, letters, digits, underscores, hyphens).");
            terminal.flush();
            terminal.putString("ex.    play john-doe1_0- 3");

            // change

            String input = lanternaInputManager();

            if (input.toLowerCase().startsWith("load ")) {
                mode = "load";
                username = input.substring(5);
            } else if (input.toLowerCase().startsWith("play ")) {
                mode = "join";
                username = input.substring(5);
            } else if (input.toLowerCase().startsWith("quit")) {
                mode = "quit";
                break;
            } else
                username = input;
            if (!username.isEmpty() && Character.isDigit(username.charAt(username.length() - 1))) {
                numberOfPlayers = Character.getNumericValue(username.charAt(username.length() - 1));
                username = username.substring(0, username.length() - 1).trim();
            }
            if (numberOfPlayers < 2 || numberOfPlayers > 4) {
                terminal.setCursorPosition(0, 2);
                terminal.putString("Please enter a valid Lobby dimension (2-4 players)!");
                terminal.flush();
                continue;
            }
            if (!username.matches("^[a-zA-Z0-9_-]{3,12}$")) {
                terminal.setCursorPosition(0, 2);
                terminal.putString("Please enter a valid username (3-12 characters, letters, digits, underscores, hyphens)!");
                terminal.flush();
            } else {
                break;
            }
        }

        return new String[]{username, mode, String.valueOf(numberOfPlayers)};
    }

    private static @NotNull String lanternaInputManager() throws IOException {
        terminal.flush();
        StringBuilder inputBuffer = new StringBuilder();
        while (true) {
            KeyStroke key = terminal.readInput();
            if (key != null) {
                char c = key.getCharacter();
                if (c == '\n')
                    break;
                else if (c == '\b' && !inputBuffer.isEmpty()) {
                    inputBuffer.deleteCharAt(inputBuffer.length() - 1);
                    terminal.putCharacter('\b');
                    terminal.flush();
                } else if (Character.isDefined(c)) {
                    inputBuffer.append(c);
                    terminal.putCharacter(c);
                    terminal.flush();
                }
            }
        }
        return inputBuffer.toString().trim();
    }

    public void waitingRoomInputs() throws IOException, InterruptedException {
        while (true) {
            terminal.clearScreen();
            terminal.setCursorPosition(0, 0);
            terminal.flush();
            terminal.putString("Possible actions:\n-back\n-quit" + (player.isMaster() ? "\n-start" : ""));


            String input = lanternaInputManager();
            if (input.equalsIgnoreCase("back")) {
                if (lobby.getNumOfPlayers() > 0)
                    sendMessages("REMOVEPLAYERFROMLOBBY");
                sendMessages("ASKIFEMPTYLOBBY");
                CLIApplication.start();
                break;
            } else if (input.equalsIgnoreCase("start")) {
                if (player.isMaster()) {
                    sendMessages("READYTOPLAY");
                    break;
                }
            } else if (input.toLowerCase().startsWith("quit")) {
                // TODO: Inserisci il codice necessario per gestire l'uscita
                break;
            }
            terminal.setCursorPosition(0, 2);
            terminal.putString("Invalid command, retry (quit/back" + (player.isMaster() ? "/start" : "") + ")");
            terminal.flush();
        }
    }

    /**
     * Prints the content of a String array to the console with colorization.
     *
     * @param content the array of strings to print
     */
    public static void printContent(String @NotNull [] content) throws IOException, InterruptedException {
        screen.clear(); // Clear the screen before printing new content
        int y = 0; // Start drawing at the top of the screen
        for (String line : content) {// CLIApplication.TextColorizer.colorizeString(line)
            textGraphics.putString(0, y, line); // Apply coloring and print each line
            y++;
        }
        screen.refresh(); // Refresh the screen to show changes
    }

    /**
     * Prints the content of an ArrayList of StringBuilder to the console with colorization.
     *
     * @param content the ArrayList of StringBuilder to print
     */
    public static void printContent(@NotNull ArrayList<StringBuilder> content) throws IOException, InterruptedException {
        screen.clear(); // Clear the screen before printing new content
        int y = 0; // Start drawing at the top of the screen
        for (StringBuilder line : content) { //  CLIApplication.TextColorizer.colorizeString(line.toString())
            textGraphics.putString(0, y, line.toString()); // Apply coloring and print each line
            y++;
        }
        screen.refresh(); // Refresh the screen to show changes
    }

    /**
     * Reads the starting page file and returns its content as a String array.
     *
     * @return a String array containing the content of the starting page file
     */
    public static String @NotNull [] getStartingFile() {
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

    public void setLobby(Lobby lobbyParam) {
        lobby = lobbyParam;
    }

    public Board getBoard() {
        return board;
    }

    public User getPlayer() {
        return player;
    }

    public void setPlayer(User playerParam) {
        player = playerParam;
    }
}