package it.polimi.ingsw.server.model.utils;


import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import it.polimi.ingsw.server.model.CodexNaturalis;
import it.polimi.ingsw.server.model.utils.card.Card;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import it.polimi.ingsw.server.model.utils.card.ObjectiveCard;
import it.polimi.ingsw.server.model.utils.card.TerrainCard;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Objects;


/**
 * Represents the game board containing various decks of cards.
 */
public class Board implements Serializable {

    private ObjectiveCard[] objectives;
    protected ArrayList<GameCard> resourceDeck, flippedResources, goldDeck, flippedGolds;
    protected ArrayList<ObjectiveCard> objectiveDeck;
    protected ArrayList<TerrainCard> terrainDeck;


    public Board() throws IOException {
        this.resourceDeck = createGameCardDeck("json/cards/resource_cards.json");
        this.goldDeck = createGameCardDeck("json/cards/gold_cards.json");
        this.objectiveDeck = createObjectiveCardDeck();
        this.terrainDeck = createTerrainCardDeck();
        this.objectives = new ObjectiveCard[2];
    }

    /**
     * Creates a deck of game card.
     *
     * @param fileName The path to the JSON file containing the cards.
     * @return The created deck.
     */
    private @NotNull ArrayList<GameCard> createGameCardDeck(String fileName) throws IOException {
        Gson gson = new Gson();
        try (InputStreamReader inputStreamReader = new InputStreamReader(Objects.requireNonNull(ClassLoader.getSystemResourceAsStream(fileName)))) {
            Type cardListType = new TypeToken<ArrayList<GameCard>>() {
            }.getType();
            return gson.fromJson(inputStreamReader, cardListType);
        }
    }

    /**
     * Creates a deck of objective cards.
     *
     * @return The created deck.
     */
    @NotNull
    private ArrayList<ObjectiveCard> createObjectiveCardDeck() throws IOException {
        ArrayList<ObjectiveCard> deck;
        Gson gson = new Gson();
        try (InputStreamReader inputStreamReader = new InputStreamReader(Objects.requireNonNull(ClassLoader.getSystemResourceAsStream("json/cards/objective_cards.json")))) {
            Type cardListType = new TypeToken<ArrayList<ObjectiveCard>>() {
            }.getType();
            deck = gson.fromJson(inputStreamReader, cardListType);
        } catch (IOException e) {
            throw new IOException("Error reading objective cards file", e);
        }
        return deck;
    }

    /**
     * Creates a deck of terrain cards.
     *
     * @return The created deck.
     */
    @NotNull
    private ArrayList<TerrainCard> createTerrainCardDeck() throws IOException {
        ArrayList<TerrainCard> deck;
        Gson gson = new Gson();
        try (InputStreamReader inputStreamReader = new InputStreamReader(Objects.requireNonNull(ClassLoader.getSystemResourceAsStream("json/cards/terrain_cards.json")))) {
            Type cardListType = new TypeToken<ArrayList<TerrainCard>>() {
            }.getType();
            deck = gson.fromJson(inputStreamReader, cardListType);
            deck.forEach(card -> card.setMissionId("sm0"));
        } catch (IOException e) {
            throw new IOException("Error reading terrain cards file", e);
        }
        return deck;
    }

    /**
     * Converts a JSON string to a board object.
     *
     * @param json The JSON string to deserialize.
     * @return The deserialized board object.
     */
    public static Board deserialize(String json) { // needs GameController save/load testing
        Gson gson = new Gson();
        return gson.fromJson(json, Board.class);
    }

    /**
     * Creates a deck of flipped cards for the board.
     *
     * @param deck The original deck to be flipped.
     * @return The flipped deck.
     */
    @NotNull
    public ArrayList<GameCard> createFlippedCardsBoard(@NotNull ArrayList<GameCard> deck) {
        ArrayList<GameCard> flippedDeck = new ArrayList<>();
        flippedDeck.add(deck.getFirst());
        flippedDeck.getFirst().flip();
        deck.removeFirst();
        flippedDeck.add(deck.getFirst());
        flippedDeck.get(1).flip();
        deck.removeFirst();
        return flippedDeck;
    }

    public void publicObjectivePointsUpdater(@NotNull CodexNaturalis codex) {
        codex.setObjectivePoints(getObjectives()[0].getMission().getPoints(codex)
                + getObjectives()[1].getMission().getPoints(codex));
    }

    public void removeFirstGold() {
        this.goldDeck.removeFirst();
    }

    public void removeFirstObjective() {
        this.objectiveDeck.removeFirst();
    }

    public void removeLastObjective() {
        this.objectiveDeck.removeLast();
    }

    public void removeFirstResource() {
        this.resourceDeck.removeFirst();
    }

    /**
     * Shuffles a deck of cards.
     *
     * @param deck The deck to shuffle.
     * @param <T>  The type of card in the deck.
     * @return The shuffled deck.
     */
    public <T extends Card> ArrayList<T> shuffleDeck(ArrayList<T> deck) {
        ArrayList<T> shuffledDeck = new ArrayList<>(deck);
        for (int i = shuffledDeck.size() - 1; i > 0; i--) {
            int j = (int) (Math.random() * (i + 1));
            T temp = shuffledDeck.get(i);
            shuffledDeck.set(i, shuffledDeck.get(j));
            shuffledDeck.set(j, temp);
        }
        return shuffledDeck;
    }

    public ArrayList<GameCard> getFlippedGoldCards() {
        return this.flippedGolds;
    }

    public void setFlippedGoldCards(ArrayList<GameCard> flippedGoldCards) {
        this.flippedGolds = flippedGoldCards;
    }

    public ArrayList<GameCard> getFlippedResourceCards() {
        return this.flippedResources;
    }

    public void setFlippedResourceCards(ArrayList<GameCard> flippedResourceCards) {
        this.flippedResources = flippedResourceCards;
    }

    public ArrayList<GameCard> getGoldDeck() {
        return this.goldDeck;
    }

    public void setGoldDeck(ArrayList<GameCard> goldDeck) {
        this.goldDeck = goldDeck;
    }

    public ArrayList<ObjectiveCard> getObjectiveDeck() {
        return this.objectiveDeck;
    }

    public void setObjectiveDeck(ArrayList<ObjectiveCard> objectiveDeck) {
        this.objectiveDeck = objectiveDeck;
    }

    public ObjectiveCard[] getObjectives() {
        return this.objectives;
    }

    public ArrayList<GameCard> getResourceDeck() {
        return this.resourceDeck;
    }

    public void setResourceDeck(ArrayList<GameCard> resourceDeck) {
        this.resourceDeck = resourceDeck;
    }

    public ArrayList<TerrainCard> getTerrainDeck() {
        return this.terrainDeck;
    }

    public void setObjectives(ObjectiveCard[] objectives) {
        this.objectives = objectives;
    }

    public void setTerrainDeck(ArrayList<TerrainCard> terrainDeck) {
        this.terrainDeck = terrainDeck;

    }
}
