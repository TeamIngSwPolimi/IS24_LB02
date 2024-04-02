package client;

import javafx.application.Application;
import javafx.stage.Stage;
import server.ConnectionUtil;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.Socket;

// application
public class CodexNaturalisApplication extends Application
{
    ObjectOutputStream output = null;
    ConnectionUtil connection;

    /**
     * connette il client al server
     * e comincia la comunicazione avviando un thread
     */
    @Override
    public void start(Stage primaryStage){
        try {
            connection = new ConnectionUtil();
            Socket socket = new Socket(connection.host, connection.port);
            output = new ObjectOutputStream(socket.getOutputStream());
            //bisogna proseguire
        } catch(IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main( String[] args )
    {
        launch(); //questo comando tira su l'interfaccia grafica
    }
}
