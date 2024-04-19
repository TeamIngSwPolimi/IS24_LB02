package client.view.GUI;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;

public class GameViewController extends GUIApplication {

    @FXML
    public Button fullScreenButton = null;

    public boolean isFullScreen;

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


