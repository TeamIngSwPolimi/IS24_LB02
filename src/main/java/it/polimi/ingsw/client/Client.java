package it.polimi.ingsw.client;

import it.polimi.ingsw.client.view.CLIApplication;
import it.polimi.ingsw.client.view.GUI.MainGameController;
import it.polimi.ingsw.client.view.GUI.StartScreenController;
import it.polimi.ingsw.client.view.GUI.WaitingRoomController;
import it.polimi.ingsw.server.ConnectionUtil;
import it.polimi.ingsw.server.model.Lobby;
import it.polimi.ingsw.server.model.User;
import it.polimi.ingsw.server.model.utils.Board;
import javafx.stage.Stage;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Timer;
import java.util.TimerTask;

public abstract class Client {
    protected static ObjectOutputStream out;
    protected static ObjectInputStream in;
    protected static Lobby lobby;
    protected static User player;
    protected static Board board;
    protected static StartScreenController startScreenController;
    protected static WaitingRoomController waitingRoomController;
    protected static MainGameController mainGameController;
    protected static ConnectionUtil conn;
    protected Socket socket;
    protected boolean ping;
    protected boolean disconnection;
    protected boolean gameAlreadyStarted;
    protected Stage stage;

    /**
     * set ping=true
     * pong server to verify is still online
     */
    public void pongServer() {
        if (!ping) {
            new Thread(this::serverStillOnline).start();
        }
        ping = true;
        sendMessage("PONG");
    }

    /**
     * verify that server is not closed
     */
    public void serverStillOnline() {
        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                if (ping) {
                    ping = false;
                } else {
                    System.out.println("Server closed");
                }
            }
        }, 10000);
    }

    /**
     * send message to the server
     */
    public void sendMessage(Object message) {
        try {
            out.writeObject(message);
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

    /**
     * set boolean gameAlreadyStarted = server response
     */
    public void setGameAlreadyStarted() {
        try {
            this.gameAlreadyStarted = (boolean) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean getGameAlreadyStarted() {
        return this.gameAlreadyStarted;
    }

    public abstract void updateLobby() throws IOException, ClassNotFoundException;
}
