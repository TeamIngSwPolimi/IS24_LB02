package it.polimi.ingsw.client;

import it.polimi.ingsw.client.view.CLIApplication;
import it.polimi.ingsw.server.ConnectionUtil;
import it.polimi.ingsw.server.model.Lobby;
import it.polimi.ingsw.server.model.User;
import it.polimi.ingsw.server.model.utils.Board;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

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
        player.setMaster(false);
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

        switch (streamObjects.getFirst().toString()) {
            case "PING":
                pongServer();
                break;
            case "RESPONSELOBBYEMPTY":
                responseLobbyEmpty((boolean) streamObjects.get(1));
                break;
            case "UPDATEBOARD":
                updateBoard((Board) streamObjects.get(1));
                break;
            case "UPDATELOBBY":
                updateLobbyChangeScene((Lobby) streamObjects.get(1));
                break;
            case "LOBBYCLOSED":
                showLobbyClosed();
                break;
            case "FINALUPDATELOBBY":
                updateLobby((Lobby) streamObjects.get(1));
                break;
            case "PRINTSTATISTICS":
                printStatistics();
                break;
            case "UPDATEPLAYER":
                updatePlayer((User) streamObjects.get(1));
                break;
            case "UPDATEPLAYERFROMLOBBY":
                updatePlayerFromLobby((Lobby) streamObjects.get(1));
                break;
            case "SHOWALERT":
                showAlert();
                break;
            case "STARTGAME":
                startGame();
            case "SHOWBACKSECRETOBJECTIVE":
                //cliApplication.drawStartingSecretObjectives(); TODO
                break;
            case "STARTTURN":
                startTurn((String) streamObjects.get(1), (boolean) streamObjects.get(2));
                break;
            case "HANDCARDFLIPPEDRESPONSE":
                handCardFlippedResponse((GameCard) streamObjects.get(1), (int) streamObjects.get(2));
                break;
            case "DRAWCARD":
                drawCard();
                break;
            case "RESOURCEDECKEMPTY":
                //resourceDeckEmpty();
                break;
            case "GOLDDECKEMPTY":
                //goldDeckEmpty();
                break;
            case "MAKEFLIPPEDRESOURCECARDINVISIBLE":
                break;
            case "MAKEFLIPPEDGOLDCARDINVISIBLE":
                break;
            case "ENDGAME":
                endGame();
                break;
            case "GOTORESULTSCREEN":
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
        CLIApplication.start();
        System.out.println("The lobby has been closed by the master");
    }


    private void responseLobbyEmpty(boolean lobbyAlreadyExists) {
        if (!lobby.getPlayers().contains(player))
            if (lobbyAlreadyExists)
                System.out.println("A lobby already exists, join one!\n");
            else
                System.out.println("A lobby doesn't exist yet, create one!\n");
    }

    /**
     * show alert into TUI
     */
    public void showAlert() {
        try {
            String alert = (String) in.readObject();
            if (!(Objects.equals(alert, "a lobby has just been created") && player.isMaster()))
                System.out.println(alert);
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public void startGame() throws IOException, InterruptedException {
        if (lobby.getPlayers().contains(player)) {
            sendMessages("UPDATEPLAYERONCLIENTHANDLER", player);
            cliApplication.drawPlayers();
            for (int i = 0; i < 5; i++)
                System.out.println();
            CLIApplication.printContent(cliApplication.drawDrawDecks(board.getResourceDeck(), board.getFlippedResourceCards(), board.getGoldDeck(), board.getFlippedGoldCards()));
            cliApplication.drawCodexNaturalis(player.getCodex());
            //cliApplication.drawHandAndObjectives(board.getObjectiveCards(), player.getHand(),null); TODO case no secreat objective
        }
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
        if (lobby.getPlayers().contains(player) && lobby.isWaiting()) {
            CLIApplication.clearTerminal();
            if (printedLobby != null) {
                printedLobby = cliApplication.updateLobbyFile(printedLobby, lobby.getNumOfPlayers(), lobby.getPlayersUsernames());
                CLIApplication.printContent(printedLobby);
                printedLobby = null;
            } else {
                printedLobby = cliApplication.drawLobby(lobby.getLobbySize(), lobby.getPlayersUsernames());
                CLIApplication.printContent(printedLobby);
            }
        }
    }

    public void updatePlayer(User playerParam) {
        player = playerParam;
    }

    public void updateBoard(Board boardParam) {
        board = boardParam;
        //cliApplication.drawDrawDecks(board.getResourceDeck(),board.getFlippedResourceCards(),board.getGoldDeck(),board.getFlippedGoldCards());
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