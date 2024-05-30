package it.polimi.ingsw.client.view.GUI;

import it.polimi.ingsw.server.model.Lobby;
import it.polimi.ingsw.server.model.User;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;


/**
 * Controller class for the waiting room screen.
 * Extends {@link GUIController}, which provides basic functionality for game-related views.
 * This controller handles user interactions and data manipulation specific to the waiting room screen.
 */
@SuppressWarnings("ALL")
public class WaitingRoomController extends GUIController {

    public Button startGameButton;
    public Label lobbyClosedLabel;
    public Label playerOneNameLabel;
    public Label playerTwoNameLabel;
    public Label playerThreeNameLabel;
    public Label playerFourNameLabel;
    public Label waitingRoomLabel;
    public VBox waitingRoomVBox;
    private ArrayList<Label> playersLabel;
    private double originalBackButtonWidth;
    private double originalBackButtonHeight;
    private double originalStartButtonWidth;
    private double originalStartButtonHeight;
    private double originalWaitingRoomLabelWidth;
    private double originalWaitingRoomLabelHeight;
    private double originalPlayerNameLabelWidth;
    private double originalPlayerNameLabelHeight;


    /**
     * Initializes the players in the lobby.
     * Sets up key event handling for button actions:
     * - Pressing the "Back" button or the Backspace key switches back to the start screen.
     * - Pressing the 'ENTER' key starts the game if the player is the master and there are at least two players in the lobby.
     */
    @FXML
    public void initialize() {
        startGameButton.setVisible(client.getPlayer().isMaster());
        originalBackButtonWidth = backButton.getPrefWidth();
        originalBackButtonHeight = backButton.getPrefHeight();
        originalStartButtonWidth = startGameButton.getPrefWidth();
        originalStartButtonHeight = startGameButton.getPrefHeight();
        originalWaitingRoomLabelWidth = waitingRoomLabel.getPrefWidth();
        originalWaitingRoomLabelHeight = waitingRoomLabel.getPrefHeight();
        originalPlayerNameLabelWidth = playerOneNameLabel.getPrefWidth();
        originalPlayerNameLabelHeight = playerOneNameLabel.getPrefHeight();
        playersLabel = new ArrayList<>(Arrays.asList(playerOneNameLabel, playerTwoNameLabel, playerThreeNameLabel, playerFourNameLabel));

        backButton.setOnAction(event -> {
            try {
                switchBackToStartScreen(event);
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        backButton.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.BACK_SPACE) {
                try {
                    switchBackToStartScreen(new ActionEvent(backButton, null));
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });

        startGameButton.sceneProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                newValue.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
                    if (event.getCode() == KeyCode.ENTER) {
                        boolean condition;
                        if (client.getPersistentMode() == "join")
                            condition = client.getPlayer().isMaster() && client.getLobby().getNumOfPlayers() >= 2;
                        else
                            condition = client.getPlayer().isMaster() && client.getLobby().getNumOfPlayers() >= client.getLobby().getLobbySize();
                        if (condition) {
                            event.consume();
                            startGame();
                        } else if (!client.getPlayer().isMaster()) {
                            event.consume();
                        } else {
                            event.consume();
                        }
                    }
                });
            }
        });
    }


    /**
     * Sets the properties of a given button including its width, height, and font size.
     *
     * @param button   The button to modify.
     * @param width    The desired width of the button.
     * @param height   The desired height of the button.
     * @param fontSize The desired font size of the text.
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
    public void setLabelProperties(@NotNull Label label, double width, double height, double fontSize) {   //synchronized TODO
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
            setAllPlayerLabelsProperties(620.0, 80.0, 29);
        } else {
            setButtonProperties(backButton, originalBackButtonWidth, originalBackButtonHeight, 30);
            setButtonProperties(startGameButton, originalStartButtonWidth, originalStartButtonHeight, 30);
            setLabelProperties(waitingRoomLabel, originalWaitingRoomLabelWidth, originalWaitingRoomLabelHeight, 35);
            setAllPlayerLabelsProperties(originalPlayerNameLabelWidth, originalPlayerNameLabelHeight, 26);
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
     * Updaets the waiting room based on the number of players in the lobby.
     * Shows the player's username, and marks the current user with "(You)".
     */
    public void setWaitingRoomLabelText() {
        Lobby lobby = client.getLobby();
        int lobbySize = lobby.getLobbySize();
        int numPlayers = lobby.getNumOfPlayers();
        String currentUsername = client.getPlayer().getUsername();

        Platform.runLater(() -> {
            for (int i = 0; i < lobbySize; i++) {
                if (i < numPlayers) {
                    User player = lobby.getPlayers().get(i);
                    String username = player.getUsername();
                    if (username.equals(currentUsername)) {
                        playersLabel.get(i).setText("Player " + (i + 1) + ": " + username + " (You)");
                    } else {
                        playersLabel.get(i).setText("Player " + (i + 1) + ": " + username);
                    }
                } else {
                    playersLabel.get(i).setText("Waiting Player " + (i + 1) + "...");
                }
                playersLabel.get(i).setVisible(true);
            }
        });
    }


    /**
     * Method triggered when "< Back" button is clicked
     * Switches back to the previous screen from present screen.
     *
     * @param event the event that triggers this method is the button "< Back"
     * @throws IOException if an I/O exception occurs while loading the StartScreen.fxml file
     */
    public void switchBackToStartScreen(@NotNull Event event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/StartScreen.fxml"));
        Parent root = loader.load();

        StartScreenController startScreenController = loader.getController();
        client.setStartScreenController(startScreenController);

        if (client.getLobby().getNumOfPlayers() > 0)
            client.sendMessages("REMOVEPLAYERFROMLOBBY");
        client.sendMessages("ASKIFEMPTYLOBBY");

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        configureStage(stage, root, 800, 1000, stage.isFullScreen());
        stage.getScene().getStylesheets().add("/css/StartScreen.css");
    }


    /**
     * Sends a message to the server indicating that the client is ready to start the game.
     */
    public void startGame() {
        client.sendMessages("READYTOPLAY");
    }
}