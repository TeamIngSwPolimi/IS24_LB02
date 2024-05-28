package it.polimi.ingsw.client.view.GUI;


import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import org.jetbrains.annotations.NotNull;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;
import java.util.Optional;


/**
 * General controller class for the different screens.
 * Extends {@link GUIApplication}, which provides basic functionality for game-related views.
 */
public class GUIController extends GUIApplication {

    @FXML
    public AnchorPane anchorPane;
    @FXML
    public ImageView imageView;
    @FXML
    public Button backButton;
    @FXML
    public ImageView fullScreenButton;
    @FXML
    public Button scorePlateauButton;
    @FXML
    public TextField usernameField;
    @FXML
    public static Stage stage;
    public boolean isFullScreen = false;


    @FXML
    public void initialize() {
        stage = new Stage();
        client.setStage(stage);
    }

    @FXML
    public void toggleFullScreen() {
        Stage stage = (Stage) fullScreenButton.getScene().getWindow();

        if (!(stage.isFullScreen())) {
            stage.setFullScreen(true);
            isFullScreen = true;
        } else {
            stage.setFullScreen(false);
            isFullScreen = false;
        }
    }

    public static void changeScene(String fxmlFileName, Stage newStage, String style) {
        Platform.runLater(() -> {
            try {
                URL fxmlUrl = GUIApplication.class.getResource(fxmlFileName); // Get the absolute path of the FXML file
                if (fxmlUrl == null)
                    throw new FileNotFoundException("FXML file not found: " + fxmlFileName);
                FXMLLoader loader = new FXMLLoader(fxmlUrl); // Load the FXML file
                Parent root = loader.load();
                boolean isFullScreenBefore = newStage != null && newStage.isFullScreen();
                Scene scene = new Scene(root);
                URL cssUrl = GUIApplication.class.getResource(style); // Add the CSS style
                if (cssUrl != null)
                    scene.getStylesheets().add(cssUrl.toExternalForm());
                else
                    System.err.println("CSS style not found");
                if (fxmlFileName.equals("/fxml/StartScreen.fxml")) {
                    StartScreenController startScreenController = loader.getController();
                    client.setStartScreenController(startScreenController);
                }
                if(newStage != null) {
                    newStage.setScene(scene); // Set the new scene on the stage
                    newStage.setFullScreen(isFullScreenBefore);
                    newStage.setMinWidth(1600);
                    newStage.setMinHeight(800);
                    newStage.show();
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
    }

    public void exitGame(@NotNull ActionEvent actionEvent) {
        handleExitGame(actionEvent, null);
    }

    public void exitGame(WindowEvent windowEvent) {
        handleExitGame(null, windowEvent);
    }

    public void handleExitGame(ActionEvent actionEvent, WindowEvent windowEvent) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setHeaderText("EXIT");
        alert.setTitle("Exit Game");
        alert.setContentText("Are you sure you want to exit the game?");

        ButtonType buttonTypeOK = new ButtonType("Yes");
        ButtonType buttonTypeCancel = new ButtonType("Cancel");

        alert.getButtonTypes().setAll(buttonTypeOK, buttonTypeCancel);

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == buttonTypeOK) {
            client.sendMessages("STOPEXECUTIONREQUEST");
            if (actionEvent != null) {
                stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            } else {
                stage = (Stage) windowEvent.getSource();
            }
            stage.close();
            System.exit(0);
        } else {
            if (windowEvent != null) {
                windowEvent.consume();
            }
        }
    }

}