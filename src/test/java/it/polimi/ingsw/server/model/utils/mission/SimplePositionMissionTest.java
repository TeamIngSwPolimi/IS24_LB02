package it.polimi.ingsw.server.model.utils.mission;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import it.polimi.ingsw.server.model.User;
import it.polimi.ingsw.server.model.utils.Board;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import it.polimi.ingsw.server.model.utils.card.TerrainCard;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class SimplePositionMissionTest {
    private User user;
    SimplePositionMission mission;
    /**
     * Sets up the test environment before each test method.
     * @throws IOException If an I/O error occurs.
     */
    @BeforeEach
    public void setUp() throws IOException {
        user = new User("TestUser");
        Board board = new Board();
        GameCard testCard1 = board.getResourceDeck().getFirst();
        GameCard testCard2 = board.getResourceDeck().get(1);
        GameCard testCard3 = board.getResourceDeck().get(2);
        GameCard testMissionCard = new GameCard("mg3", "s", "s", new String[]{" ", " ", "N", " "}, "pm9");
        TerrainCard terrainCard = board.getTerrainDeck().getFirst();
        user.drawCard(testCard1);
        user.drawCard(testCard2);
        user.drawCard(testCard3);
        user.getCodex().setTerrain(terrainCard);
        user.getCodex().placeCard(testCard1, "#0|2");
        user.getCodex().placeCard(testCard2, "#-2|0");
        mission = (SimplePositionMission) testMissionCard.getMission();
    }
    /**
     * Tests the deserialize method of the SimplePositionMission class.
     */
    @Test
    void deserialize() {

        String json = "{\"id\":\"mission1\",\"points\":10,\"requirements\":[1,2,3]}";

        SimplePositionMission mission = new SimplePositionMission("daw",5,new int[]{1,2,3});
        mission=SimplePositionMission.deserialize(json);

        Assertions.assertEquals("mission1", mission.getId());
        Assertions.assertEquals(10, mission.getPoints());
        Assertions.assertArrayEquals(new int[]{1, 2, 3}, mission.getRequirements());
    }
    /**
     * Tests the getPoints method of the SimplePositionMission class.
     */
    @Test
    void getPoints() {
        assertEquals(6, mission.getPoints(user.getCodex(), "#-1|1"));
    }
}