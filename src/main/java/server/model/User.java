package server.model;

import org.jetbrains.annotations.NotNull;

import server.model.utils.board.Board;
import server.model.utils.card.Card;

import java.util.ArrayList;
import java.util.List;

/*
User class, in a game there will multiple users
 */
public class User {
    private String username;
    private int score;
    private Card secretObjectiveCard;
    private ArrayList<Card> hand;
    private Card objectiveCard;
    private boolean isInGame;
    private Board board;
    private Game game;
    private CodexNaturalis codex;

    public User(String username) {
        this.username = username;
        this.score = 0;
        this.isInGame = false;
        this.hand = new ArrayList<>();
        this.codex = new CodexNaturalis(this);
    }

    public void removeCardFromHand(int index) {
        this.hand.remove(index);
    }

    public void addCardToHand(Card card) {
        this.hand.add(card);
    }

    /*
    Draw from a deck
    */
    public void drawCard(@NotNull List<Card> deck) {
        this.hand.add(deck.getFirst());
    }

    /*
    Draw from one of the two showed cards
    */
    public void drawCard(Card card) {
        this.hand.add(card);
    }

    /*
    First user draw
    */
    public void firstDraw(@NotNull ArrayList<Card> deck) {
        for (int cardHandPosition = 0; cardHandPosition < 3; cardHandPosition++)
            this.hand.add(deck.getFirst());

    }

    /*
    places a card inside the board
    */
    public void placeCard(@NotNull Card card, String position) {
        card.setPosition(position);
        this.codex.addCardTable(card);
    }

    /*
    places a card from the hand inside the board
    */
    public void placeCard(int index, String position) {
        Card card = this.hand.get(index);
        removeCardFromHand(index);
        placeCard(card, position);
    }

    /*
    allows the user to select the secret objective wanted (from the pool of secret objectives given)
    with the chosen card index
    */
    public void selectSecretObjectiveCard(@NotNull ArrayList<Card> secretObjectiveCards, int indexCardChosen) {
        this.secretObjectiveCard = secretObjectiveCards.get(indexCardChosen);
    }

    /*
    after selecting your secret objective this method places it at the center of your board (position #0|0)
    */
    public void startingTable() {
        placeCard(this.secretObjectiveCard, "#0|0");
    }

    public CodexNaturalis createCodex() {
        this.board = this.game.getBoard();
        return this.codex = new CodexNaturalis(this);
    }

    public void setGame(Game game) {
        this.game = game;
        this.isInGame = true;
    }

    public Game getGame() {
        return this.game;
    }

    public boolean getInGame() {
        return this.isInGame;
    }

    public void setInGame(boolean state) {
        this.isInGame = state;
    }

    public void setBoard(Board board) {
        this.board = board;
    }

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getScore() {
        return this.score;
    }

    public void setScore(int newScore) {
        this.score = newScore;
    }

    public ArrayList<Card> getHand() {
        return this.hand;
    }

    public void setHand(ArrayList<Card> hand) {
        this.hand = hand;
    }

    public Card getObjectiveCard() {
        return this.objectiveCard;
    }

    public void setObjectiveCard(Card newObjectiveCard) {
        this.objectiveCard = newObjectiveCard;
    }
}


