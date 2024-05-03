package it.polimi.ingsw.client.view.GUI;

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
    public Label playerMasterNameLabel;
    @FXML
    public Label playerTwoNameLabel;
    @FXML
    public Label playerThreeNameLabel;
    @FXML
    public Label playerFourNameLabel;
    @FXML
    public Button startGameButton;

    public void setTextLabel(int numOfPlayer, String username) {
        switch (numOfPlayer) {
            case 1:
                playerMasterNameLabel.setText(username);
                break;
            case 2:
                playerTwoNameLabel.setText(username);
                break;
            case 3:
                playerThreeNameLabel.setText(username);
                break;
            case 4:
                playerFourNameLabel.setText(username);
                break;
        }
    }

    public void setTextLabelPlayerMaster(String username) {
        playerMasterNameLabel.setText(username);
    }

    public void setTextLabelPlayerTwo(String username) {
        playerTwoNameLabel.setText(username);
    }

    public void setTextLabelPlayerThree(String username) {
        playerThreeNameLabel.setText(username);
    }

    public void setTextLabelPlayerFour(String username) {
        playerFourNameLabel.setText(username);
    }


}