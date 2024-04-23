package server.model.utils;


import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

import org.jetbrains.annotations.NotNull;
import server.model.utils.card.*;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;


import java.lang.reflect.Type;

public class Board {
    protected ArrayList<GameCard> resourceDeck;
    protected ArrayList<GameCard> flippedResources;
    protected ArrayList<GameCard> goldDeck;
    protected ArrayList<GameCard> flippedGolds;
    protected ArrayList<ObjectiveCard> objectiveDeck;
    protected ArrayList<TerrainCard> terrainDeck;
    private final ObjectiveCard[] objectives;

    public Board() { // needs testing
        this.resourceDeck = createGameCardDeck("resources/json/cards/resource_cards.json");
        this.flippedResources = createFlippedCardsBoard(this.resourceDeck);
        this.goldDeck = createGameCardDeck("resources/json/cards/gold_cards.json");
        this.flippedGolds = createFlippedCardsBoard(this.goldDeck);
        this.objectiveDeck = createObjectiveCardDeck();
        this.terrainDeck = createTerrainCardDeck();
        this.objectives = new ObjectiveCard[2];
    }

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

    private @NotNull ArrayList<ObjectiveCard> createObjectiveCardDeck() { // needs testing
        ArrayList<ObjectiveCard> deck = new ArrayList<>();
        Gson gson = new Gson();
        try (FileReader reader = new FileReader("resources/json/cards/objective_cards.json")) {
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

    private @NotNull ArrayList<TerrainCard> createTerrainCardDeck() { // needs testing
        ArrayList<TerrainCard> deck = new ArrayList<>();
        Gson gson = new Gson();
        try (FileReader reader = new FileReader("resources/json/cards/terrain_cards.json")) {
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

    public String serialize() {
        Gson gson = new Gson();
        return gson.toJson(this);
    }

    public static Board deserialize(String json) {
        Gson gson = new Gson();
        return gson.fromJson(json, Board.class);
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

    public ArrayList<TerrainCard> getTerrainDeck() {
        return this.terrainDeck;
    }

    public ObjectiveCard[] getObjectives() {
        return this.objectives;
    }

    public void setFirstObjective(ObjectiveCard objectiveCard) {
        objectives[0] = objectiveCard;
    }

    public void setSecondObjective(ObjectiveCard objectiveCard) {
        objectives[1] = objectiveCard;
    }

    public void setObjectiveCards(ObjectiveCard @NotNull [] objectiveCards) {
        this.objectives[0] = objectiveCards[0];
        this.objectives[1] = objectiveCards[1];
    }

    public ArrayList<GameCard> getFlippedResourceCards() {
        return this.flippedResources;
    }

    public void setFlippedResourceCards(ArrayList<GameCard> gameCards) {
        this.flippedResources = gameCards;
    }

    public ArrayList<GameCard> getFlippedGoldCards() {
        return this.flippedGolds;
    }

    public void setFlippedGoldCards(ArrayList<GameCard> gameCards) {
        this.flippedGolds = gameCards;
    }


    public ObjectiveCard[] getObjectiveCards() {
        return this.objectives;
    }
}
