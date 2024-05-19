package it.polimi.ingsw.client.view.GUI;

import com.sun.tools.javac.Main;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;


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


    /*ArrayList<Label> waitingRoomLabel;

    public WaitingRoomController() {
        waitingRoomLabel = new ArrayList<>();
        waitingRoomLabel.add(PlayerOneNameLabel);
        waitingRoomLabel.add(playerTwoNameLabel);
        waitingRoomLabel.add(playerThreeNameLabel);
        waitingRoomLabel.add(playerFourNameLabel);
    }*/

    public static void changeScene(String fxmlFileName, Stage newStage) {

        Platform.runLater(() -> {
            try {
                FXMLLoader loader = new FXMLLoader(GUIApplication.class.getResource(fxmlFileName));
                Parent root = loader.load();
                boolean isFullScreenBefore = newStage.isFullScreen();
                Scene scene = new Scene(root);
                newStage.setScene(scene);
                newStage.setFullScreen(isFullScreenBefore);
                newStage.setMinWidth(1300);
                newStage.setMinHeight(850);
                newStage.show();

            } catch (IOException e) {
                throw new RuntimeException();
            }
        });
    }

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
            setButtonProperties(backButton, 150, 80, 30);
            setButtonProperties(startGameButton, 250, 80, 30);
            setLabelProperties(waitingRoomLabel, 500, 100, 42);
            setLabelProperties(playerOneNameLabel, 600, 80, 38);
            setLabelProperties(playerTwoNameLabel, 600, 80, 38);
            setLabelProperties(playerThreeNameLabel, 600, 80, 38);
            setLabelProperties(playerFourNameLabel, 600, 80, 38);
        } else {
            setButtonProperties(backButton, originalBackButtonWidth, originalBackButtonHeight, 20);
            setButtonProperties(startGameButton, originalStartButtonWidth, originalStartButtonHeight, 20);
            setLabelProperties(waitingRoomLabel, originalWaitingRoomLabelWidth, originalWaitingRoomLabelHeight, 28);
            setLabelProperties(playerOneNameLabel, originalPlayerNameLabelWidth, originalPlayerNameLabelHeight, 30);
            setLabelProperties(playerTwoNameLabel, originalPlayerNameLabelWidth, originalPlayerNameLabelHeight, 30);
            setLabelProperties(playerThreeNameLabel, originalPlayerNameLabelWidth, originalPlayerNameLabelHeight, 30);
            setLabelProperties(playerFourNameLabel, originalPlayerNameLabelWidth, originalPlayerNameLabelHeight, 30);
        }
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


        for (int i = 0; i < client.getLobby().getNumOfPlayers(); i++) {
            setTextLabel(i + 1, "Player " + (i + 1) + ": " + client.getLobby().getPlayers().get(i).getUsername());
        }

        for (int i = client.getLobby().getNumOfPlayers(); i < 4; i++) {
            setTextLabel(i + 1, "Waiting Player " + (i + 1) + "...");
        }

        int lobbySize = client.getLobby().getLobbySize();
        setLabelVisibility(lobbySize);

    }

    public synchronized void setLabelVisibility(int size) {
        switch (size) {
            case 2:
                playerOneNameLabel.setVisible(true);
                playerTwoNameLabel.setVisible(true);
                break;
            case 3:
                playerOneNameLabel.setVisible(true);
                playerTwoNameLabel.setVisible(true);
                playerThreeNameLabel.setVisible(true);
                break;
            case 4:
                playerOneNameLabel.setVisible(true);
                playerTwoNameLabel.setVisible(true);
                playerThreeNameLabel.setVisible(true);
                playerFourNameLabel.setVisible(true);
                break;
            default:
                break;
        }
    }

    public void startGame(@NotNull ActionEvent event) throws IOException {
        client.sendMessage("READYTOPLAY");
    }

}