package it.polimi.ingsw.server.model;

import it.polimi.ingsw.server.model.utils.Board;
import it.polimi.ingsw.server.model.utils.card.ObjectiveCard;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import it.polimi.ingsw.server.model.utils.card.GameCard;

import java.io.IOException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

@SuppressWarnings("SpellCheckingInspection")
class GameTest {
    private User user;
    private Game game;
    private ObjectiveCard objectiveCard1;
    private ObjectiveCard objectiveCard2;
    private ArrayList<User> players;
    private Board board;

    /**
     * Sets up the test environment before each test method is executed.
     * Initializes users, a game board, objective cards, and a lobby with players.
     *
     * @throws IOException if an I/O error occurs during setup
     */
    @BeforeEach
    public void setUp() throws IOException {
        user = new User("TestUser");
        User user1 = new User("Soscaso");
        User user2 = new User("Sas");
        board = new Board();
        objectiveCard1 = board.getObjectiveDeck().get(0);
        objectiveCard2 = board.getObjectiveDeck().get(1);
        players = new ArrayList<>();
        players.add(user);
        players.add(user1);
        players.add(user2);
        Lobby lobby = new Lobby(players, 0, 3);
        game = new Game(lobby);
    }

    /**
     * Tests the {@code getBoard} method.
     * It ensures that the game board is correctly retrieved.
     */
    @Test
    void getBoard() {
        game.getBoard().setObjectives(new ObjectiveCard[]{objectiveCard1, objectiveCard2});
        assertEquals(objectiveCard1, game.getBoard().getObjectiveCards()[0]);
        assertEquals(objectiveCard2, game.getBoard().getObjectiveCards()[1]);

    }

    /**
     * Tests the {@code setBoard} method.
     * It verifies that the game board is correctly set.
     *
     * @throws IOException if an error occurs
     */
    @Test
    void setBoard() throws IOException {
        Board board1 = new Board();
        board1.setObjectives(new ObjectiveCard[]{objectiveCard2, objectiveCard1});
        game.setBoard(board1);
        assertEquals(objectiveCard2, game.getBoard().getObjectiveCards()[0]);
        assertEquals(objectiveCard1, game.getBoard().getObjectiveCards()[1]);
    }

    /**
     * Tests the {@code getLobby} method.
     * It checks if the lobby associated with the game is correctly retrieved.
     */
    @Test
    void getLobby() {
        assertEquals(3, game.getLobby().getPlayers().size());
    }

    /**
     * Tests the {@code setLobby} method.
     * It ensures that the lobby associated with the game is correctly set.
     */
    @Test
    void setLobby() {
        players.remove(2);
        Lobby lobby1 = new Lobby(players, 0, 2);
        game.setLobby(lobby1);
        assertEquals(lobby1, game.getLobby());
    }

    /**
     * Tests the {@code getPlayerField} method.
     * It verifies that the field of a player's codex is correctly retrieved.
     */
    @Test
    void getPlayerField() {
        user.getCodex().addCardTable(new GameCard("mr7", "src/main/resource/images/cards/resource/mr7.png", "src/main/resource/images/cards/resource/mrb", new String[]{" ", "M", " ", "N"}, "sm1"));
        assertEquals(user.getCodex().getField().getFirst().getId(), game.getPlayerCodex(user).getField().getFirst().getId());
    }

    /**
     * Tests the {@code getPlayers} method.
     * It checks if the list of players in the game is correctly retrieved.
     */
    @Test
    void getPlayers() {
        assertEquals(players, game.getPlayers());
    }

    /**
     * Tests the {@code isEnding} method.
     * It ensures that the ending status of the game is correctly retrieved.
     */
    @Test
    void isEnding() {
        assertFalse(game.isEnding());
    }

    /**
     * Tests the {@code setIsEnding} method.
     * It verifies that the ending status of the game is correctly set.
     */
    @Test
    void setIsEnding() {
        game.setIsEnding(true);
        assertTrue(game.isEnding());
    }
    /**
    * Tests the {@code deserialize} method with valid JSON input.
    */
    @Test
    void Deserialize() {
        Lobby mockLobby = new Lobby();
        ArrayList<User> mockPlayers = new ArrayList<>();
        mockPlayers.add(new User("player1"));
        mockPlayers.add(new User("player2"));
        mockLobby.setPlayers(mockPlayers);
        String json = "{"
                + "\"isEnding\":false,"
                + "\"board\":null,"
                + "\"lobby\":{"
                + "\"players\":[{\"username\":\"player1\"},{\"username\":\"player2\"}]"
                + "}"
                + "}";
        Game game = Game.deserialize(json);
        assertNotNull(game);
        assertFalse(game.isEnding());
        assertNotNull(game.getLobby());
        assertEquals(2, game.getLobby().getPlayers().size());
        assertEquals("player1", game.getLobby().getPlayers().get(0).getUsername());
        assertEquals("player2", game.getLobby().getPlayers().get(1).getUsername());
    }
}