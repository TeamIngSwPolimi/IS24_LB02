package it.polimi.ingsw.client;

import it.polimi.ingsw.client.view.CLIApplication;
import it.polimi.ingsw.server.ConnectionUtil;
import org.jetbrains.annotations.NotNull;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

public class ClientCLI implements Runnable, Client {
    private static ObjectOutputStream out;
    private static ObjectInputStream in;
    private static ConnectionUtil conn;
    private boolean ping;
    private final Socket socket;
    private boolean disconnection;

    public ClientCLI(@NotNull Socket socket) {
        this.socket = socket;
        try {
            out = new ObjectOutputStream(socket.getOutputStream());
            in = new ObjectInputStream(socket.getInputStream());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        this.disconnection = false;
    }

    public static void launch(String[] args) {
        ConnectionUtil conn = new ConnectionUtil();
        ClientCLI clientCLI;
        try {
            Socket socket = new Socket(conn.host, conn.port);
            clientCLI = new ClientCLI(socket);
            Thread thread = new Thread(clientCLI);
            thread.start();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        CLIApplication.launch();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter commands:");
        while (scanner.hasNextLine()) {
            String command = scanner.nextLine();
            clientCLI.sendMessage(command);
        }
        scanner.close();
    }

    @Override
    public void run() {
        System.out.println("ClientCLI started");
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

            handleServerResponse(response);
        }
    }

    private void handleServerResponse(String response) {
        switch (response) {
            case "PING":
                pongServer();
                break;
            case "CLOSE":
                close();
                break;
            default:
                break;
        }
    }
    public void pongServer() {
        if (!ping) {
            new Thread(this::serverStillOnline).start();
        }
        ping = true;
        sendMessage("PONG");
    }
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

    public void sendMessage(Object message) {
        try {
            out.writeObject(message);
            out.reset();
            out.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void close() {
        disconnection = true;
        try {
            socket.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Connection closed");
    }
}