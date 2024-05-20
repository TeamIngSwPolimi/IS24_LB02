package it.polimi.ingsw.client;

import it.polimi.ingsw.client.view.CLIApplication;

import it.polimi.ingsw.server.ConnectionUtil;
import it.polimi.ingsw.server.model.Lobby;
import org.jetbrains.annotations.NotNull;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class ClientCLI extends Client implements Runnable {
    private CLIApplication cliApplication;
    public ClientCLI(@NotNull Socket socket) {
        this.socket = socket;
        gameAlreadyStarted = false;
        this.cliApplication=new CLIApplication();
        try {
            out = new ObjectOutputStream(socket.getOutputStream());
            in = new ObjectInputStream(socket.getInputStream());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        this.disconnection = false;
    }

    public static void launch(String[] args) {
        conn = new ConnectionUtil();
        ClientCLI clientCLI;
        try {
            Socket socket = new Socket(conn.host, conn.port);
            clientCLI = new ClientCLI(socket);
            Thread thread = new Thread(clientCLI);
            thread.start();
            CLIApplication.launch();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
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

    private void handleServerResponse(@NotNull String response) {
        switch (response) {
            case "PING":
                pongServer();
                break;
            case "CLOSE":
                close();
                break;
            case "UPDATEGAMESTATUS":
                setGameAlreadyStarted();
                break;
            case "UPDATELOBBY":
                updateLobby();
                break;
            case "UPDATELOBBYWAITING":
                updateLobbyWaiting();
                break;
            case "PRINTLOBBY":
                printLobby();
                break;
            case "PRINTSTATISTICS":
                printStatistics();
                break;
            default:
                break;
        }
    }
    public void printLobby(){
        try {
            lobby = (Lobby) in.readObject();
            cliApplication.drawLobby(lobby.getLobbySize(),lobby.getPlayersUsernames());
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public void printStatistics() {
        try {
            lobby = (Lobby) in.readObject();
            cliApplication.drawStatisticsBoard(lobby.getAllHands(),lobby.getAllResources(),lobby.getPlayersUsernames(),lobby.getAllSecretsBack());
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    public void updateLobby() {
        try {
            lobby = (Lobby) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    public void updateLobbyWaiting() {
        try {
            lobby = (Lobby) in.readObject();
            boolean waiting=(boolean) in.readObject();
            lobby.setWaiting(waiting);
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}