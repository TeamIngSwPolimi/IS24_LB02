package server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

// launcher
public class Launcher
{
    public static void main( String[] args ) {
        ConnectionUtil conn = new ConnectionUtil();
            try {
                ServerSocket serverSocket = new ServerSocket(conn.port);
                int i=0;
                while(i<10) { //la condizione andrà aggiornato
                    Socket clientSocket = serverSocket.accept();
                    new Thread(new ClientHandler(clientSocket)).start();
                }
                serverSocket.close();
            } catch(IOException e) {
                throw new RuntimeException(e);
            }
    }
}
