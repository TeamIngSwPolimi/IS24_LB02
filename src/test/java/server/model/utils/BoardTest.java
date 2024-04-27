package server.model.utils;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import server.model.User;
import server.model.utils.card.GameCard;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class BoardTest {
    ArrayList<GameCard> deckGold, deckResource, deckTerrain;
    Board board;

    @BeforeEach
    public void setUp() {
        deckGold = new ArrayList<>();
        deckResource = new ArrayList<>();
        deckTerrain = new ArrayList<>();
        board = new Board();
    }

    @Test
    void createGameCardDeck() {
        deckResource = board.createGameCardDeck("src/main/resources/json/cards/resource_cards.json");
        assertEquals(40, deckResource.size());
        deckGold = board.createGameCardDeck("src/main/resources/json/cards/gold_cards.json");
        assertEquals(40, deckGold.size());
    }

    @Test
    void shuffleDeck() {
    }

    @Test
    void serialize() {
    }

    @Test
    void deserialize() {
    }

    @Test
    void removeFirstObjective() {
    }

    @Test
    void removeFirstGold() {
    }

    @Test
    void removeFirstResource() {
    }

    @Test
    void getResourceDeck() {
    }

    @Test
    void getGoldDeck() {
    }

    @Test
    void getObjectiveDeck() {
    }

    @Test
    void getTerrainDeck() {
    }

    @Test
    void getObjectives() {
    }

    @Test
    void setFirstObjective() {
    }

    @Test
    void setSecondObjective() {
    }

    @Test
    void setObjectiveCards() {
    }

    @Test
    void getFlippedResourceCards() {
    }

    @Test
    void setFlippedResourceCards() {
    }

    @Test
    void getFlippedGoldCards() {
    }

    @Test
    void setFlippedGoldCards() {
    }

    @Test
    void getObjectiveCards() {
    }

    @Test
    void setResourceDeck() {
    }

    @Test
    void setGoldDeck() {
    }

    @Test
    void setObjectiveDeck() {
    }
}