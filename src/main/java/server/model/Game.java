package server.model;

import org.jetbrains.annotations.NotNull;
import server.model.utils.board.Board;
import server.model.utils.board.B2P;
import server.model.utils.board.B3P;
import server.model.utils.board.B4P;
import server.model.utils.card.Card;

import java.util.ArrayList;
import java.util.Random;

/*
  It's the actual game with the rules
   */
public class Game {
    // WIP
    protected ArrayList<Card> goldDeck;
    protected ArrayList<Card> flippedGolds;
    private int numPlayers;
    private ArrayList<User> players;
    private ArrayList<User> playersOrder;
    private int gameID;
    private boolean isEnded;
    protected ArrayList<Card> resourceDeck;
    protected ArrayList<Card> flippedResources;
    private Board board;

    public Game(int playersNum, @NotNull User host, int gameID) {
        this.isEnded = false;
        this.numPlayers = playersNum;
        this.gameID = gameID;

        this.playersOrder = new ArrayList<>(playersNum);

        host.setGame(this);
        this.players = new ArrayList<>(playersNum);
        this.players.add(host);

        switch (playersNum) {
            case 2:
                this.board = new B2P();
                break;
            case 3:
                this.board = new B3P();
                break;
            case 4:
                this.board = new B4P();
                break;
        }

    }

    /*
      Method that makes random the order of the players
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
        playersOrder = order;
        return order;
    }

    public Board getBoard() {
        return this.board;
    }
}
