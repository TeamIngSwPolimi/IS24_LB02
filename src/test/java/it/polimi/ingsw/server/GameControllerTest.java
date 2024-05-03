package it.polimi.ingsw.server;

import it.polimi.ingsw.server.GameController;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import it.polimi.ingsw.server.model.Lobby;
import it.polimi.ingsw.server.model.User;
import it.polimi.ingsw.server.model.utils.Board;
import it.polimi.ingsw.server.model.utils.card.GameCard;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

public class GameControllerTest {

    private GameController gameController;
    private GameCard card;
    private ArrayList<User> players = new ArrayList<>();
    private User player1;
    private User player2;
    private Board board;

    @BeforeEach
    void setUp() {

        player1 = new User("testPlayer1");
        player2 = new User("testPlayer2");
        players.add(player1);
        players.add(player2);
        board = new Board();
        card = board.getGoldDeck().getFirst();
        Lobby lobby = new Lobby(players, player1, 2);
        gameController = new GameController(lobby);

    }

    @Test
    void flipCard() {
        gameController.flipCard(card);
        assertTrue(card.getFlipped());
    }

    /*@Test
    void drawCard() {
        gameController.newGame();
        gameController.drawCard(card, board.getResourceDeck());
        assertTrue(gameController.getCurrentPlayer().getHand().contains(card));
        assertFalse(board.getGoldDeck().contains(card));
    }

     */


    @Test
    void loadGame() {
    }

    @Test
    void saveGame() {
        gameController.newGame();
        gameController.saveGame(true);
    }

    @Test
    void newGame() {
        assertNotNull(gameController.getGame());
        gameController.newGame();
        assertNotNull(gameController.getOrderedPlayers());
        assertNotNull(gameController.getCurrentPlayer());
    }

    @Test
    void placeCard() {
    }


    @Test
    void secretObjectiveSelection() {
    }

    @Test
    void getGame() {
    }

    @Test
    void getOrderedPlayers() {
    }

}