package it.polimi.ingsw.server.model;

import it.polimi.ingsw.server.model.utils.card.ObjectiveCard;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import it.polimi.ingsw.server.model.utils.Board;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import it.polimi.ingsw.server.model.utils.card.TerrainCard;

import java.io.IOException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;


class UserTest {
    private User user, user2;
    private GameCard testCard1;
    private GameCard testCard2;
    private GameCard testCard3;
    private Board board;
    private TerrainCard terrainCard;

    @BeforeEach
    void setUp() throws IOException {
        user = new User("TestUser");
        user2 = new User("TestUser2");
        board = new Board();
        testCard1 = board.getResourceDeck().getFirst();
        testCard2 = board.getResourceDeck().get(1);
        testCard3 = board.getGoldDeck().getFirst();
        terrainCard = board.getTerrainDeck().getFirst();
    }

    @Test
    void removeCardFromHand() {
        user.addCardToHand(testCard1);
        user.addCardToHand(testCard2);
        assertEquals(2, user.getHand().size());

        user.removeCardFromHand(testCard1);
        assertEquals(1, user.getHand().size());
        assertFalse(user.getHand().contains(testCard1));

        user.removeCardFromHand(testCard2);
        assertEquals(0, user.getHand().size());
        assertFalse(user.getHand().contains(testCard2));
    }

    @Test
    void addCardToHand() {
        user.addCardToHand(testCard1);
        assertEquals(1, user.getHand().size());
        assertTrue(user.getHand().contains(testCard1));
    }

    @Test
    void drawCard() {
        user.drawCard(testCard1);
        assertEquals(1, user.getHand().size());
    }

    @Test
    void drawCardFromDeck() {
        user.drawCard(board.getResourceDeck());
        assertEquals(1, user.getHand().size());
        assertTrue(user.getHand().contains(testCard1));
    }

    @Test
    public void firstDraw() {
        user.firstDraw(board.getResourceDeck(), board.getGoldDeck());
        assertEquals(3, user.getHand().size());
    }

    @Test
    void checkHandRequirements() {
        user.addCardToHand(testCard1);
        user.addCardToHand(testCard2);
        user.addCardToHand(testCard3);
        user.checkHandRequirements();
        assertTrue(testCard1.isPlaceable());
        assertTrue(testCard2.isPlaceable());
        assertFalse(testCard3.isPlaceable());
    }

    @Test
    void placeCard() {
        user.getCodex().setTerrain(terrainCard);
        user.addCardToHand(testCard1);
        user.addCardToHand(testCard2);
        user.addCardToHand(testCard3);
        user.placeCard(testCard1, "#1|1");
        assertEquals(terrainCard.getTRCorner(), testCard1.getId());
        user.placeCard(testCard2, "#-1|1");
        assertEquals(terrainCard.getTLCorner(), testCard2.getId());
        // user.placeCard(testCard3, "#-1|-1");
        // assertEquals(terrainCard.getBLCorner(), testCard3.getId());
        user.placeCard(testCard3, "#1|-1");
        assertEquals(terrainCard.getBRCorner(), testCard3.getId());
    }

    @Test
    void selectSecreteObjectiveCard() {
        ArrayList<ObjectiveCard> secretObjectiveCards = new ArrayList<>();
        secretObjectiveCards.add(board.getObjectiveDeck().getFirst());
        secretObjectiveCards.add(board.getObjectiveDeck().getFirst());
        user.getCodex().setSecretObjectives(secretObjectiveCards);
        user.selectSecretObjectiveCard(1);
        assertEquals(secretObjectiveCards, user.getCodex().getSecretObjectiveCards());
    }

    @Test
    void getHand() {
        user.addCardToHand(testCard1);
        user.addCardToHand(testCard2);
        user.addCardToHand(testCard3);
        assertEquals(3, user.getHand().size());
        assertEquals(testCard1, user.getHand().get(0));
        assertEquals(testCard2, user.getHand().get(1));
        assertEquals(testCard3, user.getHand().get(2));
    }

    @Test
    void getGame() {
        Game game = user.getGame();
        assertEquals(game, user.getGame());
    }

    @Test
    void getInGame() {
        Game game = user.getGame();
        user.setGame(game);
        boolean inGame = user.getInGame();
        assertTrue(inGame);
    }

    @Test
    void setInGame() {
        boolean inGame = false;
        user.setInGame(inGame);
        assertEquals(inGame, user.getInGame());
    }

    @Test
    void getUsername() {
        assertEquals("TestUser", user.getUsername());
    }

    @Test
    void setUsername() {
        user.setUsername("betaUser");
        assertEquals("betaUser", user.getUsername());
    }

    @Test
    void getScore() {
        assertEquals(0, user.getScore());
    }

    @Test
    void setScore() {
        user.setScore(10);
        assertEquals(10, user.getScore());
    }

    @Test
    void getMaster() {
        assertFalse(user.getMaster());
        user.setMaster(true);
        assertTrue(user.getMaster());
    }

    @Test
    void setMaster() {
        user.setMaster(true);
        assertTrue(user.getMaster());
    }

    @Test
    void getTurnStartToken() {
        assertFalse(user.getTurnStartToken());
        user.setStartTurnToken(true);
        assertTrue(user.getTurnStartToken());
    }

    @Test
    void setStartTurnToken() {
        user.setStartTurnToken(true);
        assertTrue(user.getTurnStartToken());
    }

    @Test
    void getTurnToken() {
        assertFalse(user.getTurnToken());
        user.setTurnToken(true);
        assertTrue(user.getTurnToken());
    }

    @Test
    void setTurnToken() {
        user.setTurnToken(true);
        assertTrue(user.getTurnToken());
    }

    @Test
    void equalsSameObject() {
        User user = new User("testUser");
        boolean equals = user.equals(user);
        assertTrue(equals);
    }

    @Test
    void equalsNullObject() {
        boolean equals = user.equals(null);
        assertFalse(equals);
    }

    @Test
    void equalsDifferentClass() {
        boolean equals = user.equals(user2);
        assertFalse(equals);
    }

    @Test
    void equalsSameUsername() {
        user2.setUsername(user.getUsername());
        boolean equals = user.equals(user2);
        assertTrue(equals);
    }

    @Test
    void equalsDifferentUsername() {
        assertNotEquals(user, user2);
    }

    @Test
    void deserializeValidJson() {
        String json = "{\"username\":\"testUser1\"}";
        User user = User.deserialize(json);
        assertNotNull(user);
        assertEquals("testUser1", user.getUsername());
    }
}