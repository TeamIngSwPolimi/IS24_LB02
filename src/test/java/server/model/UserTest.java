package server.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import server.model.utils.card.Card;
import server.model.utils.card.GameCard;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {
    private User user;
    private User user2;
    private List<GameCard> deck;
    private List<User> playerList;

    @BeforeEach
    public void setUp() {
        user = new User("testUser");
        user2 = new User("testUser2");
        deck = new ArrayList<>();
        playerList = new ArrayList<>();
        playerList.add(user);
        playerList.add(user2);
    }

    @Test
    public void testAddAndRemoveCardFromHand() {
        GameCard card = new GameCard();
        user.addCardToHand(card);
        user.addCardToHand(card);
        user.addCardToHand(card);
        Assertions.assertTrue(user.getHand().contains(card));
        //  user.removeCardFromHand(0);
        // user.removeCardFromHand(0);
        // user.removeCardFromHand(0);
        Assertions.assertFalse(user.getHand().contains(card));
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

    /*@Test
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
        //user.getHand()[0] = card1;
        // assertEquals(card1, user.getHand()[0]);
    }


    @Test
    void getTable() {
    }

    @Test
    void setTable() {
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