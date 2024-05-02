package client.view.GUI;

import client.Client;
import javafx.animation.FadeTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.util.Duration;
import server.model.Lobby;
import server.exceptions.EmptyLobbyException;
import server.model.User;

import java.io.IOException;
import java.util.List;

public class GameViewController extends GUIApplication {

    @FXML
    public Stage stage;
    @FXML
    public Scene scene;
    @FXML
    public AnchorPane anchorPane;
    @FXML
    public ImageView imageView;
    @FXML
    public Label playerMaster;
    @FXML
    public Label playerTwo;
    @FXML
    public Label playerThree;
    @FXML
    public Label playerFour;
    @FXML
    public Button fullScreenButton;
    @FXML
    public Button playGameButton;
    @FXML
    public TextField usernameField;
    @FXML
    public Label usernameWarning;
    @FXML
    public ChoiceBox<String> numberOfPlayers;

    public boolean isFullScreen;

    private final String[] numOfPlayers = new String[]{"2", "3", "4"};

    @FXML
    public Button startGameButton;


    /**
     * Sets the "Play game" button to DISABLED in the start screen, if username:
     * - is empty;
     * - contains at least 3 characters;
     * - contains more than 12 characters;
     * - contains characters such as -> "*" "/" "(" ")" " ".
     */

    @FXML
    public void initialize() {

        if (numberOfPlayers != null) {
            numberOfPlayers.getItems().addAll(numOfPlayers);
        }

        playGameButton.setDisable(true);
        usernameWarning.setVisible(false);

        usernameField.textProperty().addListener((_, oldValue, newValue) -> {
            if (newValue.length() > 12) {
                usernameField.setText(oldValue);
                usernameWarning.setVisible(true);
            } else {
                boolean isValid = newValue.matches("^[a-zA-Z0-9_-]{3,12}$");
                playGameButton.setDisable(newValue.isEmpty() || !isValid);
                usernameWarning.setVisible(!isValid);
            }
        });
    }

    @FXML
    public void setTextLabelPlayerMaster(String username) {
        playerMaster.setText(username);
    }

    public void setTextLabelPlayerTwo(String username) {
        playerTwo.setText(username);
    }

    public void setTextLabelPlayerThree(String username) {
        playerThree.setText(username);
    }

    public void setTextLabelPlayerFour(String username) {
        playerFour.setText(username);
    }

    /**
     * Toggles the full-screen mode when the "Full Screen" button is clicked on the start screen.
     * Also, it listens for the ESC key press to exit full-screen mode.
     *
     * @param event the event that triggers this method, in this case, the click of the "Full Screen" button.
     */
    @FXML
    public void toggleFullScreen(ActionEvent event) {

        Node source = (Node) event.getSource();
        Stage stage = (Stage) source.getScene().getWindow();

        stage.getScene().setOnKeyPressed(keyEvent -> {
            if (keyEvent.getCode() == KeyCode.ESCAPE && isFullScreen) {
                fullScreenButton.setText("Full Screen");
            }
        });

        if (!(stage.isFullScreen())) {
            stage.setFullScreen(true);
            isFullScreen = true;
            fullScreenButton.setText("Exit Full Screen");
        } else {
            stage.setFullScreen(false);
            isFullScreen = false;
            fullScreenButton.setText("Full Screen");
        }

    }

    public void setFullScreenButtonText(String fullScreenButtonText){
        fullScreenButton.setText(fullScreenButtonText);
    }


    /**
     * Method that if you're not the creator of the game:
     * Switches the start screen to the waiting room screen when triggered the button "Play game".
     *
     * @throws IOException if an I/O exception occurs while loading the WaitingScreen.fxml file
     */
    public void switchToWaitingRoomScreen (ActionEvent event) throws IOException {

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

        client.sendMessage("JOINLOBBY");
        client.sendMessage(username);

    }


    /**
     * Method triggered when "< Back" button is clicked
     * Switches back to the start screen from Game create screen.
     *
     * @param event the event that triggers this method is the button "< Back"
     * @throws IOException if an I/O exception occurs while loading the StartScreen.fxml file
     */
    public void switchBackToStartScreen(ActionEvent event) throws IOException, EmptyLobbyException {
        System.out.println(lobby);

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/StartScreen.fxml"));
        Parent root = loader.load();

        GameViewController gameViewController = loader.getController();
        gameViewController.setFullScreenButtonText(fullScreenButton.getText());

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

        client.sendMessage("REMOVEPLAYERFROMLOBBY");

    }

}