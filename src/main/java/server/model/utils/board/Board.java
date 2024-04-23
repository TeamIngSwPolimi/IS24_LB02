package server.model.utils.board;


import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

import org.jetbrains.annotations.NotNull;
import server.model.User;
import server.model.utils.card.*;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;


import java.lang.reflect.Type;
import java.util.List;
import java.util.SequencedCollection;
import java.nio.file.Paths;

public class Board {
    protected ArrayList<GameCard> resourceDeck;
    protected ArrayList<GameCard> flippedResources;
    protected ArrayList<GameCard> goldDeck;
    protected ArrayList<GameCard> flippedGolds;
    protected ArrayList<ObjectiveCard> objectiveDeck;
    protected ArrayList<TerrainCard> terrainDeck;
    private ObjectiveCard[] objectives;

    public Board() { // -------------- needs testing
        String currentDir = System.getProperty("user.dir");

        String resourceDeckPath = Paths.get(currentDir, "resources", "json", "cards", "resource_cards.json").toString();
        String goldDeckPath = Paths.get(currentDir, "resources", "json", "cards", "gold_cards.json").toString();
        String objectiveDeckPath = Paths.get(currentDir, "resources", "json", "cards", "objective_cards.json").toString();
        String terrainDeckPath = Paths.get(currentDir, "resources", "json", "cards", "terrain_cards.json").toString();

        this.resourceDeck = createGameCardDeck(resourceDeckPath);
        this.flippedResources = createFlippedCardsBoard(this.resourceDeck);
        this.goldDeck = createGameCardDeck(goldDeckPath);
        this.flippedGolds = createFlippedCardsBoard(this.goldDeck);
        this.objectiveDeck = createObjectiveCardDeck(objectiveDeckPath);
        this.terrainDeck = createTerrainCardDeck(terrainDeckPath);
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

    public ObjectiveCard[] getObjectives() {
        return this.objectives;
    }

    public void setFirstObjective(ObjectiveCard objectiveCard) {
        objectives[0] = objectiveCard;
    }

    public void setSecondObjective(ObjectiveCard objectiveCard) {
        objectives[1] = objectiveCard;
    }
}
