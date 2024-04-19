package server.model;

import org.jetbrains.annotations.NotNull;

import server.model.board.Board;
import utils.card.Card;

import java.util.ArrayList;
import java.util.List;

public class User {
    private String username;
    private int score;
    private ArrayList<Card> hand;
    private List<Card> table;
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
        deck.removeFirst();
    }
    /*
   Draw from one of the two showed cards
    */
    public void drawCard(Card card) {
        this.hand.add(card);
    }
    public void placeCard(int index, int position){
        Card card = this.hand.get(index);
        removeCardFromHand(index);
        card.setPosition(position);
        // Aggiornamento Board Virtuale DA IMPLEMENTARE
    }
/*
First user draw
 */
   public void firstDraw(@NotNull ArrayList<Card> deck) {
       for (int cardPosition = 0; cardPosition < 3; cardPosition++) {
           this.hand.add(deck.getFirst());
           deck.removeFirst();
       }
this.hand.add(deck.getFirst());
       deck.removeFirst();
   }
   public CodexNaturalis createCodex() {
      // this.board = this.game.getBoard();
       return this.codex = new CodexNaturalis(this);
   }
    public void setGame(Game game){
        this.game = game;
        this.isInGame = true;
    }
    public Game getGame(){
        return this.game;
    }
    public boolean getInGame() {
        return this.isInGame;
    }
    public void setInGame(boolean state) {
        this.isInGame=state;
    }
    public void setBoard(Board board) {this.board=board;}
    public String getUsername() {
        return  this.username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public int getScore() {
        return  this.score;
    }
    public void setScore(int newScore) {
        this.score = newScore;
    }
    public ArrayList<Card> getHand() {
        return  this.hand;
    }
    public void setHand(ArrayList<Card> hand) {
        this.hand = hand;
    }
    public List<Card> getTable() {
        return  this.table;
    }
    public void setTable(List<Card> table) {
        this.table = table;
    }
    public Card getObjectiveCard() { return  this.objectiveCard; }
    public void setObjectiveCard(Card newObjectiveCard) { this.objectiveCard = newObjectiveCard; }
}


