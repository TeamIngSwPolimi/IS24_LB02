package server.model;

import org.jetbrains.annotations.NotNull;
import server.model.utils.board.Board;
import server.model.utils.board.B2P;
import server.model.utils.board.B3P;
import server.model.utils.board.B4P;
import server.model.utils.card.ObjectiveCard;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * It's the actual game with the rules
 */
public class Game {
    private int numPlayers;
    private ArrayList<User> players;
    private ArrayList<User> playersOrder;
    private int gameID;
    private boolean isEnded;
    private boolean isEnding;

    private Board board;

    public Game(int playersNum, List<User> players, @NotNull User host, int gameID) {
        this.isEnded = false;
        this.isEnding = false;
        this.numPlayers = playersNum;
        this.gameID = gameID;

        this.playersOrder = new ArrayList<>(playersNum);

        host.setGame(this);
        this.players = new ArrayList<>(playersNum);
        this.players.add(host);

        switch (playersNum) {
            case 2:
                this.board = new B2P(players);
                break;
            case 3:
                this.board = new B3P(players);
                break;
            case 4:
                this.board = new B4P(players);
                break;
        }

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
        playersOrder = order;
        return order;
    }

    public boolean isEnded() {
        return this.isEnded;
    }

    public Board getBoard() {
        return this.board;
    }

    public ArrayList<User> getPlayers() {
        return this.players;
    }


    public CodexNaturalis getPlayerField(int playerIndex) {
        return this.players.get(playerIndex).getField();
    }

    public CodexNaturalis getPlayerField(User player) {
        return this.players.stream()
                .filter(p -> p.equals(player))
                .findFirst()
                .map(User::getField)
                .orElseThrow(() -> new RuntimeException("Player field not found for the specified player"));
    }

    public int getGameID() {
        return this.gameID;
    }


    public void setIsEnding(boolean isEnding) {
        this.isEnding = isEnding;
    }

    public boolean isEnding() {
        return this.isEnding;
    }
}
