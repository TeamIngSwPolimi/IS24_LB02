package it.polimi.ingsw.server.model;

import com.google.gson.Gson;
import it.polimi.ingsw.server.exceptions.EmptyLobbyException;
import it.polimi.ingsw.server.exceptions.NegativeOrNullSizeLobbyException;
import it.polimi.ingsw.server.exceptions.TooManyPlayerException;
import it.polimi.ingsw.server.exceptions.TooSpaciousLobbyException;

import java.io.FileReader;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;

public class Lobby implements Serializable {
    private ArrayList<User> players;
    private User master;
    private int lobbySize;

    public Lobby() {
        players = new ArrayList<>();
    }

    public Lobby(ArrayList<User> players, User master, int lobbySize) {
        this.players = players;
        this.master = master;
        this.lobbySize = lobbySize;
    }

    /**
     * add player to the lobby
     *
     * @param player is the username of the player
     * @throws TooManyPlayerException
     */
    public void addPlayerToLobby(User player) throws TooManyPlayerException {
        if (players.size() < this.lobbySize) {
            if (players.isEmpty()) {
                this.master = player;
            }
            players.add(player);
        } else {
            throw new TooManyPlayerException(STR."Too many players: numPLayers=\{players.size()+1}, lobbySize=\{this.lobbySize}");
        }
    }

    /**
     * remove player from lobby
     *
     * @param player is the username of the player
     * @throws EmptyLobbyException
     */
    public void removePlayerFromLobby(User player) throws EmptyLobbyException {
        if (!players.isEmpty()) {
            players.remove(player);
        } else {
            throw new EmptyLobbyException("Empty lobby");
        }
    }

    public static Lobby deserialize(String filePath) throws IOException {
        Gson gson = new Gson();
        try (FileReader reader = new FileReader(filePath)) {
            return gson.fromJson(reader, Lobby.class);
        }
    }

    /**
     * return the lobby size limit set by the master
     */
    public int getLobbySize() {
        return this.lobbySize;
    }

    /**
     * set the lobby size
     *
     * @param lobbySize is the lobby size set by the master
     * @throws TooSpaciousLobbyException
     * @throws NegativeOrNullSizeLobbyException
     */
    public void setLobbySize(int lobbySize) throws TooSpaciousLobbyException, NegativeOrNullSizeLobbyException {
        if (lobbySize <= 4) {
            if (lobbySize > 0) {
                this.lobbySize = lobbySize;
            } else {
                throw new NegativeOrNullSizeLobbyException(STR."Invalid lobby size: \{lobbySize} players");
            }
        } else {
            throw new TooSpaciousLobbyException(STR."Too spacious lobby: \{lobbySize} players");
        }
    }

    /**
     * return the lobby master
     */
    public User getMaster() {
        return this.master;
    }

    /**
     * set the lobby master
     */
    public void setMaster(User master) {
        this.master = master;
    }

    /**
     * return the number of players that have joined the lobby
     */
    public int getNumOfPlayers() {
        return players.size();
    }

    /**
     * return the players list of the lobby
     */
    public ArrayList<User> getPlayers() {
        return this.players;
    }

    public void setPlayers(ArrayList<User> players) {
        this.players = players;
    }
}
