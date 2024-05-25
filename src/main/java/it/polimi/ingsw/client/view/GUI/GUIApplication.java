package it.polimi.ingsw.client.view.GUI;

import it.polimi.ingsw.client.ClientGUI;
import it.polimi.ingsw.client.view.View;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;
import it.polimi.ingsw.server.model.Lobby;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;

public class GUIApplication extends Application implements View {
    protected static ClientGUI client;

    @Override
    public void start(@NotNull Stage stage) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/StartScreen.fxml"));
            Parent root = loader.load();

            StartScreenController startScreenController = loader.getController();
            client.setStartScreenController(startScreenController);

            client.sendMessages("ASKIFEMPTYLOBBY");

            configureStage(stage, root, 950, 1300, false);

        } catch (IOException e) {
            throw new RuntimeException();
        }
    }
    static void configureStage(@NotNull Stage stage, Parent root, double minHeight, double minWidth, boolean isFullScreen) {
        stage.setScene(new Scene(root));
        stage.setMinHeight(minHeight);
        stage.setMinWidth(minWidth);
        stage.setFullScreen(isFullScreen);
        stage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * Set client
     */
    public static void setClient(ClientGUI clientParam) {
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

            if(textAlert.contains("The game is interrupted")) {
                ButtonType goToStartScreen = new ButtonType("GO TO START SCREEN");
                alert.getButtonTypes().setAll(goToStartScreen);
                alert.showAndWait().ifPresent(response -> {
                    GUIController.changeScene("/fxml/StartScreen.fxml", GUIController.stage, "/css/StartScreen.css");
                });
            } else
                alert.showAndWait();
        });
    }

}