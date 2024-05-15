package it.polimi.ingsw.server.model.utils;


import java.io.*;
import java.util.ArrayList;

import it.polimi.ingsw.server.model.CodexNaturalis;
import it.polimi.ingsw.server.model.utils.card.Card;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import it.polimi.ingsw.server.model.utils.card.ObjectiveCard;
import it.polimi.ingsw.server.model.utils.card.TerrainCard;
import org.jetbrains.annotations.NotNull;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;


import java.lang.reflect.Type;
import java.util.Objects;

/**
 * Represents the game board containing various decks of cards.
 */
public class Board implements Serializable {
    private ObjectiveCard[] objectives;
    protected ArrayList<GameCard> resourceDeck, flippedResources, goldDeck, flippedGolds;
    protected ArrayList<ObjectiveCard> objectiveDeck;
    protected ArrayList<TerrainCard> terrainDeck;

    /**
     * Initializes the game board with default decks.
     */
    public Board() throws IOException {
        this.resourceDeck = createGameCardDeck("json/cards/resource_cards.json");
        this.goldDeck = createGameCardDeck("json/cards/gold_cards.json");
        this.objectiveDeck = createObjectiveCardDeck();
        this.terrainDeck = createTerrainCardDeck();
        this.objectives = new ObjectiveCard[2];
    }

    /**
     * Creates a deck of game cards from a JSON file.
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
     * Creates a deck of objective cards from a JSON file.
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
     * Creates a deck of terrain cards from a JSON file.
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
     * Deserializes a JSON string to a board object.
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

    /**
     * Updates the public objective points based on the board.
     */
    public void publicObjectivePointsUpdater(@NotNull CodexNaturalis codex) {
        codex.setObjectivePoints(getObjectives()[0].getMission().getPoints(codex)
                + getObjectives()[1].getMission().getPoints(codex));
    }

    /**
     * Removes the first gold card from the gold deck.
     */
    public void removeFirstGold() {
        this.goldDeck.removeFirst();
    }

    /**
     * Removes the first objective card from the objective deck.
     */
    public void removeFirstObjective() {
        this.objectiveDeck.removeFirst();
    }

    /**
     * Removes the first objective card from the objective deck.
     */
    public void removeLastObjective() {
        this.objectiveDeck.removeLast();
    }

    /**
     * Removes the first resource card from the resource deck.
     */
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

    /**
     * Retrieves the flipped gold cards.
     *
     * @return The flipped gold cards.
     */
    public ArrayList<GameCard> getFlippedGoldCards() {
        return this.flippedGolds;
    }

    /**
     * Sets the flipped gold cards.
     *
     * @param flippedGoldCards The flipped gold cards to set.
     */
    public void setFlippedGoldCards(ArrayList<GameCard> flippedGoldCards) {
        this.flippedGolds = flippedGoldCards;
    }

    /**
     * Retrieves the flipped resource cards.
     *
     * @return The flipped resource cards.
     */
    public ArrayList<GameCard> getFlippedResourceCards() {
        return this.flippedResources;
    }

    /**
     * Sets the flipped resource cards.
     *
     * @param flippedResourceCards The flipped resource cards to set.
     */
    public void setFlippedResourceCards(ArrayList<GameCard> flippedResourceCards) {
        this.flippedResources = flippedResourceCards;
    }

    /**
     * Retrieves the gold deck.
     *
     * @return The gold deck.
     */
    public ArrayList<GameCard> getGoldDeck() {
        return this.goldDeck;
    }
    /**
     * Sets the gold deck for the game.
     *
     * @param goldDeck An ArrayList containing game cards to be set as the gold deck.
     */
    public void setGoldDeck(ArrayList<GameCard> goldDeck) {
        this.goldDeck = goldDeck;
    }

    /**
     * Retrieves the objective cards.
     *
     * @return The objective cards.
     */
    public ObjectiveCard[] getObjectiveCards() {
        return objectives;
    }

    /**
     * Retrieves the objective deck.
     *
     * @return The objective deck.
     */
    public ArrayList<ObjectiveCard> getObjectiveDeck() {
        return this.objectiveDeck;
    }
    /**
     * Sets the objective deck for the game.
     *
     * @param objectiveDeck An ArrayList containing objective cards to be set as the objective deck.
     */
    public void setObjectiveDeck(ArrayList<ObjectiveCard> objectiveDeck) {
        this.objectiveDeck = objectiveDeck;
    }

    /**
     * Retrieves the objectives array.
     *
     * @return The objectives array.
     */
    public ObjectiveCard[] getObjectives() {
        return this.objectives;
    }

    /**
     * Retrieves the resource deck.
     *
     * @return The resource deck.
     */
    public ArrayList<GameCard> getResourceDeck() {
        return this.resourceDeck;
    }
    /**
     * Sets the resource deck for the game.
     *
     * @param resourceDeck An ArrayList containing game cards to be set as the resource deck.
     */
    public void setResourceDeck(ArrayList<GameCard> resourceDeck) {
        this.resourceDeck = resourceDeck;
    }

    /**
     * Retrieves the terrain deck.
     *
     * @return The terrain deck.
     */
    public ArrayList<TerrainCard> getTerrainDeck() {
        return this.terrainDeck;
    }
    /**
     * Sets the objectives array for the player.
     *
     * @param objectives An array representing the objectives to be set.
     */
    public void setObjectives(ObjectiveCard[] objectives) {
        this.objectives = objectives;
    }
    /**
     * Sets the terrain deck for the game.
     *
     * @param terrainDeck An ArrayList containing terrain cards to be set as the terrain deck.
     */
    public void setTerrainDeck(ArrayList<TerrainCard> terrainDeck) {
        this.terrainDeck = terrainDeck;

    }
}
