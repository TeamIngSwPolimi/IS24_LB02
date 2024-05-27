package it.polimi.ingsw.client;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import it.polimi.ingsw.client.view.CLIApplication;
import it.polimi.ingsw.server.ConnectionUtil;
import it.polimi.ingsw.server.exceptions.TooManyPlayerException;
import it.polimi.ingsw.server.model.Lobby;
import it.polimi.ingsw.server.model.User;
import it.polimi.ingsw.server.model.utils.Board;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import org.jetbrains.annotations.NotNull;

import java.io.*;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@SuppressWarnings("SpellCheckingInspection")
public class ClientCLI extends Client implements Runnable {
    private static Terminal terminal;
    private static Screen screen;
    private static TextGraphics textGraphics;
    private final CLIApplication cliApplication;
    private boolean isLobbyClosed;
    private static ArrayList<StringBuilder> content;
    private static String text;
    private String scene;
    private static Thread lanternaThread;

    public ClientCLI(@NotNull Socket socket) throws IOException {
        player = new User();
        out = new ObjectOutputStream(socket.getOutputStream());
        in = new ObjectInputStream(socket.getInputStream());
        text = "";
        this.cliApplication = new CLIApplication();
        this.disconnection = false;
        this.isLobbyClosed = false;
        this.scene = "startScreen";
        this.socket = socket;
        text = "";
    }

    public static void launch(String[] args, String ipAddress) throws IOException {
        conn = new ConnectionUtil();
        conn.setHost(ipAddress);
        Socket socket = new Socket(conn.host, conn.port);
        ClientCLI client = new ClientCLI(socket);
        client.sendMessages("CONNECTION");
        startLanternaThread();
        Thread thread = new Thread(client);
        thread.start();
        CLIApplication.setClient(client);
        CLIApplication.main(args);
    }

    public static void startLanternaThread() {
        lanternaThread = new Thread(() -> {
            try {
                initializeTerminal();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
        lanternaThread.start();
    }

    public void stopLanternaThread() throws IOException {
        if (lanternaThread != null && lanternaThread.isAlive()) {
            lanternaThread.interrupt();
            closeTerminal();
            try {
                lanternaThread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    @Override
    public void handleResponse(@NotNull List<Object> streamObjects) throws IOException, InterruptedException, TooManyPlayerException {

        //// IF "QUIT" anytime => player disconnects
        //// IF MASTER => QUIT/STOP will stop the game
        //// IF SAVE anytime => will create a JSON with the state of the game
        ////// ELSE => LOBBY
        System.out.println(streamObjects.getFirst().toString());
        switch (streamObjects.getFirst().toString()) {
            case "PING":
                pongServer();
                break;
            case "RESPONSELOBBYEMPTY":
                printContent(getStartingFile(), text); // TODO remove after testing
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
                changeScene(); // check
                break;
            case "CHANGESCENE":
                changeScene();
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
                text = (String) streamObjects.get(1);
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
                stopLanternaThread();
                close();
                break;
            case "STOPEXECUTION":
                stopLanternaThread();
                sendMessages("CLOSE");
            default:
                break;
        }
    }

    private void changeScene() throws IOException, InterruptedException, TooManyPlayerException {
        switch (this.scene) {
            case "startScreen":
                if (!Objects.equals(text, "")) {
                    printContent(getStartingFile(), text); // Print content

                    String[] userInputs = startingInputs();
                    if (userInputs != null)
                        sendMessages("JOINLOBBY", userInputs[0], userInputs[1], Integer.parseInt(userInputs[2]));

                }
                break;
            case "waitingRoom":
                printContent(cliApplication.drawLobby(lobby.getLobbySize(), lobby.getPlayersUsernames()), "");
                waitingRoomInputs();
                break;
            case "mainGame":
                      /*  printContent(getStartingFile(), text); // Print content
                        userInputs = startingInputs();
                        if (userInputs != null)
                            sendMessages("JOINLOBBY", userInputs[0], userInputs[1], Integer.parseInt(userInputs[2]));
                       */
                break;
            case "resultScreen":
                      /*  printContent(getStartingFile(), text); // Print content
                        userInputs = startingInputs();
                        if (userInputs != null)
                            sendMessages("JOINLOBBY", userInputs[0], userInputs[1], Integer.parseInt(userInputs[2]));
                       */
                break;
        }
    }

    private void showLobbyClosed() {
        isLobbyClosed = true;
        sendMessages("UPDATELOBBYREQUEST");
    }

    /**
     * Prints the content of an ArrayList of StringBuilder to the console with colorization.
     *
     * @param contentParam the ArrayList of StringBuilder to print
     */
    public static void printContent(@NotNull ArrayList<StringBuilder> contentParam, String text) throws IOException, InterruptedException {
        Thread.sleep(100);
        content = contentParam;
        if(screen!=null)
            screen.clear(); // Clear the screen before printing new content
        if(textGraphics!=null)
            textGraphics.putString(0, 0, text);

        //  CLIApplication.TextColorizer.colorizeString(line.toString())
        if(textGraphics!=null && content!=null)
            for (int y = 1; y < content.size(); y++) // Start drawing at the top of the screen
                textGraphics.putString(0, y, content.get(y).toString()); // Apply coloring and print each line
        if(screen!=null)
            screen.refresh(); // Refresh the screen to show changes
    }

    public static void initializeTerminal() throws IOException {
        DefaultTerminalFactory terminalFactory = new DefaultTerminalFactory();
        terminal = terminalFactory.createTerminal();
        screen = terminalFactory.createScreen();
        screen.startScreen();
        textGraphics = screen.newTextGraphics();
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
        terminal.addResizeListener((terminal, terminalSize) -> scheduler.schedule(() -> {
            try {
                screen.doResizeIfNecessary();
                printContent(content, text); // Reprint content
            } catch (IOException | InterruptedException e) {
                throw new RuntimeException(e);
            }
        }, 250, TimeUnit.MILLISECONDS));
    }


    public void closeTerminal() throws IOException {
        if (screen != null)
            screen.stopScreen();
        if (terminal != null)
            terminal.close();
    }

    private void responseLobbyEmpty(boolean lobbyAlreadyExists) throws IOException, InterruptedException, TooManyPlayerException {
        if (!lobby.getPlayers().contains(player)) {
            textManager(lobbyAlreadyExists);
            //  changeScene(this.sceneToken);
            //  this.sceneToken = false;
        }
    }

    private void textManager(boolean lobbyAlreadyExists) {
        if (Objects.equals(this.scene, "startScreen")) {
            if (lobbyAlreadyExists)    // Print messages
                text = "A lobby already exists, join it!";
            else if (isLobbyClosed && lobby.getPlayers().contains(player)) {
                isLobbyClosed = false;
                if (!player.isMaster())
                    text = "The lobby has been closed by the master, create a new lobby!";
                else
                    text = "You closed the lobby, create a new lobby!";
            } else
                text = "A lobby doesn't exist yet, create one!";
        } else text = ""; // check
    }

    public void startGame() throws IOException, InterruptedException {
        sendMessages("UPDATEPLAYERONCLIENTHANDLER", player);
        cliApplication.drawPlayers();
        for (int i = 0; i < 5; i++)
            System.out.println();
        printContent(cliApplication.drawDrawDecks(board.getResourceDeck(), board.getFlippedResourceCards(), board.getGoldDeck(), board.getFlippedGoldCards()), "");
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
        lobby = lobbyParam; // change
    }

    @Override
    public void updateLobbyChangeScene(Lobby lobbyParam) throws IOException, InterruptedException, TooManyPlayerException {
        lobby = lobbyParam;
        changeScene();
    }

    public void updatePlayer(User playerParam) {
        player = playerParam;
    }

    public void updateBoard(Board boardParam) {
        board = boardParam;
        //cliApplication.drawDrawDecks(board.getResourceDeck(),board.getFlippedResourceCards(),board.getGoldDeck(),board.getFlippedGoldCards());
    }

    public String[] startingInputs() throws IOException, InterruptedException {
        String username = "";
        String mode = "join";
        int numberOfPlayers = 2;
        while (Objects.equals(this.scene, "startScreen")) {
            terminal.clearScreen();

            terminal.setCursorPosition(0, 0);
            terminal.flush();
            terminal.putString("Type  'play' and insert a username and the lobby size (2-4 players) if you want to start a game or join one.");
            terminal.flush();
            terminal.putString(" * Name must be alphanumerical (3-12 characters, letters, digits, underscores, hyphens).");
            terminal.flush();
            terminal.putString("ex.    play john-doe-_-0 3");
            terminal.flush();
            // change

            StringBuilder inputBuffer = new StringBuilder();
            do {
                printContent(getStartingFile(), text); // Print content
            } while (lanternaInputManager(inputBuffer));

            String input = inputBuffer.toString().trim();
            switch (input.toLowerCase()) {
                case String s when s.startsWith("load "):
                    mode = "load";
                    username = input.substring(5);
                    break;
                case String s when s.startsWith("play "):
                    mode = "join";
                    username = input.substring(5);
                    break;
                case "quit":
                    sendMessages("STOPEXECUTIONREQUEST");
                    return null;
                default:
                    username = input;
                    break;
            }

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
                System.out.println("esco");
                this.scene = "waitingRoom";
                sendMessages("CHANGESCENEREQUEST", "waitingRoom");
                break;
            }
        }
        return new String[]{username, mode, String.valueOf(numberOfPlayers)};
    }

    public void waitingRoomInputs() throws IOException, InterruptedException {

        while (Objects.equals(this.scene, "waitingRoom")) {
            terminal.clearScreen();
            terminal.setCursorPosition(0, 0);
            terminal.flush();
            terminal.putString("Possible actions:"); // change
            terminal.putString(" back/");
            terminal.putString("quit");
            terminal.putString((player.isMaster() ? "/start   " : "   "));
            terminal.flush();

            StringBuilder inputBuffer = new StringBuilder();
            do {
                printContent(cliApplication.drawLobby(lobby.getLobbySize(), lobby.getPlayersUsernames()), text);
            } while (lanternaInputManager(inputBuffer));
            String input = inputBuffer.toString().trim();
            if (input.equalsIgnoreCase("back")) {
                if (lobby.getNumOfPlayers() > 0)
                    sendMessages("REMOVEPLAYERFROMLOBBY");
                sendMessages("ASKIFEMPTYLOBBY");
                this.scene = "startScreen";
                sendMessages("CHANGESCENEREQUEST", "startScreen");
                break;
            } else if (input.equalsIgnoreCase("start")) {
                if (player.isMaster()) {
                    sendMessages("READYTOPLAY");
                    this.scene = "mainGame";
                    sendMessages("CHANGESCENEREQUEST", "mainGame");
                    break;
                }
            } else if (input.equalsIgnoreCase("quit")) {
                System.out.println("zio?");
                sendMessages("STOPEXECUTIONREQUEST");
                return;
            }
            printContent(cliApplication.drawLobby(lobby.getLobbySize(), lobby.getPlayersUsernames()), text = "Invalid command, retry (quit/back" + (player.isMaster() ? "/start)" : ")"));
        }
        text = "";
    }

    private static boolean lanternaInputManager(StringBuilder inputBuffer) throws IOException {
        KeyStroke key = terminal.readInput();
        if (key.getCharacter() != null) {
            char c = key.getCharacter();
            if (c == '\n')
                return false;
            else if (c == '\b') {
                if (!inputBuffer.isEmpty()) {
                    inputBuffer.deleteCharAt(inputBuffer.length() - 1);
                    terminal.setCursorPosition(terminal.getCursorPosition().withRelativeColumn(-1));
                    terminal.putCharacter(' '); // Clear the character visually
                    terminal.setCursorPosition(terminal.getCursorPosition().withRelativeColumn(-1));
                    terminal.flush();
                }
            } else if (Character.isDefined(c)) {
                inputBuffer.append(c);
                terminal.putCharacter(c);
                terminal.flush();
            }
        }
        return true;
    }


    /**
     * Reads the starting page file and returns its content as an ArrayList of StringBuilders.
     *
     * @return an ArrayList containing the content of the starting page file as StringBuilders
     */
    public static @NotNull ArrayList<StringBuilder> getStartingFile() {
        ArrayList<StringBuilder> content = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(Objects.requireNonNull(ClassLoader.getSystemResourceAsStream("cli/starting_page.txt"))))) {
            String line;
            while ((line = br.readLine()) != null)
                content.add(new StringBuilder(line));
        } catch (IOException e) {
            System.err.println("Error reading the file: " + e.getMessage());
        }
        return content;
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