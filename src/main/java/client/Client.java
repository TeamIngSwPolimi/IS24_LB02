package client;

import client.view.GUI.*;
import client.view.CLIApplication;
import client.view.View;
import server.ConnectionUtil;
import server.Lobby;
import server.model.User;

import java.io.*;
import java.net.Socket;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;

// application
public class Client implements Runnable
{
    private static BufferedReader in;
    private static PrintWriter out;
    private static ObjectInputStream obj_in;
    private Socket socket;
    private View view;
    private boolean ping;
    private boolean disconnection;
    private static Lobby lobby;
    private static User player;
    private static final PlayGameController playGameController = new PlayGameController();;
    private static final GameCreateController gameCreateController = new GameCreateController();
    private static ConnectionUtil conn;

    public Client(Socket socket) {
        this.socket = socket;
        try {
            out = new PrintWriter(socket.getOutputStream());
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            obj_in = new ObjectInputStream(socket.getInputStream());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        this.disconnection = false;
        ping = false;
    }
    @Override
    public void run() {
        System.out.println("client started");
        sendMessage("CONNECTION");
        String response = null;

        while(!disconnection) {
            try {
                response = in.readLine();
            } catch(IOException e) {
                System.out.println("Server closed");
                disconnection = true;
            }

            if(response == null) {
                response = "CLOSE";
            }

            switch(response) {
                case "PING":
                    if(!ping) {
                        new Thread(this::serverStillOnline).start();
                    }
                    ping = true;
                    sendMessage("PONG");
                    break;
                case "INVALIDUSERNAME":
                    System.out.println("invalid username");
                    //set start menu stage and show alert
                    break;
                case "GOTOCREATEGAMEROOM":
                    System.out.println("you are on create game room");
                    break;
                case "GOTOWAITINGROOM":
                    System.out.println("you are on waiting room");
                    break;
                case "UPDATELOBBY":
                    try {
                        System.out.println("?");
                        lobby = (Lobby)obj_in.readObject();
                        System.out.println("??");
                        GUIApplication.setLobby(lobby);
                        System.out.println(GUIApplication.getLobby().getNumOfPlayes());
                    } catch (IOException | ClassNotFoundException e) {
                        throw new RuntimeException(e);
                    }
                    break;
                case "UPDATEPLAYER":
                    try {
                        player = (User)obj_in.readObject();
                        GUIApplication.setPlayer(player);
                    } catch (IOException | ClassNotFoundException e) {
                        throw new RuntimeException(e);
                    }
                    break;
                case "CLOSE":
                    disconnection = true;
                    try {
                        socket.close();
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                    System.out.println("server closed");
                    break;
            }
        }
    }

    public static void launch(String mode, String[] args)
    {
        conn = new ConnectionUtil();
        Client client;
        try {
            Socket socket = new Socket(conn.host, conn.port);
            client = new Client(socket);
            Thread thread = new Thread(client);
            thread.start();
        } catch(IOException e) {
            throw new RuntimeException(e);
        }

        if(Objects.equals(mode, "GUI")) {
            GUIApplication.setClient(client);
            GUIApplication.setPlayGameController(playGameController);
            GUIApplication.setGameCreateController(gameCreateController);
            GUIApplication.main(args);
        } else {
            CLIApplication.launch();
        }
    }

    /**
     * verify that server is not closed
     */
    public void serverStillOnline() {
        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                if(ping) {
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
    public void sendMessage(String message) {
        out.println(message);
        out.flush();
    }
}