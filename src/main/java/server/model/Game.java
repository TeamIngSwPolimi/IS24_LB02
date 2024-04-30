package server.model;

import com.google.gson.Gson;
import org.jetbrains.annotations.NotNull;
import server.model.utils.Board;

import java.util.ArrayList;
import java.util.Random;

/**
 * Represents the actual game with its rules and state.
 */@SuppressWarnings("SpellCheckingInspection")

public class Game {
    private final int numPlayers;
    private final ArrayList<User> players;
    private boolean isEnding;
    private Board board;

    /**
     * Constructor for the Game class.
     *
     * @param playersNum The number of players in the game.
     * @param players    The list of players.
     * @param host       The host of the game.
     */
    public Game(int playersNum, @NotNull ArrayList<User> players, @NotNull User host) {
        this.isEnding = false;
        this.numPlayers = playersNum;

        host.setGame(this);
        this.players = new ArrayList<>(playersNum);
        this.players.add(host);

        for (int i = 1; i < playersNum; i++) {
            User player = players.get(i - 1);
            player.setGame(this);
            this.players.add(player);
        }

        this.board = new Board();
        for (User player : players)
            player.getCodex().setBoard(this.board);
    }

    /**
     * Randomizes the order of players.
     *
     * @return The randomized list of players.
     */
    public ArrayList<User> randomPlayers() {
        ArrayList<User> order = new ArrayList<>(this.numPlayers);
        Random rdn = new Random();
        boolean[] checkedPlayers;
        checkedPlayers = new boolean[]{false, false, false, false};
        int position;

        for (int i = 0; i < this.numPlayers; i++) {
            do {
                position = rdn.nextInt(this.numPlayers);
            } while (checkedPlayers[position]);
            checkedPlayers[position] = true;
            order.add(i, this.players.get(position));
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

    /**
     * Retrieves the game board.
     *
     * @return The game board.
     */
    public Board getBoard() {
        return this.board;
    }

    /**
     * Retrieves the list of players.
     *
     * @return The list of players.
     */
    public ArrayList<User> getPlayers() {
        return this.players;
    }

    /**
     * Retrieves the field (CodexNaturalis) for a specific player.
     *
     * @param player The player for whom to retrieve the field.
     * @return The field of the specified player.
     */
    public CodexNaturalis getPlayerCodex(User player) {
        return this.players.stream()
                .filter(p -> p.equals(player))
                .findFirst()
                .map(User::getCodex)
                .orElseThrow(() -> new RuntimeException("Player field not found for the specified player"));
    }

    /**
     * Sets the game board.
     *
     * @param board The new game board.
     */
    public void setBoard(Board board) {
        this.board = board;
    }
}
