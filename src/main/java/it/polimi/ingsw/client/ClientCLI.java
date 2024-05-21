package it.polimi.ingsw.client;

import it.polimi.ingsw.client.view.CLIApplication;

import it.polimi.ingsw.server.ConnectionUtil;
import it.polimi.ingsw.server.model.Lobby;
import javafx.application.Platform;
import org.jetbrains.annotations.NotNull;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class ClientCLI extends Client implements Runnable {
    private final CLIApplication cliApplication;

    public ClientCLI(@NotNull Socket socket) {
        this.socket = socket;
        gameAlreadyStarted = false;
        this.cliApplication = new CLIApplication();
        try {
            out = new ObjectOutputStream(socket.getOutputStream());
            in = new ObjectInputStream(socket.getInputStream());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        this.disconnection = false;
    }

    public static void launch(String[] args) throws IOException {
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

            try {
                handleServerResponse(response);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    private void handleServerResponse(@NotNull String response) throws IOException {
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
            case "PRINTLOBBY":
                printLobby();
                break;
            case "PRINTSTATISTICS":
                printStatistics();
                break;
            default:
                in.skip(1);
                break;
        }
    }

    private void responseLobbyEmpty() throws IOException, ClassNotFoundException {
        boolean lobbyAlreadyExists = (boolean) in.readObject();
        if(lobbyAlreadyExists){
            System.out.println("A lobby has been already created");
        }
        else{
            System.out.println("A lobby hasn't been already created");
        }
            //// IF "QUIT" anytime => player disconnects
            //// IF MASTER => QUIT/STOP will stop the game

            //// IF SAVE anytime => will create a JSON with the state of the game

            ////// ELSE => LOBBY
    }

    private void printLobby() throws IOException, ClassNotFoundException {
        cliApplication.drawLobby(lobby.getLobbySize(), lobby.getPlayersUsernames());
    }

    private void printStatistics() throws IOException, ClassNotFoundException {
        cliApplication.drawStatisticsBoard(lobby.getAllHands(), lobby.getAllResources(), lobby.getPlayersUsernames(), lobby.getAllSecretsBack());
    }

}