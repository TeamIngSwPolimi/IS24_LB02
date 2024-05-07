package it.polimi.ingsw.server;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import it.polimi.ingsw.server.model.Lobby;
import it.polimi.ingsw.server.model.User;
import it.polimi.ingsw.server.model.utils.Board;
import it.polimi.ingsw.server.model.utils.card.GameCard;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.ArrayList;

public class GameControllerTest {

    private GameController gameController;
    private GameCard card;
    private ArrayList<User> players;
    private User player1;
    private User player2;
    private Board board;

    @BeforeEach
    void setUp() throws IOException {
        players = new ArrayList<>();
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
        assertTrue(card.isFlipped());
    }

    @Test
    void drawCard() {
        gameController.newGame();
        gameController.getCurrentPlayer().getCodex().setTerrain(gameController.getGame().getBoard().getTerrainDeck().getFirst());
        gameController.placeCard(gameController.getCurrentPlayer().getHand().getFirst(), "#1|1");
        gameController.drawCard(card, board.getResourceDeck());
        assertEquals(3, gameController.getCurrentPlayer().getHand().size());
    }


    @Test
    void loadGame() {
    }

    @Test
    void saveGame() {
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