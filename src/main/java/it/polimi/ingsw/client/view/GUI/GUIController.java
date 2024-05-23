package it.polimi.ingsw.client.view.GUI;


import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import org.jetbrains.annotations.NotNull;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;


/**
 * General controller class for the different screens.
 * Extends {@link GUIApplication}, which provides basic functionality for game-related views.
 */
public class GUIController extends GUIApplication {

    @FXML
    public static Stage stage;
    @FXML
    public static Scene scene;
    @FXML
    public AnchorPane anchorPane;
    @FXML
    public ImageView imageView;
    @FXML
    public Button backButton;
    @FXML
    public Button fullScreenButton;
    @FXML
    public Button closeGameButton;
    @FXML
    protected TextField usernameField;
    public boolean isFullScreen;


    @FXML
    public void initialize() {
        stage = new Stage();
        client.setStage(stage);
    }


    /**
     * Toggles the full-screen mode when the "Full Screen" button is clicked on the screen.
     * Also, it listens for the ESC key press to exit full-screen mode.
     *
     * @param event the event that triggers this method, in this case, the click of the "Full Screen" button.
     */
    @FXML
    public void toggleFullScreen(@NotNull ActionEvent event) {

        Node source = (Node) event.getSource();
        Stage stage = (Stage) source.getScene().getWindow();

        stage.getScene().setOnKeyPressed(keyEvent -> {
            if (keyEvent.getCode() == KeyCode.ESCAPE && isFullScreen)
                fullScreenButton.setText("Full Screen");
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

    public void setFullScreenButtonText(String fullScreenButtonText) {
        fullScreenButton.setText(fullScreenButtonText);
    }


    /**
     * Method triggered when "< Back" button is clicked
     * Switches back to the previous screen from present screen.
     *
     * @param event the event that triggers this method is the button "< Back"
     * @throws IOException if an I/O exception occurs while loading the StartScreen.fxml file
     */
    public void switchBackToStartScreen(@NotNull ActionEvent event) throws IOException {

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/StartScreen.fxml"));
        Parent root = loader.load();

        StartScreenController startScreenController = loader.getController();
        startScreenController.setFullScreenButtonText(fullScreenButton.getText());
        client.setStartScreenController(startScreenController);

        if (client.getLobby().getNumOfPlayers() > 0)
            client.sendMessages("REMOVEPLAYERFROMLOBBY");
        client.sendMessages("ASKIFEMPTYLOBBY");

        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();


        boolean isFullScreenBefore = stage.isFullScreen();
        Scene newScene = new Scene(root);
        scene.getStylesheets().add("/css/StartScreen.css");
        stage.setScene(newScene);
        stage.setMinHeight(710);
        stage.setMinWidth(1100);
        stage.setFullScreen(isFullScreenBefore);
        stage.show();
    }

    public static void changeScene(String fxmlFileName, Stage newStage, String style) {
        Platform.runLater(() -> {
            try {
                URL fxmlUrl = GUIApplication.class.getResource(fxmlFileName); // Get the absolute path of the FXML file
                if (fxmlUrl == null)
                    throw new FileNotFoundException("FXML file not found: " + fxmlFileName);
                FXMLLoader loader = new FXMLLoader(fxmlUrl); // Load the FXML file
                Parent root = loader.load();
                boolean isFullScreenBefore = newStage.isFullScreen();
                Scene scene = new Scene(root);
                URL cssUrl = GUIApplication.class.getResource(style); // Add the CSS style
                if (cssUrl != null)
                    scene.getStylesheets().add(cssUrl.toExternalForm());
                else
                    System.err.println("CSS style not found");
                if(fxmlFileName.equals("/fxml/StartScreen.fxml")) {
                    StartScreenController startScreenController = loader.getController();
                    //startScreenController.setFullScreenButtonText(fullScreenButton.getText()); TODO
                    client.setStartScreenController(startScreenController);
                }
                client.sendMessages("ASKIFEMPTYLOBBY");
                newStage.setScene(scene); // Set the new scene on the stage
                newStage.setFullScreen(isFullScreenBefore);
                newStage.setMinWidth(1300);
                newStage.setMinHeight(850);
                newStage.show();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
    }


    public void closeWindow(@NotNull ActionEvent event) {
        client.sendMessages("STOPGAME");
        client.sendMessages("QUIT");
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    @FXML
    public void exitApplication() {
        Platform.exit();
    }

}