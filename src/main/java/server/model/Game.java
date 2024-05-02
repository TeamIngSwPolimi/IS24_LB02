package server.model;

import com.google.gson.Gson;
import org.jetbrains.annotations.NotNull;
import server.model.utils.Board;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Random;

/**
 * Represents the actual game with its rules and state.
 */
@SuppressWarnings("SpellCheckingInspection")

public class Game implements Serializable {
    private boolean isEnding;
    private Board board;
    private Lobby lobby;

    public Game(Lobby lobby) {
        this.isEnding = false;
        this.lobby = lobby;
        this.board = new Board();
        for (User player : this.lobby.getPlayers())
            player.getCodex().setBoard(this.board);
    }

    /**
     * Deserializes a JSON string to a Game object.
     *
     * @param json The JSON string to deserialize.
     * @return The deserialized Game object.
     */
    public static Game deserialize(String json) { // needs GameController save/load testing
        Gson gson = new Gson();
        return gson.fromJson(json, Game.class);
    }

    /**
     * Retrieves the field (CodexNaturalis) for a specific player.
     *
     * @param player The player for whom to retrieve the field.
     * @return The field of the specified player.
     */
    public CodexNaturalis getPlayerCodex(User player) {
        return this.lobby.getPlayers().stream().filter(p -> p.equals(player)).findFirst().map(User::getCodex).orElseThrow(() -> new RuntimeException("Player field not found for the specified player"));
    }

    /**
     * Randomizes the order of players.
     *
     * @return The randomized list of players.
     */
    public ArrayList<User> randomPlayers() {
        ArrayList<User> order = new ArrayList<>(this.lobby.getNumOfPlayers());
        Random rdn = new Random();
        boolean[] checkedPlayers;
        checkedPlayers = new boolean[]{false, false, false, false};
        int position;

        for (int i = 0; i < this.lobby.getNumOfPlayers(); i++) {
            do {
                position = rdn.nextInt(this.lobby.getNumOfPlayers());
            } while (checkedPlayers[position]);
            checkedPlayers[position] = true;
            order.add(i, this.lobby.getPlayers().get(position));
        }
        return order;
    }

    /**
     * Serializes the game object to JSON.
     *
     * @return The JSON representation of the game.
     */
    public String serialize() { // needs GameController save/load testing
        Gson gson = new Gson();
        return gson.toJson(this);
    }

    /**
     * Retrieves the game board.
     *
     * @return The game board.
     */
    public Board getBoard() {
        return this.board;
    }

    /**
     * Sets the game board.
     *
     * @param board The new game board.
     */
    public void setBoard(Board board) {
        this.board = board;
    }

    public Lobby getLobby() {
        return this.lobby;
    }

    public void setLobby(Lobby lobby) {
        this.lobby = lobby;
    }

    /**
     * Retrieves the list of players.
     *
     * @return The list of players.
     */
    public ArrayList<User> getPlayers() {
        return this.lobby.getPlayers();
    }

    /**
     * Checks if the game is ending.
     *
     * @return True if the game is ending, otherwise false.
     */
    public boolean isEnding() {
        return this.isEnding;
    }

    /**
     * Sets the ending state of the game.
     *
     * @param isEnding The new ending state.
     */
    public void setIsEnding(boolean isEnding) {
        this.isEnding = isEnding;
    }
}
