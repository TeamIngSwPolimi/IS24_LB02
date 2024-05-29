package it.polimi.ingsw.server.model;

import com.google.gson.Gson;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import org.jetbrains.annotations.NotNull;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.IntStream;

/**
 * User class representing a player in the game.
 */
public class User implements Serializable {
    int positionSpiedPlayerInLobby;
    private ArrayList<GameCard> hand;
    private CodexNaturalis codex;
    private String username;
    private int score;
    private Game game;
    private boolean turnToken;
    private boolean turnStartToken;
    private boolean isInGame;
    private boolean isMaster;
    private boolean isAbleToPlace;
    private User spiedPlayer;
    private boolean gameClosed;

    /**
     * Constructs a User object with default settings.
     * Initializes the user's score to 0, isInGame status to false, an empty hand, and a CodexNaturalis.
     */
    public User() {
        this.score = 0;
        this.isInGame = false;
        this.hand = new ArrayList<>();
        this.codex = new CodexNaturalis();
        this.isMaster = false;
        this.isAbleToPlace = true;
        spiedPlayer = this;
    }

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
        this.isMaster = false;
        this.isAbleToPlace = true;
        spiedPlayer = this;
    }

    /**
     * Deserializes a JSON string to create a User object.
     *
     * @param json The JSON string to deserialize.
     * @return The deserialized User object.
     */
    public static User deserialize(String json) { // needs GameController save/load testing
        Gson gson = new Gson();
        return gson.fromJson(json, User.class);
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
     * Checks the requirements for all cards in the user's hand.
     */
    public void checkHandRequirements() {
        for (GameCard card : this.hand)
            checkCardRequirements(card);
    }

    /**
     * Checks the requirements of a specific card.
     *
     * @param card The card to check.
     */
    public void checkCardRequirements(@NotNull GameCard card) {
        card.setPlaceable(card.checkRequirements(this.codex.getRequirementResources()));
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
     * Draws a card from the given deck and adds it to the user's hand.
     *
     * @param deck The deck from which the card is drawn.
     */
    public void drawCard(@NotNull List<GameCard> deck) {
        this.hand.add(deck.getFirst());
    }

    /**
     * Checks if the user is equal to another object.
     *
     * @param obj The object to compare with.
     * @return True if the objects are equal, otherwise false.
     */
    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass())
            return false;
        User user = (User) obj;
        return Objects.equals(this.username, user.getUsername());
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
     * Draws the initial set of cards from the resource and gold decks.
     *
     * @param resourceDeck The resource deck.
     * @param goldDeck     The gold deck.
     */
    public void firstDraw(@NotNull ArrayList<GameCard> resourceDeck, @NotNull ArrayList<GameCard> goldDeck) {
        this.hand.add(resourceDeck.getFirst());
        resourceDeck.removeFirst();
        this.hand.add(resourceDeck.getFirst());
        resourceDeck.removeFirst();
        this.hand.add(goldDeck.getFirst());
        goldDeck.removeFirst();
    }

    /**
     * Places a card on the board.
     *
     * @param card     The card to be placed.
     * @param position The position where the card is to be placed.
     */
    public void placeCard(GameCard card, String position) {
        this.codex.placeCard(card, position);
        this.codex.updateCorners(position, card);
        this.codex.resourcesUpdater();
        removeCardFromHand(card);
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
                .orElseThrow(() -> new RuntimeException("Card not found with the specified ID: " + card.getId()));
        this.hand.remove(index);
    }

    /**
     * Selects a secret objective card.
     *
     * @param position The position of the card to be selected.
     */
    public void selectSecretObjectiveCard(int position) {
        this.codex.setSecretObjective(position);
    }

    /**
     * Retrieves the codex (board) associated with the user.
     *
     * @return The user's codex.
     */
    public CodexNaturalis getCodex() {
        return this.codex;
    }

    /**
     * Sets the CodexNaturalis for the user.
     *
     * @param codex The CodexNaturalis to be set.
     */
    public void setCodex(CodexNaturalis codex) {
        this.codex = codex;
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
     * Retrieves the user's hand.
     *
     * @return The user's hand.
     */
    public ArrayList<GameCard> getHand() {
        return this.hand;
    }

    /**
     * Sets the hand of game cards for the user.
     *
     * @param hand An ArrayList containing game cards to be set as the user's hand.
     */
    public void setHand(ArrayList<GameCard> hand) {
        this.hand = hand;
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
     * Retrieves the master status of the user.
     *
     * @return True if the user is the master, false otherwise.
     */
    public Boolean isMaster() {
        return this.isMaster;
    }

    /**
     * Sets the master status of the user.
     *
     * @param master True if the user is the master, false otherwise.
     */
    public void setMaster(Boolean master) {
        this.isMaster = master;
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
     * Retrieves the turn start token for the user.
     *
     * @return The turn start token value.
     */
    public boolean getTurnStartToken() {
        return turnStartToken;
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
     * Sets the turn token for the user.
     *
     * @param tokenValue The new turn token value.
     */
    public void setTurnToken(boolean tokenValue) {
        this.turnToken = tokenValue;
    }

    /**
     * Sets the start turn token for the user.
     *
     * @param tokenValue The new start turn token value.
     */
    public void setStartTurnToken(boolean tokenValue) {
        this.turnStartToken = tokenValue;
    }

    public boolean getIsAbleToPlace() {
        return this.isAbleToPlace;
    }

    public void setIsAbleToPlace(boolean isAbleToPlace) {
        this.isAbleToPlace = isAbleToPlace;
    }

    public User getSpiedPlayer() {
        return this.spiedPlayer;
    }

    public void setSpiedPlayer(User spiedPlayer) {
        this.spiedPlayer = spiedPlayer;
    }

    public boolean getGameClosed() {
        return this.gameClosed;
    }

    public void setGameClosed(boolean gameClosed) {
        this.gameClosed = gameClosed;
    }

    public int getPositionSpiedPlayerInLobby() {
        return this.positionSpiedPlayerInLobby;
    }

    public void setPositionSpiedPlayerInLobby(int positionSpiedPlayerInLobby) {
        this.positionSpiedPlayerInLobby = positionSpiedPlayerInLobby;
    }
}