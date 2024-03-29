package server;


import javax.smartcardio.Card;
import java.util.List;

public class User {
    private String username;
    private int score;
    private Card[] hand;
    private List<Card> table;
    private Card ObjectiveCard;

    public User(String username, int score, Card[] hand, List<Card> table) {
        this.username = username;
        this.score = score;
        this.hand = hand;
        this.table = table;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int newScore) {
        this.score = newScore;
    }

    public Card[] getHand() {
        return hand;
    }

    public void setHand(Card[] hand) {
        this.hand = hand;
    }

    public List<Card> getTable() {
        return table;
    }

    public void setTable(List<Card> table) {
        this.table = table;
    }
    public Card getObjectiveCard() { return ObjectiveCard; }

    public void setObjectiveCard(Card ObjectiveCard) { this.ObjectiveCard = ObjectiveCard; }
}
