package server;

import javafx.stage.Stage;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

// launcher
public class Server implements Runnable
{
    List<ClientHandler> clientList = new ArrayList<ClientHandler>();

    /**
     * open server on port 8001
     * and waits for connections from clients
     */
    @Override
    public void run() {
        System.out.println("Server started");
        ConnectionUtil conn = new ConnectionUtil();
        try {
            ServerSocket serverSocket = new ServerSocket(conn.port);
            System.out.println("Listening on port " + conn.port);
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
     * create server and thread assignment to server
     */
    public static void main(String[] args) {
        Server server = new Server();
        Thread serverThread = new Thread(server);
        serverThread.start();
    }

    /**
     * send message to all client
     */
    public void broadcast(String message) {
        for(ClientHandler client: this.clientList) {
            //invio messaggio in chat
        }
    }
}
