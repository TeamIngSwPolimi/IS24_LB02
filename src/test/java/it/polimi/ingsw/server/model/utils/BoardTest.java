package it.polimi.ingsw.server.model.utils;

import it.polimi.ingsw.server.GameController;
import it.polimi.ingsw.server.model.Lobby;
import it.polimi.ingsw.server.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import it.polimi.ingsw.server.model.utils.card.Card;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import it.polimi.ingsw.server.model.utils.card.ObjectiveCard;
import it.polimi.ingsw.server.model.utils.card.TerrainCard;

import java.io.IOException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class BoardTest {
    private ArrayList<GameCard> resourceDeck, goldDeck;
    private ArrayList<ObjectiveCard> objectiveDeck;
    private ArrayList<TerrainCard> terrainDeck;
    private Board board;
    private GameController gameController;
    private ArrayList<User> users;
    private User user;
    private User user1;
    private Lobby lobby;

    @BeforeEach
    public void setUp() throws IOException {
        board = new Board();
        user=new User("testUser1");
        user1=new User("testUser2");
        users = new ArrayList<>();
        users.add(user);
        users.add(user1);
        goldDeck = new ArrayList<>();
        resourceDeck = new ArrayList<>();
        objectiveDeck = new ArrayList<>();
        terrainDeck = new ArrayList<>();
        lobby=new Lobby(users,user,2);
        gameController=new GameController(lobby);
    }

    @Test
    void createGameCardDeck() throws IOException {
        resourceDeck = board.createGameCardDeck("src/main/resources/json/cards/resource_cards.json");
        assertEquals(40, resourceDeck.size());
        goldDeck = board.createGameCardDeck("src/main/resources/json/cards/gold_cards.json");
        assertEquals(40, goldDeck.size());
    }

    @Test
    void createFlippedCardsBoard() throws IOException {
        resourceDeck = board.createGameCardDeck("src/main/resources/json/cards/resource_cards.json");
        Card card1 = resourceDeck.getFirst();
        Card card2 = resourceDeck.get(1);
        ArrayList<GameCard> flippedCards = board.createFlippedCardsBoard(resourceDeck);
        assertEquals(card1, flippedCards.getFirst());
        assertEquals(card2, flippedCards.get(1));
    }

    @Test
    void createObjectiveCardDeck() throws IOException {
        objectiveDeck = board.createObjectiveCardDeck();
        assertEquals(16, objectiveDeck.size());
        for (int i = 0; i < 16; i++)
            System.out.println(objectiveDeck.get(i).getId() + " " + objectiveDeck.get(i).getBackUrl() + " " + objectiveDeck.get(i).getFrontUrl() + " " + objectiveDeck.get(i).getMissionId());
    }

    @Test
    void createTerrainCardDeck() throws IOException {
        terrainDeck = board.createTerrainCardDeck();
        assertEquals(6, terrainDeck.size());
        for (int i = 0; i < 6; i++)
            System.out.println(terrainDeck.get(i).getId() + " " + terrainDeck.get(i).getBackUrl() + " " + terrainDeck.get(i).getFrontUrl() + " " + terrainDeck.get(i).getMissionId() + " " + terrainDeck.get(i).getTerrainToString());
    }

    @Test
    void shuffleDeck() throws IOException {
        resourceDeck = board.createGameCardDeck("src/main/resources/json/cards/resource_cards.json");
        resourceDeck = board.shuffleDeck(resourceDeck);
        goldDeck = board.createGameCardDeck("src/main/resources/json/cards/gold_cards.json");
        goldDeck = board.shuffleDeck(goldDeck);
        objectiveDeck = board.createObjectiveCardDeck();
        objectiveDeck = board.shuffleDeck(objectiveDeck);
        terrainDeck = board.createTerrainCardDeck();
        terrainDeck = board.shuffleDeck(terrainDeck);
        for (int i = 0; i < 16; i++)
            System.out.println(objectiveDeck.get(i).getId() + " " + objectiveDeck.get(i).getBackUrl() + " " + objectiveDeck.get(i).getFrontUrl() + " " + objectiveDeck.get(i).getMissionId());
    }
    @Test
    void deserialize() {
        String json = "{\"resourceDeck\":[{\"id\":\"1\",\"frontUrl\":\"url1\",\"backUrl\":\"url2\",\"corners\":[\"corner1\",\"corner2\",\"corner3\",\"corner4\"],\"missionId\":\"sm1\",\"flipped\":true,\"canBePlaced\":false}]}";
        Board deserializedBoard = Board.deserialize(json);
        assertNotNull(deserializedBoard);
        assertNotNull(deserializedBoard.getResourceDeck());
        assertEquals(1, deserializedBoard.getResourceDeck().size());
        assertEquals("1", deserializedBoard.getResourceDeck().get(0).getId());
    }
    @Test
    void getFlippedCards() {
        gameController.newGame();
        assertTrue(gameController.getGame().getBoard().getFlippedResourceCards().getFirst().isFlipped());
        assertTrue(gameController.getGame().getBoard().getFlippedGoldCards().getFirst().isFlipped());
    }
}