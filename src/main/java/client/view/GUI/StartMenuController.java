package client.view.GUI;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class StartMenuController extends GameViewController {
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
     * - contains at least 3 characters;
     * - contains more than 12 characters;
     * - contains characters such as -> "*" "/" "(" ")" " ".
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
}
