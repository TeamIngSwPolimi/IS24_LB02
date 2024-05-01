package client.view.GUI;

import javafx.animation.FadeTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;

public class PlayGameController extends GameViewController{


    /**
     * Method that if you are the creator of a new game:
     * Switches the start screen to the game creating room screen when triggered the button "Play game".
     *
     * @param event the event that triggers this method is the button "Play game"
     * @throws IOException if an I/O exception occurs while loading the GameCreateScreen.fxml file
     */
    public void switchToGameCreateScreen(ActionEvent event) throws IOException {

        String username = usernameField.getText();

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/GameCreateScreen.fxml"));
        Parent root = loader.load();

        GameViewController gameViewController = loader.getController();
        gameViewController.setFullScreenButtonText(fullScreenButton.getText());

        GameCreateController gameCreateController = loader.getController();
        gameCreateController.displayUsername(username);

        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        boolean isFullScreenBefore = stage.isFullScreen();

        scene = new Scene(root);

        FadeTransition effect = new FadeTransition(Duration.millis(850), root);
        effect.setFromValue(0.0);
        effect.setToValue(1.5);
        effect.play();
        stage.setScene(scene);
        stage.setMinHeight(574);
        stage.setMinWidth(1040);
        stage.setFullScreen(isFullScreenBefore);
        stage.show();
        client.sendMessage("JOINLOBBY");
        client.sendMessage(username);

    }
}
