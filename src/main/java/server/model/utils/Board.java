package server.model.utils;


import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

import org.jetbrains.annotations.NotNull;
import server.model.utils.card.*;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;


import java.lang.reflect.Type;

/**
 * Represents the game board containing various decks of cards.
 */
public class Board {
    protected ArrayList<GameCard> resourceDeck;
    protected ArrayList<GameCard> flippedResources;
    protected ArrayList<GameCard> goldDeck;
    protected ArrayList<GameCard> flippedGolds;
    protected ArrayList<ObjectiveCard> objectiveDeck;
    protected ArrayList<TerrainCard> terrainDeck;
    private final ObjectiveCard[] objectives;

    /**
     * Initializes the game board with default decks.
     */
    public Board() {
        this.resourceDeck = createGameCardDeck("src/main/resources/json/cards/resource_cards.json");
        this.flippedResources = createFlippedCardsBoard(this.resourceDeck);
        this.goldDeck = createGameCardDeck("src/main/resources/json/cards/gold_cards.json");
        this.flippedGolds = createFlippedCardsBoard(this.goldDeck);
        this.objectiveDeck = createObjectiveCardDeck();
        this.terrainDeck = createTerrainCardDeck();
        this.objectives = new ObjectiveCard[2];
    }

    /**
     * Creates a deck of flipped cards for the board.
     *
     * @param deck The original deck to be flipped.
     * @return The flipped deck.
     */
    private @NotNull ArrayList<GameCard> createFlippedCardsBoard(@NotNull ArrayList<GameCard> deck) {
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
     * Creates a deck of game cards from a JSON file.
     *
     * @param fileName The path to the JSON file containing the cards.
     * @return The created deck.
     */
    private @NotNull ArrayList<GameCard> createGameCardDeck(String fileName) { // needs testing
        ArrayList<GameCard> deck = new ArrayList<>();
        Gson gson = new Gson();
        try (FileReader reader = new FileReader(fileName)) {
            Type cardListType = new TypeToken<ArrayList<GameCard>>() {
            }.getType();
            ArrayList<GameCard> gameCards = gson.fromJson(reader, cardListType);

            for (GameCard gameCard : gameCards) {
                deck.add(new GameCard(
                        gameCard.getId(),
                        gameCard.getFrontUrl(),
                        gameCard.getBackUrl(),
                        gameCard.getCorners(),
                        gameCard.getMissionId()
                ));
                //System.out.println(gameCard.getId() + " " + gameCard.getFrontUrl() + " " + game);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return deck;
    }

    /**
     * Creates a deck of objective cards from a JSON file.
     *
     * @return The created deck.
     */
    private @NotNull ArrayList<ObjectiveCard> createObjectiveCardDeck() { // needs testing
        ArrayList<ObjectiveCard> deck = new ArrayList<>();
        Gson gson = new Gson();
        try (FileReader reader = new FileReader("src/main/resources/json/cards/objective_cards.json")) {
            Type cardListType = new TypeToken<ArrayList<ObjectiveCard>>() {
            }.getType();
            ArrayList<ObjectiveCard> objectiveCards = gson.fromJson(reader, cardListType);

            for (ObjectiveCard objectiveCard : objectiveCards) {
                deck.add(new ObjectiveCard(
                        objectiveCard.getId(),
                        objectiveCard.getFrontUrl(),
                        objectiveCard.getBackUrl(),
                        objectiveCard.getMissionId()
                ));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return deck;
    }

    /**
     * Creates a deck of terrain cards from a JSON file.
     *
     * @return The created deck.
     */
    private @NotNull ArrayList<TerrainCard> createTerrainCardDeck() { // needs testing
        ArrayList<TerrainCard> deck = new ArrayList<>();
        Gson gson = new Gson();
        try (FileReader reader = new FileReader("src/main/resources/json/cards/terrain_cards.json")) {
            Type cardListType = new TypeToken<ArrayList<TerrainCard>>() {
            }.getType();
            ArrayList<TerrainCard> terrainCards = gson.fromJson(reader, cardListType);

            for (TerrainCard terrainCard : terrainCards) {
                deck.add(new TerrainCard(
                        terrainCard.getId(),
                        terrainCard.getFrontUrl(),
                        terrainCard.getBackUrl(),
                        terrainCard.getCorners(),
                        terrainCard.getBack(),
                        terrainCard.getTerrain()
                ));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return deck;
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
     * Serializes the board to a JSON string.
     *
     * @return The serialized JSON string.
     */
    public String serialize() {
        Gson gson = new Gson();
        return gson.toJson(this);
    }

    /**
     * Deserializes a JSON string to a board object.
     *
     * @param json The JSON string to deserialize.
     * @return The deserialized board object.
     */
    public static Board deserialize(String json) {
        Gson gson = new Gson();
        return gson.fromJson(json, Board.class);
    }

    /**
     * Removes the first objective card from the objective deck.
     */
    public void removeFirstObjective() {
        this.objectiveDeck.removeFirst();
    }

    /**
     * Removes the first gold card from the gold deck.
     */
    public void removeFirstGold() {
        this.goldDeck.removeFirst();
    }

    /**
     * Removes the first resource card from the resource deck.
     */
    public void removeFirstResource() {
        this.resourceDeck.removeFirst();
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
     * Retrieves the gold deck.
     *
     * @return The gold deck.
     */
    public ArrayList<GameCard> getGoldDeck() {
        return this.goldDeck;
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
     * Retrieves the terrain deck.
     *
     * @return The terrain deck.
     */
    public ArrayList<TerrainCard> getTerrainDeck() {
        return this.terrainDeck;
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
     * Sets the first objective.
     *
     * @param objectiveCard The objective to set.
     */
    public void setFirstObjective(ObjectiveCard objectiveCard) {
        objectives[0] = objectiveCard;
    }

    /**
     * Sets the second objective.
     *
     * @param objectiveCard The objective to set.
     */
    public void setSecondObjective(ObjectiveCard objectiveCard) {
        objectives[1] = objectiveCard;
    }

    /**
     * Sets the objective cards.
     *
     * @param objectiveCards The objectives to set.
     */
    public void setObjectiveCards(ObjectiveCard @NotNull [] objectiveCards) {
        this.objectives[0] = objectiveCards[0];
        this.objectives[1] = objectiveCards[1];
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
     * @param gameCards The flipped resource cards to set.
     */
    public void setFlippedResourceCards(ArrayList<GameCard> gameCards) {
        this.flippedResources = gameCards;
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
     * @param gameCards The flipped gold cards to set.
     */
    public void setFlippedGoldCards(ArrayList<GameCard> gameCards) {
        this.flippedGolds = gameCards;
    }

    /**
     * Retrieves the objective cards.
     *
     * @return The objective cards.
     */
    public ObjectiveCard[] getObjectiveCards() {
        return this.objectives;
    }

    public void setResourceDeck(ArrayList<GameCard> resourceDeck) {
        this.resourceDeck = resourceDeck;
    }

    public void setGoldDeck(ArrayList<GameCard> goldDeck) {
        this.goldDeck = goldDeck;
    }

    public void setObjectiveDeck(ArrayList<ObjectiveCard> objectiveDeck) {
        this.objectiveDeck = objectiveDeck;
    }


}
