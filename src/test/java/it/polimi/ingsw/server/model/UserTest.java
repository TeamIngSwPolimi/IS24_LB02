package it.polimi.ingsw.server.model;

import it.polimi.ingsw.server.model.utils.Board;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import it.polimi.ingsw.server.model.utils.card.ObjectiveCard;
import it.polimi.ingsw.server.model.utils.card.TerrainCard;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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

    /**
     * Sets up the necessary objects and variables before each test.
     *
     * @throws IOException if an I/O error occurs
     */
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

    /**
     * Tests the {@code removeCardFromHand} method.
     * It ensures that cards are correctly removed from the user's hand.
     */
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

    /**
     * Tests the {@code addCardToHand} method.
     * It verifies that cards are correctly added to the user's hand.
     */
    @Test
    void addCardToHand() {
        user.addCardToHand(testCard1);
        assertEquals(1, user.getHand().size());
        assertTrue(user.getHand().contains(testCard1));
    }

    /**
     * Tests the {@code drawCard} method.
     * It checks if a card is successfully drawn and added to the user's hand.
     */
    @Test
    void drawCard() {
        user.drawCard(testCard1);
        assertEquals(1, user.getHand().size());
    }

    /**
     * Tests the {@code drawCardFromDeck} method.
     * It verifies that a card is successfully drawn from the deck and added to the user's hand.
     */
    @Test
    void drawCardFromDeck() {
        user.drawCard(board.getResourceDeck());
        assertEquals(1, user.getHand().size());
        assertTrue(user.getHand().contains(testCard1));
    }

    /**
     * Tests the {@code firstDraw} method.
     * It verifies that the user's hand is correctly initialized with cards from the resource and gold decks.
     */
    @Test
    public void firstDraw() {
        user.firstDraw(board.getResourceDeck(), board.getGoldDeck());
        assertEquals(3, user.getHand().size());
    }

    /**
     * Tests the {@code checkHandRequirements} method.
     * It checks if the requirements for placing cards in the user's hand are correctly evaluated.
     */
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

    /**
     * Tests the {@code placeCard} method.
     * It ensures that cards are correctly placed on the board by the user.
     */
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

    /**
     * Tests the {@code selectSecreteObjectiveCard} method.
     * It verifies that a secret objective card is correctly selected by the user.
     */
    @Test
    void selectSecreteObjectiveCard() {
        ArrayList<ObjectiveCard> secretObjectiveCards = new ArrayList<>();
        secretObjectiveCards.add(board.getObjectiveDeck().getFirst());
        secretObjectiveCards.add(board.getObjectiveDeck().getFirst());
        user.getCodex().setSecretObjectives(secretObjectiveCards);
        user.selectSecretObjectiveCard(1);
        assertEquals(secretObjectiveCards, user.getCodex().getSecretObjectiveCards());
    }

    /**
     * Tests the {@code getHand} method.
     * It checks if the user's hand is correctly retrieved.
     */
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

    /**
     * Tests the {@code getGame} method.
     * It verifies that the game associated with the user is correctly retrieved.
     */
    @Test
    void getGame() {
        Game game = user.getGame();
        assertEquals(game, user.getGame());
    }

    /**
     * Tests the {@code getInGame} method.
     * It checks if the user's in-game status is correctly retrieved.
     */
    @Test
    void getInGame() {
        Game game = user.getGame();
        user.setGame(game);
        boolean inGame = user.getInGame();
        assertTrue(inGame);
    }

    /**
     * Tests the {@code setInGame} method.
     * It verifies that the user's in-game status is correctly set.
     */
    @Test
    void setInGame() {
        boolean inGame = false;
        user.setInGame(inGame);
        assertEquals(inGame, user.getInGame());
    }

    /**
     * Tests the {@code getUsername} method.
     * It ensures that the username of the user is correctly retrieved.
     */
    @Test
    void getUsername() {
        assertEquals("TestUser", user.getUsername());
    }

    /**
     * Tests the {@code setUsername} method.
     * It verifies that the username of the user is correctly set.
     */
    @Test
    void setUsername() {
        user.setUsername("betaUser");
        assertEquals("betaUser", user.getUsername());
    }

    /**
     * Tests the {@code getScore} method.
     * It checks if the score of the user is correctly retrieved.
     */
    @Test
    void getScore() {
        assertEquals(0, user.getScore());
    }

    /**
     * Tests the {@code setScore} method.
     * It ensures that the score of the user is correctly set.
     */
    @Test
    void setScore() {
        user.setScore(10);
        assertEquals(10, user.getScore());
    }

    /**
     * Tests the {@code getMaster} method.
     * It verifies that the master status of the user is correctly retrieved.
     */
    @Test
    void isMaster() {
        assertFalse(user.isMaster());
        user.setMaster(true);
        assertTrue(user.isMaster());
    }

    /**
     * Tests the {@code setMaster} method.
     * It ensures that the master status of the user is correctly set.
     */
    @Test
    void setMaster() {
        user.setMaster(true);
        assertTrue(user.isMaster());
    }

    /**
     * Tests the {@code getTurnStartToken} method.
     * It checks if the turn start token of the user is correctly retrieved.
     */
    @Test
    void getTurnStartToken() {
        assertFalse(user.getTurnStartToken());
        user.setStartTurnToken(true);
        assertTrue(user.getTurnStartToken());
    }

    /**
     * Tests the {@code setStartTurnToken} method.
     * It verifies that the turn start token of the user is correctly set.
     */
    @Test
    void setStartTurnToken() {
        user.setStartTurnToken(true);
        assertTrue(user.getTurnStartToken());
    }

    /**
     * Tests the {@code getTurnToken} method.
     * It ensures that the turn token of the user is correctly retrieved.
     */
    @Test
    void getTurnToken() {
        assertFalse(user.getTurnToken());
        user.setTurnToken(true);
        assertTrue(user.getTurnToken());
    }

    /**
     * Tests the {@code setTurnToken} method.
     * It checks if the turn token of the user is correctly set.
     */
    @Test
    void setTurnToken() {
        user.setTurnToken(true);
        assertTrue(user.getTurnToken());
    }

    /**
     * Tests the {@code equals} method when comparing the user with itself.
     * It verifies that the user is considered equal to itself.
     */
    @Test
    void equalsSameObject() {
        User user = new User("testUser");
        boolean equals = user.equals(user);
        assertTrue(equals);
    }

    /**
     * Tests the {@code equals} method when comparing the user with a null object.
     * It ensures that the user is not considered equal to a null object.
     */
    @Test
    void equalsNullObject() {
        boolean equals = user.equals(null);
        assertFalse(equals);
    }

    /**
     * Tests the {@code equals} method when comparing the user with an object of a different class.
     * It checks that the user is not considered equal to an object of a different class.
     */
    @Test
    void equalsDifferentClass() {
        boolean equals = user.equals(user2);
        assertFalse(equals);
    }

    /**
     * Tests the {@code equals} method when comparing the user with another user having the same username.
     * It verifies that the user is considered equal to another user with the same username.
     */
    @Test
    void equalsSameUsername() {
        user2.setUsername(user.getUsername());
        boolean equals = user.equals(user2);
        assertTrue(equals);
    }

    /**
     * Tests the {@code equals} method when comparing the user with another user having a different username.
     * It ensures that the user is not considered equal to another user with a different username.
     */
    @Test
    void equalsDifferentUsername() {
        assertNotEquals(user, user2);
    }

    /**
     * Tests the {@code deserialize} method with valid JSON input.
     * It checks if a valid JSON string representing a user can be deserialized correctly.
     */
    @Test
    void deserializeValidJson() {
        String json = "{\"username\":\"testUser1\"}";
        User user = User.deserialize(json);
        assertNotNull(user);
        assertEquals("testUser1", user.getUsername());
    }

    @Test
    void getIsAbleToPlace() {
        assertTrue(user.getIsAbleToPlace());
    }

    @Test
    void setIsAbleToPlace() {
        user.setIsAbleToPlace(false);
        assertFalse(user.getIsAbleToPlace());
    }

    @Test
    void getSpiedPlayer() {
        user.setSpiedPlayer(user2);
        assertEquals(user2, user.getSpiedPlayer());
    }

    @Test
    void getGameClosed() {
        assertFalse(user.getGameClosed());
    }

    @Test
    void setGameClosed() {
        user.setGameClosed(true);
        assertTrue(user.getGameClosed());
    }

    @Test
    void getPositionSpiedPlayerInLobby() {
        user.setPositionSpiedPlayerInLobby(2);
        assertEquals(2, user.getPositionSpiedPlayerInLobby());
    }

    @Test
    void setHand(){
        ArrayList<GameCard> hand=new ArrayList<>();
        hand.add(testCard1);
        hand.add(testCard2);
        hand.add(testCard3);
        user.setHand(hand);
        assertEquals(hand, user.getHand());
    }

    @Test
    void setCodex(){
        CodexNaturalis codex1=new CodexNaturalis();
        codex1.setResources(new int[] {1,1,1,3,1,1,1});
        user.setCodex(codex1);
        assertEquals(1,user.getCodex().getMushrooms());
        assertEquals(3,user.getCodex().getButterflies());
    }
}