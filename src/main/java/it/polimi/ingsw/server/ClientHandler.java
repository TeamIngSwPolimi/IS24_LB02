package it.polimi.ingsw.server;


import it.polimi.ingsw.client.Client;
import it.polimi.ingsw.server.model.Game;
import it.polimi.ingsw.server.model.Lobby;
import it.polimi.ingsw.server.model.User;
import it.polimi.ingsw.server.exceptions.EmptyLobbyException;
import javafx.stage.Stage;
import org.jetbrains.annotations.NotNull;

import java.io.*;
import java.net.Socket;
import java.util.Timer;
import java.util.TimerTask;

@SuppressWarnings("SpellCheckingInspection")
public class ClientHandler implements Runnable {
    private final Socket clientSocket;
    private final ObjectInputStream in;
    private final ObjectOutputStream out;
    private GameController controller;
    private boolean pong;
    private boolean disconnection;
    private final Lobby lobby;
    private User player;
    private final Server server;

    public ClientHandler(Server server, @NotNull Socket socket, Lobby lobby) {
        this.disconnection = false;
        this.clientSocket = socket;
        this.lobby = lobby;
        this.server = server;
        this.pong = true;
        try {
            this.in = new ObjectInputStream(socket.getInputStream());
            this.out = new ObjectOutputStream(socket.getOutputStream());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void run() {
        System.out.println("it.polimi.ingsw.client connected");
        String request = null;

        while (!disconnection) {
            try {
                request = (String)in.readObject();
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("it.polimi.ingsw.client disconnected");
                disconnection = true;
            }

            if (request == null) {
                request = "CLOSE";
            }

            switch (request) {
                case "CONNECTION":
                    new Thread(this::ping).start();
                    sendObject("UPDATEGAMESTATUS");
                    sendObject(server.getGameAlreadyStarted());
                    sendObject("UPDATELOBBY");
                    sendObject(lobby);
                    break;
                case "PONG":
                    pong = true;
                    break;
                case "ASKIFEMPTYLOBBY":
                    boolean gameAlreadyExists = lobby.getNumOfPlayers() > 0;
                    server.broadcast("RESPONSELOBBYEMPTY", gameAlreadyExists);
                    break;
                case "UPDATEPLAYERREQUEST":
                    server.startGame();
                    sendObject(player);
                    break;
                case "JOINLOBBY":
                    try {
                        String username = (String)in.readObject(); //player's username
                        if (checkUsername(username)) {
                            sendObject("INVALIDUSERNAME");
                            break;
                        }
                        this.player = new User(username);
                        addPlayerToLobbyAndNotifyAllClients();
                    } catch (Exception e) {
                        System.out.println(this.player.getUsername() + " can't join lobby: the lobby is full");
                        break;
                    }
                    System.out.println(this.player.getUsername() + " join lobby");
                    System.out.println(lobby.getNumOfPlayers());
                    break;
                case "REMOVEPLAYERFROMLOBBY":
                    removePlayerFromLobby();
                    break;
                case "READYTOPLAY":
                    server.setGameAlreadyStarted(true);
                    server.startGame();
                    server.broadcast("UPDATELOBBY", lobby);
                    System.out.println(server.getGameController().getGame().getBoard());
                    server.broadcast("UPDATEBOARD", server.getGameController().getGame().getBoard());
                    for(int i=0; i<server.getClientList().size(); i++) {
                        server.getClientList().get(i).sendObject("UPDATEPLAYER");
                        server.getClientList().get(i).sendObject(server.getGameController().getGame().getPlayers().get(i));
                    }
                    server.broadcast("STARTGAME", server.getGameAlreadyStarted());
                    break;
                case "GAMEREADY":
                    sendObject("STARTGAME");
                    sendObject(server.getGameAlreadyStarted());
                    break;
                case "CLOSE":
                    disconnection = true;
                    removePlayerFromLobby();
                    System.out.println("it.polimi.ingsw.client disconnected");
                    break;
                default:
                    System.err.println("error");
                    break;
            }
        }
    }

    /**
     * ping it.polimi.ingsw.client to verify that is still connected
     */
    public void ping() {
        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                if (pong) {
                    pong = false;
                    sendObject("PING");
                } else {
                    System.out.println("it.polimi.ingsw.client disconnected");
                    disconnection = true;
                }
            }
        }, 10000);
    }

    public void removePlayerFromLobby(){
        if(this.player.getMaster()) {
            lobby.removeAllPlayers();
            server.broadcast("LOBBYCLOSED", null);
        }
        else {
            try {
                lobby.removePlayerFromLobby(this.player);
            } catch (EmptyLobbyException e) {
                throw new RuntimeException(e);
            }
        }
        server.broadcast("UPDATELOBBY", lobby);
        player.setMaster(false);
        sendObject("UPDATEPLAYER");
        sendObject(player);
    }

    public boolean checkUsername(String username) {
        boolean invalid = false;
        for (User player : this.lobby.getPlayers()) {
            if (username.equalsIgnoreCase(player.getUsername())) {
                invalid = true;
                break;
            }
        }
        return invalid;
    }

    public void addPlayerToLobbyAndNotifyAllClients() throws Exception {
        int lobbySize = Integer.parseInt((String)in.readObject());
        if (lobby.getNumOfPlayers() == 0) {
            player.setMaster(true);
            lobby.setMaster(player);
            this.lobby.setLobbySize(lobbySize);
            server.broadcast("RESPONSELOBBYEMPTY", true);
            sendObject("UPDATEPLAYER");
            sendObject(player);
            server.broadcast("SHOWALERT", "a lobby has just been created");
        } else {
            player.setMaster(false);
        }
        if(lobby.getNumOfPlayers() > 0) {
            sendObject("UPDATEPLAYER");
            sendObject(player);
        }
        lobby.addPlayerToLobby(this.player);
        server.broadcast("UPDATELOBBY", lobby);
    }

    public void sendObject(Object object) {
        try {
            out.writeObject(object);
            out.reset();
            out.flush();
        } catch(IOException e) {
            throw new RuntimeException();
        }
    }

    public Socket getSocket() {
        return this.clientSocket;
    }
}