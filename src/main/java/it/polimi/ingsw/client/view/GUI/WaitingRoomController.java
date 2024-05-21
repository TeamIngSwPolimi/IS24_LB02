package it.polimi.ingsw.client.view.GUI;

import it.polimi.ingsw.server.model.CodexNaturalis;
import it.polimi.ingsw.server.model.Lobby;
import it.polimi.ingsw.server.model.User;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Arrays;


/**
 * Controller class for the waiting room screen.
 * Extends {@link GUIController}, which provides basic functionality for game-related views.
 * This controller handles user interactions and data manipulation specific to the waiting room screen.
 */
public class WaitingRoomController extends GUIController {

    public Button startGameButton;
    public Label lobbyClosedLabel;
    public Label playerOneNameLabel;
    public Label playerTwoNameLabel;
    public Label playerThreeNameLabel;
    public Label playerFourNameLabel;
    private ArrayList<Label> playersLabel;
    public Label waitingRoomLabel;
    public VBox waitingRoomVBox;
    private double originalBackButtonWidth;
    private double originalBackButtonHeight;
    private double originalStartButtonWidth;
    private double originalStartButtonHeight;
    private double originalWaitingRoomLabelWidth;
    private double originalWaitingRoomLabelHeight;
    private double originalPlayerNameLabelWidth;
    private double originalPlayerNameLabelHeight;

    /**
     * Initializes the controller class. This method is automatically called
     * after the FXML file has been loaded.
     */
    @FXML
    public void initialize() {
        startGameButton.setVisible(client.getPlayer().getMaster());
        originalBackButtonWidth = backButton.getPrefWidth();
        originalBackButtonHeight = backButton.getPrefHeight();
        originalStartButtonWidth = startGameButton.getPrefWidth();
        originalStartButtonHeight = startGameButton.getPrefHeight();
        originalWaitingRoomLabelWidth = waitingRoomLabel.getPrefWidth();
        originalWaitingRoomLabelHeight = waitingRoomLabel.getPrefHeight();
        originalPlayerNameLabelWidth = playerOneNameLabel.getPrefWidth();
        originalPlayerNameLabelHeight = playerOneNameLabel.getPrefHeight();
        playersLabel = new ArrayList<>(Arrays.asList(playerOneNameLabel, playerTwoNameLabel, playerThreeNameLabel, playerFourNameLabel));
    }

    /**
     * Sets the properties of a given button including its width, height, and font size.
     *
     * @param button   The button to modify.
     * @param width    The desired width of the button.
     * @param height   The desired height of the button.
     * @param fontSize The desired font size of the button's text.
     */
    public void setButtonProperties(@NotNull Button button, double width, double height, double fontSize) {
        button.setPrefWidth(width);
        button.setPrefHeight(height);
        button.setFont(Font.font(button.getFont().getFamily(), FontWeight.BOLD, fontSize));
    }

    /**
     * Sets the properties of a given label including its width, height, and font size.
     *
     * @param label    The label to modify.
     * @param width    The desired width of the label.
     * @param height   The desired height of the label.
     * @param fontSize The desired font size of the label's text.
     */
    public synchronized void setLabelProperties(@NotNull Label label, double width, double height, double fontSize) {
        label.setPrefWidth(width);
        label.setPrefHeight(height);
        label.setFont(Font.font(label.getFont().getFamily(), FontWeight.BOLD, fontSize));
    }

    /**
     * Adjusts the properties of UI elements based on whether the screen is in full screen mode.
     *
     * @param isFullScreenBefore A boolean indicating if the screen was previously in full screen mode.
     */
    public void setFullScreenBefore(boolean isFullScreenBefore) {
        if (isFullScreenBefore) {
            setButtonProperties(backButton, 150.0, 80.0, 30);
            setButtonProperties(startGameButton, 250.0, 80.0, 30);
            setLabelProperties(waitingRoomLabel, 500.0, 100.0, 42);
            setAllPlayerLabelsProperties(600.0, 80.0, 38);
        } else {
            setButtonProperties(backButton, originalBackButtonWidth, originalBackButtonHeight, 20);
            setButtonProperties(startGameButton, originalStartButtonWidth, originalStartButtonHeight, 20);
            setLabelProperties(waitingRoomLabel, originalWaitingRoomLabelWidth, originalWaitingRoomLabelHeight, 28);
            setAllPlayerLabelsProperties(originalPlayerNameLabelWidth, originalPlayerNameLabelHeight, 30);
        }
    }

    /**
     * Sets the properties for all player name labels.
     *
     * @param width    The desired width of the labels.
     * @param height   The desired height of the labels.
     * @param fontSize The desired font size of the labels' text.
     */
    private void setAllPlayerLabelsProperties(double width, double height, int fontSize) {
        for (Label playerLabel : playersLabel)
            setLabelProperties(playerLabel, width, height, fontSize);
    }

    /**
     * Updates the text of player name labels in the waiting room based on the number of players in the lobby.
     */
    public void setWaitingRoomLabelText() {
        Lobby lobby = client.getLobby();
        int lobbySize = lobby.getLobbySize();
        int numPlayers = lobby.getNumOfPlayers();
        Platform.runLater(() -> {
            for (int i = 0; i < lobbySize; i++) {
                if (i < numPlayers)
                    playersLabel.get(i).setText("Player " + (i + 1) + ": " + lobby.getPlayers().get(i).getUsername());
                else
                    playersLabel.get(i).setText("Waiting Player " + (i + 1) + "...");
                playersLabel.get(i).setVisible(true);
            }
        });
    }

    /**
     * Sends a message to the server indicating that the player is ready to start the game.
     */
    public void startGame() {
        client.sendMessage("READYTOPLAY");
    }

}