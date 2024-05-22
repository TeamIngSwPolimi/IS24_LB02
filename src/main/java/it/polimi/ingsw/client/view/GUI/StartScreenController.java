package it.polimi.ingsw.client.view.GUI;


import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.HPos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.GridPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import it.polimi.ingsw.server.model.User;
import org.jetbrains.annotations.NotNull;

import java.io.File;
import java.io.IOException;
import java.util.Optional;

/**
 * Controller class for the start screen.
 * Extends {@link GUIController}, which provides basic functionality for game-related views.
 * This controller handles user interactions and data manipulation specific to the start screen.
 */
public class StartScreenController extends GUIController {
    private final String[] numOfPlayers = new String[]{"2", "3", "4"};
    public ChoiceBox<String> numberOfPlayers;
    public Button newGameButton;
    public Button loadGameButton;
    public Label usernameWarning;
    public Button joinGameButton;
    public Button exitGameButton;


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

        newGameButton.setDisable(true);
        usernameWarning.setVisible(false);
        joinGameButton.setVisible(false);

        usernameField.textProperty().addListener((observableValue, oldValue, newValue) -> {
            if (newValue.length() > 12) {
                usernameField.setText(oldValue);
                usernameWarning.setVisible(true);
            } else {
                boolean isValid = newValue.matches("^[a-zA-Z0-9_-]{3,12}$");
                newGameButton.setDisable(newValue.isEmpty() || !isValid);
                loadGameButton.setDisable(newValue.isEmpty() || !isValid);
                joinGameButton.setDisable(newValue.isEmpty() || !isValid);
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

        if (!client.getLobby().isInGame()) {
            if (client.getLobby().getNumOfPlayers() < client.getLobby().getLobbySize()) {

                String username = usernameField.getText();

                if (!client.getLobby().getPlayersUsernames().contains(username)) {

                    client.setPlayer(new User(username));

                    if (client.getLobby().getNumOfPlayers() == 0)
                        client.getPlayer().setMaster(true);

                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/WaitingRoomScreen.fxml"));
                    Parent root = loader.load();

                    WaitingRoomController waitingRoomController = loader.getController();
                    waitingRoomController.setFullScreenButtonText(fullScreenButton.getText());

                    client.setWaitingRoomController(waitingRoomController);

                    stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

                    boolean isFullScreenBefore = stage.isFullScreen();

                    stage.fullScreenProperty().addListener((observable, oldValue, newValue) -> waitingRoomController.setFullScreenBefore(newValue));
                    scene = new Scene(root);

                    stage.setScene(scene);

                    stage.setMinHeight(700);
                    stage.setMinWidth(1200);
                    stage.setFullScreen(isFullScreenBefore);

                    stage.show();

                    client.sendMessage("JOINLOBBY");
                    client.sendMessage(username);
                    client.sendMessage("join");
                    client.sendMessage(numberOfPlayers.getValue());

                } else {
                    showAlert("This username is already been taken");
                }

            } else {
                showAlert("The lobby is full");
            }
        } else {
            showAlert("Game already started");
        }

    }

    /**
     * Method triggered when "Exit Game" button is clicked.
     * Closes the current stage, exiting the game after confirmation.
     *
     * @param event the event that triggers this method is the "Exit Game" button
     */
    public void exitGame(@NotNull ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setHeaderText("EXIT");
        alert.setTitle("Exit Game");
        alert.setContentText("Are you sure you want to exit the game?");

        ButtonType buttonTypeOK = new ButtonType("Yes");
        ButtonType buttonTypeCancel = new ButtonType("Cancel");

        alert.getButtonTypes().setAll(buttonTypeOK, buttonTypeCancel);

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == buttonTypeOK) {
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.close();
        }
    }


    /**
     * Method triggered when "Load Game" button is clicked.
     * Opens a file chooser to select a game file.
     *
     * @param event the event that triggers this method is the "Load Game" button
     */


    public void loadGame(@NotNull ActionEvent event) throws IOException {

        if (!client.getLobby().isInGame()) {
            if (client.getLobby().getNumOfPlayers() < client.getLobby().getLobbySize()) {

                String username = usernameField.getText();

                if (!client.getLobby().getPlayersUsernames().contains(username)) {

                    client.setPlayer(new User(username));

                    if (client.getLobby().getNumOfPlayers() == 0)
                        client.getPlayer().setMaster(true);

                    FileChooser fileChooser = new FileChooser();
                    fileChooser.setTitle("Select Game File");
                    fileChooser.getExtensionFilters().addAll(
                            new FileChooser.ExtensionFilter("JSON Files", "*.json"),
                            new FileChooser.ExtensionFilter("All Files", "*.*")
                    );

                    File initialDirectory = new File(System.getProperty("user.dir"), "saves");
                    fileChooser.setInitialDirectory(initialDirectory);

                    stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                    File selectedFile = fileChooser.showOpenDialog(stage);

                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/WaitingRoomScreen.fxml"));
                    Parent root = loader.load();

                    WaitingRoomController waitingRoomController = loader.getController();
                    waitingRoomController.setFullScreenButtonText(fullScreenButton.getText());

                    client.setWaitingRoomController(waitingRoomController);

                    boolean isFullScreenBefore = stage.isFullScreen();

                    stage.fullScreenProperty().addListener((observable, oldValue, newValue) -> waitingRoomController.setFullScreenBefore(newValue));
                    scene = new Scene(root);

                    stage.setScene(scene);

                    stage.setMinHeight(700);
                    stage.setMinWidth(1200);
                    stage.setFullScreen(isFullScreenBefore);

                    stage.show();

                    client.sendMessage("JOINLOBBY");
                    client.sendMessage(username);
                    client.sendMessage("load");
                    if (selectedFile != null)
                        client.sendMessage(selectedFile.getName());
                    else
                        client.sendMessage("autosave.json");

                } else {
                    showAlert("This username is already been taken");
                }

            } else {
                showAlert("The lobby is full");
            }
        } else {
            showAlert("Game already started");
        }
    }
}