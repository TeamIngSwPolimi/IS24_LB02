package it.polimi.ingsw.server;

import it.polimi.ingsw.server.model.Game;
import it.polimi.ingsw.server.model.Lobby;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class Server implements Runnable {
    private static ArrayList<ClientHandler> clientList;
    private static Lobby lobby;
    private ServerSocket serverSocket;
    private static boolean gameAlreadyStarted;
    private GameController gameController;
    private static int readyPlayers;
    private static int playersReadyToStartTurn;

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
            System.out.println("Listening on port " + conn.port + "...");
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
     * create server and thread assignment to server
     */
    public static void launch() {
        Server server = new Server();
        clientList = new ArrayList<>();
        lobby = new Lobby();
        gameAlreadyStarted = false;
        readyPlayers = 0;
        playersReadyToStartTurn = 0;
        Thread serverThread = new Thread(server);
        serverThread.start();
    }

    /**
     * send message and object to all it.polimi.ingsw.client
     */
    public void broadcast(String message, Object object) {
        for (ClientHandler client : clientList) {
            client.sendObject(message);
            if (object != null)
                client.sendObject(object);
        }
    }

    public void broadcast(String message, Object object, Object object2) {
        for (ClientHandler client : clientList) {
            client.sendObject(message);
            if(object != null)
                client.sendObject(object);
            if(object2 != null)
                client.sendObject(object2);
        }
    }

    public GameController getGameController() {
        return gameController;
    }

    public void setGameController(GameController gameController) {
        this.gameController = gameController;
    }

    public boolean getGameAlreadyStarted() {
        return gameAlreadyStarted;
    }

    public int getPlayersReadyToStartTurn() {
        return playersReadyToStartTurn;
    }

    public void incrementPlayersReadyToStartTurn() {
        playersReadyToStartTurn++;
    }

    public void setGameAlreadyStarted(boolean gameAlreadyStartedParam) {
        gameAlreadyStarted = gameAlreadyStartedParam;
    }

    public int getReadyPlayers() {
        return readyPlayers;
    }

    public void setReadyPlayers(int readyPlayersParam) {
        readyPlayers = readyPlayersParam;
    }

    public ArrayList<ClientHandler> getClientList() {
        return clientList;
    }

    /**
     * game controller instantiation and start game
     */
    public void startGame() {
        try {
            gameController = new GameController(lobby);
            gameController.newGame();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public Lobby getLobby() {
        return lobby;
    }

    public void setLobby(Lobby lobbyParam) {
        lobby = lobbyParam;
    }

    public void setGameController(GameController gameController) {
        this.gameController = gameController;
    }
}