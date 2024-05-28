package it.polimi.ingsw.client;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import it.polimi.ingsw.client.view.CLIApplication;
import it.polimi.ingsw.server.ConnectionUtil;
import it.polimi.ingsw.server.model.Lobby;
import it.polimi.ingsw.server.model.User;
import it.polimi.ingsw.server.model.utils.Board;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.io.*;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@SuppressWarnings("SpellCheckingInspection")
public class ClientCLI extends Client implements Runnable {
    private static Terminal terminal;
    private static Screen screen;
    private static TextGraphics textGraphics;
    private static ArrayList<StringBuilder> content;
    private static String text;
    private static Thread lanternaThread;
    private static CountDownLatch initializationLatch;
    private final CLIApplication cliApplication;
    private boolean isLobbyClosed;
    private String scene;

    // TODO fix quit
    // TODO fix lobby

    public ClientCLI(@NotNull Socket socket) throws IOException {
        player = new User();
        out = new ObjectOutputStream(socket.getOutputStream());
        in = new ObjectInputStream(socket.getInputStream());
        text = "";
        initializationLatch = new CountDownLatch(1);
        this.cliApplication = new CLIApplication();
        this.disconnection = false;
        this.isLobbyClosed = false;
        this.scene = "startScreen";
        this.socket = socket;
    }

    public static void launch(String[] args, String ipAddress) throws IOException {
        conn = new ConnectionUtil();
        conn.setHost(ipAddress);
        Socket socket = new Socket(conn.host, conn.port);
        ClientCLI client = new ClientCLI(socket);
        client.sendMessages("CONNECTION");
        Thread thread = new Thread(client);
        thread.start();
        startLanternaThread();
        CLIApplication.setClient(client);
        CLIApplication.main(args);
    }

    public static void initializeTerminal() throws IOException {
        DefaultTerminalFactory terminalFactory = new DefaultTerminalFactory();
        terminal = terminalFactory.createTerminal();
        screen = new TerminalScreen(terminal);
        screen.startScreen();
        textGraphics = screen.newTextGraphics();
        initializationLatch.countDown();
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

    /**
     * Prints the content of an ArrayList of StringBuilder to the console with colorization.
     *
     * @param contentParam the ArrayList of StringBuilder to print
     */
    public static void printContent(@NotNull ArrayList<StringBuilder> contentParam, String text) throws IOException, InterruptedException {
        if (initializationLatch != null)
            initializationLatch.await();
        Thread.sleep(100);
        content = contentParam;
        int y = 1;
        if (screen != null)
            screen.clear(); // Clear the screen before printing new content
        if (textGraphics != null && content != null) {
            for (; y < content.size(); y++)  // Print each line from the content
                textGraphics.putString(0, y, content.get(y).toString()); // Print each line
            textGraphics.putString(0, y, text);   // Print the additional text at the end
        }
        if (screen != null)
            screen.refresh(); // Refresh the screen to show changes
        if (textGraphics != null) Objects.requireNonNull(screen).setCursorPosition(new TerminalPosition(0, y + 1));
    }

    public void stopLanternaThread() {
        if (lanternaThread != null && lanternaThread.isAlive()) {
            lanternaThread.interrupt();
            try {
                lanternaThread.join();
                closeTerminal();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @Override
    public void handleResponse(@NotNull List<Object> streamObjects) throws IOException, InterruptedException {
        System.out.println(streamObjects.getFirst().toString());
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
                System.out.println("lobby: " + ((Lobby) streamObjects.get(1)).getNumOfPlayers());
                updateLobbyChangeScene((Lobby) streamObjects.get(1));
                break;
            case "USERNAMETAKEN":
                changeScene(); // check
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
                changeScene(); // check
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

    private void changeScene() throws IOException, InterruptedException {
        switch (this.scene) {
            case "startScreen":
                startScreenScene();
                break;
            case "waitingRoom":
                waitingRoomScene();
                break;
            case "mainGame":
                if (lobby.isPreGameEnded())
                    mainGameScene();
                break;
            case "resultScreen":
                resultScreenScene();
                break;
        }
    }

    private void resultScreenScene() {
        /*  printContent(getStartingFile(), text); // Print content
            userInputs = startingInputs();
            if (userInputs != null)
                sendMessages("JOINLOBBY", userInputs[0], userInputs[1], Integer.parseInt(userInputs[2]));*/
    }

    private void mainGameScene() throws IOException, InterruptedException {
        ArrayList<StringBuilder> userField = Stream.of(
                cliApplication.drawDrawDecks(
                        board.getResourceDeck().isEmpty() ? board.getResourceDeck() : null,
                        board.getFlippedResourceCards().getFirst() != null && board.getFlippedResourceCards().size() > 1 ? board.getFlippedResourceCards() : board.getFlippedResourceCards().isEmpty() ? null : new ArrayList<>(Arrays.asList(board.getFlippedResourceCards().getFirst(), null)),
                        board.getGoldDeck().isEmpty() ? board.getGoldDeck() : null,
                        board.getFlippedGoldCards().getFirst() != null && board.getFlippedGoldCards().size() > 1 ? board.getFlippedGoldCards() : board.getFlippedGoldCards().isEmpty() ? null : new ArrayList<>(Arrays.asList(board.getFlippedGoldCards().getFirst(), null))
                ),
                cliApplication.drawCodexNaturalis(player.getCodex()),
                cliApplication.drawHandAndObjectives(board.getObjectives(), player.getHand(), player.getCodex().getSecretObjective()),
                cliApplication.drawStatisticsBoard(lobby.getAllHands(), lobby.getAllResources(), lobby.getPlayersUsernames(), lobby.getAllSecretsBack())
        ).flatMap(ArrayList::stream).collect(Collectors.toCollection(ArrayList::new)); // check

        String[] userInputs = gameInputs(userField);
        printContent(userField, text);
        if (userInputs != null) {
            // CHECK IF YOUR TURN

            //PLACE
            // TODO
            sendMessages();
            // TODO check if position given is in position available of codex

            //DRAW
            // TODO
            sendMessages();

            //FLIP sendMessages("HANDCARDFLIPPED", cardHandSelected, index);
            // TODO
            sendMessages();

            //SPY
            // TODO
            sendMessages();
        }
    }

    private void waitingRoomScene() throws IOException, InterruptedException {
        text = "Possible actions: back/quit" + (player.isMaster() ? "/start   " : "   ");
        printContent(cliApplication.drawLobby(lobby.getLobbySize(), lobby.getPlayersUsernames()), text);
        waitingRoomInputs();
    }

    private void startScreenScene() throws IOException, InterruptedException {
        String[] userInputs;
        printContent(getStartingFile(), text);
        if ((userInputs = startingInputs()) != null)
            sendMessages("JOINLOBBY", userInputs[0], userInputs[1], Integer.parseInt(userInputs[2]));
    }

    private void showLobbyClosed() {
        isLobbyClosed = true;
        sendMessages("UPDATELOBBYREQUEST");
    }

    public void closeTerminal() throws IOException {
        if (screen != null)
            screen.stopScreen();
        if (terminal != null)
            terminal.close();
    }

    private void responseLobbyEmpty(boolean lobbyAlreadyExists) throws IOException, InterruptedException {
        if (Objects.equals(this.scene, "startScreen")) {
            textManager(lobbyAlreadyExists);
            changeScene();
        }
    }

    private void textManager(boolean lobbyAlreadyExists) {
        if (Objects.equals(this.scene, "startScreen")) {
            if (lobbyAlreadyExists)
                text = "A lobby already exists, join it!";
            else if (isLobbyClosed && lobby.getPlayers().contains(player)) {
                isLobbyClosed = false;
                if (!player.isMaster())
                    text = "The lobby has been closed by the master, create a new lobby!";
                else
                    text = "You closed the lobby, create a new lobby!";
            } else
                text = "A lobby doesn't exist yet, create one!";
        }
    }

    public void startGame() throws IOException, InterruptedException {
        sendMessages("UPDATEPLAYERONCLIENTHANDLER", player);
        ArrayList<StringBuilder> startingField = Stream.of(cliApplication.drawDrawDecks(board.getResourceDeck(), board.getFlippedResourceCards(), board.getGoldDeck(), board.getFlippedGoldCards()), cliApplication.drawCodexNaturalis(player.getCodex()), cliApplication.drawHandAndObjectives(null, player.getHand(), null)).flatMap(ArrayList::stream).collect(Collectors.toCollection(ArrayList::new));
        boolean isChoosing = terrainFlipChoosing(startingField);
        if (!isChoosing)
            return;
        startingField.addAll(cliApplication.drawStartingSecretObjectives(player.getCodex().getSecretObjectiveCards()));
        secretCardChoosing(startingField);
    }


    public void startTurn(String currentPlayerUsername, boolean isEnding) throws IOException, InterruptedException {
        if (Objects.equals(player.getUsername(), currentPlayerUsername))
            text = isEnding ? "IT'S YOUR TURN! (LAST TURN)" : "IT'S YOUR TURN!";
        else
            text = "IT'S " + currentPlayerUsername.toUpperCase() + "'S TURN";
        changeScene();
    }


    public void handCardFlippedResponse(@NotNull GameCard handCard, int index) throws IOException, InterruptedException {
        player.getHand().get(index).setFlip(handCard.isFlipped());
        player.getHand().get(index).setPlaceable(handCard.isPlaceable());
        changeScene(); // TODO check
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
        text = "CALCULATING OBJECTIVE POINTS...";
    }

    @Override
    public void goToResultScreen() {
        CLIApplication.setClient(this);
        text = "GAME ENDED (go to result screen with command result)";
        // TODO  result screen command manager
    }

    @Override
    public void updateLobby(Lobby lobbyParam) {
        lobby = lobbyParam; // change
    }

    @Override
    public void updateLobbyChangeScene(Lobby lobbyParam) throws IOException, InterruptedException {
        lobby = lobbyParam; // TODO fix problem
        if (!Objects.equals(text, "") && Objects.equals(this.scene, "startScreen"))
            changeScene();
        else if (!Objects.equals(this.scene, "startScreen"))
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
            String input = lanternaInputManager();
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
                    text = "Exiting the game";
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
                text = "Please enter a valid Lobby dimension (2-4 players)!";
                continue;
            }
            if (!username.matches("^[a-zA-Z0-9_-]{3,12}$")) {
                text = "Please enter a valid username (3-12 characters, letters, digits, underscores, hyphens)!";
            } else {
                this.scene = "waitingRoom";
                break;
            }
            printContent(getStartingFile(), text);
        }
        return new String[]{username, mode, String.valueOf(numberOfPlayers)};
    }

    public void waitingRoomInputs() throws IOException, InterruptedException {
        String numPlayerException = "";
        while (Objects.equals(this.scene, "waitingRoom")) {
            String input = lanternaInputManager();
            switch (input.toLowerCase()) {
                case "back":
                    this.scene = "startScreen";
                    if (getLobby().getNumOfPlayers() > 0)
                        sendMessages("REMOVEPLAYERFROMLOBBY");
                    sendMessages("ASKIFEMPTYLOBBY");
                    break;
                case "start":
                    if (player.isMaster()) {
                       /* this.scene = "mainGame"; // cancel, used to test
                        sendMessages("READYTOPLAY");

                        */
                        int numOfPlayers = lobby.getNumOfPlayers();
                        if (numOfPlayers < 2 || numOfPlayers > 4)
                            numPlayerException = "Invalid number of players (wait until the lobby has at least 2 players)";
                        else {
                            this.scene = "mainGame";
                            sendMessages("READYTOPLAY");
                        }
                    }
                    break;
                case "quit":
                    text = "Exiting the game";
                    sendMessages("STOPEXECUTIONREQUEST");
                    return;
                default:
                    numPlayerException = "Invalid command";
                    break;
            }
            printContent(cliApplication.drawLobby(lobby.getLobbySize(), lobby.getPlayersUsernames()), text = numPlayerException + ", retry (quit/back" + (player.isMaster() ? "/start)" : ")"));
        }
    }

    private boolean terrainFlipChoosing(ArrayList<StringBuilder> startingField) throws IOException, InterruptedException {
        boolean isChoosing = true;
        text = "Decide if you want to flip you terrain (flip/place/quit)";
        while (true) {
            printContent(startingField, text);
            String input = lanternaInputManager();
            if (!isChoosing) {
                if (input.equalsIgnoreCase("yes")) {
                    sendMessages("TERRAINCARDPLACED", getPlayer(), getPlayer().getCodex().getTerrain().isFlipped());
                    break;
                } else if (input.equalsIgnoreCase("no")) {
                    isChoosing = true;
                    text = "Decide if you want to flip your terrain card (flip/place/quit)";
                } else
                    text = "Invalid command, retry (yes/no)";
            } else {
                if (input.equalsIgnoreCase("flip")) {
                    text = "Decide if you want to flip you terrain (flip/place/quit)";
                    // TODO flip
                } else if (input.equalsIgnoreCase("quit")) {
                    text = "Exiting the game";
                    sendMessages("STOPEXECUTIONREQUEST"); // TODO fix quit
                    break;
                } else if (input.equalsIgnoreCase("place")) {
                    text = "Are you sure? (yes/no)";
                    isChoosing = false;
                } else
                    text = "Invalid command, retry (flip/place/quit)";
            }
        }
        return isChoosing;
    }

    private void secretCardChoosing(ArrayList<StringBuilder> startingField) throws IOException, InterruptedException {
        boolean isChoosing = true;
        int secretIndex = 0;
        text = "Now choose a secret objective (0/1)";
        while (true) {
            printContent(startingField, text);
            String input = lanternaInputManager();
            if (!isChoosing)
                switch (input.toLowerCase()) {
                    case "yes":
                        sendMessages("SECRETOBJECTIVESELECTED", secretIndex); // TODO check
                        break;
                    case "no":
                        isChoosing = true;
                        break;
                    default:
                        text = "Invalid command, retry (yes/no)";
                        break;
                }
            else
                switch (input.toLowerCase()) {
                    case "0":
                    case "1":
                        text = "Are you sure? (yes/no)";
                        secretIndex = Integer.parseInt(input.toLowerCase());
                        isChoosing = false;
                        break;
                    case "quit":
                        text = "Exiting the game";
                        sendMessages("STOPEXECUTIONREQUEST"); // TODO quit
                        return;
                    default:
                        text = "Invalid command, retry (0/1)";
                        break;
                }
        }
    }

    private String @Nullable [] gameInputs(ArrayList<StringBuilder> userField) throws IOException, InterruptedException {
        while (Objects.equals(this.scene, "mainGame")) { // check
            String input = lanternaInputManager();
            switch (input.toLowerCase().split(" ")[0]) {
                case "place":
                    if (player.getHand().size() == 3) {
                        String[] placeInput = handlePlaceInput(input);
                        if (placeInput != null)
                            return placeInput;
                    } else
                        text = "You are in drawing phase!";
                    break;
                case "draw":
                    if (player.getHand().size() < 3) {
                        String[] drawInput = handleDrawInput(input);
                        if (drawInput != null)
                            return drawInput;
                    } else
                        text = "You are in placing phase!";
                    break;
                case "spy":
                    // TODO
                    break;
                case "flip":
                    if (player.getHand().size() == 3) {
                        String[] placeInput = handleFlipInput(input);
                        if (placeInput != null)
                            return placeInput;
                    } else
                        text = "You are in drawing phase!";
                    break;
                default:
                    if (input.equalsIgnoreCase("save"))
                        text = "Game saved!";
                    else if (input.equalsIgnoreCase("quit")) {
                        text = "Exiting the game";
                        sendMessages("STOPEXECUTIONREQUEST"); // TODO needs fixing
                        break;
                    } else
                        text = "Invalid command, retry (" + (player.getHand().size() == 3 ? "place *cardIndex(0-1-2)* *x* *y* (or flip *cardIndex(0-1-2)*)" : "draw *deckStringType(gold/resource)* *deckIndex(0-1-2)*") + ")";
                    break;
            }
            printContent(userField, text);
        }
        return null;
    }

    private String @Nullable [] handleFlipInput(@NotNull String input) {
        String[] parts = input.split(" ");
        if (parts.length != 2) {
            text = "Invalid command, retry (flip *deckIndex(0-1-2)*)";
            return null;
        }
        try {
            int drawingCardDeckIndex = Integer.parseInt(parts[1]);
            if (drawingCardDeckIndex < 0 || drawingCardDeckIndex > 2) {
                text = "*deckIndex* must be between 0 and 2";
                return null;
            }
            return new String[]{"flip", parts[1]};
        } catch (NumberFormatException e) {
            text = "*deckIndex* must be an Integer! (0-1-2)";
            return null;
        }
    }

    private String @Nullable [] handlePlaceInput(@NotNull String input) {
        String[] parts = input.split(" ");
        if (parts.length != 4) {
            text = "Invalid command, retry (place *cardIndex(0-1-2)* *x* *y*)";
            return null;
        }
        try {
            int handIndex = Integer.parseInt(parts[1]);
            int x = Integer.parseInt(parts[2]);
            int y = Integer.parseInt(parts[3]);
            if (handIndex < 0 || handIndex > 3) {
                text = "*handIndex* must be between 0 and 2";
                return null;
            }
            return new String[]{"place", String.valueOf(handIndex), "#" + x + "|" + y};
        } catch (NumberFormatException e) {
            text = "All numbers must be Integers!";
            return null;
        }
    }

    private String @Nullable [] handleDrawInput(@NotNull String input) {
        String[] parts = input.split(" ");
        if (parts.length != 3) {
            text = "Invalid command, retry (draw *deckStringType(gold/resource)* *deckIndex(0-1-2)*)";
            return null;
        }
        String subject = parts[1].toLowerCase();
        if (!(subject.equals("g") || subject.startsWith("gold") || subject.equals("r") || subject.startsWith("resource"))) {
            text = "*deckStringType* must be 'gold'/'g' if you want to draw from the gold deck or 'resource'/'r' if you want to draw from the resource deck";
            return null;
        }
        try {
            int drawingCardDeckIndex = Integer.parseInt(parts[2]);
            if (drawingCardDeckIndex < 0 || drawingCardDeckIndex > 2) {
                text = "*deckIndex* must be between 0 and 2";
                return null;
            }
            return new String[]{"draw", parts[1], String.valueOf(drawingCardDeckIndex)};
        } catch (NumberFormatException e) {
            text = "All numbers must be Integers!";
            return null;
        }
    }

    private @NotNull String lanternaInputManager() throws IOException {
        StringBuilder inputBuffer = new StringBuilder();
        while (true) {
            KeyStroke key = terminal.readInput();
            if (key.getCharacter() != null) {
                char c = key.getCharacter();
                if (c == '\n')
                    break;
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
        }
        return inputBuffer.toString().trim();
    }

    /**
     * Reads the starting page file and returns its content as an ArrayList of StringBuilders.
     *
     * @return an ArrayList containing the content of the starting page file as StringBuilders
     */
    public @NotNull ArrayList<StringBuilder> getStartingFile() {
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
}