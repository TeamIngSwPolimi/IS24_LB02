package it.polimi.ingsw.client.view.GUI;

import it.polimi.ingsw.server.model.Lobby;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import org.jetbrains.annotations.NotNull;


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
    }

    public void setButtonProperties(@NotNull Button button, double width, double height, double fontSize) {
        button.setPrefWidth(width);
        button.setPrefHeight(height);
        button.setFont(Font.font(button.getFont().getFamily(), FontWeight.BOLD, fontSize));
    }

    public synchronized void setLabelProperties(@NotNull Label label, double width, double height, double fontSize) {
        label.setPrefWidth(width);
        label.setPrefHeight(height);
        label.setFont(Font.font(label.getFont().getFamily(), FontWeight.BOLD, fontSize));
    }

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

    private void setAllPlayerLabelsProperties(double width, double height, int fontSize) {
        setLabelProperties(playerOneNameLabel, width, height, fontSize);
        setLabelProperties(playerTwoNameLabel, width, height, fontSize);
        setLabelProperties(playerThreeNameLabel, width, height, fontSize);
        setLabelProperties(playerFourNameLabel, width, height, fontSize);
    }

    /**
     * Sets the name text label for the player in the waiting room screen based on the player's number.
     *
     * @param numOfPlayer The number representing the player whose label is to be set (1 for player master, 2 for player two, etc.).
     * @param username    The username of the player to be displayed in the label.
     */
    private synchronized void setTextLabel(int numOfPlayer, String username) {
        Platform.runLater(() -> {
            switch (numOfPlayer) {
                case 1:
                    playerOneNameLabel.setText(username);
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
     */
    public void setWaitingRoomLabelText() {
        Lobby lobby = client.getLobby();
        int lobbySize = lobby.getLobbySize();
        int numPlayers = lobby.getNumOfPlayers();
        for (int i = 0; i < numPlayers; i++)
            setTextLabel(i + 1, "Player " + (i + 1) + ": " + lobby.getPlayers().get(i).getUsername());
        for (int i = numPlayers; i < lobbySize; i++)
            setTextLabel(i + 1, "Waiting Player " + (i + 1) + "...");
        setLabelVisibility(lobbySize);
    }

    public synchronized void setLabelVisibility(int size) {
        playerOneNameLabel.setVisible(size >= 1);
        playerTwoNameLabel.setVisible(size >= 2);
        playerThreeNameLabel.setVisible(size >= 3);
        playerFourNameLabel.setVisible(size >= 4);
    }

    public void startGame() {
        client.sendMessage("READYTOPLAY");
    }

}