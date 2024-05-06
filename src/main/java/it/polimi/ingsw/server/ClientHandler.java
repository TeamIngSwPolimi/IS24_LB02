package it.polimi.ingsw.server;


import it.polimi.ingsw.server.model.Lobby;
import it.polimi.ingsw.server.model.User;
import it.polimi.ingsw.server.exceptions.EmptyLobbyException;
import it.polimi.ingsw.server.exceptions.NegativeOrNullSizeLobbyException;
import it.polimi.ingsw.server.exceptions.TooManyPlayerException;
import it.polimi.ingsw.server.exceptions.TooSpaciousLobbyException;
import org.jetbrains.annotations.NotNull;

import java.io.*;
import java.net.Socket;
import java.util.Timer;
import java.util.TimerTask;

@SuppressWarnings("SpellCheckingInspection")
public class ClientHandler implements Runnable {
    private final Socket clientSocket;
    private final BufferedReader in;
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
        pong = true;
        try {
            this.in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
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
                request = in.readLine();
            } catch (IOException e) {
                System.out.println("it.polimi.ingsw.client disconnected");
                disconnection = true;
            }

            if (request == null) {
                request = "CLOSE";
            }

            switch (request) {
                case "CONNECTION":
                    new Thread(this::ping).start();
                    try {
                        sendObject("UPDATELOBBY");
                        sendObject(lobby);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                    break;
                case "PONG":
                    pong = true;
                    break;
                case "ASKIFEMPTYLOBBY":
                    boolean gameAlreadyExists = false;
                    try {
                        if (lobby.getNumOfPlayers() > 0)
                            gameAlreadyExists = true;
                        server.broadcast("RESPONSELOBBYEMPTY", gameAlreadyExists);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                    break;
                case "JOINLOBBY":
                    String username = "";
                    try {
                        username = in.readLine(); //player's username
                        if(checkUsername(username)) {
                            sendObject("INVALIDUSERNAME");
                            break;
                        }
                    } catch (IOException e) {
                        System.out.println("it.polimi.ingsw.client disconnected");
                        disconnection = true;
                    }
                    this.player = new User(username);
                    try {
                        this.lobby.setLobbySize(3);
                    } catch (TooSpaciousLobbyException | NegativeOrNullSizeLobbyException e) {
                        throw new RuntimeException(e);
                    }
                    try {
                        addPlayerToLobbyAndNotifyAllClients();
                    } catch (TooManyPlayerException | IOException e) {
                        System.out.println(this.player.getUsername() + " can't join lobby: the lobby is full");
                        break;
                    }
                    System.out.println(this.player.getUsername() + " join lobby");
                    System.out.println(lobby.getNumOfPlayers());
                    break;
                case "REMOVEPLAYERFROMLOBBY":
                    try {
                        removePlayerFromLobby();
                    } catch (EmptyLobbyException | IOException | InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    break;
                case "CLOSE":
                    disconnection = true;
                    try {
                        removePlayerFromLobby();
                    } catch (EmptyLobbyException | IOException | InterruptedException e) {
                        throw new RuntimeException(e);
                    }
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
                    try {
                        sendObject("PING");
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                } else {
                    System.out.println("it.polimi.ingsw.client disconnected");
                    disconnection = true;
                }
            }
        }, 10000);
    }

    public void removePlayerFromLobby() throws EmptyLobbyException, IOException, InterruptedException {
        lobby.removePlayerFromLobby(this.player);
        server.broadcast("UPDATELOBBY", lobby);
        player.setMaster(false);
        sendObject("UPDATEPLAYER");
        sendObject(player);
        /*sendObject("RESPONSELOBBYEMPTY");
        sendObject(false);*/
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

    public void addPlayerToLobbyAndNotifyAllClients() throws IOException, TooManyPlayerException {
        if (lobby.getNumOfPlayers() == 0) {
            player.setMaster(true);
            lobby.setMaster(player);
            sendObject("UPDATEPLAYER");
            sendObject(player);
            server.broadcast("RESPONSELOBBYEMPTY", true);
            server.broadcast("SHOWALERT", "a lobby has just been created");
        } else {
            player.setMaster(false);
        }
        lobby.addPlayerToLobby(this.player);
        server.broadcast("UPDATELOBBY", lobby);
        sendObject("GOTOWAITINGROOM");
    }

    public void sendObject(Object object) throws IOException {
        out.writeObject(object);
        out.reset();
        out.flush();
    }

    public Socket getSocket() {
        return this.clientSocket;
    }
}