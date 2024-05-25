package it.polimi.ingsw.client;

import it.polimi.ingsw.client.view.CLIApplication;
import it.polimi.ingsw.server.ConnectionUtil;
import it.polimi.ingsw.server.model.Lobby;
import it.polimi.ingsw.server.model.User;
import it.polimi.ingsw.server.model.utils.Board;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

import static it.polimi.ingsw.client.view.CLIApplication.getStartingFile;
import static it.polimi.ingsw.client.view.CLIApplication.printContent;


public class ClientCLI extends Client implements Runnable {
    private final CLIApplication cliApplication;
    private ArrayList<StringBuilder> printedLobby;

    public ClientCLI(@NotNull Socket socket) throws IOException {
        this.cliApplication = new CLIApplication();
        this.disconnection = false;
        player = new User();
        this.socket = socket;
        out = new ObjectOutputStream(socket.getOutputStream());
        in = new ObjectInputStream(socket.getInputStream());
        printedLobby = null;
    }

    public static void launch(String[] args) throws IOException, InterruptedException {
        conn = new ConnectionUtil();
        Socket socket = new Socket(conn.host, conn.port);
        ClientCLI client = new ClientCLI(socket);
        client.sendMessages("CONNECTION");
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
                String[] userInputs = startingInputs();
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
                close();
                break;

            default:
                break;
        }
    }

    private void showLobbyClosed() throws IOException, InterruptedException {
        sendMessages("UPDATELOBBYREQUEST");
        System.out.println("The lobby has been closed by the master");
    }


    private void responseLobbyEmpty(boolean lobbyAlreadyExists) throws IOException, InterruptedException {
        if (!lobby.getPlayers().contains(player)) {
            CLIApplication.clearTerminal();
            printContent(getStartingFile());
            if (lobbyAlreadyExists)
                System.out.println("A lobby already exists, join one!\n");
            else
                System.out.println("A lobby doesn't exist yet, create one!\n");
        }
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
        //cliApplication.drawHandAndObjectives(board.getObjectiveCards(), player.getHand(),null); TODO case no secreat objective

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
            CLIApplication.clearTerminal();
            if (printedLobby != null) {
                printedLobby = cliApplication.updateLobbyFile(printedLobby, lobby.getNumOfPlayers(), lobby.getPlayersUsernames());
                printContent(printedLobby);
                printedLobby = null;
            } else {
                printedLobby = cliApplication.drawLobby(lobby.getLobbySize(), lobby.getPlayersUsernames());
                printContent(printedLobby);
            }
            waitingInput();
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
    public String @NotNull [] startingInputs() {
        String username = "user";
        String mode = "join";
        int numberOfPlayers = 2;
        Scanner scanner = new Scanner(System.in);
        while (scanner.hasNextLine()) {
            String input = scanner.nextLine().trim();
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
                System.out.println("Please enter a valid Lobby dimension (2-4 players)!");
                continue;
            }
            if (!username.matches("^[a-zA-Z0-9_-]{3,12}$"))
                System.out.println("Please enter a valid username (3-12 characters, letters, digits, underscores, hyphens)!");
            else break;
        }
        scanner.close();
        return new String[]{username, mode, String.valueOf(numberOfPlayers)};
    }

    public void waitingInput() throws IOException, InterruptedException {
        Scanner scanner = new Scanner(System.in);
        while (scanner.hasNextLine()) {
            String input = scanner.nextLine().trim();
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
                // TODO
                break;
            }
            System.out.println("Invalid command, retry (quit/back" + (player.isMaster() ? "/start" : "") + ")");
        }
        scanner.close();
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