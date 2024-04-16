package client;

import javafx.application.Application;
import javafx.stage.Stage;
import server.ConnectionUtil;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

// application
public class Client implements Runnable
{
    private ObjectInputStream in;
    private ObjectOutputStream out;
    private Socket socket;
    public Client(Socket socket) {
        this.socket = socket;
        try {
            this.out = new ObjectOutputStream(socket.getOutputStream());
            this.in = new ObjectInputStream(socket.getInputStream());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    @Override
    public void run() {
        System.out.println("client started");
        while(true) {

        }
    }

    public static void main( String[] args )
    {
        ConnectionUtil conn = new ConnectionUtil();
        try {
            Socket socket = new Socket(conn.host, conn.port);
            Client client = new Client(socket);
            Thread thread = new Thread(client);
            thread.start();
        } catch(IOException e) {
            throw new RuntimeException(e);
        }
    }
}
