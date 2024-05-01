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
import server.model.Lobby;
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
        usernameTag.setText(STR."Username: \{username}");
    }



}