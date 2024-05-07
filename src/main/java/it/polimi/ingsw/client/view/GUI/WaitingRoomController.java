package it.polimi.ingsw.client.view.GUI;

import it.polimi.ingsw.server.exceptions.TooManyPlayerException;
import it.polimi.ingsw.server.model.User;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.util.ArrayList;


/**
 * Controller class for the waiting room screen.
 * Extends {@link GUIController}, which provides basic functionality for game-related views.
 * This controller handles user interactions and data manipulation specific to the waiting room screen.
 */
public class WaitingRoomController extends GUIController {

    @FXML
    public Button backButton;
    @FXML
    public Button startGameButton;
    @FXML
    public Label lobbyClosedLabel;
    @FXML
    public Label playerMasterNameLabel;
    @FXML
    public Label playerTwoNameLabel;
    @FXML
    public Label playerThreeNameLabel;
    @FXML
    public Label playerFourNameLabel;

    /*ArrayList<Label> waitingRoomLabel;

    public WaitingRoomController() {
        waitingRoomLabel = new ArrayList<>();
        waitingRoomLabel.add(playerMasterNameLabel);
        waitingRoomLabel.add(playerTwoNameLabel);
        waitingRoomLabel.add(playerThreeNameLabel);
        waitingRoomLabel.add(playerFourNameLabel);
    }*/

    @FXML
    public void initialize() {
        startGameButton.setVisible(player.getMaster());
    }

    /**
     * Sets the name text label for the player in the waiting room screen based on the player's number.
     *
     * @param numOfPlayer The number representing the player whose label is to be set (1 for player master, 2 for player two, etc.).
     * @param username     The username of the player to be displayed in the label.
     */
    private void setTextLabel(int numOfPlayer, String username) {
        Platform.runLater(() -> {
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
                default:
                    System.err.println("error");
                    break;
            }
        });
    }


    /**
     * Method that sets the text labels of players' name in the waiting room screen based on the number of players in the lobby.
     *
     */
    public void setWaitingRoomLabelText() {

        for (int i=0; i< lobby.getNumOfPlayers(); i++) {
            setTextLabel(i+1, (i+1) + ". " + lobby.getPlayers().get(i).getUsername());
        }

        for (int i=lobby.getNumOfPlayers(); i< 4; i++) {
            setTextLabel(i+1, "Waiting player " + (i+1) + "...");
        }

        if(lobby.getLobbySize() < 4) {
            playerFourNameLabel.setVisible(false);
            if(lobby.getLobbySize() == 2)
                playerThreeNameLabel.setVisible(false);
        }

    }

}