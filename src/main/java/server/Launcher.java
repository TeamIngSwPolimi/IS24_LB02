package server;

import client.view.GUI.GUIApplication;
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
public class Launcher
{
    /**
     * apre il server sulla porta conn.port
     * e rimane in attesa di connessioni da parte dei client
     */

    public static void main(String[] args){
        List<ClientHandler> clientList = new ArrayList<ClientHandler>();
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
    }

    /**
     * invia un messaggio a tutti i client connessi
     */
    public void broadcast(String message, List<ClientHandler> clientList) {
        for(ClientHandler client: clientList) {
            //invio messaggio in chat
        }
    }
}
