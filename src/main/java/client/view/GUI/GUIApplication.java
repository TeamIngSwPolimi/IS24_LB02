package client.view.GUI;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import server.ConnectionUtil;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Objects;

public class GUIApplication extends Application {

    private static String nickname;
    private static Stage stageRef;
    private static final ArrayList<Integer> points = new ArrayList<>(4);
    private static final ArrayList<String> players = new ArrayList<>(4);
    ObjectOutputStream output = null;
    ConnectionUtil connection;


    @Override
    public void start(Stage stage) {
        try {

            /*connection = new ConnectionUtil();
            Socket socket = new Socket(connection.host, connection.port);
            output = new ObjectOutputStream(socket.getOutputStream());*/



            Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/StartScreen.fxml")));

            stage.setTitle("Codex Naturalis");
            stage.setScene(new Scene(root));
            stage.setMinHeight(574);
            stage.setMinWidth(1040);
            stage.show();


        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public static void main(String[] args) {launch(args);}
}
