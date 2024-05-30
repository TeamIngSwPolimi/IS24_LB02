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
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * ClientCLI is responsible for managing the client's communication with the server in a command-line interface (CLI) application.
 * It handles sending and receiving messages, maintaining the state of the client, and responding to various server requests.
 */
@SuppressWarnings("SpellCheckingInspection")
public class ClientCLI extends Client implements Runnable {
    private final static Object lock = new Object();
    private static String text;
    private final CLIApplication cliApplication;
    private ArrayList<StringBuilder> content;
    private boolean isLobbyClosed;
    private String scene;
    private String currentPlayerUsername;
    private boolean isNeededUpdate;
    private boolean isTextChanged;
    private boolean isContentChanged;
    private NonBlockingScanner scanner;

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
        this.persistentMode = "join";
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

    /**
     * Prints the content of the specified ArrayList of StringBuilder objects.
     *
     * @param contentParam the content to be printed.
     * @param text         additional text to be printed after the content.
     */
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
            } catch (EOFException ignored) {
            } catch (ClassNotFoundException | IOException | InterruptedException e) {
                System.out.println("Server closed");
                disconnection = true;
            }
        try {
            in.close();
            out.close();
            socket.close();
            System.exit(0);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @SuppressWarnings("BusyWait")
    @Override
    public void pong() {
        Timer timer = new Timer();
        TimerTask task = new TimerTask() {
            @Override
            public void run() {
                if (ping) {
                    ping = false;
                    sendMessages("PONG");
                } else {
                    System.out.println("Server disconnected");
                    disconnection = true;
                    timer.cancel();
                }
            }
        };
        timer.scheduleAtFixedRate(task, 1000, 10000);
        while (!disconnection) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Handles the response from the server based on the received stream of objects.
     *
     * @param streamObjects the list of objects received from the server.
     * @throws IOException          if an I/O error occurs while handling the response.
     * @throws InterruptedException if the thread is interrupted while handling the response.
     */
    @Override
    public void handleResponse(@NotNull List<Object> streamObjects) throws IOException, InterruptedException {
        Thread.sleep(100);
        switch (streamObjects.getFirst().toString()) {
            case "STARTPING":
                new Thread(this::pong).start();
                break;
            case "PING":
                sendMessages("PONGRESPONSE");
                break;
            case "PINGRESPONSE":
                this.ping = true;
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
            case "ASKMODERESPONSE":
                persistentMode = (String) streamObjects.get(1);
            case "LOBBYCLOSED":
                showLobbyClosed();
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
                textChangeNotify((String) streamObjects.get(1));
                updateNeeded();
                break;
            case "STARTGAME":
                sendMessages("UPDATEPLAYERONCLIENTHANDLER", player);
                if (lobby.getPlayers().contains(player))
                    startGame();
                break;
            case "STARTTURN":
                if (lobby.getPlayers().contains(player)) {
                    currentPlayerUsername = (String) streamObjects.get(1);
                    startTurn((boolean) streamObjects.get(2));
                    updateNeeded();
                }
                break;
            case "HANDCARDFLIPPEDRESPONSE":
                if (lobby.getPlayers().contains(player))
                    handCardFlippedResponse((GameCard) streamObjects.get(1), (int) streamObjects.get(2));
                break;
            case "DRAWCARD":
                drawCard();
                break;
            case "ENDGAME":
                if (lobby.getPlayers().contains(player))
                    endGame();
                break;
            case "DISABLEALL":
                String username = (String) streamObjects.get(1);
                disableAll(username);
                break;
            case "GOTORESULTSCREEN":
                if (lobby.getPlayers().contains(player))
                    goToResultScreen();
                break;
            case "CLOSE":
                close();
                break;
            case "STOPEXECUTION":
                sendMessages("CLOSE");
                this.disconnection = true;
            default:
                break;
        }
    }

    public void disableAll(String username) {
        lobby.setIsInGame(false);
        this.scene = "startScreen";
        contentChangeNotify(getStartingFile());
        textChangeNotify(username + " disconnected from the game");
        updateNeeded();
    }

    private void textChangeNotify(String newText) {
        text = newText;
        isTextChanged = true;
    }

    private void contentChangeNotify(ArrayList<StringBuilder> newContent) {
        if (!areContentsEqual(newContent, content)) {
            content = newContent;
            isContentChanged = true;
        }
    }

    private boolean areContentsEqual(ArrayList<StringBuilder> list1, ArrayList<StringBuilder> list2) {
        if (list1 == list2) return true;  // If they are the same reference
        if (list1 == null || list2 == null) return false;  // If one is null
        if (list1.size() != list2.size()) return false;  // If they have different sizes
        for (int i = 0; i < list1.size(); i++)
            if (!list1.get(i).toString().contentEquals(list2.get(i)))
                return false;  // If any StringBuilder's content is different
        return true;
    }

    private void showLobbyClosed() {
        isLobbyClosed = true;
        sendMessages("UPDATELOBBYREQUEST");
    }

    private void responseLobbyEmpty(boolean lobbyAlreadyExists) {
        if (Objects.equals(this.scene, "startScreen")) {
            textManager(lobbyAlreadyExists);
            contentChangeNotify(getStartingFile());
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
            textChangeNotify(newText);
        }
    }

    public void startGame() {
        if (!lobby.isPreGameEnded()) {
            this.scene = "terrainFlipSelection";
            text = "Decide if you want to flip you terrain (flip/place/quit)";
            updateStartingField(false);
        } else {
            sendMessages("TURNREQUEST");
            this.scene = "mainGame";
        }
        updateNeeded();
    }

    public void startTurn(boolean isEnding) {
        updateUserField();
        if (Objects.equals(player.getUsername(), currentPlayerUsername))
            text = isEnding ? "IT'S YOUR TURN! (LAST TURN) ('place *cardIndex(0-1-2)* *x* *y*' or 'flip *cardIndex(0-1-2)*')" : "IT'S YOUR TURN! ('place *cardIndex(0-1-2)* *x* *y*' or 'flip *cardIndex(0-1-2)*')";
        else
            text = isEnding ? "IT'S " + currentPlayerUsername + " TURN! (LAST TURN)" : "IT'S " + currentPlayerUsername + " TURN!";
        updateNeeded();
    }

    public void handCardFlippedResponse(@NotNull GameCard handCard, int index) {
        player.getHand().get(index).setFlip(handCard.isFlipped());
        player.getHand().get(index).setPlaceable(handCard.isPlaceable());
        updateNeeded();
    }

    @Override
    public void endGame() {
        textChangeNotify("CALCULATING OBJECTIVE POINTS...");
        updateNeeded();
    }

    @Override
    public void goToResultScreen() {
        CLIApplication.setClient(this);
        this.scene = "resultScreen";
        textChangeNotify("GAME ENDED (go to result screen with command 'result')");
        updateNeeded();
    }

    @Override
    public void updateLobby(Lobby lobbyParam) {
        lobby = lobbyParam;
    }

    @Override
    public void updateLobbyChangeScene(Lobby lobbyParam) {
        updateLobby(lobbyParam);
        if (Objects.equals(this.scene, "waitingRoom"))
            if (lobby.getNumOfPlayers() < 1) {
                this.scene = "startScreen";
                contentChangeNotify(getStartingFile());
                return;
            } else {
                text = "Possible actions: back/quit" + (player.isMaster() ? "/start   " : "   ");
                contentChangeNotify(cliApplication.drawLobby(lobby.getLobbySize(), lobby.getPlayersUsernames()));
                updateNeeded();
            }
        if (Objects.equals(this.scene, "mainGame") && !lobby.isPreGameEnded()) {
            textChangeNotify("Wait for the other player!");
            content = Stream.of(
                    cliApplication.drawDrawDecks(board.getResourceDeck(), board.getFlippedResourceCards(), board.getGoldDeck(), board.getFlippedGoldCards()),
                    cliApplication.drawCodexNaturalis(player.getCodex(), lobby.getPlayers().get(player.getPositionSpiedPlayerInLobby()).getUsername()),
                    cliApplication.drawHandAndObjectives(board.getObjectives(), player.getHand(), player.getCodex().getSecretObjective()),
                    cliApplication.drawStatisticsBoard(lobby.getAllHands(), lobby.getAllResources(), lobby.getPlayersUsernames(), lobby.getAllSecretsBack(), lobby.isPreGameEnded(), lobby.getAllScores(), player.getUsername())
            ).flatMap(ArrayList::stream).collect(Collectors.toCollection(ArrayList::new));
            updateNeeded();
        }
    }

    @Override
    public void drawCard() throws IOException, InterruptedException {
        text = "Draw a card! (draw *deckStringType(gold/resource)* *deckIndex(0-1-2)*";
        updateUserField();
        updateNeeded();
    }

    @Override
    public void updatePlayer(User playerParam) {
        player = playerParam;
        if (lobby.isPreGameEnded())
            updateUserField();
        updateNeeded();
    }

    @Override
    public void updateBoard(Board boardParam) {
        board = boardParam;
        updateNeeded();
    }

    /**
     * Processes the starting inputs provided by the user.
     *
     * @param input the input string provided by the user.
     * @throws URISyntaxException if a URI syntax error occurs.
     */
    public void startingInputs(@NotNull String input) throws URISyntaxException {
        String username;
        String mode = "join";
        int numberOfPlayers = 2;
        switch (input.toLowerCase()) {
            case String s when s.startsWith("load "):
                mode = "load";
                persistentMode = "load";
                String[] parts = input.split(" ");
                username = parts[1];
                ArrayList<StringBuilder> fileNames = new ArrayList<>();
                File savesDirectory = new File(System.getProperty("user.dir"), "saves");
                if (Files.exists(savesDirectory.toPath()) && Files.isDirectory(savesDirectory.toPath())) {
                    try {
                        String[] files = savesDirectory.list();
                        if (files != null)
                            for (String file : files)
                                fileNames.add(new StringBuilder(file));
                        else
                            textChangeNotify("Saves folder is empty");
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                } else
                    textChangeNotify("Saves folder not found");
                if (parts.length > 2 && fileNames.stream().anyMatch(sb -> sb.toString().equals(parts[2]))) {
                    if (!lobby.getPlayersUsernames().contains(username)) {
                        this.scene = "waitingRoom";
                        sendMessages("JOINLOBBY", username, "load", parts[2].trim());
                    } else textChangeNotify("Username already taken!");
                    return;
                } else {
                    textChangeNotify("Choose file (load *username* *file name*)");
                    contentChangeNotify(fileNames);
                }
                break;
            case String s when s.startsWith("play "):
                mode = "join";
                username = input.substring(5).trim();
                break;
            case "quit":
                quit();
                return;
            default:
                username = input.trim();
                break;
        }
        if (!username.isEmpty() && Character.isDigit(username.charAt(username.length() - 1))) {
            numberOfPlayers = Character.getNumericValue(username.charAt(username.length() - 1));
            username = username.substring(0, username.length() - 1).trim();
        }
        if (numberOfPlayers < 2 || numberOfPlayers > 4) {
            textChangeNotify("Please enter a valid Lobby dimension (2-4 players)!");
            return;
        }
        if (!username.matches("^[a-zA-Z0-9_-]{3,12}$"))
            textChangeNotify("Please enter a valid username (3-12 characters, letters, digits, underscores, hyphens)!");
        else {
            if (lobby.isInGame())
                textChangeNotify("Game already started");
            else if (lobby.getNumOfPlayers() >= lobby.getLobbySize())
                textChangeNotify("The lobby is full");
            else if (!mode.equals("load")) {
                if (!lobby.getPlayersUsernames().contains(username)) {
                    this.scene = "waitingRoom";
                    sendMessages("JOINLOBBY", username, mode, numberOfPlayers);
                    sendMessages("ASKMODE");
                } else textChangeNotify("Username already taken!");
            }
        }
    }

    /**
     * Processes the inputs provided by the user in the waiting room.
     *
     * @param input the input string provided by the user.
     */
    public void waitingRoomInputs(@NotNull String input) {
        String numPlayerException = "Invalid command";
        switch (input.toLowerCase()) {
            case "back":
                if (getLobby().getNumOfPlayers() == 1)
                    persistentMode = "join";
                this.scene = "startScreen";
                if (getLobby().getNumOfPlayers() > 0)
                    sendMessages("REMOVEPLAYERFROMLOBBY");
                sendMessages("ASKIFEMPTYLOBBY");
                break;
            case "start":
                if (player.isMaster()) {
                    int numOfPlayers = lobby.getNumOfPlayers();
                    if ((Objects.equals(persistentMode, "join") && (numOfPlayers < 2 || numOfPlayers > 4)) || (Objects.equals(persistentMode, "load") && (numOfPlayers != lobby.getLobbySize())))
                        numPlayerException = "Invalid number of players (wait until the lobby has at least 2 players)";
                    else {
                        if (!lobby.isPreGameEnded()) {
                            this.scene = "terrainFlipSelection";
                            textChangeNotify("Decide if you want to flip you terrain (flip/place/quit)");
                        } else
                            this.scene = "mainGame";
                        sendMessages("READYTOPLAY");
                        return;
                    }
                }
                break;
            case "quit":
                quit();
                return;
            default:
                numPlayerException = "Invalid command";
                break;
        }
        textChangeNotify(numPlayerException + ", retry (quit/back" + (player.isMaster() ? "/start)" : ")"));
    }

    private void quit() {
        sendMessages("STOPEXECUTIONREQUEST");
        textChangeNotify("Exiting the game");
    }

    private void terrainFlipChoosing(@NotNull String input) throws IOException, InterruptedException {
        switch (input.toLowerCase().trim()) {
            case "flip":
                textChangeNotify("Terrain card flipped (flip/place/quit)");
                player.getCodex().getTerrain().flip();
                updateStartingField(false);
                break;
            case "quit":
                quit();
                break;
            case "place":
                sendMessages("TERRAINCARDPLACED", getPlayer(), getPlayer().getCodex().getTerrain().isFlipped());
                textChangeNotify("Now choose a secret objective (0/1)");
                this.scene = "secretSelection";
                updateStartingField(true);
                break;
            default:
                textChangeNotify("Invalid command, retry (flip/place/quit)");
                break;
        }

    }

    private void secretCardChoosing(@NotNull String input) throws IOException, InterruptedException {
        switch (input.toLowerCase()) {
            case "0":
            case "1":
                sendMessages("SECRETOBJECTIVESELECTED", Integer.parseInt(input.toLowerCase()));
                this.scene = "mainGame";
                break;
            case "quit":
                quit();
                return;
            default:
                textChangeNotify("Invalid command, retry (0/1)");
                break;
        }
    }

    private void updateUserField() {
        this.scene = "mainGame";
        try {
            Thread.sleep(25);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        ArrayList<StringBuilder> userField = Stream.of(
                cliApplication.drawDrawDecks(board.getResourceDeck(), board.getFlippedResourceCards(), board.getGoldDeck(), board.getFlippedGoldCards()),
                cliApplication.drawCodexNaturalis(player.getCodex(), lobby.getPlayers().get(player.getPositionSpiedPlayerInLobby()).getUsername()),
                cliApplication.drawHandAndObjectives(board.getObjectives(), player.getHand(), player.getCodex().getSecretObjective()),
                cliApplication.drawStatisticsBoard(lobby.getAllHands(), lobby.getAllResources(), lobby.getPlayersUsernames(), lobby.getAllSecretsBack(), lobby.isPreGameEnded(), lobby.getAllScores(), player.getUsername())
        ).flatMap(ArrayList::stream).collect(Collectors.toCollection(ArrayList::new));
        contentChangeNotify(userField);
    }

    private void updateStartingField(boolean isChoosingSecret) {
        try {
            Thread.sleep(25);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        ArrayList<StringBuilder> startingField = Stream.of(cliApplication.drawDrawDecks(board.getResourceDeck(), board.getFlippedResourceCards(), board.getGoldDeck(), board.getFlippedGoldCards()), cliApplication.drawCodexNaturalis(player.getCodex(), lobby.getPlayers().get(player.getPositionSpiedPlayerInLobby()).getUsername()), cliApplication.drawHandAndObjectives(null, player.getHand(), null),
                cliApplication.drawStatisticsBoard(lobby.getAllHands(), lobby.getAllResources(), lobby.getPlayersUsernames(), lobby.getAllSecretsBack(), lobby.isPreGameEnded(), lobby.getAllScores(), player.getUsername())).flatMap(ArrayList::stream).collect(Collectors.toCollection(ArrayList::new));
        if (isChoosingSecret)
            startingField.addAll(cliApplication.drawStartingSecretObjectives(player.getCodex().getSecretObjectiveCards()));
        contentChangeNotify(startingField);
    }

    private void gameInputs(@NotNull String input) throws IOException, InterruptedException {
        if (player.getTurnStartToken())
            switch (input.toLowerCase().split(" ")[0]) {
                case "place":
                    placeCardManager(input);
                    break;
                case "draw":
                    drawCardManager(input);
                    break;
                case "spy":
                    spySetupManager(input);
                    break;
                case "flip":
                    flipCardManager(input);
                    break;
                default:
                    defaultGameManager(input);
                    break;
            }
    }

    private void spySetupManager(String input) throws IOException, InterruptedException {
        if (lobby.getPlayers().indexOf(player.getSpiedPlayer()) != lobby.getPlayers().indexOf(player)) {
            this.scene = "spying";
            spyPlayerManager(input);
        } else textChangeNotify("You just asked to spy yourself...");
    }

    private void spyPlayerManager(@NotNull String input) throws IOException, InterruptedException {
        String[] spyingInput = input.toLowerCase().split(" ");
        String command = spyingInput[0];
        if (spyingInput.length > 1 && command.equalsIgnoreCase("spy")) {
            String username = spyingInput[1];
            User spiedPlayer = null;
            if (lobby.getPlayersUsernames().contains(username)) {
                for (User user : lobby.getPlayers())
                    if (Objects.equals(user.getUsername(), username)) {
                        spiedPlayer = user;
                        break;
                    }
                if (spiedPlayer != null) {
                    if (!player.equals(spiedPlayer)) {
                        contentChangeNotify(cliApplication.drawCodexNaturalis(spiedPlayer.getCodex(), username));
                        textChangeNotify("You are spying " + username + " (return/spy *username*/quit)");
                    } else textChangeNotify("You just asked to spy yourself...");
                } else
                    textChangeNotify("This user isn't playing");
            } else
                textChangeNotify("This user isn't playing");
        } else if (command.equalsIgnoreCase("return")) {
            this.scene = "mainGame";
            updateUserField();
            sendMessages("TURNREQUEST");
            return;
        } else if (command.equalsIgnoreCase("quit")) {
            quit();
        } else
            textChangeNotify("Invalid input (return/spy *username*/quit");
        updateNeeded();
    }

    private void drawCardManager(@NotNull String input) {
        if (player.getHand().size() < 3) {
            String[] drawInput = handleDrawInput(input);
            if (drawInput == null) {
                textChangeNotify("Invalid command, retry (draw *deckStringType(gold/resource)* *deckIndex(0-1-2)*");
                return;
            }
            int index = Integer.parseInt(drawInput[1]);
            if (drawInput[0].equals("g") || drawInput[0].startsWith("gold")) {
                if (index == 0) {
                    if (!board.getGoldDeck().isEmpty())
                        sendMessages("GOLDDECKCARDDRAWN", board.getGoldDeck().getFirst());
                    else textChangeNotify("The chosen deck is ended!");
                } else if (!board.getFlippedGoldCards().isEmpty() && index - 1 < board.getFlippedGoldCards().size())
                    sendMessages("GOLDCARDDRAWN", board.getFlippedGoldCards().get(index - 1));
                else textChangeNotify("The card chosen doesen't exist");
            } else {
                if (index == 0) {
                    if (!board.getResourceDeck().isEmpty())
                        sendMessages("RESOURCEDECKCARDDRAWN", board.getResourceDeck().getFirst());
                    else textChangeNotify("The chosen deck is ended!");
                } else if (!board.getFlippedResourceCards().isEmpty() && index - 1 < board.getFlippedResourceCards().size())
                    sendMessages("RESOURCECARDDRAWN", board.getFlippedResourceCards().get(index - 1));
                else textChangeNotify("The card chosen doesen't exist");
            }
        } else textChangeNotify("You are in placing phase!");
    }

    private void defaultGameManager(@NotNull String input) {
        if (input.equalsIgnoreCase("save")) {
            sendMessages("SAVEGAME");
            textChangeNotify("Game saved!");
        } else if (input.equalsIgnoreCase("quit")) {
            quit();
        } else if (this.scene.equals("waitingRoom")) {
            textChangeNotify("Invalid command, retry (" + (player.getHand().size() == 3 ? "place *cardIndex(0-1-2)* *x* *y* (or flip *cardIndex(0-1-2)*)" : "draw *deckStringType(gold/resource)* *deckIndex(0-1-2)*") + ")");
        }
        updateNeeded();
    }

    private void flipCardManager(@NotNull String input) {
        ArrayList<GameCard> hand = player.getHand();
        if (hand.size() == 3) {
            int index = handleFlipInput(input);
            if (index == -1)
                return;
            sendMessages("HANDCARDFLIPPED", hand.get(index), index);
            textChangeNotify("Card flipped!");
            updateUserField();
        } else textChangeNotify("You are in drawing phase!");
    }

    private void placeCardManager(@NotNull String input) {
        if (player.getIsAbleToPlace()) {
            if (player.getHand().size() == 3) {
                String[] placeInput = handlePlaceInput(input);
                if (placeInput == null) {
                    textChangeNotify("Invalid command, retry ('place *cardIndex(0-1-2)* *x* *y*' or 'flip *cardIndex(0-1-2)*')");
                    return;
                }
                int index = Integer.parseInt(placeInput[0]);
                if (index < 0 || index > 2) {
                    textChangeNotify("Invalid cardIndex, retry with a number between 0 and 2 ('place *cardIndex(0-1-2)* *x* *y*' or 'flip *cardIndex(0-1-2)*')");
                    return;
                }
                GameCard card = player.getHand().get(Integer.parseInt(placeInput[0]));
                if (player.getCodex().getAvailablePositions().contains(placeInput[1]))
                    if (card.isPlaceable())
                        sendMessages("CARDPLACED", player.getHand().get(Integer.parseInt(placeInput[0])), placeInput[1]);
                    else textChangeNotify("You do not meet the card requisites to place it in your Codex!");
                else {
                    textChangeNotify("Try with a valid position:\n" + player.getCodex().getAvailablePositions());
                    updateNeeded();
                }
            } else textChangeNotify("You are in drawing phase!");
        } else textChangeNotify("You cannot place a card now!");
    }

    private int handleFlipInput(@NotNull String input) {
        String[] parts = input.split(" ");
        if (parts.length != 2) {
            textChangeNotify("Invalid command, retry (flip *deckIndex(0-1-2)*)");
            return -1;
        }
        try {
            int drawingCardDeckIndex = Integer.parseInt(parts[1]);
            if (drawingCardDeckIndex < 0 || drawingCardDeckIndex > 2) {
                textChangeNotify("*deckIndex* must be between 0 and 2");
                return -1;
            }
            return drawingCardDeckIndex;
        } catch (NumberFormatException e) {
            textChangeNotify("*deckIndex* must be an Integer! (0-1-2)");
            return -1;
        }
    }

    private String @Nullable [] handlePlaceInput(@NotNull String input) {
        String[] parts = input.split(" ");
        if (parts.length != 4) {
            textChangeNotify("Invalid command, retry (place *cardIndex(0-1-2)* *x* *y*)");
            return null;
        }
        try {
            int handIndex = Integer.parseInt(parts[1]);
            int x = Integer.parseInt(parts[2]);
            int y = Integer.parseInt(parts[3]);
            if (handIndex < 0 || handIndex > 3) {
                textChangeNotify("*handIndex* must be between 0 and 2");
                return null;
            }
            return new String[]{String.valueOf(handIndex), "#" + x + "|" + y};
        } catch (NumberFormatException e) {
            textChangeNotify("All numbers must be Integers!");
            return null;
        }
    }

    private String @Nullable [] handleDrawInput(@NotNull String input) {
        String[] parts = input.split(" ");
        if (parts.length != 3) {
            textChangeNotify("Invalid command, retry (draw *deckStringType(gold/resource)* *deckIndex(0-1-2)*)");
            return null;
        }
        String subject = parts[1].toLowerCase();
        if (!(subject.equals("g") || subject.startsWith("gold") || subject.equals("r") || subject.startsWith("resource"))) {
            textChangeNotify("*deckStringType* must be 'gold'/'g' if you want to draw from the gold deck or 'resource'/'r' if you want to draw from the resource deck");
            return null;
        }
        try {
            int drawingCardDeckIndex = Integer.parseInt(parts[2]);
            if (drawingCardDeckIndex < 0 || drawingCardDeckIndex > 2) {
                textChangeNotify("*deckIndex* must be between 0 and 2");
                return null;
            }
            return new String[]{subject, String.valueOf(drawingCardDeckIndex)};
        } catch (NumberFormatException e) {
            textChangeNotify("All numbers must be Integers!");
            return null;
        }
    }

    private void resultScreenInputs(@NotNull String input) {
        if (input.equalsIgnoreCase("result")) {
            sendMessages("ASKIFEMPTYLOBBY");
            contentChangeNotify(cliApplication.drawEnd(lobby.getNumOfPlayers(), lobby.getPlayersUsernames(), lobby.getAllScores()));
            textChangeNotify("GG");
        }
        if (input.equalsIgnoreCase("home")) {
            this.scene = "startScreen";
            sendMessages("ASKIFEMPTYLOBBY");
        } else
            textChangeNotify("Wrong command; GAME ENDED (go to result screen with command 'result' or in home with command 'home')");
        updateNeeded();
    }

    /**
     * Reads the starting page file and returns its content as an ArrayList of StringBuilders.
     *
     * @return an ArrayList containing the content of the starting page file as StringBuilders
     */
    public @NotNull ArrayList<StringBuilder> getStartingFile() {
        ArrayList<StringBuilder> startingFileContent = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(Objects.requireNonNull(ClassLoader.getSystemResourceAsStream("cli/starting_page.txt"))))) {
            String line;
            while ((line = br.readLine()) != null)
                startingFileContent.add(new StringBuilder(line));
        } catch (IOException e) {
            System.err.println("Error reading the file: " + e.getMessage());
        }
        return startingFileContent;
    }

    /**
     * Reads user input and processes it accordingly based on the current scene.
     */
    public void inputReader() {
        Thread printThread = new Thread(() -> {
            scanner = new NonBlockingScanner(lock);
            while (true) {
                synchronized (lock) {
                    while (!scanner.hasInput() && !isNeededUpdate) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
                if (scanner.hasInput()) {
                    String input = scanner.getInput();
                    if (input == null)
                        continue;
                    switch (scene) {
                        case "startScreen":
                            if (lobby.getPlayers().contains(player) && lobby.isInGame())
                                textChangeNotify("A game has already started, wait the other to end it!");
                            else {
                                try {
                                    startingInputs(input);
                                } catch (URISyntaxException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                            break;
                        case "waitingRoom":
                            waitingRoomInputs(input);
                            break;
                        case "terrainFlipSelection":
                            try {
                                terrainFlipChoosing(input);
                            } catch (IOException | InterruptedException e) {
                                throw new RuntimeException(e);
                            }
                            break;
                        case "secretSelection":
                            try {
                                secretCardChoosing(input);
                            } catch (IOException | InterruptedException e) {
                                throw new RuntimeException(e);
                            }
                            break;
                        case "mainGame":
                            if (lobby.isPreGameEnded()) {
                                try {
                                    gameInputs(input);
                                } catch (IOException | InterruptedException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                            break;
                        case "spying":
                            try {
                                spyPlayerManager(input);
                            } catch (IOException | InterruptedException e) {
                                throw new RuntimeException(e);
                            }
                            break;
                        case "resultScreen":
                            resultScreenInputs(input);
                            break;
                        default:
                            textChangeNotify("Wait for the other players!");
                            break;
                    }
                }
                if (isContentChanged || isTextChanged)
                    printContent(content, text);
                isNeededUpdate = false;
                isTextChanged = false;
                isContentChanged = false;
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

    public static class NonBlockingScanner {
        private final BufferedReader reader;
        private String input;
        private boolean inputAvailable = false;

        public NonBlockingScanner(Object lock) {
            reader = new BufferedReader(new InputStreamReader(System.in));
            Thread inputThread = new Thread(() -> {
                while (true) {
                    try {
                        input = reader.readLine();
                        if (input != null)
                            inputAvailable = true;
                        else
                            continue;
                        synchronized (lock) {
                            lock.notify();
                        }
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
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
    }
}
