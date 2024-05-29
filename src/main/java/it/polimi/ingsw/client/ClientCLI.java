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
    private static String text;
    private final CLIApplication cliApplication;
    private final NonBlockingScanner scanner;
    ArrayList<StringBuilder> userField;
    private ArrayList<StringBuilder> content;
    private boolean isLobbyClosed;
    private String scene;
    // TODO fix quit
    // TODO fix lobby

    public ClientCLI(@NotNull Socket socket) throws IOException {
        player = new User();
        content = new ArrayList<>();
        out = new ObjectOutputStream(socket.getOutputStream());
        in = new ObjectInputStream(socket.getInputStream());
        text = "";
        this.scanner = new NonBlockingScanner();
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
        while (!disconnection) {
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
                close();
                break;
            case "STOPEXECUTION":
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
        userField = Stream.of(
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

        content = userField;
        //  printContent(userField, text);

    }

    private void waitingRoomScene() {
        text = "Possible actions: back/quit" + (player.isMaster() ? "/start   " : "   ");
        // printContent(cliApplication.drawLobby(lobby.getLobbySize(), lobby.getPlayersUsernames()), text);
        content = cliApplication.drawLobby(lobby.getLobbySize(), lobby.getPlayersUsernames());
    }

    private void startScreenScene() {
        //  printContent(getStartingFile(), text); // TODO
        content = getStartingFile();

    }

    private void showLobbyClosed() {
        isLobbyClosed = true;
        sendMessages("UPDATELOBBYREQUEST");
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

    public void startingInputs(@NotNull String input) {
        content = getStartingFile();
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
            sendMessages("JOINLOBBY", username, mode, numberOfPlayers);
            this.scene = "waitingRoom";
        }
    }

    public void waitingRoomInputs(@NotNull String input) {
        String numPlayerException = "Invalid command";
        content = cliApplication.drawLobby(lobby.getLobbySize(), lobby.getPlayersUsernames());
        switch (input.toLowerCase()) {
            case "back":
                this.scene = "startScreen";
                if (getLobby().getNumOfPlayers() > 0)
                    sendMessages("REMOVEPLAYERFROMLOBBY");
                sendMessages("ASKIFEMPTYLOBBY");
                break;
            case "start":
                if (player.isMaster()) {
                    this.scene = "mainGame"; // TODO cancel, used to test
                    sendMessages("READYTOPLAY");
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
        text = numPlayerException + ", retry (quit/back" + (player.isMaster() ? "/start)" : ")");
    }

    private boolean terrainFlipChoosing(ArrayList<StringBuilder> startingField) {
        boolean isChoosing = true;
        text = "Decide if you want to flip you terrain (flip/place/quit)";
        while (true) {
            printContent(startingField, text);
            String input = scanner.getInput();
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

    private void secretCardChoosing(ArrayList<StringBuilder> startingField) {
        boolean isChoosing = true;
        int secretIndex = 0;
        text = "Now choose a secret objective (0/1)";
        while (true) {
            printContent(startingField, text);
            String input = scanner.getInput();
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

    private void gameInputs(String input) {

        while (Objects.equals(this.scene, "mainGame")) { // TODO check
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
                    } else
                        text = "Invalid command, retry (" + (player.getHand().size() == 3 ? "place *cardIndex(0-1-2)* *x* *y* (or flip *cardIndex(0-1-2)*)" : "draw *deckStringType(gold/resource)* *deckIndex(0-1-2)*") + ")";
                    break;
            }
            printContent(userField, text);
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
        Thread mainThread = new Thread(new Runnable() {
            @Override
            public void run() {
                NonBlockingScanner scanner = new NonBlockingScanner();

                while (true) {
                    printContent(content, text);
                    if (scanner.hasInput()) {
                        String input = scanner.getInput();
                        switch (scene) {
                            case "startScreen":
                                startingInputs(input);
                                break;
                            case "waitingRoom":
                                waitingRoomInputs(input);
                                break;
                            case "mainGame":
                                if (lobby.isPreGameEnded())
                                    gameInputs(input);
                                break;
                            case "resultScreen":
                                resultScreenInputs(input);
                                break;
                        }

                        printContent(content, text);
                    }
                    try {
                        Thread.sleep(9000); // change
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        });

        mainThread.setDaemon(true);
        mainThread.start();
    }

    private void resultScreenInputs(String input) {
        // TODO
    }

    public static class NonBlockingScanner {
        private final BufferedReader reader;
        private String input;
        private boolean inputAvailable = false;

        public NonBlockingScanner() {
            reader = new BufferedReader(new InputStreamReader(System.in));
            Thread inputThread = new Thread(new Runnable() {
                public void run() {
                    try {
                        input = reader.readLine();
                        inputAvailable = true;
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