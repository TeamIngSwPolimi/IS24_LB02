package it.polimi.ingsw.server.model;

import com.google.gson.Gson;
import it.polimi.ingsw.server.exceptions.EmptyLobbyException;
import it.polimi.ingsw.server.exceptions.NegativeOrNullSizeLobbyException;
import it.polimi.ingsw.server.exceptions.TooManyPlayerException;
import it.polimi.ingsw.server.exceptions.TooSpaciousLobbyException;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import it.polimi.ingsw.server.model.utils.card.ObjectiveCard;

import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Objects;
import java.util.stream.Collectors;

public class Lobby implements Serializable {
    private ArrayList<User> players;
    private ArrayList<User> ranking;
    private int master;
    private int lobbySize;
    private int isPreGameEnded;
    private boolean isWaiting;
    private boolean isInGame;

    /**
     * Constructs a lobby object with default settings.
     * Initializes an empty list of players and sets the lobby size to 1.
     */
    public Lobby() {
        this.players = new ArrayList<>();
        this.ranking = new ArrayList<>();
        this.isPreGameEnded = 0;
        this.lobbySize = 2;
        this.isWaiting = false;
        this.isInGame = false;
    }

    /**
     * Constructs a lobby object with specified parameters.
     *
     * @param players   The list of players in the lobby.
     * @param master    The master user who created the lobby.
     * @param lobbySize The size of the lobby.
     */
    public Lobby(ArrayList<User> players, int master, int lobbySize) {
        this.players = players;
        this.ranking = new ArrayList<>();
        this.isPreGameEnded = 0;
        this.master = master;
        this.lobbySize = lobbySize;
        this.isWaiting = false;
        this.isInGame = false;
    }

    /**
     * add player to the lobby
     *
     * @param player is the username of the player
     */
    public void addPlayerToLobby(User player) throws TooManyPlayerException {
        if (players.size() < this.lobbySize) {
            if (players.isEmpty())
                this.master = 0;
            players.add(player);
        } else
            throw new TooManyPlayerException("Too many players: numPlayers=" + (players.size() + 1) + ", lobbySize=" + this.lobbySize);
    }

    /**
     * remove player from lobby
     *
     * @param player is the username of the player
     */
    public void removePlayerFromLobby(User player) {
        if (!players.isEmpty())
            players.remove(player);
        else System.err.println("Invalid lobby size");
    }

    /**
     * Removes all players from the lobby.
     */
    public void removeAllPlayers() {
        this.players = new ArrayList<>();
    }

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
        return this.players.get(this.master);
    }

    /**
     * set the lobby master
     */
    public void setMaster(int master) {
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

    public void setPlayer(User player, int index) {
        this.players.set(index, player);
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
    /**
     * Checks if the pre-game phase has ended for all players.
     *
     * @return true if the pre-game phase has ended for all players, false otherwise
     */
    public boolean isPreGameEnded() {
        return this.isPreGameEnded == this.players.size();
    }
    /**
     * Signals that the pre-game phase has ended for a player.
     */
    public void preGameEnded() {
        this.isPreGameEnded++;
    }
    /**
     * Resets the counter for tracking pre-game phase completion.
     */
    public void resetPreGameEnded() {
        this.isPreGameEnded = 0;
    }
    /**
     * Retrieves the hands of all players.
     *
     * @return an ArrayList containing the hands of all players
     */
    public ArrayList<ArrayList<GameCard>> getAllHands() {
        ArrayList<ArrayList<GameCard>> hands = new ArrayList<>();
        for (User player : this.players) {
            hands.add(player.getHand());
        }
        return hands;
    }
    /**
     * Retrieves the resources of all players.
     *
     * @return an ArrayList containing the resources of all players
     */
    public ArrayList<int[]> getAllResources() {
        ArrayList<int[]> resources = new ArrayList<>();
        for (User player : this.players) {
            resources.add(player.getCodex().getResources());
        }
        return resources;
    }
    /**
     * Retrieves the secret objectives of all players.
     *
     * @return an ArrayList containing the secret objectives of all players
     */
    public ArrayList<ObjectiveCard> getAllSecretsBack() {
        ArrayList<ObjectiveCard> allSecretsBack = new ArrayList<>();
        for (User player : this.players) {
            allSecretsBack.add(player.getCodex().getSecretObjective());
        }
        return allSecretsBack;
    }
    /**
     * Checks if the game is currently in a waiting state.
     *
     * @return true if the game is waiting, false otherwise
     */
    public boolean isWaiting() {
        return this.isWaiting;
    }
    /**
     * Sets the waiting state of the game.
     *
     * @param waiting true to set the game as waiting, false otherwise
     */
    public void setWaiting(boolean waiting) {
        this.isWaiting = waiting;
    }
    /**
     * Checks if the game is currently in progress.
     *
     * @return true if the game is in progress, false otherwise
     */
    public boolean isInGame() {
        return this.isInGame;
    }
    /**
     * Sets the in-game status of the game.
     *
     * @param isInGame true to set the game as in progress, false otherwise
     */
    public void setIsInGame(boolean isInGame) {
        this.isInGame = isInGame;
    }
    /**
     * Retrieves the ranking of players.
     *
     * @return an ArrayList containing the ranking of players
     */
    public ArrayList<User> getRanking() {
        return this.ranking;
    }

    /**
     * Sets the ranking of players.
     *
     * @param ranking an ArrayList containing the ranking of players
     */
    public void setRanking(ArrayList<User> ranking) {
        this.ranking = ranking;
    }
}
