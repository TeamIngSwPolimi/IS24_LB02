package it.polimi.ingsw.server;


import it.polimi.ingsw.server.model.Lobby;
import it.polimi.ingsw.server.model.User;
import it.polimi.ingsw.server.exceptions.EmptyLobbyException;
import it.polimi.ingsw.server.model.utils.Board;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import org.jetbrains.annotations.NotNull;

import java.io.*;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;

@SuppressWarnings("SpellCheckingInspection")
public class ClientHandler implements Runnable {
    private final Socket clientSocket;
    private final ObjectInputStream in;
    private final ObjectOutputStream out;
    private final Server server;
    private boolean pong;
    private boolean disconnection;
    private User player;
    private String fileName;
    private String mode;

    public ClientHandler(Server server, @NotNull Socket socket) {
        this.disconnection = false;
        this.clientSocket = socket;
        this.server = server;
        this.pong = true;
        try {
            this.in = new ObjectInputStream(socket.getInputStream());
            this.out = new ObjectOutputStream(socket.getOutputStream());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void run() {
        System.out.println("it.polimi.ingsw.client connected");
        String request = null;

        while (!disconnection) {
            try {
                request = (String) in.readObject();
            } catch (IOException | ClassNotFoundException e) {
                disconnection = true;
                request = "CLOSE";
            }

            if (request == null) {
                request = "CLOSE";
            }

            switch (request) {
                case "CONNECTION":
                    connection();
                    break;
                case "PONG":
                    pong = true;
                    break;
                case "ASKIFEMPTYLOBBY":
                    boolean gameAlreadyExists = server.getLobby().getNumOfPlayers() > 0;
                    server.getLobby().setWaiting(false);
                    // update lobby ?
                    server.broadcast("RESPONSELOBBYEMPTY", gameAlreadyExists);
                    break;
                case "UPDATEPLAYERREQUEST":
                    updatePlayerRequest();
                    break;
                case "UPDATEPLAYERONCLIENTHANDLER":
                    try {
                        player = (User) in.readObject();
                    } catch (IOException | ClassNotFoundException e) {
                        throw new RuntimeException(e);
                    }
                    break;
                case "UPDATELOBBYONCLIENTHANDLER":
                    updateLobbyOnClientHandler();
                    server.broadcast("UPDATELOBBY", server.getLobby());
                    break;
                case "JOINLOBBY":
                    joinLobby();
                    break;
                case "REMOVEPLAYERFROMLOBBY":
                    removePlayerFromLobby();
                    break;
                case "READYTOPLAY":
                    readyToPlay();
                    break;
                case "GAMEREADY":
                    sendObject("STARTGAME");
                    sendObject(server.getLobby().isInGame());
                    break;
                case "TURNREQUEST":
                    sendObject("STARTTURN");
                    sendObject(server.getGameController().getCurrentPlayer().getUsername());
                    if(server.getGameController().getGame().isEnding())
                        sendObject(true);
                    else
                        sendObject(false);
                    break;
                case "TERRAINCARDPLACED":
                    terrainCardPlaced();
                    break;
                case "SECRETOBJECTIVESELECTED":
                    secretObjectiveCardSelected();
                    break;
                case "HANDCARDFLIPPED":
                    handCardFlipped();
                    break;
                case "CARDPLACED":
                    cardPlaced();
                    break;
                case "CARDALREADYPLACED":
                    sendObject("DRAWCARD");
                    break;
                case "GOLDCARDDRAWN":
                    cardDrawn(server.getGameController().getGame().getBoard().getFlippedGoldCards());
                    break;
                case "RESOURCECARDDRAWN":
                    cardDrawn(server.getGameController().getGame().getBoard().getFlippedResourceCards());
                    break;
                case "GOLDDECKCARDDRAWN":
                    cardDrawn(server.getGameController().getGame().getBoard().getGoldDeck());
                    break;
                case "RESOURCEDECKCARDDRAWN":
                    cardDrawn(server.getGameController().getGame().getBoard().getResourceDeck());
                    break;
                case "SAVEGAME":
                    server.getGameController().saveGame(true);
                    break;
                case "LOADGAME":
                    loadGame();
                    break;
                case "QUIT":
                    try {
                        User user = (User) in.readObject();
                        Lobby lobby = server.getLobby();
                        lobby.removePlayerFromLobby(user);
                        if(lobby.getNumOfPlayers() == 0) {
                            lobby.setIsInGame(false);
                            lobby.setWaiting(false);
                        }
                        server.broadcast("UPDATELOBBY", server.getLobby());
                    } catch (IOException | ClassNotFoundException | EmptyLobbyException e) {
                        throw new RuntimeException(e);
                    }
                    break;
                case "STOPGAME":
                    server.getLobby().resetPreGameEnded();
                    server.getGameController().endGame();
                    server.broadcast("UPDATELOBBY", server.getGameController().getGame().getLobby());
                    server.broadcast("GOTORESULTSCREEN", null);
                    break;
                case "CLOSE":
                    close();
                    break;
                default:
                    break;
            }
        }
    }


    /**
     * start ping session
     * send game status updated to all clients
     * send lobby updated to all clients
     */
    public void connection() {
        new Thread(this::ping).start();
        sendObject("UPDATELOBBY");
        sendObject(server.getLobby());
    }

    /**
     * set pong=false and ping it.polimi.ingsw.client to verify that is still connected
     */
    public void ping() {
        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                if (pong) {
                    pong = false;
                    sendObject("PING");
                } else {
                    System.out.println("alert: client disconnected");
                    disconnection = true;
                }
            }
        }, 10000);
    }

    public void handCardFlipped() {
        try {
            GameCard handCard = (GameCard) in.readObject();
            int index = (int) in.readObject();
            server.getGameController().flipCard(handCard);
            sendObject("HANDCARDFLIPPEDRESPONSE");
            sendObject(handCard);
            sendObject(index);
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public void cardDrawn(ArrayList<GameCard> deck) {
        try {
            GameCard cardDrawn = (GameCard) in.readObject(); // cardDrawn needs to be fixed
            server.getGameController().drawCard(cardDrawn, deck);
            server.broadcast("UPDATEBOARD", server.getGameController().getGame().getBoard());
            player = updatePlayerFromLobby(player);
            server.broadcast("UPDATEPLAYERFROMLOBBY", server.getGameController().getGame().getLobby());
            sendObject("UPDATEPLAYER");
            sendObject(player);
            server.broadcast("UPDATELOBBY", server.getGameController().getGame().getLobby());
            if (server.getGameController().isEnded()) {
                server.broadcast("ENDGAME", null);
                server.getGameController().endGame();
                server.broadcast("UPDATELOBBY", server.getGameController().getGame().getLobby());
                server.broadcast("GOTORESULTSCREEN", null);
            } else
                server.broadcast("STARTTURN", server.getGameController().getCurrentPlayer().getUsername(), server.getGameController().getGame().isEnding());
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public void cardPlaced() {
        try {
            GameCard handCardSelected = (GameCard) in.readObject();
            String position = (String) in.readObject();
            server.getGameController().placeCard(handCardSelected, position);
            player = updatePlayerFromLobby(player);
            sendObject("UPDATEPLAYER");
            sendObject(player);
            server.broadcast("UPDATELOBBY", server.getGameController().getGame().getLobby());
            sendObject("DRAWCARD");
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public void secretObjectiveCardSelected() {
        try {
            int secretObjectiveCardIndex = (int) in.readObject();
            server.getGameController().secretObjectiveSelection(player, secretObjectiveCardIndex);
            sendObject("UPDATEPLAYER");
            sendObject(player);
            server.broadcast("UPDATELOBBY", server.getGameController().getGame().getLobby());
            if (server.getGameController().getGame().getLobby().isPreGameEnded()) {
                User currentPlayer = server.getGameController().getCurrentPlayer();
                server.broadcast("SHOWBACKSECRETOBJECTIVE", null);
                server.broadcast("STARTTURN", currentPlayer.getUsername(), false);
            }
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * remove player from lobby
     * send player updated to the client
     * send lobby updated to all clients
     */
    public void removePlayerFromLobby() {
        if (this.player.getMaster()) {
            server.getLobby().removeAllPlayers();
            server.broadcast("LOBBYCLOSED", null);
        } else
            try {
                server.getLobby().removePlayerFromLobby(this.player);
            } catch (EmptyLobbyException e) {
                throw new RuntimeException(e);
            }
        server.broadcast("UPDATELOBBY", server.getLobby());
        player.setMaster(false);
        if (server.getClientList().contains(this)) {
            sendObject("UPDATEPLAYER");
            sendObject(player);
        }
    }

    /**
     * check if client's username is valid
     */
    public boolean usernameTaken(String username) {
        for (User player : this.server.getLobby().getPlayers())
            if (username.equalsIgnoreCase(player.getUsername()))
                return true;
        return false;
    }

    /**
     * add player to lobby
     * send player updated to the client
     * send lobby updated to all clients
     */
    public void addPlayerToLobbyAndNotifyAllClients(String mode) throws Exception {
        int lobbySize;
        if(Objects.equals(mode, "join"))
            lobbySize = Integer.parseInt((String) in.readObject());
        else
            lobbySize = server.getGameController().getGame().getLobby().getNumOfPlayers();
        if (server.getLobby().getNumOfPlayers() == 0) {
            player.setMaster(true);
            server.getLobby().setMaster(server.getLobby().getPlayers().indexOf(player));
            server.getLobby().setLobbySize(lobbySize);
            server.getLobby().setWaiting(true);
            server.broadcast("RESPONSELOBBYEMPTY", true);
            sendObject("UPDATEPLAYER");
            sendObject(player);
        }
        if (server.getLobby().getNumOfPlayers() > 0) {
            sendObject("UPDATEPLAYER");
            sendObject(player);
        }
        server.getLobby().addPlayerToLobby(this.player);
        server.broadcast("UPDATELOBBY", server.getLobby());
    }

    public void joinLobby() {
        try {
            String username = (String) in.readObject(); //player's username
            mode = (String) in.readObject();
            if(Objects.equals(mode, "load")) {
                fileName = (String) in.readObject();
                server.setGameController(new GameController());
                server.getGameController().loadGame(fileName);
                server.broadcast("UPDATENUMOFPLAYERS", server.getGameController().getGame().getLobby().getNumOfPlayers());
            }

            if (usernameTaken(username)) {
                System.out.println("The username: " + this.player.getUsername() + " has already been taken");
                return;
            }
            this.player = new User(username);
            addPlayerToLobbyAndNotifyAllClients(mode);
        } catch (Exception e) {
            try {
                throw e;
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }
        }
    }

    /**
     * place terrain card
     * send lobby updated to all clients
     */
    public void terrainCardPlaced() {
        try {
            User user = (User) in.readObject();
            boolean isTerrainCardFlipped = (boolean) in.readObject();
            player = updatePlayerFromLobby(user);
            server.getGameController().flipTerrain(isTerrainCardFlipped, player);
            server.broadcast("UPDATELOBBY", server.getGameController().getGame().getLobby());
            sendObject("UPDATEPLAYER");
            sendObject(user);
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public User updatePlayerFromLobby(User user) {
        ArrayList<User> players = server.getGameController().getGame().getLobby().getPlayers();
        for (User lobbyPlayer : players)
            if (Objects.equals(user.getUsername(), lobbyPlayer.getUsername()))
                return lobbyPlayer;
        return null;
    }

    public void sendObject(Object object) {
        if (server.getClientList().contains(this)) {
            try {
                out.writeObject(object);
                out.reset();
                out.flush();
            } catch (IOException e) {
                throw new RuntimeException();
            }
        }
    }

    public void readyToPlay() {
        server.getLobby().setIsInGame(true);
        if(Objects.equals(mode, "join"))
            server.startGame();
        else {
            Lobby lobby = server.getGameController().getGame().getLobby();
            for(int i=0; i<server.getGameController().getGame().getLobby().getNumOfPlayers(); i++)
                lobby.getPlayers().get(i).setUsername(server.getLobby().getPlayers().get(i).getUsername());
        }
        server.broadcast("UPDATELOBBY", server.getGameController().getGame().getLobby());
        server.broadcast("UPDATEBOARD", server.getGameController().getGame().getBoard());
        for (int i = 0; i < server.getGameController().getGame().getPlayers().size(); i++) {
            server.getClientList().get(i).sendObject("UPDATEPLAYER");
            server.getClientList().get(i).sendObject(server.getGameController().getGame().getPlayers().get(i));
        }
        server.broadcast("STARTGAME", server.getLobby().isInGame());
    }

    public void updateLobbyOnClientHandler() {
        try {
            GameCard terrainCard = (GameCard) in.readObject();
            server.getGameController().placeCard(terrainCard, terrainCard.getPosition());
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        ArrayList<User> players = server.getLobby().getPlayers();
        for (int i = 0; i < server.getLobby().getNumOfPlayers(); i++) {
            if (Objects.equals(server.getLobby().getPlayers().get(i).getUsername(), player.getUsername())) {
                players.get(i).setCodex(player.getCodex());
                players.get(i).setHand(player.getHand());
                players.get(i).setScore(player.getScore());
                players.get(i).setTurnToken(player.getTurnToken());
                players.get(i).setStartTurnToken(player.getTurnStartToken());
            }
        }
    }

    public void updatePlayerRequest() {
        try {
            Board board = (Board) in.readObject();
            server.getGameController().giveCardsToPlayers(board);
            server.getGameController().giveTerrainToPlayers(board);
            sendObject(player);
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    private void loadGame() {
        server.setGameController(new GameController());
        server.getGameController().loadGame(fileName);
    }

    public void close() {
        disconnection = true;
        server.getClientList().remove(this);
        if (server.getLobby().getPlayers().contains(player))
            removePlayerFromLobby();
        System.out.println("client disconnected");
    }

    public Socket getSocket() {
        return this.clientSocket;
    }
}