package it.polimi.ingsw.client;

import it.polimi.ingsw.server.ConnectionUtil;
import it.polimi.ingsw.server.exceptions.TooManyPlayerException;
import it.polimi.ingsw.server.model.Lobby;
import it.polimi.ingsw.server.model.User;
import it.polimi.ingsw.server.model.utils.Board;
import javafx.stage.Stage;
import org.jetbrains.annotations.NotNull;

import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Array;
import java.net.Socket;
import java.util.*;

public abstract class Client {
    protected static ObjectOutputStream out;
    protected static ObjectInputStream in;
    protected Lobby lobby;
    protected static User player;
    protected static Board board;

    protected static ConnectionUtil conn;
    protected Socket socket;
    protected boolean ping;
    protected boolean disconnection;
    protected Stage stage;

    public void run() {
        System.out.println("Client started");
        while (!disconnection) {
            try {
                List<Object> streamObjects = readObjects(in);
                System.out.println(streamObjects.getFirst());
                if (!streamObjects.isEmpty()) {
                    if (streamObjects.getFirst().toString() == null)
                        streamObjects.set(0, "CLOSE");
                    handleResponse(streamObjects);
                }
                if (disconnection)
                    break;
            } catch (EOFException e) {
                System.out.println("Disconnected from server");
                disconnection = true;
            } catch (ClassNotFoundException | IOException | TooManyPlayerException | InterruptedException e) {
                System.out.println("Server closed");
                disconnection = true;
            }
        }
        try {
            in.close();
            out.close();
            socket.close();
        } catch (IOException e) {
            System.out.println("\n");
        }
    }

    public abstract void handleResponse(@NotNull List<Object> streamObjects) throws IOException, ClassNotFoundException, InterruptedException, TooManyPlayerException;

    public @NotNull List<Object> readObjects(@NotNull ObjectInputStream in) throws IOException, ClassNotFoundException {
        return getObjects(in);
    }

    @NotNull
    public static List<Object> getObjects(@NotNull ObjectInputStream in) throws IOException, ClassNotFoundException {
        List<Object> receivedObjects = new ArrayList<>();
        Object obj;
        while ((obj = in.readObject()) != null)
            if (obj.getClass().isArray())
                for (int i = 0; i < Array.getLength(obj); i++)
                    receivedObjects.add(Array.get(obj, i));
            else
                receivedObjects.add(obj);
        return receivedObjects;
    }

    /**
     * set ping=true
     * pong server to verify is still online
     */
    public void pongServer() {
        if (!ping) {
            new Thread(this::serverStillOnline).start();
        }
        ping = true;
        sendMessages("PONG");
    }

    /**
     * verify that server is not closed
     */
    private void serverStillOnline() {
        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                if (ping) {
                    ping = false;
                } else {
                    System.out.println("Alert: Server closed");
                }
            }
        }, 10000);
    }

    public void sendMessages(Object @NotNull ... messages) {
        try {
            for (Object obj : messages) {
                out.writeObject(obj);
                out.flush();
            }
            out.writeObject(null);
            out.reset();
            out.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * set disconnection=true
     * close the connection with the server
     */
    public void close() {
        disconnection = true;
        try {
            socket.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Connection closed");
    }

    // public abstract void updateBoard();

    //  public abstract void showAlert();

    public abstract void updateLobby(Lobby lobbyParam);

    public abstract void updateLobbyChangeScene(Lobby lobby) throws IOException, InterruptedException, TooManyPlayerException;
    // public abstract void startTurn();

    // public abstract void handCardFlippedResponse();

    public abstract void drawCard();

    public abstract void endGame();

    public abstract void goToResultScreen();

    /**
     * update player with the relative player into lobby sent by client handler
     */
    public void updatePlayerFromLobby(Lobby lobbyParam) {
        lobby = lobbyParam;
        for (User user : lobby.getPlayers())
            if (Objects.equals(user.getUsername(), player.getUsername()))
                player = user;
    }

    // public abstract void updatePlayer();
    public Lobby getLobby() {
        return lobby;
    }

    public void setLobby(Lobby lobbyParam) {
        lobby = lobbyParam;
    }


    public Board getBoard() {
        return board;
    }

    public User getPlayer() {
        return player;
    }

    public void setPlayer(User playerParam) {
        player = playerParam;
    }
}
