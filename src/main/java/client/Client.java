package client;

import client.view.GUI.GUIApplication;
import client.view.CLIApplication;
import client.view.GUI.Controller;
import client.view.GUI.PlayGameController;
import client.view.View;
import server.ConnectionUtil;

import java.io.*;
import java.net.Socket;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;

// application
public class Client implements Runnable
{
    private BufferedReader in;
    private PrintWriter out;
    private Socket socket;
    private View view;
    private boolean ping;
    private boolean disconnection;
    public Client(Socket socket) {
        this.socket = socket;
        try {
            this.out = new PrintWriter(socket.getOutputStream());
            this.in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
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
                case "CLOSE":
                    disconnection = true;
                    System.out.println("server closed");
                    break;
            }
        }
    }

    public static void launch(String mode, String[] args)
    {
        ConnectionUtil conn = new ConnectionUtil();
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
            GUIApplication.setGUIClient(client);
            Controller playGameController = new PlayGameController();
            GUIApplication.setController(playGameController);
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