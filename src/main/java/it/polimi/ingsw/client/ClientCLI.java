package it.polimi.ingsw.client;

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
import java.util.stream.Collectors;
import java.util.stream.Stream;

@SuppressWarnings("SpellCheckingInspection")
public class ClientCLI extends Client implements Runnable {
    private final static Object lock = new Object();
    private static String text;
    private final CLIApplication cliApplication;
    private ArrayList<StringBuilder> userField;
    private ArrayList<StringBuilder> content;
    private boolean isLobbyClosed;
    private String scene;
    private boolean isNeededUpdate;
    private ArrayList<StringBuilder> startingField;
    private boolean isTextChanged;
    private boolean isContentChanged;
    private NonBlockingScanner scanner;
    private Thread printThread;
    // TODO fix quit

    public ClientCLI(@NotNull Socket socket) throws IOException {
        player = new User();
        content = new ArrayList<>();
        out = new ObjectOutputStream(socket.getOutputStream());
        in = new ObjectInputStream(socket.getInputStream());
        text = "";
        this.cliApplication = new CLIApplication();
        this.disconnection = false;
        this.isLobbyClosed = false;
        this.scene = "startScreen";
        this.socket = socket;
        this.isTextChanged = false;
        this.isContentChanged = false;
        this.isNeededUpdate = false;
        this.ping = true;
    }

    public static void launch(String[] args, String ipAddress) throws IOException {
        conn = new ConnectionUtil();
        conn.setHost(ipAddress);
        Socket socket = new Socket(conn.host, conn.port);
        ClientCLI client = new ClientCLI(socket);
        client.sendMessages("CONNECTION");
        Thread thread = new Thread(client);
        thread.start();
        CLIApplication.setClient(client);
        CLIApplication.main(args);
    }

    public static void printContent(@NotNull ArrayList<StringBuilder> contentParam, String text) {  // Method to print content of ArrayList of StringBuilder
        for (int i = 0; i < 25; i++)
            System.out.println();
        for (StringBuilder line : contentParam)
            System.out.println(CLIApplication.TextColorizer.colorizeString(line.toString())); // Apply coloring before printing
        System.out.println(text);
    }

    public void run() {
        System.out.println("Client started");
        inputReader();
        while (!disconnection)
            try {
                List<Object> streamObjects = readObjects(in);
                if (!streamObjects.isEmpty()) {
                    if (streamObjects.getFirst().toString() == null)
                        streamObjects.set(0, "CLOSE");
                    handleResponse(streamObjects);
                }
                if (disconnection)
                    break;
            } catch (EOFException e) {
                System.out.println("Disconnected from server");
                disconnection = true;
            } catch (ClassNotFoundException | IOException | InterruptedException e) {
                System.out.println("Server closed");
                disconnection = true;
            }
        try {
            in.close();
            out.close();
            socket.close();
        } catch (IOException e) {
            System.out.println("\n");
        }
    }

    @Override
    public void handleResponse(@NotNull List<Object> streamObjects) throws IOException, InterruptedException {
        Thread.sleep(100);
        //System.out.println(streamObjects.getFirst().toString());
        switch (streamObjects.getFirst().toString()) {
            case "STARTPING":
                new Thread(this::pong).start();
                break;
            case "PING":
                System.out.println("PING");
                sendMessages("PONGRESPONSE");
                break;
            case "PINGRESPONSE":
                this.ping = true;
                break;
            case "RESPONSELOBBYEMPTY":
                if (lobby != null) {
                    responseLobbyEmpty((boolean) streamObjects.get(1));
                }
                break;
            case "UPDATEBOARD":
                if (lobby.getPlayers().contains(player)) {
                    updateBoard((Board) streamObjects.get(1));
                    updateNeeded();
                }
                break;
            case "UPDATELOBBY":
                updateLobbyChangeScene((Lobby) streamObjects.get(1));
                break;
            case "USERNAMETAKEN":
                updateNeeded();
                break;
            case "LOBBYCLOSED":
                showLobbyClosed();
                updateNeeded();
                break;
            case "FINALUPDATELOBBY":
                updateLobby((Lobby) streamObjects.get(1));
                break;
            case "UPDATEPLAYER":
                updatePlayer((User) streamObjects.get(1));
                break;
            case "UPDATEPLAYERFROMLOBBY":
                updatePlayerFromLobby((Lobby) streamObjects.get(1));
                updateNeeded();
                break;
            case "SHOWALERT":
                text = (String) streamObjects.get(1);
                updateNeeded();
                break;
            case "STARTGAME":
                if (lobby.getPlayers().contains(player))
                    startGame();
            case "SHOWBACKSECRETOBJECTIVE":
                updateNeeded();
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
                scanner.stopInput();
                stopPrintThread();
                close();
                break;
            case "STOPEXECUTION":
                sendMessages("CLOSE");
            default:
                break;
        }
    }


    private void resultScreenScene() {

    }

    private void mainGameScene() throws IOException, InterruptedException {
        ArrayList<StringBuilder> newContent = Stream.of(
                cliApplication.drawDrawDecks(
                        board.getResourceDeck().isEmpty() ? board.getResourceDeck() : null,
                        board.getFlippedResourceCards().getFirst() != null && board.getFlippedResourceCards().size() > 1 ? board.getFlippedResourceCards() : board.getFlippedResourceCards().isEmpty() ? null : new ArrayList<>(Arrays.asList(board.getFlippedResourceCards().getFirst(), null)),
                        board.getGoldDeck().isEmpty() ? board.getGoldDeck() : null,
                        board.getFlippedGoldCards().getFirst() != null && board.getFlippedGoldCards().size() > 1 ? board.getFlippedGoldCards() : board.getFlippedGoldCards().isEmpty() ? null : new ArrayList<>(Arrays.asList(board.getFlippedGoldCards().getFirst(), null))
                ),
                cliApplication.drawCodexNaturalis(player.getCodex()),
                cliApplication.drawHandAndObjectives(board.getObjectives(), player.getHand(), player.getCodex().getSecretObjective()),
                cliApplication.drawStatisticsBoard(lobby.getAllHands(), lobby.getAllResources(), lobby.getPlayersUsernames(), lobby.getAllSecretsBack(), lobby.isPreGameEnded())
        ).flatMap(ArrayList::stream).collect(Collectors.toCollection(ArrayList::new)); // check
        if (newContent != content)
            isContentChanged = true;
        content = newContent;

    }

    private void waitingRoomScene() {
        text = "Possible actions: back/quit" + (player.isMaster() ? "/start   " : "   ");
        ArrayList<StringBuilder> newContent = cliApplication.drawLobby(lobby.getLobbySize(), lobby.getPlayersUsernames());
        if (newContent != content)
            isContentChanged = true;
        content = newContent;
    }

    private void showLobbyClosed() {
        isLobbyClosed = true;
        sendMessages("UPDATELOBBYREQUEST");
    }


    private void responseLobbyEmpty(boolean lobbyAlreadyExists) {
        if (Objects.equals(this.scene, "startScreen")) {
            textManager(lobbyAlreadyExists); // TODO check
            content = getStartingFile();
            updateNeeded();
        }
    }

    private void textManager(boolean lobbyAlreadyExists) {
        if (Objects.equals(this.scene, "startScreen")) {
            String newText;
            if (lobbyAlreadyExists)
                newText = "A lobby already exists, join it!";
            else if (isLobbyClosed && lobby.getPlayers().contains(player)) {
                isLobbyClosed = false;
                if (!player.isMaster())
                    newText = "The lobby has been closed by the master, create a new lobby!";
                else
                    newText = "You closed the lobby, create a new lobby!";
            } else
                newText = "A lobby doesn't exist yet, create one!";
            if (!Objects.equals(text, newText)) {
                text = newText;
                isTextChanged = true;
            }
        }
    }

    public void startGame() throws IOException, InterruptedException {
        sendMessages("UPDATEPLAYERONCLIENTHANDLER", player);
        startingField = Stream.of(cliApplication.drawDrawDecks(board.getResourceDeck(), board.getFlippedResourceCards(), board.getGoldDeck(), board.getFlippedGoldCards()), cliApplication.drawCodexNaturalis(player.getCodex()), cliApplication.drawHandAndObjectives(null, player.getHand(), null)).flatMap(ArrayList::stream).collect(Collectors.toCollection(ArrayList::new));
        content = startingField;
        isContentChanged = true;
        updateNeeded();
    }


    public void startTurn(String currentPlayerUsername, boolean isEnding) {
        if (Objects.equals(player.getUsername(), currentPlayerUsername))
            text = isEnding ? "IT'S YOUR TURN! (LAST TURN)" : "IT'S YOUR TURN!";
        else
            text = "IT'S " + currentPlayerUsername.toUpperCase() + "'S TURN";
        updateNeeded();
    }


    public void handCardFlippedResponse(@NotNull GameCard handCard, int index) {
        player.getHand().get(index).setFlip(handCard.isFlipped());
        player.getHand().get(index).setPlaceable(handCard.isPlaceable());
        updateNeeded();
    }


    @Override
    public void drawCard() {
        // TODO
        updateNeeded();
    }

    @Override
    public void endGame() {
        text = "CALCULATING OBJECTIVE POINTS...";
        updateNeeded();
    }

    @Override
    public void goToResultScreen() {
        CLIApplication.setClient(this);
        text = "GAME ENDED (go to result screen with command result)";
        // TODO  result screen command manager
        updateNeeded();
    }

    @Override
    public void updateLobby(Lobby lobbyParam) {
        lobby = lobbyParam; // change
        //  updateNeeded(); check
    }

    @Override
    public void updateLobbyChangeScene(Lobby lobbyParam) {
        lobby = lobbyParam;
        if (Objects.equals(this.scene, "waitingRoom")) {
            text = "Possible actions: back/quit" + (player.isMaster() ? "/start   " : "   ");
            ArrayList<StringBuilder> newContent = cliApplication.drawLobby(lobby.getLobbySize(), lobby.getPlayersUsernames());
            if (newContent != content)
                isContentChanged = true;
            content = newContent;
        }
        updateNeeded();
    }

    public void updatePlayer(User playerParam) {
        player = playerParam;
        updateNeeded();
    }

    public void updateBoard(Board boardParam) {
        board = boardParam;
        updateNeeded();
    }

    public void startingInputs(@NotNull String input) {
        String username;
        String mode = "join";
        int numberOfPlayers = 2;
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
                return;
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
            return;
        }
        if (!username.matches("^[a-zA-Z0-9_-]{3,12}$"))
            text = "Please enter a valid username (3-12 characters, letters, digits, underscores, hyphens)!";
        else {
            this.scene = "waitingRoom";
            sendMessages("JOINLOBBY", username, mode, numberOfPlayers);
        }
    }

    public void waitingRoomInputs(@NotNull String input) {
        String numPlayerException = "Invalid command";
        switch (input.toLowerCase()) {
            case "back":
                this.scene = "startScreen";
                if (getLobby().getNumOfPlayers() > 0)
                    sendMessages("REMOVEPLAYERFROMLOBBY");
                sendMessages("ASKIFEMPTYLOBBY");
                break;
            case "start":
                if (player.isMaster()) {
                    int numOfPlayers = lobby.getNumOfPlayers();
                    if (numOfPlayers < 2 || numOfPlayers > 4)
                        numPlayerException = "Invalid number of players (wait until the lobby has at least 2 players)";
                    else {
                        this.scene = "terrainScene";
                        sendMessages("READYTOPLAY");
                        return;
                    }
                }
                break;
            case "quit":
                text = "Exiting the game";
                sendMessages("STOPEXECUTIONREQUEST"); // TODO
                return;
            default:
                numPlayerException = "Invalid command";
                break;
        }
        text = numPlayerException + ", retry (quit/back" + (player.isMaster() ? "/start)" : ")");
    }

    private void terrainFlipChoosing(@NotNull String input) {
        text = "Decide if you want to flip you terrain (flip/place/quit)";
        //  printContent(startingField, text);
        if (input.equalsIgnoreCase("flip")) {
            text = "Decide if you want to flip you terrain (flip/place/quit)";
            // TODO flip
        } else if (input.equalsIgnoreCase("quit")) {
            text = "Exiting the game";
            sendMessages("STOPEXECUTIONREQUEST"); // TODO fix quit
        } else if (input.equalsIgnoreCase("place")) {
            // TODO place
            this.scene = "secretSelection";
            startingField.addAll(cliApplication.drawStartingSecretObjectives(player.getCodex().getSecretObjectiveCards()));
            content = startingField;
            isContentChanged = true;
        } else
            text = "Invalid command, retry (flip/place/quit)";
    }

    private void secretCardChoosing(@NotNull String input) {
        int secretIndex = 0;
        text = "Now choose a secret objective (0/1)";
        // printContent(startingField, text);
        switch (input.toLowerCase()) {
            case "0":
            case "1":
                text = "Are you sure? (yes/no)";
                secretIndex = Integer.parseInt(input.toLowerCase());
                sendMessages("SECRETOBJECTIVESELECTED", secretIndex);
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

    private void gameInputs(@NotNull String input) {
        switch (input.toLowerCase().split(" ")[0]) {
            case "place":
                if (player.getHand().size() == 3) {
                    String[] placeInput = handlePlaceInput(input);
                    if (placeInput != null)
                        return;
                } else
                    text = "You are in drawing phase!";
                break;
            case "draw":
                if (player.getHand().size() < 3) {
                    String[] drawInput = handleDrawInput(input);
                    if (drawInput != null)
                        return;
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
                        return;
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
                } else {
                    text = "Invalid command, retry (" + (player.getHand().size() == 3 ? "place *cardIndex(0-1-2)* *x* *y* (or flip *cardIndex(0-1-2)*)" : "draw *deckStringType(gold/resource)* *deckIndex(0-1-2)*") + ")";
                    return;
                }
                break;
        }

        // TODO CHECK IF YOUR TURN

        //PLACE
        // TODO
        //  sendMessages("CARDPLACED", cardHandSelected, position);
        // TODO check if position given is in position available of codex

        //DRAW
        // TODO
            /*
               sendMessages("GOLDDECKCARDDRAWN", client.getBoard().getGoldDeck().getFirst());
               sendMessages("RESOURCEDECKCARDDRAWN", client.getBoard().getResourceDeck().getFirst());
               // flipped
               sendMessages(flippedResourceCards, "RESOURCECARDDRAWN");
                 sendMessages(flippedGoldCards, "GOLDCARDDRAWN");
             */

        //FLIP
        // TODO
        //  sendMessages("HANDCARDFLIPPED", cardHandSelected, index);

        //SPY
        // TODO
        sendMessages();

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

    public void inputReader() {
        printThread = new Thread(() -> {
            scanner = new NonBlockingScanner(lock);
            while (true) {
                synchronized (lock) {
                    while (!scanner.hasInput() && !isNeededUpdate)
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                }
                if (scanner.hasInput()) {
                    String input = scanner.getInput();
                    switch (scene) {
                        case "startScreen":
                            startingInputs(input);
                            break;
                        case "waitingRoom":
                            waitingRoomInputs(input);
                            break;
                        case "terrainScene":
                            terrainFlipChoosing(input);
                            break;
                        case "secretSelection":
                            secretCardChoosing(input);
                            break;
                        case "mainGame":
                            if (lobby.isPreGameEnded()) {
                                gameInputs(input);
                            }
                            break;
                        case "resultScreen":
                            resultScreenInputs(input);
                            break;
                    }
                }
                if (isContentChanged || isTextChanged)
                    printContent(content, text);
                isNeededUpdate = false;
            }
        });

        printThread.start();
    }

    public void updateNeeded() {
        synchronized (lock) {
            isNeededUpdate = true;
            lock.notify();
        }
    }

    private void resultScreenInputs(String input) {
        // TODO
    }

    public void stopPrintThread() {
        try {
            printThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Failed to stop main thread", e);
        }
    }

    public static class NonBlockingScanner {
        private final BufferedReader reader;
        private final Thread inputThread;
        private String input;
        private boolean inputAvailable = false;

        public NonBlockingScanner(Object lock) {
            reader = new BufferedReader(new InputStreamReader(System.in));
            inputThread = new Thread(() -> {
                while (true)
                    try {
                        input = reader.readLine();
                        inputAvailable = true;
                        synchronized (lock) {
                            lock.notify();
                        }
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
            });
            inputThread.setDaemon(true);
            inputThread.start();
        }

        public boolean hasInput() {
            return inputAvailable;
        }

        public String getInput() {
            if (inputAvailable) {
                inputAvailable = false;
                return input;
            }
            return null;
        }

        public void stopInput() {
            try {
                inputThread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
