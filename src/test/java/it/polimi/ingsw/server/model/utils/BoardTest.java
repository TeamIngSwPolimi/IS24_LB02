package it.polimi.ingsw.server.model.utils;

import it.polimi.ingsw.server.GameController;
import it.polimi.ingsw.server.model.Lobby;
import it.polimi.ingsw.server.model.User;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import it.polimi.ingsw.server.model.utils.card.ObjectiveCard;
import it.polimi.ingsw.server.model.utils.card.TerrainCard;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class BoardTest {
    private ArrayList<GameCard> resourceDeck, goldDeck;
    private ArrayList<ObjectiveCard> objectiveDeck;
    private ArrayList<TerrainCard> terrainDeck;
    private Board board;
    private GameController gameController;

    /**
     * Sets up the test environment before each test method is executed.
     *
     * @throws IOException if an I/O error occurs.
     */
    @BeforeEach
    public void setUp() throws IOException {
        board = new Board();
        User user = new User("testUser1");
        User user1 = new User("testUser2");
        ArrayList<User> users = new ArrayList<>();
        users.add(user);
        users.add(user1);
        goldDeck = new ArrayList<>();
        resourceDeck = new ArrayList<>();
        objectiveDeck = new ArrayList<>();
        terrainDeck = new ArrayList<>();
        Lobby lobby = new Lobby(users, 0, 2);
        gameController = new GameController(lobby);
    }

    /**
     * Tests the shuffleDeck method of the Board class.
     *
     */
    @Test
    void shuffleDeck() {
        resourceDeck = board.resourceDeck;
        resourceDeck = board.shuffleDeck(resourceDeck);
        goldDeck = board.goldDeck;
        goldDeck = board.shuffleDeck(goldDeck);
        objectiveDeck = board.objectiveDeck;
        objectiveDeck = board.shuffleDeck(objectiveDeck);
        terrainDeck = board.terrainDeck;
        terrainDeck = board.shuffleDeck(terrainDeck);
        for (int i = 0; i < 16; i++)
            System.out.println(objectiveDeck.get(i).getId() + " " + objectiveDeck.get(i).getBackUrl() + " " + objectiveDeck.get(i).getFrontUrl() + " " + objectiveDeck.get(i).getMissionId());
    }

    /**
     * Tests the deserialize method of the Board class.
     */
    @Test
    void deserialize() {
        String json = "{\"resourceDeck\":[{\"id\":\"1\",\"frontUrl\":\"url1\",\"backUrl\":\"url2\",\"corners\":[\"corner1\",\"corner2\",\"corner3\",\"corner4\"],\"missionId\":\"sm1\",\"flipped\":true,\"canBePlaced\":false}]}";
        Board deserializedBoard = Board.deserialize(json);
        assertNotNull(deserializedBoard);
        assertNotNull(deserializedBoard.getResourceDeck());
        assertEquals(1, deserializedBoard.getResourceDeck().size());
        assertEquals("1", deserializedBoard.getResourceDeck().getFirst().getId());
    }

    /**
     * Tests the getFlippedCards method of the Board class.
     */
    @Test
    void getFlippedCards() {
        gameController.newGame();
        assertTrue(gameController.getGame().getBoard().getFlippedResourceCards().getFirst().isFlipped());
        assertTrue(gameController.getGame().getBoard().getFlippedGoldCards().getFirst().isFlipped());
    }
}