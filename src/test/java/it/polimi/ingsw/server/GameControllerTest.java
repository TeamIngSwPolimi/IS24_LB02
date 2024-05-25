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
    private GameCard card2;
    private GameCard card3;
    private ObjectiveCard objectiveCard;
    private ObjectiveCard objectiveCard1;
    private TerrainCard terrainCard;
    private ArrayList<User> players;
    private ArrayList <ObjectiveCard> objectiveCards;
    private User player1;
    private User player2;
    private Board board;
    private ObjectiveCard[] publicards;

    /**
     * Sets up the test environment before each test case.
     * It initializes necessary objects and dependencies.
     *
     * @throws IOException if an I/O error occurs during setup
     */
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
        card2 = board.getResourceDeck().get(1);
        card3 = board.getResourceDeck().get(2);
        objectiveCard = board.getObjectiveDeck().getFirst();
        objectiveCard1 = board.getObjectiveDeck().get(1);
        terrainCard = board.getTerrainDeck().getFirst();
        Lobby lobby = new Lobby(players, 0, 2);
        gameController = new GameController(lobby);
        objectiveCards = new ArrayList<>();
        objectiveCards.add(objectiveCard);
        objectiveCards.add(objectiveCard1);
        publicards=new ObjectiveCard[2];
        publicards[0]=objectiveCard1;
        publicards[1]=board.getObjectiveDeck().get(2);
    }

    /**
     * Tests the {@code flipCard} method, which flips a game card.
     */
    @Test
    void flipCard() {
        gameController.flipCard(card);
        assertTrue(card.isFlipped());
    }

    /**
     * Tests the {@code drawCardFromDeck} method, which draws a card from the deck.
     */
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

    /**
     * Tests the {@code drawCardFromTerrain} method, which draws a card from the terrain.
     */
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

    /**
     * Tests the {@code loadGame} method, which loads a game state from a file.
     */
    @Test
    void loadGame() {
        gameController.loadGame("autosave.json");
        assertEquals("testPlayer1", gameController.getGame().getLobby().getMaster().getUsername());
    }

    /**
     * Tests the {@code saveGame} method, which saves the current game state to a file.
     */
    @Test
    void saveGame() {
        gameController.newGame();
        gameController.saveGame(true);
        assertEquals("testPlayer1", gameController.getGame().getLobby().getMaster().getUsername());
    }

    /**
     * Tests the {@code newGame} method, which starts a new game.
     */
    @Test
    void newGame() {
        assertNotNull(gameController.getGame());
        gameController.newGame();
        assertNotNull(gameController.getOrderedPlayers());
        assertNotNull(gameController.getGame().getBoard().getFlippedGoldCards());
        assertNotNull(gameController.getGame().getBoard().getFlippedResourceCards());
        assertNotNull(gameController.getCurrentPlayer());
    }

    /**
     * Tests the {@code getGame} method, which retrieves the current game state.
     * It verifies that the game is not ending and checks the lobby size.
     */
    @Test
    void getGame() {
        assertFalse(gameController.getGame().isEnding());
        assertEquals(2, gameController.getGame().getLobby().getLobbySize());
    }

    /**
     * Tests the {@code getOrderedPlayers} method, which retrieves the ordered list of players.
     * It verifies that both players are contained in the list.
     */
    @Test
    void getOrderedPlayers() {
        assertTrue(gameController.getOrderedPlayers().contains(player1));
        assertTrue(gameController.getOrderedPlayers().contains(player2));
    }

    /**
     * Tests the {@code setOrderedPlayers} method, which sets the ordered list of players.
     * It verifies that the set list matches the expected list of players.
     */
    @Test
    void setOrderedPlayers() {
        gameController.setOrderedPlayers(players);
        assertEquals(players, gameController.getOrderedPlayers());
    }

    /**
     * Tests the {@code endGame} method, which concludes the current game.
     * It simulates the end game scenario and ensures that the correct player is at the top of the player list.
     */
    @Test
    void endGame() {
        gameController.newGame();
        gameController.getGame().getLobby().getMaster().setScore(1);
        gameController.getGame().getLobby().getMaster().getCodex().setTerrain(terrainCard);
        gameController.getGame().getLobby().getMaster().getCodex().setSecretObjectives(objectiveCards);
        gameController.getGame().getLobby().getMaster().getCodex().setSecretObjective(0);
        System.out.println(gameController.getGame().getLobby().getMaster().getCodex().getSecretObjective());
        assertEquals(objectiveCard, gameController.getGame().getLobby().getMaster().getCodex().getSecretObjective());
        gameController.getGame().getBoard().setObjectives(publicards);
        System.out.println(gameController.getGame().getLobby().getMaster().getScore());
        gameController.getGame().getLobby().getMaster().addCardToHand(card1);
        gameController.getGame().getLobby().getMaster().addCardToHand(card2);
        gameController.getGame().getLobby().getMaster().addCardToHand(card3);
        gameController.getGame().getLobby().getMaster().placeCard(card1,"#1|1");
        gameController.getGame().getLobby().getMaster().placeCard(card2,"#2|2");
        gameController.getGame().getLobby().getMaster().placeCard(card3,"#3|3");
        gameController.endGame();
        assertEquals(player1, gameController.getOrderedPlayers().getFirst());
        assertEquals(3,gameController.getGame().getLobby().getMaster().getScore());
    }

    /**
     * Tests the {@code flipTerrain} method, which flips a terrain card.
     * It verifies that the terrain card is successfully flipped and retains its state after flipping.
     */
    @Test
    void flipTerrain() {
        gameController.newGame();
        TerrainCard test = gameController.getCurrentPlayer().getCodex().getTerrain();
        test.flip();
        assertTrue(test.isFlipped());
        gameController.flipTerrain(test.isFlipped(), player1);
        assertEquals(test, gameController.getCurrentPlayer().getCodex().getTerrain());
    }

    /**
     * Tests the {@code secretObjectiveSelection} method, which selects a secret objective for a player.
     * It verifies that the selected secret objective matches the expected one for the player.
     */
    @Test
    void secretObjectiveSelection() {
        gameController.newGame();
        ObjectiveCard test = gameController.getCurrentPlayer().getCodex().getSecretObjectiveCards().get(1);
        gameController.secretObjectiveSelection(gameController.getCurrentPlayer(), 1);
        assertEquals(test, gameController.getCurrentPlayer().getCodex().getSecretObjective());
    }

    /**
     * Tests the {@code handleFlippedCardDraw} method, which handles drawing a card from a flipped deck.
     * It verifies that the drawn card is added to the player's hand.
     */
    @Test
    void handleFlippedCardDraw() {
        gameController.newGame();
        gameController.handleFlippedCardDraw(card, board.getGoldDeck(), gameController.getCurrentPlayer(), board);
        assertTrue(gameController.getCurrentPlayer().getHand().contains(card));
        gameController.handleFlippedCardDraw(card1, board.getResourceDeck(), gameController.getCurrentPlayer(), board);
        assertTrue(gameController.getCurrentPlayer().getHand().contains(card1));
    }
    /**
     * Tests the {@code isEnded()}
     * This test verifies that the game is not ended when the {@code isEnded()} method is called.
     * The {@code assertFalse} assertion is used to ensure that the {@code isEnded()} method
     */
    @Test
    void isEnded(){
        assertFalse(gameController.isEnded());
    }
}