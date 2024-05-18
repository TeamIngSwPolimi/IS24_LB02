package it.polimi.ingsw.client;

import it.polimi.ingsw.client.view.GUI.*;
import it.polimi.ingsw.client.view.CLIApplication;
import it.polimi.ingsw.server.ConnectionUtil;
import it.polimi.ingsw.server.model.Lobby;
import it.polimi.ingsw.server.model.User;
import it.polimi.ingsw.server.model.utils.Board;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import javafx.application.Platform;
import javafx.stage.Stage;
import org.jetbrains.annotations.NotNull;

import java.io.*;
import java.net.Socket;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;


@SuppressWarnings("SpellCheckingInspection")
public class Client implements Runnable {
    private static ObjectOutputStream out;
    private static ObjectInputStream in;
    private static Lobby lobby;
    private static User player;
    private static Board board;
    private static StartScreenController startScreenController;
    private static WaitingRoomController waitingRoomController;
    private static MainGameController mainGameController;
    private static ConnectionUtil conn;
    private final Socket socket;
    private boolean ping;
    private boolean disconnection;
    private boolean gameAlreadyStarted;


    private Stage stage;

    public Client(@NotNull Socket socket) {
        waitingRoomController = new WaitingRoomController();
        player = new User();
        gameAlreadyStarted = false;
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

    public static void launch(String mode, String[] args) {
        conn = new ConnectionUtil();
        Client client;
        try {
            Socket socket = new Socket(conn.host, conn.port);
            client = new Client(socket);
            player.setMaster(false);
            Thread thread = new Thread(client);
            thread.start();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        if (Objects.equals(mode, "GUI")) {
            GUIApplication.setClient(client);
            GUIApplication.main(args);
        } else {
            CLIApplication.launch();
        }
    }

    @Override
    public void run() {
        System.out.println("it.polimi.ingsw.client started");
        sendMessage("CONNECTION");
        String response = null;

        while (!disconnection) {
            try {
                response = (String) in.readObject();
            } catch (ClassNotFoundException | IOException e) {
                System.out.println("Server closed");
                disconnection = true;
            }

            if (response == null) {
                response = "CLOSE";
            }

            switch (response) {
                case "PING":
                    pongServer();
                    break;
                case "RESPONSELOBBYEMPTY":
                    responseLobbyEmpty();
                    break;
                case "UPDATEGAMESTATUS":
                    setGameAlreadyStarted();
                    break;
                case "UPDATEBOARD":
                    updateBoard();
                    break;
                case "UPDATELOBBY":
                    updateLobby();
                    break;
                case "UPDATEPLAYER":
                    updatePlayer();
                    break;
                case "UPDATEPLAYERFROMLOBBY":
                    updatePlayerFromLobby();
                    break;
                case "SHOWALERT":
                    showAlert();
                    break;
                case "LOBBYCLOSED":
                    showLobbyClosedLabel();
                    break;
                case "READYTOSTART":
                    readyToStart();
                    break;
                case "STARTGAME":
                    startGame();
                    break;
                case "SHOWBACKSECRETOBJECTIVE":
                    if(mainGameController != null)
                        mainGameController.showBackSecretObjectives();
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
                case "CLOSE":
                    close();
                    break;
                default:
                    break;
            }
        }
    }

    /**
     * set ping=true
     * pong server to verify is still online
     */
    public void pongServer() {
        if (!ping) {
            new Thread(this::serverStillOnline).start();
        }
        ping = true;
        sendMessage("PONG");
    }

    public void endGame() {
        Platform.runLater(() -> {
            mainGameController.guideLabel.setText("GAME ENDED");
            mainGameController.confirmButton.setText("go to result screen");
            mainGameController.confirmButton.setDisable(false);
            mainGameController.confirmButton.setVisible(true);
        });
    }

    public void handCardFlippedResponse() {
        try {
            GameCard handCard = (GameCard) in.readObject();
            int index = (int) in.readObject();
            player.getHand().get(index).setFlip(handCard.isFlipped());
            player.getHand().get(index).setPlaceable(handCard.isPlaceable());
            mainGameController.handPlayerPreparation();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * gui updates after card drawn
     */
    public void drawCard() {
        mainGameController.handPane.setDisable(true);
        mainGameController.drawDecksPane.setDisable(false);
    }

    /**
     * update player with the relative player into lobby sent by client handler
     */
    public void updatePlayerFromLobby() {
        try {
            lobby = (Lobby) in.readObject();
            for(User user: lobby.getPlayers())
                if(Objects.equals(user.getUsername(), player.getUsername()))
                    player = user;
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * update board with the board sent by the client handler
     */
    public void updateBoard() {
        try {
            board = (Board) in.readObject();
            if(mainGameController != null) {
                mainGameController.flippedCardsPreparation();
                mainGameController.deckPreparation();
            }
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * update player with the player sent by client handler
     */
    public void updatePlayer() {
        try {
            player = (User) in.readObject();
            if(mainGameController != null)
                mainGameController.handPlayerPreparation();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public void startTurn() {
        try {
            String currentPlayerUsername = (String) in.readObject();
            boolean isEnding = (boolean) in.readObject();
            if (Objects.equals(player.getUsername(), currentPlayerUsername))
                mainGameController.myTurn(isEnding);
            else
                mainGameController.waitYourTurn(currentPlayerUsername);
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * change start screen menu based on server response about if lobby is empty or not
     */
    public void responseLobbyEmpty() {
        try {
            boolean gameAlreadyExists = (boolean) in.readObject();
            Platform.runLater(() -> {
                if (startScreenController != null) {
                    startScreenController.numberOfPlayers.setVisible(!gameAlreadyExists);
                    startScreenController.newGameButton.setVisible(!gameAlreadyExists);
                    startScreenController.loadGameButton.setVisible(!gameAlreadyExists);
                    if (gameAlreadyExists) {
                        startScreenController.joinGameButton.setText("Join Game");
                        startScreenController.joinGameButton.setVisible(true);
                    } else {
                        startScreenController.joinGameButton.setText("");
                        startScreenController.joinGameButton.setVisible(false);
                    }
                }
            });
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * update player's stats
     * communicate to server that the client is ready to play
     */
    public void readyToStart() {
        sendMessage("UPDATEPLAYERREQUEST");
        sendMessage(board);
        try {
            player = (User) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        sendMessage("GAMEREADY");
    }

    /**
     * set gameAlreadyStarted
     * update player on client handler
     * change scene from waitingRoomScreen.fxml to gameScreen.fxml
     */
    public void startGame() {
        setGameAlreadyStarted();
        if (lobby.getPlayers().contains(player)) {
            sendMessage("UPDATEPLAYERONCLIENTHANDLER");
            sendMessage(player);
            WaitingRoomController.changeScene("/fxml/GameScreen.fxml", GUIController.stage);
        }
    }

    /**
     * verify that server is not closed
     */
    public void serverStillOnline() {
        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                if (ping) {
                    ping = false;
                } else {
                    System.out.println("Server closed");
                }
            }
        }, 10000);
    }

    /**
     * show alert into GUI
     */
    public void showAlert() {
        try {
            String alert = (String) in.readObject();
            if (!(Objects.equals(alert, "a lobby has just been created") && player.getMaster()))
                GUIApplication.showAlert(alert);
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * send message to the server
     */
    public void sendMessage(Object message) {
        try {
            out.writeObject(message);
            out.reset();
            out.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public StartScreenController getStartScreenController() {
        return startScreenController;
    }

    public void setStartScreenController(StartScreenController controllerParam) {
        startScreenController = controllerParam;
    }

    public WaitingRoomController getWaitingRoomController() {
        return waitingRoomController;
    }

    public void setWaitingRoomController(WaitingRoomController controllerParam) {
        waitingRoomController = controllerParam;
    }

    public MainGameController getMainGameController() {
        return mainGameController;
    }

    public void setMainGameController(MainGameController controllerParam) {
        mainGameController = controllerParam;
    }

    public Lobby getLobby() {
        return lobby;
    }

    public Board getBoard() {
        return board;
    }

    public void updateLobby() {
        try {
            lobby = (Lobby) in.readObject();
            GUIApplication.setClient(this);
            if (waitingRoomController.playerOneNameLabel != null) {
                waitingRoomController.setWaitingRoomLabelText();
                waitingRoomController.startGameButton.setDisable(lobby.getNumOfPlayers() <= 1);
            }
            if (mainGameController != null) {
                mainGameController.addPointsToPlayer();
                boolean go=true;
                for(User user: lobby.getPlayers()) {
                    if (user.getHand().size() < 3) {
                        go = false;
                        break;
                    }
                }
                if(go) {
                    mainGameController.backCardsPreparation();
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public void showLobbyClosedLabel() {
        if (waitingRoomController != null) {
            if (waitingRoomController.lobbyClosedLabel != null) {
                waitingRoomController.lobbyClosedLabel.setVisible(true);
                waitingRoomController.playerOneNameLabel.setVisible(false);
                waitingRoomController.playerTwoNameLabel.setVisible(false);
                waitingRoomController.playerThreeNameLabel.setVisible(false);
                waitingRoomController.playerFourNameLabel.setVisible(false);
            }
        }
    }

    public boolean getGameAlreadyStarted() {
        return this.gameAlreadyStarted;
    }

    /**
     * set boolean gameAlreadyStarted = server response
     */
    public void setGameAlreadyStarted() {
        try {
            this.gameAlreadyStarted = (boolean) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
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

    /**
     * set disconnection=true
     * close the connection with the server
     */
    public void close() {
        disconnection = true;
        try {
            socket.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        System.out.println("server closed");
    }
}