package it.polimi.ingsw.server.model;

import com.google.gson.Gson;
import it.polimi.ingsw.server.exceptions.EmptyLobbyException;
import it.polimi.ingsw.server.exceptions.NegativeOrNullSizeLobbyException;
import it.polimi.ingsw.server.exceptions.TooManyPlayerException;
import it.polimi.ingsw.server.exceptions.TooSpaciousLobbyException;

import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Objects;
import java.util.stream.Collectors;

public class Lobby implements Serializable {
    private ArrayList<User> players;
    private User master;
    private int lobbySize;
    private int isPreGameEnded;

    /**
     * Constructs a lobby object with default settings.
     * Initializes an empty list of players and sets the lobby size to 1.
     */
    public Lobby() {
        this.players = new ArrayList<>();
        this.isPreGameEnded = 0;
        this.lobbySize = 1;
    }

    /**
     * Constructs a lobby object with specified parameters.
     *
     * @param players   The list of players in the lobby.
     * @param master    The master user who created the lobby.
     * @param lobbySize The size of the lobby.
     */
    public Lobby(ArrayList<User> players, User master, int lobbySize) {
        this.players = players;
        this.isPreGameEnded = 0;
        this.master = master;
        this.lobbySize = lobbySize;
    }

    /**
     * add player to the lobby
     *
     * @param player is the username of the player
     */
    public void addPlayerToLobby(User player) throws TooManyPlayerException {
        if (players.size() < this.lobbySize) {
            if (players.isEmpty())
                this.master = player;
            players.add(player);
        } else
            throw new TooManyPlayerException("Too many players: numPlayers=" + (players.size() + 1) + ", lobbySize=" + this.lobbySize);
    }

    /**
     * remove player from lobby
     *
     * @param player is the username of the player
     */
    public void removePlayerFromLobby(User player) throws EmptyLobbyException {
        if (!players.isEmpty()) {
            players.remove(player);
        } else {
            throw new EmptyLobbyException("Empty lobby");
        }
    }

    /**
     * Removes all players from the lobby.
     */
    public void removeAllPlayers() {
        this.players = new ArrayList<>();
    }

    /*
    public static Lobby deserialize(String filePath) throws IOException {
        Gson gson = new Gson();
        try (FileReader reader = new FileReader(filePath)) {
            return gson.fromJson(reader, Lobby.class);
        }
    }
  // old version
     */

    /**
     * Deserializes a lobby object from a JSON file.
     *
     * @param filePath The path to the JSON file containing lobby data.
     * @return The deserialized Lobby object.
     * @throws IOException If an I/O error occurs.
     */
    public static Lobby deserialize(String filePath) throws IOException {
        Gson gson = new Gson();
        try (InputStreamReader inputStreamReader = new InputStreamReader(Objects.requireNonNull(ClassLoader.getSystemResourceAsStream(filePath)))) {
            return gson.fromJson(inputStreamReader, Lobby.class);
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
     */
    public void setLobbySize(int lobbySize) throws Exception {
        if (lobbySize <= 0 || lobbySize > 4)
            throw lobbySize <= 0
                    ? new NegativeOrNullSizeLobbyException("Invalid lobby size: " + lobbySize + " players")
                    : new TooSpaciousLobbyException("Too spacious lobby: " + lobbySize + " players");
        this.lobbySize = lobbySize;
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

    /**
     * Sets the list of players in the lobby.
     *
     * @param players The list of players to be set.
     */
    public void setPlayers(ArrayList<User> players) {
        this.players = players;
    }

    /**
     * Retrieves the usernames of all players in the lobby.
     *
     * @return An ArrayList containing the usernames of all players.
     */
    public ArrayList<String> getPlayersUsernames() {
        return players.stream()
                .map(User::getUsername)
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public boolean isPreGameEnded() {
        return this.isPreGameEnded == this.players.size();
    }

    public void preGameEnded() {
        this.isPreGameEnded++;
    }
}
