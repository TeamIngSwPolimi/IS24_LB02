package client.view.GUI;

import javafx.animation.FadeTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;
import java.util.Objects;

/**
 * Controller of the "Join game" scene where the client has to write the game ID of the game it wants to connect
 */
public class JoinGameController {

    @FXML
    private Stage stage;

    @FXML
    Label UsernameTag;

    @FXML
    TextField GameIdField;

    @FXML
    public void DisplayUsername(String username){
        UsernameTag.setText("Username: " + username.toUpperCase());
    }
    public void SwitchBackToStartScreen(ActionEvent event) throws IOException {

        Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/StartScreen.fxml")));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        boolean isFullScreenBefore = stage.isFullScreen();
        Scene newScene = new Scene(root);

        FadeTransition ft = new FadeTransition(Duration.millis(900), root);
        ft.setFromValue(0.0);
        ft.setToValue(1.5);
        ft.play();

        stage.setScene(newScene);
        stage.setMinHeight(574);
        stage.setMinWidth(1040);

        stage.show();

        stage.setFullScreen(isFullScreenBefore);

    }

    /*
     * Method that triggers when the button "Join" is pressed after the client has written the game ID to join a certain game
     * @param actionEvent is the trigger of this method and in this case it's represented by the click of the button "Start"
     * @throws IOException .

    public void StartGame(ActionEvent actionEvent) throws IOException {
        if(!GameIdField.getText().isEmpty()) {
            int id = Integer.parseInt(GameIdField.getText());
            
        }else {
            GUIApplication.showAlert(Alert.AlertType.WARNING, "Join Game error", "You must enter a game id !");
        }
    }
     */


}
