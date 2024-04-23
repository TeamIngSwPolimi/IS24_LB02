package server.model;

import com.google.gson.Gson;
import org.jetbrains.annotations.NotNull;
import server.model.utils.Board;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * It's the actual game with the rules
 */
public class Game {
    private final int numPlayers;
    private final ArrayList<User> players;
    private boolean isEnding;

    private Board board;

    public Game(int playersNum, @NotNull List<User> players, @NotNull User host) {
        this.isEnding = false;
        this.numPlayers = playersNum;

        host.setGame(this);
        this.players = new ArrayList<>(playersNum);
        this.players.add(host);

        this.board = new Board();
        for (User player : players)
            player.getField().setBoard(this.board);
    }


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

    public String serialize() {
        Gson gson = new Gson();
        return gson.toJson(this);
    }

    public static Game deserialize(String json) {
        Gson gson = new Gson();
        return gson.fromJson(json, Game.class);
    }

    public Board getBoard() {
        return this.board;
    }

    public ArrayList<User> getPlayers() {
        return this.players;
    }

    public CodexNaturalis getPlayerField(User player) {
        return this.players.stream()
                .filter(p -> p.equals(player))
                .findFirst()
                .map(User::getField)
                .orElseThrow(() -> new RuntimeException("Player field not found for the specified player"));
    }

    public void setIsEnding(boolean isEnding) {
        this.isEnding = isEnding;
    }

    public boolean isEnding() {
        return this.isEnding;
    }

    public void setBoard(Board board) {
        this.board = board;
    }
}
