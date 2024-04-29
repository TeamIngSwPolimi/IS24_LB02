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
import javafx.stage.Stage;
import javafx.util.Duration;
import server.Lobby;
import server.exceptions.EmptyLobbyException;
import server.model.User;

import java.io.IOException;


/**
 * Controller class for the game creation screen.
 * Extends {@link GameViewController}, which provides basic functionality for game-related views.
 * This controller handles user interactions and data manipulation specific to the game creation screen.
 */
public class GameCreateController extends GameViewController {

    @FXML
    public Stage stage;
    @FXML
    public Label usernameTag;
    @FXML
    public Button createGameButton;
    @FXML
    public Button backButton;
    @FXML
    public ChoiceBox<String> numberOfPlayers;
    @FXML
    public Button startGameButton;

    private final String[] numOfPlayers = new String[]{"2", "3", "4"};



    @FXML
    public void initialize() {
        if (numberOfPlayers != null) {
            numberOfPlayers.getItems().addAll(numOfPlayers);
        }
    }


    /**
     * Displays the username on the screen in uppercase.
     *
     * @param username the username to be displayed
     */
    @FXML
    public void displayUsername(String username){
        usernameTag.setText(STR."Username: \{username.toUpperCase()}");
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

    public void switchToGameScreen(ActionEvent event) throws IOException {

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/GameScreen.fxml"));
        Parent root = loader.load();

        GameViewController gameViewController = loader.getController();
        gameViewController.setFullScreenButtonText(fullScreenButton.getText());

        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        boolean isFullScreenBefore = stage.isFullScreen();
        Scene newScene = new Scene(root);


        FadeTransition effect = new FadeTransition(Duration.millis(650), root);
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