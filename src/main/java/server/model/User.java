package server.model;

import org.jetbrains.annotations.NotNull;

import server.model.utils.board.Board;
import server.model.utils.card.Card;
import server.model.utils.card.GameCard;
import server.model.utils.card.ObjectiveCard;
import server.model.utils.card.TerrainCard;

import java.util.ArrayList;
import java.util.List;

/**
 * User class, in a game there will multiple users
 */
public class User {
    private String username;
    private int score;
    private ObjectiveCard secretObjectiveCard;
    private ArrayList<GameCard> hand;
    private ObjectiveCard objectiveCard;
    private List<ObjectiveCard> secretObjective;
    private TerrainCard terrainCard;
    private boolean isInGame;
    private Board board;
    private Game game;
    private CodexNaturalis codex;

    /**
     * Constructor for the User class.
     *
     * @param username The username of the user.
     */
    public User(String username) {
        this.username = username;
        this.score = 0;
        this.isInGame = false;
        this.hand = new ArrayList<>();
        this.codex = new CodexNaturalis(this);
    }

    /**
     * Removes a game card from the player's hand based on its index.
     *
     * @param index The index of the card to remove from the hand.
     */
    public void removeCardFromHand(int index) {
        this.hand.remove(index);
    }

    /**
     * Adds a game card to the player's hand.
     *
     * @param card The game card to add to the hand.
     */
    public void addCardToHand(GameCard card) {
        this.hand.add(card);
    }

    /**
     * Draws a card from the deck and adds it to the player's hand.
     *
     * @param deck The deck from which to draw the card.
     */
    public void drawCard(@NotNull List<GameCard> deck) {
        this.hand.add(deck.getFirst());
    }

    /**
     * Adds a game card to the player's hand.
     *
     * @param card The game card to add to the hand.
     */
    public void drawCard(GameCard card) {
        this.hand.add(card);
    }

    private void firstDrawResource(@NotNull ArrayList<GameCard> resourceDeck) {
        this.hand.add(resourceDeck.getFirst());
        resourceDeck.removeFirst();
        this.hand.add(resourceDeck.getFirst());
        resourceDeck.removeFirst();

    }

    public void firstDraw(@NotNull ArrayList<GameCard> resourceDeck, @NotNull ArrayList<GameCard> goldDeck) {
        firstDrawResource(resourceDeck);
        this.hand.add(goldDeck.getFirst());
        goldDeck.removeFirst();
    }


    /**
     * Places a game card at the specified position on the table.
     *
     * @param card     The game card to place.
     * @param position The position to place the card.
     */
    public void placeCard(@NotNull GameCard card, String position) {
        card.setPosition(position);
        this.codex.addCardTable(card);
    }

    /**
     * Places a card from the hand at the specified position on the table.
     *
     * @param index    The index of the card in the hand to place.
     * @param position The position to place the card.
     */
    public void placeCard(int index, String position) { // test needed
        GameCard card = this.hand.get(index);
        removeCardFromHand(index);
        updateCorners(position, card);
        placeCard(card, position);
        if (card.getMission() != null) this.score += card.getMission().getPoints();
    }

    /**
     * Selects a secret objective card from the provided list based on the given index.
     *
     * @param secretObjectiveCards The list of secret objective cards to choose from.
     * @param indexCardChosen      The index of the card to select.
     */
    public void selectSecretObjectiveCard(@NotNull ArrayList<ObjectiveCard> secretObjectiveCards, int indexCardChosen) {
        this.secretObjectiveCard = secretObjectiveCards.get(indexCardChosen);
    }

    /**
     * Sets up the starting table by placing the terrain card in the grid's origin.
     */
    public void startingTable() {
        placeCard(this.terrainCard, "#0|0");
    }

    /**
     * Updates the corners of adjacent cards based on the given position and placing card.
     *
     * @param position    The position of the placing card.
     * @param placingCard The card being placed.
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
            corners[3].setBRCorner(placingCard.getId());

    }

    /**
     * Creates a CodexNaturalis object based on the current state.
     * Associates the game board with the codex.
     *
     * @return The newly created CodexNaturalis object.
     */
    public CodexNaturalis createCodex() {
        this.board = this.game.getBoard();
        return this.codex = new CodexNaturalis(this);
    }

    public void drawSecretObjective(@NotNull ArrayList<ObjectiveCard> objectiveDeck) {
        ArrayList<ObjectiveCard> secretObjectives = new ArrayList<>(2);
        secretObjectives.add(objectiveDeck.getFirst());
        objectiveDeck.removeFirst();
        secretObjectives.add(objectiveDeck.getFirst());
        objectiveDeck.removeFirst();
        this.secretObjective = secretObjectives;
    }

    /**
     * Sets the current game and updates the in-game status to true.
     *
     * @param game The new game to set.
     */
    public void setGame(Game game) {
        this.game = game;
        this.isInGame = true;
    }

    /**
     * Retrieves the current game.
     *
     * @return The current game.
     */
    public Game getGame() {
        return this.game;
    }

    /**
     * Retrieves the in-game status.
     *
     * @return {@code true} if the player is in a game, {@code false} otherwise.
     */
    public boolean getInGame() {
        return this.isInGame;
    }

    /**
     * Sets the in-game status.
     *
     * @param state The new in-game status.
     */
    public void setInGame(boolean state) {
        this.isInGame = state;
    }

    /**
     * Sets the game board.
     *
     * @param board The new game board.
     */
    public void setBoard(Board board) {
        this.board = board;
    }

    /**
     * Retrieves the username.
     *
     * @return The username.
     */
    public String getUsername() {
        return this.username;
    }

    /**
     * Sets the username.
     *
     * @param username The new username.
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Retrieves the player's score, including objective points.
     *
     * @return The player's score.
     */
    public int getScore() {
        return this.score + codex.getObjectivePoints();
    }

    /**
     * Sets the player's score.
     *
     * @param newScore The new score.
     */
    public void setScore(int newScore) {
        this.score = newScore;
    }

    /**
     * Retrieves the player's hand of game cards.
     *
     * @return The player's hand.
     */
    public ArrayList<GameCard> getHand() {
        return this.hand;
    }

    /**
     * Sets the player's hand of game cards.
     *
     * @param hand The new hand of game cards.
     */
    public void setHand(ArrayList<GameCard> hand) {
        this.hand = hand;
    }

    /**
     * Retrieves the player's objective card.
     *
     * @return The player's objective card.
     */
    public Card getObjectiveCard() {
        return this.objectiveCard;
    }

    /**
     * Sets the player's objective card.
     *
     * @param newObjectiveCard The new objective card.
     */
    public void setObjectiveCard(ObjectiveCard newObjectiveCard) {
        this.objectiveCard = newObjectiveCard;
    }

    /**
     * Sets the player's terrain card.
     *
     * @param terrainCard The new terrain card.
     */
    public void setTerrainCard(TerrainCard terrainCard) {
        this.terrainCard = terrainCard;
    }

    /**
     * Retrieves the player's terrain card.
     *
     * @return The player's terrain card.
     */
    public TerrainCard getTerrainCard() {
        return this.terrainCard;
    }

    /**
     * Retrieves the secret objective card.
     *
     * @return The secret objective card.
     */
    public ObjectiveCard getSecretObjectiveCard() {
        return this.secretObjectiveCard;
    }
}