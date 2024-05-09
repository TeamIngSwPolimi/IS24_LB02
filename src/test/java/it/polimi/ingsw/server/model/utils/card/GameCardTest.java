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

    @BeforeEach
    public void setUp() throws IOException {
        user = new User("TestUser");
        Board board = new Board();
        testCard1 = board.getGoldDeck().getFirst();
    }

    @Test
    void updatePosition() {
        String startingPosition = "#3|4";
        int xDifference = 2;
        int yDifference = 3;
        String newPosition = GameCard.updatePosition(startingPosition, xDifference, yDifference);
        assertEquals("#5|7", newPosition);
    }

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

    @Test
    void getX() {
        String position = "#3|4";
        int x = GameCard.getX(position);
        assertEquals(3, x);
    }

    @Test
    void getY() {
        String position = "#3|4";
        int y = GameCard.getY(position);
        assertEquals(4, y);
    }
    @Test
    void setFlip() {
        GameCard gameCard = new GameCard();
        gameCard.setFlip(true);
        assertTrue(gameCard.isFlipped());
    }

    @Test
    void setCorners() {
        GameCard gameCard = new GameCard();
        String[] corners = {"TL", "TR", "BL", "BR"};
        gameCard.setCorners(corners);
        assertArrayEquals(corners, gameCard.getCorners());
    }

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