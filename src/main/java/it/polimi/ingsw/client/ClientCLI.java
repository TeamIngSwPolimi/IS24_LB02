package it.polimi.ingsw.client;

import it.polimi.ingsw.client.view.CLIApplication;

import it.polimi.ingsw.client.view.GUI.GUIApplication;
import it.polimi.ingsw.client.view.GUI.GUIController;
import it.polimi.ingsw.server.ConnectionUtil;
import it.polimi.ingsw.server.model.Lobby;
import it.polimi.ingsw.server.model.User;
import it.polimi.ingsw.server.model.utils.Board;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import javafx.application.Platform;
import org.jetbrains.annotations.NotNull;

import java.io.*;
import java.net.Socket;
import java.util.Objects;

public class ClientCLI extends Client implements Runnable {
    private final CLIApplication cliApplication;


    public ClientCLI(@NotNull Socket socket) throws IOException {
        this.cliApplication = new CLIApplication();
        this.disconnection = false;
        this.socket = socket;
        out = new ObjectOutputStream(socket.getOutputStream());
        in = new ObjectInputStream(socket.getInputStream());
    }

    public static void launch(String[] args) throws IOException {
        conn = new ConnectionUtil();
        ClientCLI client;
        Socket socket = new Socket(conn.host, conn.port);
        client = new ClientCLI(socket);
        Thread thread = new Thread(client);
        thread.start();
        CLIApplication.setClient(client);
        CLIApplication.launch();
    }

    @Override
    public void run() {
        sendMessage("CONNECTION");
        while (!disconnection) {
            try {
                String response = (String) in.readObject();
                if (response == null)
                    response = "CLOSE";
                handleServerResponse(response);
            } catch (IOException | ClassNotFoundException e) {
                throw new RuntimeException(e);
            } catch (ClassCastException e) {
                continue; // check if it is possible to modify "default case" in orer to manage this
            }
        }
    }


    private void handleServerResponse(@NotNull String response) throws IOException, ClassNotFoundException {
        switch (response) {
            case "PING":
                pongServer();
                break;
            case "RESPONSELOBBYEMPTY":
                responseLobbyEmpty();
                break;
            case "UPDATEBOARD":
                updateBoard();
                break;
            case "UPDATELOBBY":
                updateLobby();
                break;
            case "PRINTLOBBY":
                printLobby();
                break;
            case "PRINTSTATISTICS":
                printStatistics();
                break;
            case "UPDATEPLAYER":
                updatePlayer();
                break;
            case "UPDATEPLAYERFROMLOBBY":
                updatePlayerFromLobby();
                break;
            case "UPDATENUMOFPLAYERS":
                updateNumOfPlayers();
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
                startTurn();
                break;
            case "HANDCARDFLIPPEDRESPONSE":
                handCardFlippedResponse();
                break;
            case "DRAWCARD":
                drawCard();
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

    private void responseLobbyEmpty() throws IOException, ClassNotFoundException {

        boolean lobbyAlreadyExists = (boolean) in.readObject();
        {
            //// IF "QUIT" anytime => player disconnects
            //// IF MASTER => QUIT/STOP will stop the game

            //// IF SAVE anytime => will create a JSON with the state of the game

            ////// ELSE => LOBBY
        }
    }
    /**
     * show alert into TUI
     */
    public void showAlert(){
        try {
            String alert = (String) in.readObject();
            if (!(Objects.equals(alert, "a lobby has just been created") && player.getMaster()))
                System.out.println(alert);
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    public void startGame(){
        if (lobby.getPlayers().contains(player)) {
            sendMessage("UPDATEPLAYERONCLIENTHANDLER");
            sendMessage(player);
            cliApplication.drawPlayers();
        }
    }
    public void startTurn(){
        try {
            String currentPlayerUsername = (String) in.readObject();
            boolean isEnding = (boolean) in.readObject();
            if (Objects.equals(player.getUsername(), currentPlayerUsername))
                cliApplication.myTurn(isEnding);
            else
                cliApplication.waitYourTurn(currentPlayerUsername);
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    public void handCardFlippedResponse(){
        try {
            GameCard handCard = (GameCard) in.readObject();
            int index = (int) in.readObject();
            player.getHand().get(index).setFlip(handCard.isFlipped());
            player.getHand().get(index).setPlaceable(handCard.isPlaceable());
            // TODO
            //mainGameController.handPlayerPreparation();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    public void printLobby() {
        cliApplication.drawLobby(lobby.getLobbySize(), lobby.getPlayersUsernames());
    }

    public void printStatistics() {
        cliApplication.drawStatisticsBoard(lobby.getAllHands(), lobby.getAllResources(), lobby.getPlayersUsernames(), lobby.getAllSecretsBack());
    }
    public void drawCard(){
        // TODO
    }
    public void endGame() {
        System.out.println("CALCULATING OBJECTIVE POINTS...");
    }
    public void goToResultScreen() {
        cliApplication.setClient(this);
        System.out.println("GAME ENDED");
        System.out.println("go to result screen");
        // aspetto il comando da decidere per andare in result screen
    }
    public void updateLobby() throws IOException, ClassNotFoundException {
        lobby = (Lobby) in.readObject();
    }
    public void updatePlayer(){
        try {
            player = (User) in.readObject();
            //cliApplication.drawHandAndObjectives(player.getGame().getBoard().getObjectives(), player.getHand(),player.getCodex().getSecretObjective());
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    public void updateBoard() {
        try {
            board = (Board) in.readObject();
            //cliApplication.drawDrawDecks(board.getResourceDeck(),board.getFlippedResourceCards(),board.getGoldDeck(),board.getFlippedGoldCards());
            }
        catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

}