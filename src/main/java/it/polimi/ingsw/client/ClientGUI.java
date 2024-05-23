package it.polimi.ingsw.client;

import it.polimi.ingsw.client.view.GUI.*;
import it.polimi.ingsw.server.ConnectionUtil;
import it.polimi.ingsw.server.model.Lobby;
import it.polimi.ingsw.server.model.User;
import it.polimi.ingsw.server.model.utils.Board;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import javafx.application.Platform;
import javafx.stage.Stage;
import org.jetbrains.annotations.NotNull;

import java.io.*;
import java.lang.reflect.Array;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@SuppressWarnings("SpellCheckingInspection")
public class ClientGUI extends Client implements Runnable {

    public ClientGUI(@NotNull Socket socket) {
        waitingRoomController = new WaitingRoomController();
        player = new User();
        this.socket = socket;
        try {
            out = new ObjectOutputStream(socket.getOutputStream());
            in = new ObjectInputStream(socket.getInputStream());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        this.disconnection = false;
        ping = false;
    }

    public static void launch(String[] args) {
        conn = new ConnectionUtil();
        ClientGUI client;
        try {
            Socket socket = new Socket(conn.host, conn.port);
            client = new ClientGUI(socket);
            player.setMaster(false);
            Thread thread = new Thread(client);
            thread.start();
            GUIApplication.setClient(client);
            GUIApplication.main(args);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void run() {
        System.out.println("Client started");
        sendMessages("CONNECTION");
        while (!disconnection) {
            try {
                List<Object> streamObjects = readObjects(in);
                if (streamObjects.getFirst().toString() == null)
                    streamObjects.set(0, "CLOSE");
                handleServerResponse(streamObjects);
            } catch (ClassNotFoundException | IOException e) {
                System.out.println("Server closed");
                disconnection = true;
            } catch (ClassCastException e) {
                // check if it is possible to modify "default case" in order to manage this
            }
        }
    }


    public @NotNull List<Object> readObjects(@NotNull ObjectInputStream in) throws IOException, ClassNotFoundException {
        return getObjects(in);
    }

    @NotNull
    public static List<Object> getObjects(@NotNull ObjectInputStream in) throws IOException, ClassNotFoundException {
        List<Object> receivedObjects = new ArrayList<>();
        Object obj;
        while ((obj = in.readObject()) != null)
            if (obj.getClass().isArray())
                for (int i = 0; i < Array.getLength(obj); i++)
                    receivedObjects.add(Array.get(obj, i));
            else
                receivedObjects.add(obj);
        return receivedObjects;
    }


    private void handleServerResponse(@NotNull List<Object> streamObjects) throws IOException, ClassNotFoundException {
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
                updateLobby((Lobby) streamObjects.get(1));
                break;
            case "UPDATEPLAYER":
                updatePlayer((User) streamObjects.get(1));
                break;
            case "UPDATEPLAYERFROMLOBBY":
                updatePlayerFromLobby((Lobby) streamObjects.get(1));
                break;
            case "SHOWALERT":
                showAlert((String) streamObjects.get(1));
                break;
            case "LOBBYCLOSED":
                showLobbyClosedLabel();
                break;
            case "STARTGAME":
                startGame();
                break;
            case "SHOWBACKSECRETOBJECTIVE":
                if (mainGameController != null)
                    mainGameController.showBackSecretObjectives();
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

    public void endGame() {
        Platform.runLater(() -> mainGameController.guideLabel.setText("CALCULATING OBJECTIVE POINTS..."));
    }

    public void goToResultScreen() {
        GUIApplication.setClient(this);
        Platform.runLater(() -> {
            mainGameController.saveGameButton.setDisable(true);
            mainGameController.quitGameButton.setDisable(true);
            mainGameController.guideLabel.setText("GAME ENDED");
            mainGameController.confirmButton.setText("go to result screen");
            mainGameController.confirmButton.setDisable(false);
            mainGameController.confirmButton.setVisible(true);
        });
    }

    public void handCardFlippedResponse(@NotNull GameCard handCard, int index) {
        player.getHand().get(index).setFlip(handCard.isFlipped());
        player.getHand().get(index).setPlaceable(handCard.isPlaceable());
        mainGameController.handPlayerPreparation();
    }

    /**
     * gui updates after card drawn
     */
    public void drawCard() {
        mainGameController.handPane.setDisable(true);
        mainGameController.drawDecksPane.setDisable(false);
    }


    /**
     * update board with the board sent by the client handler
     */
    public void updateBoard(Board boardParam) {
        board = boardParam;
        if (mainGameController != null) {
            mainGameController.flippedCardsPreparation();
            mainGameController.deckPreparation();
        }
    }

    /**
     * update player with the player sent by client handler
     */
    public void updatePlayer(User playerParam) {
        player = playerParam;
        if (mainGameController != null)
            mainGameController.handPlayerPreparation();
    }

    public void startTurn(String currentPlayerUsername, boolean isEnding) {
        mainGameController.saveGameButton.setDisable(false);
        if (Objects.equals(player.getUsername(), currentPlayerUsername))
            mainGameController.myTurn(isEnding);
        else
            mainGameController.waitYourTurn(currentPlayerUsername);
    }

    /**
     * change start screen menu based on server response about if lobby is empty or not
     */
    public void responseLobbyEmpty(boolean lobbyAlreadyExists) {
        Platform.runLater(() -> {
            if (startScreenController != null) {
                startScreenController.numberOfPlayers.setVisible(!lobbyAlreadyExists);
                startScreenController.newGameButton.setVisible(!lobbyAlreadyExists);
                startScreenController.loadGameButton.setVisible(!lobbyAlreadyExists);
                if (lobbyAlreadyExists) {
                    startScreenController.joinGameButton.setText("Join Game");
                    startScreenController.joinGameButton.setVisible(true);
                } else {
                    startScreenController.joinGameButton.setText("");
                    startScreenController.joinGameButton.setVisible(false);
                }
            }
        });
    }

    /**
     * set gameAlreadyStarted
     * update player on client handler
     * change scene from waitingRoomScreen.fxml to gameScreen.fxml
     */
    public void startGame() {
        if (lobby.getPlayers().contains(player)) {
            sendMessages("UPDATEPLAYERONCLIENTHANDLER", player);
            GUIController.changeScene("/fxml/GameScreen.fxml", GUIController.stage, "/css/MainGameScreen.css");
        }
    }


    /**
     * show alert into GUI
     */
    public void showAlert(String alert) {
        if (!(Objects.equals(alert, "a lobby has just been created") && player.getMaster()))
            GUIApplication.showAlert(alert);
    }

    public void setStartScreenController(StartScreenController controllerParam) {
        startScreenController = controllerParam;
    }

    public void setWaitingRoomController(WaitingRoomController controllerParam) {
        waitingRoomController = controllerParam;
    }

    public void setMainGameController(MainGameController controllerParam) {
        mainGameController = controllerParam;
    }

    public Lobby getLobby() {
        return lobby;
    }

    public void setLobby(Lobby lobbyParam) {
        lobby = lobbyParam;
    }

    public Board getBoard() {
        return board;
    }

    public void updateLobby(Lobby lobbyParam) {
        lobby = lobbyParam;
        GUIApplication.setClient(this);
        if (waitingRoomController.playerOneNameLabel != null) {
            waitingRoomController.setWaitingRoomLabelText();
            waitingRoomController.startGameButton.setDisable(lobby.getNumOfPlayers() <= 1);
        }
        if (mainGameController != null) {
            mainGameController.addPointsToPlayer();
            boolean go = true;
            for (User user : lobby.getPlayers())
                if (user.getHand().size() < 3) {
                    go = false;
                    break;
                }
            if (go)
                mainGameController.backCardsPreparation();
        }
    }

    public void showLobbyClosedLabel() {
        if (waitingRoomController != null) {
            if (waitingRoomController.lobbyClosedLabel != null) {
                waitingRoomController.lobbyClosedLabel.setVisible(true);
                waitingRoomController.waitingRoomVBox.setVisible(false);
            }
        }
    }

    public User getPlayer() {
        return player;
    }

    public void setPlayer(User playerParam) {
        player = playerParam;
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }
}