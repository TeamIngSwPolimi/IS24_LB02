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

    public User() {
        this.score = 0;
        this.isInGame = false;
        this.hand = new ArrayList<>();
        this.codex = new CodexNaturalis();
        this.isMaster = false;
        this.isAbleToPlace = true;
        spiedPlayer = this;
    }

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
     * Converts a JSON string to create a User object.
     *
     * @param json The JSON string to deserialize.
     * @return The deserialized User object.
     */
    public static User deserialize(String json) { // needs GameController save/load testing
        Gson gson = new Gson();
        return gson.fromJson(json, User.class);
    }

    public void addCardToHand(GameCard card) {
        this.hand.add(card);
    }

    public void checkHandRequirements() {
        for (GameCard card : this.hand)
            checkCardRequirements(card);
    }

    public void checkCardRequirements(@NotNull GameCard card) {
        card.setPlaceable(card.checkRequirements(this.codex.getRequirementResources()));
    }

    public void drawCard(GameCard card) {
        this.hand.add(card);
    }

    public void drawCard(@NotNull List<GameCard> deck) {
        this.hand.add(deck.getFirst());
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass())
            return false;
        User user = (User) obj;
        return Objects.equals(this.username, user.getUsername());
    }

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void firstDraw(@NotNull ArrayList<GameCard> resourceDeck, @NotNull ArrayList<GameCard> goldDeck) {
        this.hand.add(resourceDeck.getFirst());
        resourceDeck.removeFirst();
        this.hand.add(resourceDeck.getFirst());
        resourceDeck.removeFirst();
        this.hand.add(goldDeck.getFirst());
        goldDeck.removeFirst();
    }

    public void placeCard(GameCard card, String position) {
        this.codex.placeCard(card, position);
        this.codex.updateCorners(position, card);
        this.codex.resourcesUpdater();
        removeCardFromHand(card);
    }

    public void removeCardFromHand(GameCard card) {
        int index = IntStream.range(0, this.hand.size())
                .filter(i -> this.hand.get(i).getId().equals(card.getId()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Card not found with the specified ID: " + card.getId()));
        this.hand.remove(index);
    }

    public void selectSecretObjectiveCard(int position) {
        this.codex.setSecretObjective(position);
    }

    public CodexNaturalis getCodex() {
        return this.codex;
    }

    public void setCodex(CodexNaturalis codex) {
        this.codex = codex;
    }

    public Game getGame() {
        return this.game;
    }

    public void setGame(Game game) {
        this.game = game;
        this.isInGame = true;
    }

    public ArrayList<GameCard> getHand() {
        return this.hand;
    }

    public void setHand(ArrayList<GameCard> hand) {
        this.hand = hand;
    }

    public boolean getInGame() {
        return this.isInGame;
    }

    public void setInGame(boolean state) {
        this.isInGame = state;
    }

    public Boolean isMaster() {
        return this.isMaster;
    }

    public void setMaster(Boolean master) {
        this.isMaster = master;
    }

    public int getScore() {
        return this.score;
    }

    public void setScore(int newScore) {
        this.score = newScore;
    }

    public boolean getTurnStartToken() {
        return turnStartToken;
    }

    public boolean getTurnToken() {
        return turnToken;
    }

    public void setTurnToken(boolean tokenValue) {
        this.turnToken = tokenValue;
    }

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