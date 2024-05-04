package it.polimi.ingsw.client.view.GUI;

import it.polimi.ingsw.client.Client;
import it.polimi.ingsw.server.exceptions.NegativeOrNullSizeLobbyException;
import it.polimi.ingsw.server.exceptions.TooSpaciousLobbyException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import it.polimi.ingsw.server.model.Lobby;
import it.polimi.ingsw.server.model.User;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.util.Objects;

public class GUIApplication extends Application {
    protected static Client client;
    private static WaitingRoomController waitingRoomController;
    private static StartScreenController startScreenController;
    protected static Lobby lobby;
    protected static User player;
    protected static boolean gameAlreadyExist;

    @Override
    public void start(@NotNull Stage stage) {
        try {
            startScreenController = new StartScreenController();
            waitingRoomController = new WaitingRoomController();
            if(lobby.getLobbySize() == 0) {
                try {
                    lobby.setLobbySize(1);
                } catch (TooSpaciousLobbyException | NegativeOrNullSizeLobbyException e) {
                    throw new RuntimeException(e);
                }
            }
            client.sendMessage("ASKIFEMPTYLOBBY");
            //ora gameAlreadyExists sarà false se la lobby non è stata creata, altrimenti true
            Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/fxml/StartScreen.fxml")));

            stage.setScene(new Scene(root));
            stage.setMinHeight(570);
            stage.setMinWidth(700);
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }

    /**
     * Set the it.polimi.ingsw.client
     */
    public static void setClient(Client player) {
        client = player;
    }

    public boolean getGameAlreadyExist() {
        return gameAlreadyExist;
    }

    public static void setGameAlreadyExist(boolean gameAlreadyExistsParam) {
        gameAlreadyExist = gameAlreadyExistsParam;
    }

    public static WaitingRoomController getWaitingRoomController() {
        return waitingRoomController;
    }

    /**
     * Set the controller associated to the create game menu
     */
    public static void setWaitingRoomController(WaitingRoomController controllerParam) {
        waitingRoomController = controllerParam;
    }

    public static StartScreenController getStartScreenController() {
        return startScreenController;
    }

    public static void setStartMenuController(StartScreenController controllerParam) {
        startScreenController = controllerParam;
    }

    public static Lobby getLobby() {
        return lobby;
    }

    public static void setLobby(Lobby lobbyParam) {
        lobby = lobbyParam;
    }

    public User getPlayer() {
        return player;
    }

    public static void setPlayer(User playerParam) {
        player = playerParam;
    }
}