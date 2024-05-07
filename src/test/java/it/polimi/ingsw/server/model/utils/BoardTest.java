package it.polimi.ingsw.server.model.utils;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import it.polimi.ingsw.server.model.utils.card.Card;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import it.polimi.ingsw.server.model.utils.card.ObjectiveCard;
import it.polimi.ingsw.server.model.utils.card.TerrainCard;

import java.io.IOException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class BoardTest {
    private ArrayList<GameCard> resourceDeck, goldDeck;
    private ArrayList<ObjectiveCard> objectiveDeck;
    private ArrayList<TerrainCard> terrainDeck;
    private Board board;

    @BeforeEach
    public void setUp() throws IOException {
        board = new Board();
        goldDeck = new ArrayList<>();
        resourceDeck = new ArrayList<>();
        objectiveDeck = new ArrayList<>();
        terrainDeck = new ArrayList<>();
    }

    @Test
    void createGameCardDeck() throws IOException {
        resourceDeck = board.createGameCardDeck("src/main/resources/json/cards/resource_cards.json");
        assertEquals(40, resourceDeck.size());
        goldDeck = board.createGameCardDeck("src/main/resources/json/cards/gold_cards.json");
        assertEquals(40, goldDeck.size());
    }

    @Test
    void createFlippedCardsBoard() throws IOException {
        resourceDeck = board.createGameCardDeck("src/main/resources/json/cards/resource_cards.json");
        Card card1 = resourceDeck.getFirst();
        Card card2 = resourceDeck.get(1);
        ArrayList<GameCard> flippedCards = board.createFlippedCardsBoard(resourceDeck);
        assertEquals(card1, flippedCards.getFirst());
        assertEquals(card2, flippedCards.get(1));
    }

    @Test
    void createObjectiveCardDeck() throws IOException {
        objectiveDeck = board.createObjectiveCardDeck();
        assertEquals(16, objectiveDeck.size());
        for (int i = 0; i < 16; i++)
            System.out.println(objectiveDeck.get(i).getId() + " " + objectiveDeck.get(i).getBackUrl() + " " + objectiveDeck.get(i).getFrontUrl() + " " + objectiveDeck.get(i).getMissionId());
    }

    @Test
    void createTerrainCardDeck() throws IOException {
        terrainDeck = board.createTerrainCardDeck();
        assertEquals(6, terrainDeck.size());
        for (int i = 0; i < 6; i++)
            System.out.println(terrainDeck.get(i).getId() + " " + terrainDeck.get(i).getBackUrl() + " " + terrainDeck.get(i).getFrontUrl() + " " + terrainDeck.get(i).getMissionId() + " " + terrainDeck.get(i).getTerrainToString());
    }

    @Test
    void shuffleDeck() throws IOException {
        resourceDeck = board.createGameCardDeck("src/main/resources/json/cards/resource_cards.json");
        resourceDeck = board.shuffleDeck(resourceDeck);
        goldDeck = board.createGameCardDeck("src/main/resources/json/cards/gold_cards.json");
        goldDeck = board.shuffleDeck(goldDeck);
        objectiveDeck = board.createObjectiveCardDeck();
        objectiveDeck = board.shuffleDeck(objectiveDeck);
        terrainDeck = board.createTerrainCardDeck();
        terrainDeck = board.shuffleDeck(terrainDeck);
        for (int i = 0; i < 16; i++)
            System.out.println(objectiveDeck.get(i).getId() + " " + objectiveDeck.get(i).getBackUrl() + " " + objectiveDeck.get(i).getFrontUrl() + " " + objectiveDeck.get(i).getMissionId());
    }
}