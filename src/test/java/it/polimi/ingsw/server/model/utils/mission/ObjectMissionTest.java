package it.polimi.ingsw.server.model.utils.mission;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import it.polimi.ingsw.server.model.User;
import it.polimi.ingsw.server.model.utils.Board;
import it.polimi.ingsw.server.model.utils.card.GameCard;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class ObjectMissionTest {
    private User user;
    private ObjectMission mission;
    /**
     * Sets up the test environment before each test method.
     * @throws IOException If an I/O error occurs.
     */
    @BeforeEach
    public void setUp() throws IOException {
        user = new User("TestUser");
        Board board = new Board();
        GameCard testCard1 = board.getGoldDeck().getFirst();
        mission = (ObjectMission) testCard1.getMission();
    }
    /**
     * Tests the getSimpleSeed method of the ObjectMission class.
     */
    @Test
    void getSimpleSeed() {
        assertEquals("Q", mission.getSimpleSeed());
    }
    /**
     * Tests the getPoints method of the ObjectMission class.
     */
    @Test
    void getPoints() {
        user.getCodex().setResources(new int[]{9, 99, 8, 2, 2, 9, 9});
        assertEquals(2, mission.getPoints(user.getCodex()));
    }
    /**
     * Tests the getButterfliesSeed method of the ObjectMission class.
     */
    @Test
    void getButterfliesSeed() {
        ObjectMission mission = new ObjectMission("mission1", 10, new int[]{1, 2, 3, 4, 5, 6, 7}, new int[]{0, 0, 0, 1, 0, 0, 0});
        Assertions.assertEquals(1, mission.getButterfliesSeed());
    }
    /**
     * Tests the getInkWellsSeed method of the ObjectMission class.
     */
    @Test
    void getInkWellsSeed() {
        ObjectMission mission = new ObjectMission("mission1", 10, new int[]{1, 2, 3, 4, 5, 6, 7}, new int[]{0, 0, 0, 0, 0, 0, 1});
        Assertions.assertEquals(1, mission.getInkWellsSeed());
    }
    /**
     * Tests the getLeavesSeed method of the ObjectMission class.
     */
    @Test
    void getLeavesSeed() {
        ObjectMission mission = new ObjectMission("mission1", 10, new int[]{1, 2, 3, 4, 5, 6, 7}, new int[]{0, 1, 0, 0, 0, 0, 0});
        Assertions.assertEquals(1, mission.getLeavesSeed());
    }
    /**
     * Tests the getMushroomsSeed method of the ObjectMission class.
     */
    @Test
    void getMushroomsSeed() {
        ObjectMission mission = new ObjectMission("mission1", 10, new int[]{1, 2, 3, 4, 5, 6, 7}, new int[]{1, 0, 0, 0, 0, 0, 0});
        Assertions.assertEquals(1, mission.getMushroomsSeed());
    }
    /**
     * Tests the getParchmentsSeed method of the ObjectMission class.
     */
    @Test
    void getParchmentsSeed() {
        ObjectMission mission = new ObjectMission("mission1", 10, new int[]{1, 2, 3, 4, 5, 6, 7}, new int[]{0, 0, 0, 0, 0, 1, 0});
        Assertions.assertEquals(1, mission.getParchmentsSeed());
    }
    /**
     * Tests the getQuillsSeed method of the ObjectMission class.
     */
    @Test
    void getQuillsSeed() {
        ObjectMission mission = new ObjectMission("mission1", 10, new int[]{1, 2, 3, 4, 5, 6, 7}, new int[]{0, 0, 0, 0, 1, 0, 0});
        Assertions.assertEquals(1, mission.getQuillsSeed());
    }
    /**
     * Tests the getSeed method of the ObjectMission class.
     */
    @Test
    void getSeed() {
        int[] seed = {1, 2, 3, 4, 5, 6, 7};
        ObjectMission mission = new ObjectMission("mission1", 10, new int[]{1, 2, 3, 4, 5, 6, 7}, seed);
        Assertions.assertArrayEquals(seed, mission.getSeed());
    }
    /**
     * Tests the getWolvesSeed method of the ObjectMission class.
     */
    @Test
    void getWolvesSeed() {
        ObjectMission mission = new ObjectMission("mission1", 10, new int[]{1, 2, 3, 4, 5, 6, 7}, new int[]{0, 0, 1, 0, 0, 0, 0});
        Assertions.assertEquals(1, mission.getWolvesSeed());
    }
    /**
     * Tests the deserialize method of the ObjectMission class.
     * It verifies whether the JSON string representation of a mission can be correctly deserialized into an ObjectMission object.
     */
    @Test
    void deserialize() {
        String json = "{\"id\":\"mission1\",\"points\":10,\"requirements\":[1,2,3,4,5,6,7],\"seed\":[0,0,0,1,0,0,0]}";
        ObjectMission mission = ObjectMission.deserialize(json);
        Assertions.assertEquals("mission1", mission.getId());
        Assertions.assertEquals(10, mission.getPoints());
        Assertions.assertArrayEquals(new int[]{1, 2, 3, 4, 5, 6, 7}, mission.getRequirements());
        Assertions.assertArrayEquals(new int[]{0, 0, 0, 1, 0, 0, 0}, mission.getSeed());
    }
}