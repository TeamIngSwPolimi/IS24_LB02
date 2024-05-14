package it.polimi.ingsw.client.view.GUI;

import it.polimi.ingsw.client.Client;
import it.polimi.ingsw.server.exceptions.NegativeOrNullSizeLobbyException;
import it.polimi.ingsw.server.exceptions.TooSpaciousLobbyException;
import it.polimi.ingsw.server.model.utils.Board;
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

    @Override
    public void start(@NotNull Stage stage) {
        try {
            if (client.getLobby().getLobbySize() == 0) {
                try {
                    client.getLobby().setLobbySize(1);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/StartScreen.fxml"));
            Parent root = loader.load();

            StartScreenController startScreenController = loader.getController();
            client.setStartScreenController(startScreenController);

            client.sendMessage("ASKIFEMPTYLOBBY");

            stage.setScene(new Scene(root));
            stage.setMinHeight(710);
            stage.setMinWidth(1100);
            stage.show();

        } catch (IOException e) {
            throw new RuntimeException();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }

    /**
     * Set the it.polimi.ingsw.client
     */
    public static void setClient(Client clientParam) {
        client = clientParam;
    }

    public static Lobby getLobby() {
        return client.getLobby();
    }

    /**
     * show alert on GUI
     */
    public static void showAlert(String textAlert) {
        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText(null);
            alert.setContentText(textAlert);
            alert.showAndWait();
        });
    }
}