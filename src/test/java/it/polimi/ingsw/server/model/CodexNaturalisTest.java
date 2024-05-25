package it.polimi.ingsw.server.model;

import it.polimi.ingsw.server.model.utils.card.ObjectiveCard;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import it.polimi.ingsw.server.model.utils.Board;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import it.polimi.ingsw.server.model.utils.card.TerrainCard;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

@SuppressWarnings("SpellCheckingInspection")
class CodexNaturalisTest {
    private User user;
    private GameCard testCard1;
    private GameCard testCard2;
    private GameCard testCard3;
    private GameCard testCard4;
    private GameCard testCard5;
    private ObjectiveCard objectiveCard1;
    private ObjectiveCard objectiveCard2;
    private TerrainCard terrainCard;
    private Board board;
    /**
     * Sets up the test environment before each test method is executed.
     * Initializes a user, game cards, objective cards, terrain cards, and a game board.
     *
     * @throws IOException if an I/O error occurs.
     */
    @BeforeEach
    void setUp() throws IOException {
        user = new User("TestUser");
        board = new Board();
        testCard1 = board.getResourceDeck().getFirst();
        testCard2 = board.getResourceDeck().get(1);
        testCard3 = board.getGoldDeck().get(7);
        testCard4 = board.getResourceDeck().get(11);
        testCard5 = board.getResourceDeck().get(20);
        objectiveCard1 = board.getObjectiveDeck().get(8);
        objectiveCard2 = board.getObjectiveDeck().getFirst();
        terrainCard = board.getTerrainDeck().getFirst();
    }
    /**
     * Tests whether the field of the CodexNaturalis is not null.
     */
    @Test
    void fieldNotNull() {
        assertNotNull(user.getCodex());
    }
    /**
     * Tests the public objective points updater method.
     */
    @Test
    void publicObjectivePointsUpdater() { // CHECK
        user.getCodex().setTerrain(terrainCard);
        user.addCardToHand(testCard1);
        user.addCardToHand(testCard2);
        user.addCardToHand(testCard3);
        board.setObjectives(new ObjectiveCard[]{board.getObjectiveDeck().getFirst(), board.getObjectiveDeck().get(8)});
        user.placeCard(testCard1, "#1|1");
        user.placeCard(testCard2, "#2|2");
        user.placeCard(testCard3, "#3|3");
        user.getCodex().resourcesUpdater();
        board.publicObjectivePointsUpdater(user.getCodex());
        assertEquals(4, user.getCodex().getObjectivePoints());
    }
    /**
     * Tests the secret objective points updater method.
     */
    @Test
    void secretObjectivePointsUpdater() {
        user.getCodex().setTerrain(terrainCard);
        user.addCardToHand(testCard1);
        user.addCardToHand(testCard2);
        user.addCardToHand(testCard3);
        ArrayList<ObjectiveCard> objectiveCards = new ArrayList<>();
        objectiveCards.add(objectiveCard1);
        objectiveCards.add(objectiveCard2);
        user.getCodex().setSecretObjectives(objectiveCards);
        user.getCodex().setSecretObjective(0);
        user.placeCard(testCard1, "#1|1");
        user.placeCard(testCard2, "#2|2");
        user.getCodex().secretObjectivePointsUpdater();
        assertEquals(2, user.getCodex().getSecretObjectivePoints());
    }
    /**
     * Tests the resources updater method.
     */
    @Test
    void resourcesUpdater() {
        //terrainCard.flip();
        user.getCodex().setTerrain(terrainCard);
        user.drawCard(testCard1);
        user.placeCard(testCard1, "#1|1");
        user.getCodex().resourcesUpdater();
        assertEquals(2, user.getCodex().getMushrooms());
    }
    /**
     * Tests the isValidPosition method.
     */
    @Test
    void isValidPosition1() {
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
    void isValidPosition2() {
        user.getCodex().setTerrain(terrainCard);
        user.drawCard(testCard4);
        user.drawCard(testCard5);
        user.placeCard(testCard4, "#-1|1");
        user.placeCard(testCard5, "#1|1");
        System.out.println(user.getCodex().isValidPosition(testCard4, 1));
        System.out.println(user.getCodex().isValidPosition(testCard5, 0));
        System.out.println(Arrays.toString(terrainCard.getCorners()));
        System.out.println(Arrays.toString(testCard4.getCorners()));
        System.out.println(Arrays.toString(testCard5.getCorners()));
        assertTrue(user.getCodex().isValidPosition(testCard4, 1));
        assertTrue(user.getCodex().isValidPosition(testCard5, 0));
    }
      /**
     * Tests the countTouchedCards method.
     */
    @Test
    void countTouchedCards() {
        user.getCodex().setTerrain(terrainCard);
        user.drawCard(testCard1);
        user.placeCard(testCard1, "#1|1");
        user.drawCard(testCard2);
        user.placeCard(testCard2, "#2|2");
        assertEquals(2, user.getCodex().countTouchedCards("#1|1"));
    }
    /**
     * Tests the searchCardWithPosition method.
     */
    @Test
    void searchCardWithPosition() {
        user.getCodex().setTerrain(terrainCard);
        user.getCodex().placeCard(testCard1, "#1|1");
        System.out.println(user.getCodex().searchCardWithPosition("#1|1"));
        System.out.println(user.getCodex().searchCardWithPosition("#0|0"));
    }
    /**
     * Tests the placeCard method.
     */
    @Test
    void placeCard() {
        user.getCodex().setTerrain(terrainCard);
        user.drawCard(testCard1);
        user.getCodex().placeCard(testCard1, "#1|1");
        assertEquals(testCard1.getId(), user.getCodex().searchCardWithPosition("#1|1").getId());
    }
    /**
     * Tests the getRequirementResources method.
     */
    @Test
    void getRequirementResources() {
        user.getCodex().setResources(new int[]{4, 5, 6, 7, 5, 6, 7});
        assertEquals(4, user.getCodex().getRequirementResources()[0]);
        assertEquals(5, user.getCodex().getRequirementResources()[1]);
        assertEquals(6, user.getCodex().getRequirementResources()[2]);
        assertEquals(7, user.getCodex().getRequirementResources()[3]);
    }
    /**
     * Tests the getResources method.
     */
    @Test
    void getResources() {
        user.getCodex().setResources(new int[]{4, 5, 6, 7, 5, 6, 7});
        assertEquals(4, user.getCodex().getMushrooms());
        assertEquals(5, user.getCodex().getLeaves());
        assertEquals(6, user.getCodex().getWolves());
        assertEquals(7, user.getCodex().getButterflies());
        assertEquals(5, user.getCodex().getQuills());
        assertEquals(6, user.getCodex().getParchments());
        assertEquals(7, user.getCodex().getInkwells());
    }
    /**
     * Tests the getObjectivePoints method.
     */
    @Test
    void getObjectivePoints() {
        assertEquals(0, user.getCodex().getObjectivePoints());
        assertEquals(0, user.getCodex().getSecretObjectivePoints());
    }
    /**
    * Tests the {@code deserialize} method with valid JSON input.
    */
    @Test
    void Deserialize() {
        String json = "{"
                + "\"field\":[],"
                + "\"objectivePoints\":10,"
                + "\"secretObjectivePoints\":5,"
                + "\"secretObjectives\":[],"
                + "\"availablePositions\":[],"
                + "\"resources\":[1, 2, 3, 4, 5, 6, 7],"
                + "\"terrainCard\":null"
                + "}";
        CodexNaturalis codex = CodexNaturalis.deserialize(json);
        assertNotNull(codex);
        assertEquals(10, codex.getObjectivePoints());
        assertEquals(5, codex.getSecretObjectivePoints());
        assertTrue(codex.getField().isEmpty());
        assertTrue(codex.getSecretObjectiveCards().isEmpty());
        assertTrue(codex.getAvailablePositions().isEmpty());
        int[] expectedResources = {1, 2, 3, 4, 5, 6, 7};
        assertArrayEquals(expectedResources, codex.getResources());
        assertNull(codex.getTerrain());
    }
}