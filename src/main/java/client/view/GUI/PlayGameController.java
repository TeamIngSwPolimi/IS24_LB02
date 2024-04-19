package client.view.GUI;

import javafx.animation.FadeTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.util.Duration;
import java.io.IOException;

/**
 * Controller for start screen where the user chooses to play the game
 */
public class PlayGameController extends GameViewController {

    @FXML
    public Stage stage;
    @FXML
    public Scene scene;
    @FXML
    public AnchorPane anchorPane;
    @FXML
    public TextField usernameField;
    @FXML
    public Label playerMaster;
    @FXML
    public Label playerTwo;
    @FXML
    public Label playerThree;
    @FXML
    public Label playerFour;


    /**
     * Method that if you're not the creator of the game:
     * Switches the start screen to the waiting room screen when triggered the button "Play game".
     *
     * @param event the event that triggers this method is the button "Play game"
     * @throws IOException if an I/O exception occurs while loading the WaitingScreen.fxml file
     */
    public void switchToWaitingRoomScreen (ActionEvent event) throws IOException {

        if (usernameField.getText().isEmpty()) {

            Alert usernameMissing = new Alert(Alert.AlertType.WARNING);
            usernameMissing.setContentText("Please insert your username!");
            usernameMissing.showAndWait();

        } else {

            String username = usernameField.getText();

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/WaitingRoomScreen.fxml"));
            Parent root = loader.load();

            GameViewController gameViewController = loader.getController();
            gameViewController.setFullScreenButtonText(fullScreenButton.getText());

            stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

            boolean isFullScreenBefore = stage.isFullScreen();

            scene = new Scene(root);

            FadeTransition effect = new FadeTransition(Duration.millis(700), root);
            effect.setFromValue(0.0);
            effect.setToValue(1.5);
            effect.play();

            stage.setScene(scene);
            stage.setMinHeight(574);
            stage.setMinWidth(1040);
            stage.show();

            stage.setFullScreen(isFullScreenBefore);
        }
    }


    /**
     * Method that if you are the creator of a new game:
     * Switches the start screen to the game creating room screen when triggered the button "Play game".
     *
     * @param event the event that triggers this method is the button "Play game"
     * @throws IOException if an I/O exception occurs while loading the GameCreateScreen.fxml file
     */
    public void switchToGameCreateScreen(ActionEvent event) throws IOException {

        if (usernameField.getText().isEmpty()) {

            Alert usernameMissing = new Alert(Alert.AlertType.WARNING);
            usernameMissing.setContentText("Please insert your username!");
            usernameMissing.showAndWait();

        } else {

            String username = usernameField.getText();

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/GameCreateScreen.fxml"));
            Parent root = loader.load();

            GameViewController gameViewController = loader.getController();
            gameViewController.setFullScreenButtonText(fullScreenButton.getText());

            GameCreateController gameCreateController = loader.getController();
            gameCreateController.displayUsername(username);

            stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

            boolean isFullScreenBefore = stage.isFullScreen();

            scene = new Scene(root);

            FadeTransition effect = new FadeTransition(Duration.millis(850), root);
            effect.setFromValue(0.0);
            effect.setToValue(1.5);
            effect.play();
            stage.setScene(scene);
            stage.setMinHeight(574);
            stage.setMinWidth(1040);
            stage.setFullScreen(isFullScreenBefore);
            stage.show();

        }
    }
}