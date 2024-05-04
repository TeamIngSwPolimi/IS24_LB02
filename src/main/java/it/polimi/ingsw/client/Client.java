package it.polimi.ingsw.client;

import it.polimi.ingsw.client.view.GUI.*;
import it.polimi.ingsw.client.view.CLIApplication;
import it.polimi.ingsw.server.ConnectionUtil;
import it.polimi.ingsw.server.model.Lobby;
import it.polimi.ingsw.server.model.User;
import org.jetbrains.annotations.NotNull;

import java.io.*;
import java.net.Socket;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;

@SuppressWarnings("SpellCheckingInspection")
public class Client implements Runnable {
    private static PrintWriter out;
    private static ObjectInputStream in;
    private final Socket socket;
    private boolean ping;
    private boolean disconnection;
    private static Lobby lobby;
    private static User player;
    private static WaitingRoomController waitingRoomController;
    private static StartScreenController startScreenController;
    private static ConnectionUtil conn;

    public Client(@NotNull Socket socket) {
        waitingRoomController = new WaitingRoomController();
        player = new User();
        this.socket = socket;
        try {
            out = new PrintWriter(socket.getOutputStream());
            in = new ObjectInputStream(socket.getInputStream());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        this.disconnection = false;
        ping = false;
    }

    @Override
    public void run() {
        System.out.println("it.polimi.ingsw.client started");
        sendMessage("CONNECTION");
        String response = null;

        while (!disconnection) {
            try {
                response = (String) in.readObject();
            } catch (ClassNotFoundException | IOException e) {
                System.out.println("Server closed");
                disconnection = true;
            }

            if (response == null) {
                response = "CLOSE";
            }

            switch (response) {
                case "PING":
                    if (!ping) {
                        new Thread(this::serverStillOnline).start();
                    }
                    ping = true;
                    sendMessage("PONG");
                    break;
                case "INVALIDUSERNAME":
                    System.out.println("invalid username");
                    //set start menu stage and show alert
                    break;
                case "RESPONSELOBBYEMPTY":
                    try {
                        boolean gameAlreadyExists = (boolean) in.readObject();
                        GUIApplication.setGameAlreadyExist(gameAlreadyExists);
                    } catch (IOException | ClassNotFoundException e) {
                        throw new RuntimeException(e);
                    }
                    break;
                case "UPDATELOBBY":
                    try {
                        lobby = (Lobby) in.readObject();
                        System.out.println(lobby.getNumOfPlayers());
                        GUIApplication.setLobby(lobby);
                        if(waitingRoomController.playerMasterNameLabel != null) {
                            waitingRoomController.setWaitingRoomLabelText();
                        }
                    } catch (IOException | ClassNotFoundException e) {
                        throw new RuntimeException(e);
                    }
                    break;
                case "UPDATEPLAYER":
                    try {
                        player = (User) in.readObject();
                        GUIApplication.setPlayer(player);
                    } catch (IOException | ClassNotFoundException e) {
                        throw new RuntimeException(e);
                    }
                    break;
                case "SHOWALERT":
                    /*try {
                        String alert = (String) in.readObject();
                        GUIApplication.showAlert(alert);
                    } catch (IOException | ClassNotFoundException e) {
                        throw new RuntimeException(e);
                    }*/
                    if (!player.getMaster())
                        System.out.println("lobby startata");
                    break;
                case "GOTOWAITINGROOM":
                    assert player != null;
                    switch (lobby.getNumOfPlayers()) {
                        case 1:
                            //waitingRoomController.setTextLabelPlayerTwo(player.getUsername());
                            System.out.println("modifica label playerMaster");
                            break;
                        case 2:
                            //waitingRoomController.setTextLabelPlayerTwo(player.getUsername());
                            System.out.println("modifica label player 2");
                            break;
                        case 3:
                            //waitingRoomController.setTextLabelPlayerThree(player.getUsername());
                            System.out.println("modifica label player 3");
                            break;
                        case 4:
                            //waitingRoomController.setTextLabelPlayerFour(player.getUsername());
                            System.out.println("modifica label player 4");
                            break;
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

    public static void launch(String mode, String[] args) {
        conn = new ConnectionUtil();
        Client client;
        try {
            Socket socket = new Socket(conn.host, conn.port);
            client = new Client(socket);
            player.setMaster(false);
            Thread thread = new Thread(client);
            thread.start();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        if (Objects.equals(mode, "GUI")) {
            GUIApplication.setClient(client);
            GUIApplication.setStartMenuController(startScreenController);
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
    public void sendMessage(String message) {
        out.println(message);
        out.flush();
    }

    public void waitResponseFromServer() throws IOException, ClassNotFoundException {
        Object wait = in.readObject();
    }

    public StartScreenController getStartScreenController() {
        return startScreenController;
    }

    public void setStartScreenController(StartScreenController controllerParam) {
        startScreenController = controllerParam;
    }

    public WaitingRoomController getWaitingRoomController() {
        return waitingRoomController;
    }

    public void setWaitingRoomController(WaitingRoomController controllerParam) {
        waitingRoomController = controllerParam;
    }
}