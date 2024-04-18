package server;


import java.io.*;
import java.net.Socket;
import java.util.Timer;
import java.util.TimerTask;

public class ClientHandler implements Runnable {
    private final Socket clientSocket;
    private final BufferedReader in;
    private final PrintWriter out;
    private GameController controller;
    private boolean pong;
    private boolean disconnection;

    public ClientHandler(Socket socket) {
        this.disconnection = false;
        this.clientSocket = socket;
        pong = true;
        try {
            this.out = new PrintWriter(socket.getOutputStream());
            this.in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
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
                case "CLOSE":
                    disconnection = true;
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

    /**
     * send message to the client
     */
    public void sendMessage(String message) {
        out.println(message);
        out.flush();
    }
}
