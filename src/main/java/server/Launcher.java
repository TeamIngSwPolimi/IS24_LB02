package server;

import javafx.application.Application;
import javafx.stage.Stage;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

// launcher
public class Launcher extends Application
{
    List<ClientHandler> clientList = new ArrayList<ClientHandler>();

    /**
     * apre il server sulla porta conn.port
     * e rimane in attesa di connessioni da parte dei client
     */
    public void start(Stage primaryStage) {
        new Thread(() -> {
            ConnectionUtil conn = new ConnectionUtil();
            try {
                ServerSocket serverSocket = new ServerSocket(conn.port);
                while(true) {
                    Socket clientSocket = serverSocket.accept();
                    ClientHandler client = new ClientHandler(clientSocket);
                    clientList.add(client);
                    new Thread(client).start();
                }
            } catch(IOException e) {
                throw new RuntimeException(e);
            }
        }).start();
    }

    /**
     * invia un messaggio a tutti i client connessi
     */
    public void broadcast(String message) {
        for(ClientHandler client: this.clientList) {
            //invio messaggio in chat
        }
    }
}
