package server.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import server.model.utils.Board;
import server.model.utils.card.GameCard;
import server.model.utils.card.TerrainCard;

import static org.junit.jupiter.api.Assertions.*;

class CodexNaturalisTest {
    private User user;
    private GameCard testCard1;
    private Board board;
    private TerrainCard terrainCard;

    @BeforeEach
    void setUp() {
        user = new User("TestUser");
        board = new Board();
        testCard1 = board.getResourceDeck().getFirst();
        terrainCard = board.getTerrainDeck().getFirst();
    }

    @Test
    void fieldNotNull() {
        assertNotNull(user.getCodex());
    }

    @Test
    void publicObjectivePointsUpdater() {
    }

    @Test
    void secretObjectivePointsUpdater() {
    }

    @Test
    void resourcesUpdater() {
    }

    @Test
    void updateResourceCount() {
    }

    @Test
    void addTerrainResources() {
    }

    @Test
    void searchAvailablePositions() {
    }

    @Test
    void isValidPosition() {
    }

    @Test
    void countTouchedCards() {
    }

    @Test
    void searchCardWithPosition() {
        user.getCodex().setTerrain(terrainCard);
        System.out.println(terrainCard.getPosition());
        System.out.println(user.getCodex().searchCardWithPosition("#1|0"));
        System.out.println(user.getCodex().searchCardWithPosition("#0|0"));
    }

    @Test
    void placeCard() {
    }

    @Test
    void getRequirementResources() {
    }

    @Test
    void generateIndexToCharMap() {
    }

}