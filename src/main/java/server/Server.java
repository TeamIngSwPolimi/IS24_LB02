package server;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

// launcher
public class Server implements Runnable
{
    private static List<ClientHandler> clientList;
    private static Lobby lobby;
    private ServerSocket serverSocket;

    /**
     * open server on port 8001
     * create lobby
     * and waits for connections from clients
     */
    @Override
    public void run() {
        System.out.println("Server started");
        ConnectionUtil conn = new ConnectionUtil();
        try {
            serverSocket = new ServerSocket(conn.port);
            System.out.println(STR."Listening on port \{conn.port}");
            while(true) {
                Socket clientSocket = serverSocket.accept();
                ClientHandler client = new ClientHandler(this, clientSocket, lobby);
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
    public static void launch() {
        Server server = new Server();
        clientList = new ArrayList<>();
        lobby = new Lobby();
        Thread serverThread = new Thread(server);
        serverThread.start();
    }

    /**
     * send message and object to all client
     */
    public void broadcast(String message, Object object) throws IOException {
        for (ClientHandler client : clientList) {
            client.sendMessage(message);
            client.sendObject(object);
            System.out.println(object);
            //this.serverSocket.setSoTimeout(100);
        }
        System.out.println("fuori");
    }
}