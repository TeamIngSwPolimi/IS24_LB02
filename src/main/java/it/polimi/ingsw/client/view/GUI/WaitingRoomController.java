package it.polimi.ingsw.client.view.GUI;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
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
    private double originalBackButtonWidth;
    private double originalBackButtonHeight;
    private double originalStartButtonWidth;
    private double originalStartButtonHeight;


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
        originalBackButtonWidth = backButton.getPrefWidth();
        originalBackButtonHeight = backButton.getPrefHeight();
        originalStartButtonWidth = startGameButton.getPrefWidth();
        originalStartButtonHeight = startGameButton.getPrefHeight();

    }

    public void setButtonProperties(Button button, double width, double height, double fontSize) {
        button.setPrefWidth(width);
        button.setPrefHeight(height);
        button.setFont(Font.font(button.getFont().getFamily(), FontWeight.BOLD, fontSize));
    }

    public void setFullScreenBefore(boolean isFullScreenBefore) {

        if (isFullScreenBefore) {
            setButtonProperties(backButton, 150, 80, 30);
            setButtonProperties(startGameButton, 250, 80, 30);
        } else {
            setButtonProperties(backButton, originalBackButtonWidth, originalBackButtonHeight, 20);
            setButtonProperties(startGameButton, originalStartButtonWidth, originalStartButtonHeight, 20);
        }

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
            setTextLabel(i+1, "Player " + (i+1) + ": " + lobby.getPlayers().get(i).getUsername());
        }

        for (int i=lobby.getNumOfPlayers(); i< 4; i++) {
            setTextLabel(i+1, "Waiting Player " + (i+1) + "...");
        }

        if(lobby.getLobbySize() < 4) {
            playerFourNameLabel.setVisible(false);
            if(lobby.getLobbySize() == 2)
                playerThreeNameLabel.setVisible(false);
        }

    }

    public void startGame(@NotNull ActionEvent event) throws IOException {
        client.sendMessage("READYTOPLAY");
    }

    public static void changeScene(String fxmlFileName) {
        Platform.runLater(() -> {
            try {
                FXMLLoader loader = new FXMLLoader(GUIApplication.class.getResource(fxmlFileName));
                Parent root = loader.load();
                Scene scene = new Scene(root);

                System.out.println(stage);

                stage.setScene(scene);
                stage.show();
            } catch (IOException e) {
                throw new RuntimeException();
            }
        });
    }

}