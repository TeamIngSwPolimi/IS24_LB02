package client.view.GUI;

import client.Client;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.Objects;

public class GUIApplication extends Application {
    private static Client client;
    private static GUIinterface controller;

    @Override
    public void start(Stage stage) {
        try {

            Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/fxml/StartScreen.fxml")));

            stage.setScene(new Scene(root));
            stage.setMinHeight(570);
            stage.setMinWidth(700);
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {launch(args);}

    /**
     * Set the client
     */
    public static void setGUIClient(Client player) {
        client = player;
    }

    /**
     * Set the controller
     */
    public static void setController(GUIinterface controllerParam) {
        controller = controllerParam;
        controller.setClient(client);
    }
}
