package it.polimi.ingsw.server;

import it.polimi.ingsw.server.model.Lobby;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class Server implements Runnable {
    private static ArrayList<ClientHandler> clientList;
    private static GameController gameController;
    private static ArrayList<String> loadUsernames;
    private Lobby lobby;

    /**
     * create server and thread assignment to server
     */
    public static void launch() {
        Server server = new Server();
        clientList = new ArrayList<>();
        loadUsernames = new ArrayList<>();
        Thread serverThread = new Thread(server);
        serverThread.start();
    }

    /**
     * open server on port 8001
     * create lobby
     * and waits for connections from clients
     */
    @SuppressWarnings("all")
    @Override
    public void run() {
        System.out.println("Server started");
        lobby = new Lobby();
        ConnectionUtil conn = new ConnectionUtil();
        try {
            ServerSocket serverSocket = new ServerSocket(conn.port);
            System.out.println("Listening on port " + conn.port + "...");
            setGameController(new GameController(lobby));
            while (true) {
                Socket clientSocket = serverSocket.accept();
                ClientHandler client = new ClientHandler(this, clientSocket);
                clientList.add(client);
                new Thread(client).start();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * send message and object to all client
     */
    public void broadcast(String message, Object... objects) {
        for (ClientHandler client : clientList) {
            try {
                client.sendObjects(message, objects);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }


    public ArrayList<ClientHandler> getClientList() {
        return clientList;
    }

    public Lobby getLobby() {
        return lobby;
    }

    public void setLobby(Lobby lobbyParam) {
        lobby = lobbyParam;
    }

    public ArrayList<String> getLoadUsernames() {
        return loadUsernames;
    }

    public void addLoadUsernames(String loadUsernamesParam) {
        loadUsernames.add(loadUsernamesParam);
    }

    public GameController getGameController() {
        return gameController;
    }

    public void setGameController(GameController gameControllerParam) {
        gameController = gameControllerParam;
    }

    public void removeLoadUsername(String username) {
        loadUsernames.remove(username);
    }

    public void removeAllUsernames() {
        loadUsernames = new ArrayList<>();
    }

}