package server.model.board;

import utils.card.Card;

import java.util.ArrayList;
public class Board {

    protected ArrayList<Card> tablePlayer;
    public Board() {
        tablePlayer = new ArrayList<>();
    }
    public Card searchCardWithPosition(String position){
        return tablePlayer.stream()
                .filter(card -> card.getPosition().equals(position))
                .findFirst()
                .orElse(null);
    }
    public void addCardTable(Card card){
        tablePlayer.add(card);
    }
    public ArrayList<Card> getTable() {
        return  this.tablePlayer;
    }
    public void setTable(ArrayList<Card> table) {
        this.tablePlayer = table;
    }

}
