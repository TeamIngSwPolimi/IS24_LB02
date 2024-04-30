package server;


import server.exceptions.EmptyLobbyException;
import server.exceptions.NegativeOrNullSizeLobbyException;
import server.exceptions.TooManyPlayerException;
import server.exceptions.TooSpaciousLobbyException;

import java.io.*;
import java.net.Socket;
import java.util.Timer;
import java.util.TimerTask;
import server.model.User;

public class ClientHandler implements Runnable {
    private final Socket clientSocket;
    private final BufferedReader in;
    private final PrintWriter out;
    private final ObjectOutputStream obj_out;
    private GameController controller;
    private boolean pong;
    private boolean disconnection;
    private final Lobby lobby;
    private User player;
    private Server server;

    public ClientHandler(Server server, Socket socket, Lobby lobby) {
        this.disconnection = false;
        this.clientSocket = socket;
        this.lobby = lobby;
        this.server = server;
        pong = true;
        try {
            this.out = new PrintWriter(socket.getOutputStream());
            this.in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            this.obj_out = new ObjectOutputStream(socket.getOutputStream());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    @Override
    public void run() {
        System.out.println("client connected");
        String request = null;

        while(!disconnection) {
            try {
                request = in.readLine();
            } catch(IOException e) {
                System.out.println("client disconnected");
                disconnection = true;
            }

            if(request == null) {
                request = "CLOSE";
            }

            switch(request) {
                case "CONNECTION":
                    new Thread(this::ping).start();
                    break;
                case "PONG":
                    pong=true;
                    break;
                case "JOINLOBBY":
                    String username = "";
                    try {
                        username = in.readLine(); //player's username
                        boolean invalid = false;
                        for(User player: this.lobby.getPlayers()) {
                            if(username.equalsIgnoreCase(player.getUsername())) {
                                invalid = true;
                                sendMessage("INVALIDUSERNAME");
                            }
                        }
                        if(invalid)
                            break;
                    } catch (IOException e) {
                        System.out.println("client disconnected");
                        disconnection = true;
                    }
                    this.player = new User(username);
                    try {
                        this.lobby.setLobbySize(3);
                    } catch (TooSpaciousLobbyException | NegativeOrNullSizeLobbyException e) {
                        throw new RuntimeException(e);
                    }
                    try {
                        player.setMaster(lobby.getNumOfPlayes() == 0);
                        lobby.addPlayerToLobby(this.player);
                        server.broadcast("UPDATELOBBY", (Object)lobby);
                        /*if(player.getMaster())
                            sendMessage("GOTOCREATEGAMEROOM");
                        else
                            sendMessage("GOTOWAITINGROOM");*/
                    } catch (TooManyPlayerException | IOException e) {
                        System.out.println(STR."\{this.player.getUsername()} can't join lobby: the lobby is full");
                        break;
                    }
                    System.out.println(STR."\{this.player.getUsername()} join lobby");
                    System.out.println(lobby.getNumOfPlayes());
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
                    System.out.println(lobby.getNumOfPlayes());
                    System.out.println("client disconnected");
                    break;
            }
        }
    }

    /**
     * ping client to verify that is still connected
     */
    public void ping() {
        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                if(pong) {
                    pong = false;
                    sendMessage("PING");
                } else {
                    System.out.println("client disconnected");
                    disconnection = true;
                }
            }
        }, 10000);
    }

    public void removePlayerFromLobby() throws EmptyLobbyException, IOException, InterruptedException {
        lobby.removePlayerFromLobby(this.player);
        server.broadcast("UPDATELOBBY", (Object)lobby);
    }

    /**
     * send message to the client
     */
    public void sendMessage(String message) {
        out.println(message);
        out.flush();
    }

    public void sendObject(Object object) throws IOException {
        obj_out.writeObject(object);
        obj_out.reset();
        obj_out.flush();
    }

    public Socket getSocket() {
        return this.clientSocket;
    }
}