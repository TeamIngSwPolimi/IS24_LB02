package it.polimi.ingsw.server.model;

import com.google.gson.Gson;
import it.polimi.ingsw.server.exceptions.NegativeOrNullSizeLobbyException;
import it.polimi.ingsw.server.exceptions.TooManyPlayerException;
import it.polimi.ingsw.server.exceptions.TooSpaciousLobbyException;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import it.polimi.ingsw.server.model.utils.card.ObjectiveCard;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Serializable;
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

    public Lobby() {
        this.players = new ArrayList<>();
        this.ranking = new ArrayList<>();
        this.isPreGameEnded = 0;
        this.lobbySize = 2;
        this.isWaiting = false;
        this.isInGame = false;
    }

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
     * Converts a lobby object from a JSON file.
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

    public void addPlayerToLobby(User player) throws TooManyPlayerException {
        if (players.size() < this.lobbySize) {
            if (players.isEmpty())
                this.master = 0;
            players.add(player);
        } else
            throw new TooManyPlayerException("Too many players: numPlayers=" + (players.size() + 1) + ", lobbySize=" + this.lobbySize);
    }

    public void removePlayerFromLobby(User player) {
        if (!players.isEmpty())
            players.remove(player);
        else System.err.println("Invalid lobby size");
    }

    public void removeAllPlayers() {
        this.players = new ArrayList<>();
    }

    public int getLobbySize() {
        return this.lobbySize;
    }

    public void setLobbySize(int lobbySize) throws Exception {
        if (lobbySize <= 0 || lobbySize > 4)
            throw lobbySize <= 0
                    ? new NegativeOrNullSizeLobbyException("Invalid lobby size: " + lobbySize + " players")
                    : new TooSpaciousLobbyException("Too spacious lobby: " + lobbySize + " players");
        this.lobbySize = lobbySize;
    }

    public User getMaster() {
        return this.players.get(this.master);
    }

    public void setMaster(int master) {
        this.master = master;
    }

    public int getNumOfPlayers() {
        return players.size();
    }

    public ArrayList<User> getPlayers() {
        return this.players;
    }

    public void setPlayers(ArrayList<User> players) {
        this.players = players;
    }

    public void setPlayer(User player, int index) {
        this.players.set(index, player);
    }

    public ArrayList<String> getPlayersUsernames() {
        return players.stream()
                .map(User::getUsername)
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public boolean isPreGameEnded() {
        if(isInGame)
            return this.isPreGameEnded == this.players.size();
        else
            return false;
    }

    public void preGameEnded() {
        this.isPreGameEnded++;
    }

    public void resetPreGameEnded() {
        this.isPreGameEnded = 0;
    }

    public ArrayList<ArrayList<GameCard>> getAllHands() {
        ArrayList<ArrayList<GameCard>> hands = new ArrayList<>();
        for (User player : this.players) {
            hands.add(player.getHand());
        }
        return hands;
    }

    public ArrayList<int[]> getAllResources() {
        ArrayList<int[]> resources = new ArrayList<>();
        for (User player : this.players) {
            resources.add(player.getCodex().getResources());
        }
        return resources;
    }

    public ArrayList<ObjectiveCard> getAllSecretsBack() {
        ArrayList<ObjectiveCard> allSecretsBack = new ArrayList<>();
        for (User player : this.players) {
            allSecretsBack.add(player.getCodex().getSecretObjective());
        }
        return allSecretsBack;
    }

    public boolean isWaiting() {
        return this.isWaiting;
    }

    public void setWaiting(boolean waiting) {
        this.isWaiting = waiting;
    }

    public boolean isInGame() {
        return this.isInGame;
    }

    public void setIsInGame(boolean isInGame) {
        this.isInGame = isInGame;
    }

    public ArrayList<User> getRanking() {
        return this.ranking;
    }

    public void setRanking(ArrayList<User> ranking) {
        this.ranking = ranking;
    }

    public ArrayList<Integer> getAllScores() {
        ArrayList<Integer> allScores = new ArrayList<>();
        for (User player : this.players) {
            allScores.add(player.getScore());
        }
        return allScores;
    }
}
