package it.polimi.ingsw.client.view.GUI;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;


/**
 * Controller class for the waiting room screen.
 * Extends {@link GUIController}, which provides basic functionality for game-related views.
 * This controller handles user interactions and data manipulation specific to the waiting room screen.
 */
public class WaitingRoomController extends GUIController {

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


    /**
     * Sets the name text label for the player in the waiting room screen based on the player's number.
     *
     * @param numOfPlayer The number representing the player whose label is to be set (1 for player master, 2 for player two, etc.).
     * @param username     The username of the player to be displayed in the label.
     */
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

}