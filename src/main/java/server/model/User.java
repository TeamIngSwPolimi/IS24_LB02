package server.model;

import com.google.gson.Gson;
import org.jetbrains.annotations.NotNull;

import server.model.utils.card.GameCard;
import server.model.utils.card.ObjectiveCard;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.IntStream;

/**
 * User class representing a player in the game.
 */
public class User {
    private String username;
    private int score;
    private boolean isInGame;
    private final ArrayList<GameCard> hand;
    private final CodexNaturalis codex;
    private Game game;
    private boolean turnToken;
    private boolean turnStartToken;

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
        this.codex = new CodexNaturalis();
    }

    /**
     * Removes a card from the user's hand.
     *
     * @param card The card to be removed.
     */
    public void removeCardFromHand(GameCard card) {
        int index = IntStream.range(0, this.hand.size())
                .filter(i -> this.hand.get(i).getId().equals(card.getId()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException(STR."Card not found with the specified ID: \{card.getId()}"));
        this.hand.remove(index);
    }

    /**
     * Adds a card to the user's hand.
     *
     * @param card The card to be added.
     */

    public void addCardToHand(GameCard card) {
        this.hand.add(card);
    }

    /**
     * Draws a card from the given deck and adds it to the user's hand.
     *
     * @param deck The deck from which the card is drawn.
     */
    public void drawCard(@NotNull List<GameCard> deck) {
        this.hand.add(deck.getFirst());
    }

    /**
     * Draws a specific card and adds it to the user's hand.
     *
     * @param card The card to be added.
     */
    public void drawCard(GameCard card) {
        this.hand.add(card);
    }

    /**
     * Draws the initial set of cards from the resource and gold decks.
     *
     * @param resourceDeck The resource deck.
     * @param goldDeck     The gold deck.
     */
    public void firstDraw(@NotNull ArrayList<GameCard> resourceDeck, @NotNull ArrayList<GameCard> goldDeck) {
        firstDrawResource(resourceDeck);
        this.hand.add(goldDeck.getFirst());
        goldDeck.removeFirst();
    }

    private void firstDrawResource(@NotNull ArrayList<GameCard> resourceDeck) {
        this.hand.add(resourceDeck.getFirst());
        resourceDeck.removeFirst();
        this.hand.add(resourceDeck.getFirst());
        resourceDeck.removeFirst();

    }

    /**
     * Places a card on the board.
     *
     * @param card     The card to be placed.
     * @param position The position where the card is to be placed.
     */
    public void placeCard(GameCard card, String position) { // test needed
        removeCardFromHand(card);
        updateCorners(position, card);
        this.codex.placeCard(card, position);
        if (card.getMission() != null) this.score += card.getMission().getPoints();
    }

    /**
     * Selects a secret objective card.
     *
     * @param secretObjectiveCards The list of secret objective cards.
     * @param idCard               The ID of the card to be selected.
     */
    public void selectSecretObjectiveCard(@NotNull ArrayList<ObjectiveCard> secretObjectiveCards, String idCard) {
        this.codex.setSecretObjective(secretObjectiveCards.stream()
                .filter(card -> card.getId().equals(idCard))
                .findFirst()
                .orElse(null));
    }

    /**
     * Updates the corner information for the placing card.
     *
     * @param position    The position of the card.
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
     * Draws two secret objective cards.
     *
     * @param objectiveDeck The deck containing the objective cards.
     */
    public void drawSecretObjective(@NotNull ArrayList<ObjectiveCard> objectiveDeck) {
        ArrayList<ObjectiveCard> secretObjectives = new ArrayList<>(2);
        for (int secretObjectiveIndex = 0; secretObjectiveIndex < 2; secretObjectiveIndex++) {
            secretObjectives.add(objectiveDeck.getFirst());
            objectiveDeck.removeFirst();
        }
        this.codex.setSecretObjectives(secretObjectives);
    }

    /**
     * Checks the requirements of a specific card.
     *
     * @param card The card to check.
     */
    public void checkCardRequirements(@NotNull GameCard card) {
        card.setCanBePlaced(card.checkRequirements(this.codex.getRequirementResources()));
    }

    /**
     * Checks the requirements for all cards in the user's hand.
     */
    public void checkHandRequirements() {
        for (GameCard card : this.hand)
            checkCardRequirements(card);
    }

    /**
     * Serializes the User object to JSON format.
     *
     * @return The serialized User object as a JSON string.
     */
    public String serialize() {
        Gson gson = new Gson();
        return gson.toJson(this);
    }

    /**
     * Deserializes a JSON string to create a User object.
     *
     * @param json The JSON string to deserialize.
     * @return The deserialized User object.
     */
    public static User deserialize(String json) {
        Gson gson = new Gson();
        return gson.fromJson(json, User.class);
    }

    /**
     * Retrieves the codex (board) associated with the user.
     *
     * @return The user's codex.
     */
    public CodexNaturalis getField() {
        return this.codex;
    }


    /**
     * Retrieves the game associated with the user.
     *
     * @return The user's game.
     */
    public Game getGame() {
        return this.game;
    }

    /**
     * Sets the game for the user.
     *
     * @param game The new game.
     */
    public void setGame(Game game) {
        this.game = game;
        this.isInGame = true;
    }

    /**
     * Checks if the user is in a game.
     *
     * @return True if the user is in a game, otherwise false.
     */
    public boolean getInGame() {
        return this.isInGame;
    }

    /**
     * Sets the user's game status.
     *
     * @param state The new game status.
     */

    public void setInGame(boolean state) {
        this.isInGame = state;
    }

    /**
     * Retrieves the username of the user.
     *
     * @return The username.
     */
    public String getUsername() {
        return this.username;
    }

    /**
     * Sets the username for the user.
     *
     * @param username The new username.
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Retrieves the user's score.
     *
     * @return The user's score.
     */
    public int getScore() {
        return this.score;
    }

    /**
     * Sets the user's score.
     *
     * @param newScore The new score.
     */
    public void setScore(int newScore) {
        this.score = newScore;
    }

    /**
     * Retrieves the user's hand.
     *
     * @return The user's hand.
     */
    public ArrayList<GameCard> getHand() {
        return this.hand;
    }

    /**
     * Sets the turn token for the user.
     *
     * @param tokenValue The new turn token value.
     */
    public void setTurnToken(boolean tokenValue) {
        this.turnToken = tokenValue;
    }

    /**
     * Retrieves the turn token for the user.
     *
     * @return The turn token value.
     */
    public boolean getTurnToken() {
        return turnToken;
    }

    /**
     * Sets the start turn token for the user.
     *
     * @param tokenValue The new start turn token value.
     */
    public void setStartTurnToken(boolean tokenValue) {
        this.turnStartToken = tokenValue;
    }

    /**
     * Retrieves the turn start token for the user.
     *
     * @return The turn start token value.
     */
    public boolean getTurnStartToken() {
        return turnStartToken;
    }

    /**
     * Checks if the user is equal to another object.
     *
     * @param obj The object to compare with.
     * @return True if the objects are equal, otherwise false.
     */
    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        User user = (User) obj;
        return Objects.equals(this.username, user.getUsername());
    }

}