package server.model.utils.board;

import server.model.utils.card.Card;

import java.util.ArrayList;
import java.util.List;

/*
the Board class is the mix of all 4 players' Gaming Field
 */
public class Board {
    private List<List<Card>> arena;

    public Board() {

    }

    public List<Card> getPlayerField(int playerIndex) {
        return this.arena.get(playerIndex);
    }
}
