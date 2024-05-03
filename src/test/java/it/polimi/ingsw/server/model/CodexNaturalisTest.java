package it.polimi.ingsw.server.model;

import it.polimi.ingsw.server.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import it.polimi.ingsw.server.model.utils.Board;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import it.polimi.ingsw.server.model.utils.card.TerrainCard;

import static org.junit.jupiter.api.Assertions.*;

@SuppressWarnings("SpellCheckingInspection")
class CodexNaturalisTest {
    private User user;
    private GameCard testCard1;
    private GameCard testCard2;
    private TerrainCard terrainCard;

    @BeforeEach
    void setUp() {
        user = new User("TestUser");
        Board board = new Board();
        testCard1 = board.getResourceDeck().getFirst();
        testCard2 = board.getResourceDeck().get(1);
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
        //terrainCard.flip();
        user.getCodex().setTerrain(terrainCard);
        user.drawCard(testCard1);
        user.placeCard(testCard1, "#1|1");
        user.getCodex().resourcesUpdater();
        assertEquals(2, user.getCodex().getMushrooms());
    }

    @Test
    void searchAvailablePositions() {
        user.getCodex().setTerrain(terrainCard);
        user.drawCard(testCard1);
        user.placeCard(testCard1, "#1|1");
        System.out.println(user.getCodex().searchAvailablePositions());
    }

    @Test
    void isValidPosition() {
        user.getCodex().setTerrain(terrainCard);
        user.drawCard(testCard1);
        user.drawCard(testCard2);
        user.placeCard(testCard1, "#1|1");
        user.placeCard(testCard2, "#0|2");
        System.out.println(user.getCodex().isValidPosition(testCard2, 0));
        System.out.println(user.getCodex().isValidPosition(testCard2, 1));
        System.out.println(user.getCodex().isValidPosition(testCard2, 2));
        System.out.println(user.getCodex().isValidPosition(testCard2, 3));
        assertFalse(user.getCodex().isValidPosition(testCard1, 3));
        assertFalse(user.getCodex().isValidPosition(terrainCard, 0));
        assertTrue(user.getCodex().isValidPosition(testCard2, 1));
    }

    @Test
    void countTouchedCards() {
    }

    @Test
    void searchCardWithPosition() {
        user.getCodex().setTerrain(terrainCard);
        user.getCodex().placeCard(testCard1, "#1|1");
        System.out.println(user.getCodex().searchCardWithPosition("#1|1"));
        System.out.println(user.getCodex().searchCardWithPosition("#0|0"));
    }

    @Test
    void placeCard() {
        user.getCodex().setTerrain(terrainCard);
        user.drawCard(testCard1);
        user.getCodex().placeCard(testCard1, "#1|1");
        assertEquals(testCard1.getId(), user.getCodex().searchCardWithPosition("#1|1").getId());
    }

    @Test
    void getRequirementResources() {
        user.getCodex().setResources(new int[]{4, 5, 6, 7, 5, 6, 7});
        assertEquals(4, user.getCodex().getRequirementResources()[0]);
        assertEquals(5, user.getCodex().getRequirementResources()[1]);
        assertEquals(6, user.getCodex().getRequirementResources()[2]);
        assertEquals(7, user.getCodex().getRequirementResources()[3]);
    }

}