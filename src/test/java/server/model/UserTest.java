package server.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import utils.card.Card;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {
    private User user;
    @BeforeEach
    void setUp() {
        user = new User("testUser");
    }
    @Test
    void testRemoveCardFromHand() {
        Card card1 = new Card();
        Card card2 = new Card();
        Card card3 = new Card();
        /*remove first card in the hand*/
        user.getHand()[0] = card1;
        user.getHand()[1] = card2;
        user.getHand()[2] = card3;
        user.removeCardFromHand(0);
        assertEquals(card2,user.getHand()[0]);
        assertEquals(card3,user.getHand()[1]);
        assertNull(user.getHand()[2]);
        /*remove second card in the hand*/
        user.getHand()[0] = card1;
        user.getHand()[1] = card2;
        user.getHand()[2] = card3;
        user.removeCardFromHand(1);
        assertNull(user.getHand()[2]);
        assertEquals(card1,user.getHand()[0]);
        assertEquals(card3,user.getHand()[1]);
        /*remove last card in the hand*/
        user.getHand()[0] = card1;
        user.getHand()[1] = card2;
        user.getHand()[2] = card3;
        user.removeCardFromHand(2);
        assertNull(user.getHand()[2]);
        assertEquals(card1,user.getHand()[0]);
        assertEquals(card2,user.getHand()[1]);
    }

    @Test
    void drawCard() {
        Card card = new Card();
        user.drawCard(card);
        assertEquals(card, user.getHand()[2]);
    }

    @Test
    void testDrawCard() {
    }

    @Test
    void placeCard() {
    }

    @Test
    void createCodex() {
    }

    @Test
    void setGame() {
        Game game = new Game();
        user.setGame(game);
        assertEquals(game, user.getGame());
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
    void setBoard() {
    }

    @Test
    void getUsername() {
        assertEquals("testUser", user.getUsername());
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
    void getHand() {
        Card card1 = new Card();
        user.getHand()[0] = card1;
        assertEquals(card1, user.getHand()[0]);
    }


    @Test
    void getTable() {
    }

    @Test
    void setTable() {
    }

    @Test
    void getObjectiveCard() {
        Card objectiveCard = user.getObjectiveCard();
        assertEquals(objectiveCard, user.getObjectiveCard());
    }

    @Test
    void setObjectiveCard() {
        user.setObjectiveCard(new Card());
        Card objectiveCard = user.getObjectiveCard();
        assertEquals(objectiveCard, user.getObjectiveCard());
    }
}