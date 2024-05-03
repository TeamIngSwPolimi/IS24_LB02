package it.polimi.ingsw.client.view.GUI;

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
import it.polimi.ingsw.server.model.User;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;

/**
 * Controller class for the start screen.
 * Extends {@link GUIController}, which provides basic functionality for game-related views.
 * This controller handles user interactions and data manipulation specific to the start screen.
 */
public class StartScreenController extends GUIController {
    @FXML
    public ChoiceBox<String> numberOfPlayers;
    @FXML
    public Button playGameButton;
    @FXML
    public Label usernameWarning;
    private final String[] numOfPlayers = new String[]{"2", "3", "4"};


    /**
     * Sets the "Play game" button to DISABLED in the start screen, if username:
     * - is empty;
     * - contains less than 3 characters;
     * - contains more than 12 characters;
     * - contains non-alphanumeric characters (only characters from A-Z, a-z, and 0-9 are accepted).
     */
    @FXML
    public void initialize() {

        if (numberOfPlayers != null) {
            numberOfPlayers.getItems().addAll(numOfPlayers);
            if (!numberOfPlayers.getItems().isEmpty()) {
                numberOfPlayers.getSelectionModel().selectFirst();
            }
        }

        playGameButton.setDisable(true);
        usernameWarning.setVisible(false);

        usernameField.textProperty().addListener((_, oldValue, newValue) -> {
            if (newValue.length() > 12) {
                usernameField.setText(oldValue);
                usernameWarning.setVisible(true);
            } else {
                boolean isValid = newValue.matches("^[a-zA-Z0-9_-]{3,12}$");
                playGameButton.setDisable(newValue.isEmpty() || !isValid);
                usernameWarning.setVisible(!isValid);
            }
        });
    }


    /**
     * Method that switches the start screen to the waiting room screen when triggered the button "Play game".
     *
     * @throws IOException if an I/O exception occurs while loading the WaitingScreen.fxml file
     */
    public void switchToWaitingRoomScreen(@NotNull ActionEvent event) throws IOException {

        String username = usernameField.getText();

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/WaitingRoomScreen.fxml"));
        Parent root = loader.load();

        GUIController gameViewController = loader.getController();
        gameViewController.setFullScreenButtonText(fullScreenButton.getText());

        setWaitingRoomLabelText(loader, username);

        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        boolean isFullScreenBefore = stage.isFullScreen();

        scene = new Scene(root);

        FadeTransition effect = new FadeTransition(Duration.millis(700), root);
        effect.setFromValue(0.0);
        effect.setToValue(1.5);
        effect.play();

        stage.setScene(scene);
        stage.setMinHeight(574);
        stage.setMinWidth(1040);
        stage.show();

        stage.setFullScreen(isFullScreenBefore);

        client.sendMessage("JOINLOBBY");
        client.sendMessage(username);

    }


    /**
     * Method that sets the text labels of players' name in the waiting room screen based on the number of players in the lobby.
     *
     * @param loader   The FXMLLoader used to load the WaitingRoomController.
     * @param username The chosen username of the player to be added to the waiting room.
     */
    public void setWaitingRoomLabelText(@NotNull FXMLLoader loader, String username) {

        WaitingRoomController waitingRoomController = loader.getController();

        if (lobby.getNumOfPlayers() == 0) {

            waitingRoomController.setTextLabel(1, STR."PLAYER 1: \{username}");

        } else {

            System.out.println("else");
            int cont = 1;

            for (User player : lobby.getPlayers()) {
                System.out.println("dentro");
                waitingRoomController.setTextLabel(cont, STR."PLAYER \{cont}: \{player.getUsername()}");
                cont++;
            }

            waitingRoomController.setTextLabel(cont, STR."PLAYER \{cont}: \{username}");
        }

    }

}
