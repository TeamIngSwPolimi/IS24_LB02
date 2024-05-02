package client.view.GUI;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;


/**
 * Controller class for the game creation screen.
 * Extends {@link GUIController}, which provides basic functionality for game-related views.
 * This controller handles user interactions and data manipulation specific to the game creation screen.
 */
public class WaitingRoomController extends GUIController {

    @FXML
    public Label usernameTag;
    @FXML
    public Button createGameButton;
    @FXML
    public Button backButton;
    @FXML
    public Label playerMaster;
    @FXML
    public Label playerTwo;
    @FXML
    public Label playerThree;
    @FXML
    public Label playerFour;
    @FXML
    public Button startGameButton;

    @FXML
    public void initialize() {
        System.out.println(playerMaster);
    }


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
     * Displays the username on the screen in uppercase.
     *
     * @param username the username to be displayed
     */
    @FXML
    public void displayUsername(String username){
        usernameTag.setText(STR."Username: \{username}");
    }


}