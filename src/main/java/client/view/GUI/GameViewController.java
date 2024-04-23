package client.view.GUI;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;

public class GameViewController extends GUIApplication {

    @FXML
    public Button fullScreenButton = null;
    @FXML
    public Button playGameButton;
    @FXML
    public TextField usernameField;
    @FXML
    public Label usernameWarning;

    public boolean isFullScreen;


    /**
     * Sets the "Play game" button to DISABLED in the start screen, if username:
     * - is empty;
     * - contains more than 12 characters;
     * - contains characters such as -> "*" "/" "(" ")".
     */
    public void initialize() {

        playGameButton.setDisable(true);
        usernameWarning.setVisible(false);

        usernameField.textProperty().addListener((_, _, newValue) -> {
            if (newValue.length() > 12) {
                playGameButton.setDisable(true);
                usernameWarning.setVisible(true);
                usernameField.setText(newValue.substring(0, 12));
            } else {
                playGameButton.setDisable(newValue.isEmpty() || !newValue.matches("[^*/()]*"));
                usernameWarning.setVisible(true);
            }
        });
    }


    /**
     * Toggles the full-screen mode when the "Full Screen" button is clicked on the start screen.
     * Also, it listens for the ESC key press to exit full-screen mode.
     *
     * @param event the event that triggers this method, in this case, the click of the "Full Screen" button.
     */
    @FXML
    public void toggleFullScreen(ActionEvent event) {

        Node source = (Node) event.getSource();
        Stage stage = (Stage) source.getScene().getWindow();

        stage.getScene().setOnKeyPressed(keyEvent -> {
            if (keyEvent.getCode() == KeyCode.ESCAPE && isFullScreen) {
                fullScreenButton.setText("Full Screen");
            }
        });

        if (!(stage.isFullScreen())) {
            stage.setFullScreen(true);
            isFullScreen = true;
            fullScreenButton.setText("Exit Full Screen");
        } else {
            stage.setFullScreen(false);
            isFullScreen = false;
            fullScreenButton.setText("Full Screen");
        }

    }

    public void setFullScreenButtonText(String fullScreenButtonText){
         fullScreenButton.setText(fullScreenButtonText);
    }

}


