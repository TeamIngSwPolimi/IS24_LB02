package client.view.GUI;

import javafx.animation.FadeTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.util.Duration;

import java.io.IOException;
import java.util.Objects;



public class LoginController extends GUIApplication {

    private Stage stage;
    private Scene scene;

    @FXML
    public AnchorPane GamescreenPane;
    @FXML
    public Button CreateGameButton;
    @FXML
    public Button JoinGameButton;
    @FXML
    public AnchorPane anchorPane;
    @FXML
    public MenuItem QuitGame;
    @FXML
    public TextField UsernameField;
    @FXML
    public Button FullScreenButton;
    @FXML
    public MenuItem FullscreenMenuItem;


    public boolean isFullScreen = false;
    @FXML
    public void toggleFullScreenStart(ActionEvent event) {
        Node source = (Node) event.getSource();
        Stage stage = (Stage) source.getScene().getWindow();

        if (!isFullScreen) {
            stage.setFullScreen(true);
            isFullScreen = true;
            FullScreenButton.setText("Exit Full Screen");
        } else {
            stage.setFullScreen(false);
            isFullScreen = false;
            FullScreenButton.setText("Full Screen");
        }
    }

    @FXML
    public void toggleFullScreenGame(ActionEvent event) {

        Object source = event.getSource();
        Stage stage = (Stage) GamescreenPane.getScene().getWindow();

        if (source instanceof MenuItem menuItem) {
            if (menuItem == FullscreenMenuItem) {
                stage.setFullScreen(!stage.isFullScreen());
            }
        }

        if (!isFullScreen) {
            stage.setFullScreen(true);
            isFullScreen = true;
            FullscreenMenuItem.setText("Exit full screen");
        } else {
            stage.setFullScreen(false);
            isFullScreen = false;
            FullscreenMenuItem.setText("Full screen");
        }
    }

    /**
     * Method that triggers when the button "Quit" is clicked
     * Switches the application's scene to the home start screen of the game.
     *
     * @param event is the event that trigger this method and in this case it's the click of the button "Quit"
     * @throws IOException If an I/O error occurs while loading the FXML file.
     */


    public void SwitchToStartScreen(ActionEvent event) throws IOException {

        Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/StartScreen.fxml")));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene newScene = new Scene(root);
        stage.setScene(newScene);
        stage.setMinHeight(574);
        stage.setMinWidth(1040);

        stage.show();

    }


    /**
     * Method that triggers when the button "Play game" is clicked
     * Switches the application's scene to the gameplay screen of the game.
     *
     * @param event is the event that trigger this method and in this case it's the click of the button "Play game"
     * @throws IOException If an I/O error occurs while loading the FXML file.
     */


    public void SwitchToGameScreen (ActionEvent event) throws IOException {

        if (UsernameField.getText().isEmpty()) {

            Alert usernameMissing = new Alert(Alert.AlertType.WARNING);
            usernameMissing.setContentText("Please insert your username!");
            usernameMissing.showAndWait();

        } else {


            String username = UsernameField.getText();

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/GameScreen.fxml"));
            Parent root = loader.load();

            JoinGameController joinGameController = loader.getController();
            joinGameController.DisplayUsername(username);

            stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

            boolean isFullScreenBefore = stage.isFullScreen();

            scene = new Scene(root);

            FadeTransition ft = new FadeTransition(Duration.millis(1100), root);
            ft.setFromValue(0.0);
            ft.setToValue(1.5);
            ft.play();

            stage.setScene(scene);
            stage.setMinHeight(574);
            stage.setMinWidth(1040);
            stage.show();

            stage.setFullScreen(isFullScreenBefore);
        }
    }


    public void SwitchToJoinGameScreen(ActionEvent event) throws IOException {

        if (UsernameField.getText().isEmpty()) {

            Alert usernameMissing = new Alert(Alert.AlertType.WARNING);
            usernameMissing.setContentText("Please insert your username!");
            usernameMissing.showAndWait();

        } else {

            String username = UsernameField.getText();

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/JoinGameIdScreen.fxml"));
            Parent root = loader.load();

            JoinGameController joinGameController = loader.getController();
            joinGameController.DisplayUsername(username);

            stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

            boolean isFullScreenBefore = stage.isFullScreen();

            scene = new Scene(root);

            FadeTransition ft = new FadeTransition(Duration.millis(1000), root);
            ft.setFromValue(0.0);
            ft.setToValue(1.5);
            ft.play();

            stage.setScene(scene);
            stage.setMinHeight(574);
            stage.setMinWidth(1040);
            stage.show();

            stage.setFullScreen(isFullScreenBefore);
        }
    }
}