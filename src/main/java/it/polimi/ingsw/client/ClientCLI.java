package it.polimi.ingsw.client;

import it.polimi.ingsw.client.view.CLIApplication;

import it.polimi.ingsw.server.ConnectionUtil;
import it.polimi.ingsw.server.model.Lobby;
import org.jetbrains.annotations.NotNull;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class ClientCLI extends Client implements Runnable {
    private final CLIApplication cliApplication;


    public ClientCLI(@NotNull Socket socket) throws IOException {
        this.cliApplication = new CLIApplication();
        this.disconnection = false;
        this.socket = socket;
        gameAlreadyStarted = false;
        out = new ObjectOutputStream(socket.getOutputStream());
        in = new ObjectInputStream(socket.getInputStream());
    }

    public static void launch(String[] args) throws IOException {
        conn = new ConnectionUtil();
        ClientCLI client;
        Socket socket = new Socket(conn.host, conn.port);
        client = new ClientCLI(socket);
        Thread thread = new Thread(client);
        thread.start();
        CLIApplication.setClient(client);
        CLIApplication.launch();
    }

    @Override
    public void run() {
        sendMessage("CONNECTION");
        while (!disconnection) {
            try {
                String response = (String) in.readObject();
                if (response == null)
                    response = "CLOSE";
                handleServerResponse(response);
            } catch (IOException | ClassNotFoundException e) {
                throw new RuntimeException(e);
            } catch (ClassCastException e) {
                continue; // check if it is possible to modify "default case" in orer to manage this
            }
        }
    }


    private void handleServerResponse(@NotNull String response) throws IOException, ClassNotFoundException {
        switch (response) {
            case "PING":
                pongServer();
                break;
            case "RESPONSELOBBYEMPTY":
                responseLobbyEmpty();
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
            case "CLOSE":
                close();
                break;
            default:
                break;
        }
    }

    private void responseLobbyEmpty() {

        {
            //// IF "QUIT" anytime => player disconnects
            //// IF MASTER => QUIT/STOP will stop the game

            //// IF SAVE anytime => will create a JSON with the state of the game

            ////// ELSE => LOBBY
        }
    }

    public void printLobby() throws IOException, ClassNotFoundException {
        updateLobby();
        cliApplication.drawLobby(lobby.getLobbySize(), lobby.getPlayersUsernames());
    }

    public void printStatistics() throws IOException, ClassNotFoundException {
        updateLobby();
        cliApplication.drawStatisticsBoard(lobby.getAllHands(), lobby.getAllResources(), lobby.getPlayersUsernames(), lobby.getAllSecretsBack());
    }

    public void updateLobby() throws IOException, ClassNotFoundException {
        lobby = (Lobby) in.readObject();
    }
}