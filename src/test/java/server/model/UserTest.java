package server.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import server.model.utils.Board;
import server.model.utils.card.Card;
import server.model.utils.card.GameCard;
import server.model.utils.card.ObjectiveCard;
import server.model.utils.card.TerrainCard;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {
    private User user;
    private GameCard testCard1;
    private GameCard testCard2;
    private GameCard testCard3;
    private Board board;

    @BeforeEach
    public void setUp() {
        user = new User("TestUser");
        testCard1 = new GameCard("mg1", "gafwegwerg", "gsndfwoegbnep", new String[]{"W", "W", "L", "M"}, "sm1");
        testCard2 = new GameCard("mr1", "gafwegwergf", "gsndfwoegbnepf", new String[]{"W", "W", "M", "M"}, "sm2");
        testCard3 = new GameCard("mr2", "gafwegwergfs", "gsndfwoegbnepfs", new String[]{"W", "W", "M", "M"}, "sm3");
        board = new Board();
    }

    @Test
    public void testAddCardToHand() {
        user.addCardToHand(testCard1);
        assertEquals(1, user.getHand().size());
        assertTrue(user.getHand().contains(testCard1));
    }

    @Test
    public void testRemoveCardFromHand() {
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
    public void testDrawCard() {
        List<GameCard> deck = new ArrayList<>();
        deck.add(testCard1);
        deck.add(testCard2);

        user.drawCard(deck);
        assertEquals(1, user.getHand().size());
        assertTrue(user.getHand().contains(testCard1));
    }

    @Test
    public void testFirstDraw() {
        user.firstDraw(board.getResourceDeck(), board.getGoldDeck());
        assertEquals(3, user.getHand().size());
    }


    @Test
    void placeCard() {
    }

    @Test
    void createCodex() {
    }

   /* @Test
    void setGame() {
        Game game = new Game(2,playerList,user,43141);
        user.setGame(game);
        assertEquals(game, user.getGame());
    }*/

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
    void getHand() {
        Card card1 = new GameCard();
        //user.getHand()[0] = card1;
        // assertEquals(card1, user.getHand()[0]);
    }

    @Test
    void getObjectiveCard() {
        //  Card objectiveCard = user.getObjectiveCard();
        // assertEquals(objectiveCard, user.getObjectiveCard());
    }

    /*@Test
    void setObjectiveCard() {
        user.setObjectiveCard(new Card());
        Card objectiveCard = user.getObjectiveCard();
        assertEquals(objectiveCard, user.getObjectiveCard());
    }*/
}