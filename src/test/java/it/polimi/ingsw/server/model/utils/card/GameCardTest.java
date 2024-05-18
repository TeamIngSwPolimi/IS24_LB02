package it.polimi.ingsw.server.model.utils.card;

import it.polimi.ingsw.server.model.utils.card.GameCard;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import it.polimi.ingsw.server.model.User;
import it.polimi.ingsw.server.model.utils.Board;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class GameCardTest {

    private User user;
    private GameCard testCard1;
    /**
     * Sets up the test environment before each test method execution.
     * Initializes a user and retrieves a GameCard from the Board.
     *
     * @throws IOException if an I/O error occurs while setting up the test environment
     */
    @BeforeEach
    public void setUp() throws IOException {
        user = new User("TestUser");
        Board board = new Board();
        testCard1 = board.getGoldDeck().getFirst();
    }
    /**
     * Tests the updatePosition method of the GameCard class.
     * It verifies that the position is correctly updated based on the provided differences in X and Y coordinates.
     */
    @Test
    void updatePosition() {
        String startingPosition = "#3|4";
        int xDifference = 2;
        int yDifference = 3;
        String newPosition = GameCard.updatePosition(startingPosition, xDifference, yDifference);
        assertEquals("#5|7", newPosition);
    }
    /**
     * Tests the checkRequirements method of the GameCard class.
     * It verifies that the requirements check is performed correctly for both false and true scenarios.
     */
    @Test
    void checkRequirements() {
        for (int i = 0; i < 7; i++) {
            System.out.println(user.getCodex().getResources()[i]);
        }
        //test false
        assertFalse(testCard1.checkRequirements(user.getCodex().getResources()));
        //test true
        user.getCodex().setResources(new int[]{9, 9, 9, 9, 9, 9, 9});
        for (int i = 0; i < 7; i++) {
            System.out.println(user.getCodex().getResources()[i]);
        }
        assertTrue(testCard1.checkRequirements(user.getCodex().getResources()));
    }
    /**
     * Tests the getX method of the GameCard class.
     * It verifies that the X coordinate is correctly extracted from the provided position string.
     */
    @Test
    void getX() {
        String position = "#3|4";
        int x = GameCard.getX(position);
        assertEquals(3, x);
    }
    /**
     * Tests the getY method of the GameCard class.
     * It verifies that the Y coordinate is correctly extracted from the provided position string.
     */
    @Test
    void getY() {
        String position = "#3|4";
        int y = GameCard.getY(position);
        assertEquals(4, y);
    }
    /**
     * Tests the setFlip method of the GameCard class.
     * It verifies that the flip status of the GameCard is correctly set.
     */
    @Test
    void setFlip() {
        GameCard gameCard = new GameCard();
        gameCard.setFlip(true);
        assertTrue(gameCard.isFlipped());
    }
    /**
     * Tests the setCorners method of the GameCard class.
     * It verifies that the corners of the GameCard are correctly set.
     */
    @Test
    void setCorners() {
        GameCard gameCard = new GameCard();
        String[] corners = {"TL", "TR", "BL", "BR"};
        gameCard.setCorners(corners);
        assertArrayEquals(corners, gameCard.getCorners());
    }
    /**
     * Tests the deserialize method of the GameCard class.
     * It verifies that a GameCard object is correctly deserialized from a JSON string.
     */
    @Test
    void deserialize() {
        String json = "{\"id\":\"G1\", \"frontUrl\":\"front.jpg\", \"backUrl\":\"back.jpg\", \"corners\":[\"TL\", \"TR\", \"BL\", \"BR\"], \"missionId\":\"mission1\"}";
        GameCard gameCard = GameCard.deserialize(json);
        assertNotNull(gameCard);
        assertEquals("G1", gameCard.getId());
        assertEquals("front.jpg", gameCard.getFrontUrl());
        assertEquals("back.jpg", gameCard.getBackUrl());
        assertArrayEquals(new String[]{"TL", "TR", "BL", "BR"}, gameCard.getCorners());
        assertEquals("mission1", gameCard.getMissionId());
    }
}