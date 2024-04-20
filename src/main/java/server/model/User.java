package server.model;

import org.jetbrains.annotations.NotNull;

import server.model.utils.board.Board;
import server.model.utils.card.Card;
import server.model.utils.card.GameCard;
import server.model.utils.card.GoldCard;
import server.model.utils.card.TerrainCard;

import java.util.ArrayList;
import java.util.List;

/*
User class, in a game there will multiple users
 */
public class User {
    private String username;
    private int score;
    private Card secretObjectiveCard;
    private ArrayList<GameCard> hand;
    private Card objectiveCard;
    private TerrainCard terrainCard;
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

    public void addCardToHand(GameCard card) {
        this.hand.add(card);
    }

    /*
    Draw from a deck
    */
    public void drawCard(@NotNull List<GameCard> deck) {
        this.hand.add(deck.getFirst());
    }

    /*
    Draw from one of the two showed cards
    */
    public void drawCard(GameCard card) {
        this.hand.add(card);
    }

    /*
    First user draw
    */
    public void firstDraw(@NotNull ArrayList<GameCard> deck) {
        for (int cardHandPosition = 0; cardHandPosition < 3; cardHandPosition++)
            this.hand.add(deck.getFirst());

    }

    /*
    places a card inside the board
    */
    public void placeCard(@NotNull GameCard card, String position) {
        card.setPosition(position);
        this.codex.addCardTable(card);
    }

    /*
    places a card from the hand inside the board
    */
    public void placeCard(int index, String position) {
        GameCard card = this.hand.get(index);
        removeCardFromHand(index);
        updateCorners(position, card);
        placeCard(card, position);
        if (card instanceof GoldCard)
            this.score += ((GoldCard) card).getMission().getPoints();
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
        placeCard(this.terrainCard, "#0|0");
    }

    /*
    updates the corners where the card is being placed with its ID so that they
    do not count as a resource in case they had one
     */
    public void updateCorners(String position, GameCard placingCard) { // ---------- test needed
        GameCard[] corners = {
                codex.searchCardWithPosition(GameCard.updatePosition(position, -1, 1)),
                codex.searchCardWithPosition(GameCard.updatePosition(position, 1, 1)),
                codex.searchCardWithPosition(GameCard.updatePosition(position, -1, -1)),
                codex.searchCardWithPosition(GameCard.updatePosition(position, 1, -1))
        };
        if (corners[0] != null)
            corners[0].setTLCorner(placingCard.getId());

        if (corners[1] != null)
            corners[1].setTRCorner(placingCard.getId());

        if (corners[2] != null)
            corners[2].setBLCorner(placingCard.getId());

        if (corners[3] != null)
            corners[3].setBLCorner(placingCard.getId());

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
        return this.score + codex.getObjectivePoints();
    }

    public void setScore(int newScore) {
        this.score = newScore;
    }

    public ArrayList<GameCard> getHand() {
        return this.hand;
    }

    public void setHand(ArrayList<GameCard> hand) {
        this.hand = hand;
    }

    public Card getObjectiveCard() {
        return this.objectiveCard;
    }

    public void setObjectiveCard(Card newObjectiveCard) {
        this.objectiveCard = newObjectiveCard;
    }

    public void setTerrainCard(TerrainCard terrainCard) {
        this.terrainCard = terrainCard;
    }

    public TerrainCard getTerrainCard() {
        return this.terrainCard;
    }
}