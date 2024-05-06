package it.polimi.ingsw.client.view.GUI;

import it.polimi.ingsw.client.Client;
import it.polimi.ingsw.server.exceptions.NegativeOrNullSizeLobbyException;
import it.polimi.ingsw.server.exceptions.TooSpaciousLobbyException;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import it.polimi.ingsw.server.model.Lobby;
import it.polimi.ingsw.server.model.User;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.util.Objects;

public class GUIApplication extends Application {
    protected static Client client;
    protected static Lobby lobby;
    protected static User player;

    @Override
    public void start(@NotNull Stage stage) {
        try {
            if(lobby.getLobbySize() == 0) {
                try {
                    lobby.setLobbySize(1);
                } catch (TooSpaciousLobbyException | NegativeOrNullSizeLobbyException e) {
                    throw new RuntimeException(e);
                }
            }

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/StartScreen.fxml"));
            Parent root = loader.load();

            StartScreenController startScreenController = loader.getController();
            client.setStartScreenController(startScreenController);

            client.sendMessage("ASKIFEMPTYLOBBY");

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

    public static void showAlert(String textAlert) {
        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText(null);
            alert.setContentText(textAlert);
            alert.showAndWait();
        });
    }
}