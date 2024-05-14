package it.polimi.ingsw.server;

import it.polimi.ingsw.server.model.utils.card.ObjectiveCard;
import it.polimi.ingsw.server.model.utils.card.TerrainCard;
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
    private GameCard card1;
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
        card1 = board.getResourceDeck().getFirst();
        Lobby lobby = new Lobby(players, player1, 2);
        gameController = new GameController(lobby);

    }

    @Test
    void flipCard() {
        gameController.flipCard(card);
        assertTrue(card.isFlipped());
    }

    @Test
    void drawCardFromDeck() {
        gameController.newGame();
        gameController.getCurrentPlayer().getCodex().setTerrain(gameController.getGame().getBoard().getTerrainDeck().getFirst());
        gameController.placeCard(gameController.getCurrentPlayer().getHand().getFirst(), "#1|1");
        User user = gameController.getCurrentPlayer();
        gameController.drawCard(card, board.getGoldDeck());
        assertEquals(3, user.getHand().size());
        assertTrue(user.getHand().contains(card));
    }

    @Test
    void drawCardFromTerrain() {
        gameController.newGame();
        gameController.getCurrentPlayer().getCodex().setTerrain(gameController.getGame().getBoard().getTerrainDeck().getFirst());
        gameController.placeCard(gameController.getCurrentPlayer().getHand().getFirst(), "#1|1");
        card1.setFlip(true);
        User user = gameController.getCurrentPlayer();
        gameController.drawCard(card1, board.getResourceDeck());
        assertEquals(3, user.getHand().size());
        assertTrue(user.getHand().contains(card1));
    }

    @Test
    void loadGame() {
        gameController.loadGame("autosave.json");
        assertEquals("testPlayer1", gameController.getGame().getLobby().getMaster().getUsername());
    }

    @Test
    void saveGame() {
        gameController.newGame();
        gameController.saveGame(true);
        assertEquals("testPlayer1", gameController.getGame().getLobby().getMaster().getUsername());
    }

    @Test
    void newGame() {
        assertNotNull(gameController.getGame());
        gameController.newGame();
        assertNotNull(gameController.getOrderedPlayers());
        assertNotNull(gameController.getGame().getBoard().getFlippedGoldCards());
        assertNotNull(gameController.getGame().getBoard().getFlippedResourceCards());
        assertNotNull(gameController.getCurrentPlayer());
    }


    @Test
    void getGame() {
        assertFalse(gameController.getGame().isEnding());
        assertEquals(2, gameController.getGame().getLobby().getLobbySize());
    }

    @Test
    void getOrderedPlayers() {
        assertTrue(gameController.getOrderedPlayers().contains(player1));
        assertTrue(gameController.getOrderedPlayers().contains(player2));
    }

    @Test
    void setOrderedPlayers() {
        gameController.setOrderedPlayers(players);
        assertEquals(players, gameController.getOrderedPlayers());
    }

    @Test
    void endGame() {
        gameController.newGame();
        gameController.getGame().getLobby().getMaster().setScore(19);
        gameController.endGame();
        assertEquals(player1, gameController.getOrderedPlayers().getFirst());
    }

    @Test
    void flipTerrain() {
        gameController.newGame();
        TerrainCard test = gameController.getCurrentPlayer().getCodex().getTerrain();
        test.flip();
        assertTrue(test.isFlipped());
        gameController.flipTerrain(test.isFlipped(), player1);
        assertEquals(test, gameController.getCurrentPlayer().getCodex().getTerrain());
    }

    @Test
    void secretObjectiveSelection() {
        gameController.newGame();
        ObjectiveCard test = gameController.getCurrentPlayer().getCodex().getSecretObjectiveCards().get(1);
        gameController.secretObjectiveSelection(gameController.getCurrentPlayer(), 1);
        assertEquals(test, gameController.getCurrentPlayer().getCodex().getSecretObjective());
    }

    @Test
    void handleFlippedCardDraw() {
        gameController.newGame();
        gameController.handleFlippedCardDraw(card, board.getGoldDeck(), gameController.getCurrentPlayer(), board);
        assertTrue(gameController.getCurrentPlayer().getHand().contains(card));
        gameController.handleFlippedCardDraw(card1, board.getResourceDeck(), gameController.getCurrentPlayer(), board);
        assertTrue(gameController.getCurrentPlayer().getHand().contains(card1));
    }
}