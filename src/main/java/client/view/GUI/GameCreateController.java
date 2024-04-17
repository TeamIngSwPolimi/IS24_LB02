package client.view.GUI;

import javafx.animation.FadeTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.io.IOException;
import java.util.Objects;

/**
 * Controller class for the game creation screen.
 * Extends {@link GameViewController}, which provides basic functionality for game-related views.
 * This controller handles user interactions and data manipulation specific to the game creation screen.
 */
public class GameCreateController extends GameViewController{

    @FXML
    public Stage stage;
    @FXML
    public Label usernameTag;
    @FXML
    public Button createGameButton;

    /**
     * Displays the username on the screen in uppercase.
     *
     * @param username the username to be displayed
     */
    @FXML
    public void displayUsername(String username){
        usernameTag.setText("Username: " + username.toUpperCase());
    }

    /**
     * Switches back to the start screen from Game create screen.
     *
     * @param event the event that triggers this method, typically a button click
     * @throws IOException if an I/O exception occurs while loading the StartScreen.fxml file
     */
    public void switchBackToStartScreen(ActionEvent event) throws IOException {

        Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/fxml/StartScreen.fxml")));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        boolean isFullScreenBefore = stage.isFullScreen();
        Scene newScene = new Scene(root);

        FadeTransition effect = new FadeTransition(Duration.millis(900), root);
        effect.setFromValue(0.0);
        effect.setToValue(1.5);
        effect.play();

        stage.setScene(newScene);
        stage.setMinHeight(574);
        stage.setMinWidth(1040);

        stage.setFullScreen(isFullScreenBefore);
        stage.show();

    }
}
