package server.model.utils.board;


import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

import org.jetbrains.annotations.NotNull;
import server.model.utils.card.*;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;


import java.lang.reflect.Type;
import java.util.List;

/**
 * the Board class is the mix of all 4 players' Gaming Field
 */
public class Board {
    protected List<List<GameCard>> arena;
    protected ArrayList<GameCard> resourceDeck;
    protected ArrayList<GameCard> flippedResources;
    protected ArrayList<GameCard> goldDeck;
    protected ArrayList<GameCard> flippedGolds;
    protected ArrayList<ObjectiveCard> objectiveDeck;
    protected ArrayList<TerrainCard> terrainDeck;

    /**
     * Constructor for the Board class. Initializes the game decks with cards from JSON files.
     * Needs testing for proper functionality.
     */
    public Board() { // -------------- needs testing
        this.resourceDeck = createGameCardDeck("../../../../resources/json/cards/resource_cards.json");
        this.flippedResources = createFlippedCardsBoard(this.resourceDeck);
        this.goldDeck = createGameCardDeck("../../../../resources/json/cards/gold_cards.json");
        this.flippedGolds = createFlippedCardsBoard(this.goldDeck);
        this.objectiveDeck = createObjectiveCardDeck("../../../../resources/json/cards/objective_cards.json");
        this.terrainDeck = createTerrainCardDeck("../../../../resources/json/cards/terrain_cards.json");
    }

    /**
     * Creates a flipped deck of game cards from the provided deck.
     *
     * @param deck The original deck of game cards.
     * @return A flipped deck of game cards.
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
     * @param fileName The name of the JSON file containing the game cards.
     * @return A deck of game cards.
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
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return deck;
    }

    /**
     * Creates a deck of objective cards from a JSON file.
     *
     * @param fileName The name of the JSON file containing the objective cards.
     * @return A deck of objective cards.
     */
    private @NotNull ArrayList<ObjectiveCard> createObjectiveCardDeck(String fileName) { // needs testing
        ArrayList<ObjectiveCard> deck = new ArrayList<>();
        Gson gson = new Gson();
        try (FileReader reader = new FileReader(fileName)) {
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
     * @param fileName The name of the JSON file containing the terrain cards.
     * @return A deck of terrain cards.
     */
    private @NotNull ArrayList<TerrainCard> createTerrainCardDeck(String fileName) { // needs testing
        ArrayList<TerrainCard> deck = new ArrayList<>();
        Gson gson = new Gson();
        try (FileReader reader = new FileReader(fileName)) {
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

    public ObjectiveCard drawObjectiveCard(@NotNull List<ObjectiveCard> objectiveDeck) {
        ObjectiveCard drawnCard = objectiveDeck.getFirst();
        objectiveDeck.removeFirst();
        return drawnCard;
    }

    /**
     * Retrieves the player's field based on the provided player index.
     *
     * @param playerIndex The index of the player.
     * @return The list of game cards representing the player's field.
     */
    public List<GameCard> getPlayerField(int playerIndex) {
        return this.arena.get(playerIndex);
    }

    public ArrayList<GameCard> getResourceDeck() {
        return this.resourceDeck;
    }

    public ArrayList<GameCard> getGoldDeck() {
        return this.goldDeck;
    }

    public ArrayList<ObjectiveCard> getObjectiveDeck() {
        return this.objectiveDeck;
    }

    public ArrayList<TerrainCard> getTerrainDeckDeck() {
        return this.terrainDeck;
    }
}
