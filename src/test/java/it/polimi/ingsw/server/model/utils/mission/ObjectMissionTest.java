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

    @BeforeEach
    public void setUp() throws IOException {
        user = new User("TestUser");
        Board board = new Board();
        GameCard testCard1 = board.getGoldDeck().getFirst();
        mission = (ObjectMission) testCard1.getMission();
    }

    @Test
    void getSimpleSeed() {
        assertEquals("Q", mission.getSimpleSeed());
    }

    @Test
    void getPoints() {
        user.getCodex().setResources(new int[]{9, 99, 8, 2, 2, 9, 9});
        assertEquals(2, mission.getPoints(user.getCodex()));
    }
    @Test
    void getButterfliesSeed() {
        ObjectMission mission = new ObjectMission("mission1", 10, new int[]{1, 2, 3, 4, 5, 6, 7}, new int[]{0, 0, 0, 1, 0, 0, 0});
        Assertions.assertEquals(1, mission.getButterfliesSeed());
    }

    @Test
    void getInkWellsSeed() {
        ObjectMission mission = new ObjectMission("mission1", 10, new int[]{1, 2, 3, 4, 5, 6, 7}, new int[]{0, 0, 0, 0, 0, 0, 1});
        Assertions.assertEquals(1, mission.getInkWellsSeed());
    }

    @Test
    void getLeavesSeed() {
        ObjectMission mission = new ObjectMission("mission1", 10, new int[]{1, 2, 3, 4, 5, 6, 7}, new int[]{0, 1, 0, 0, 0, 0, 0});
        Assertions.assertEquals(1, mission.getLeavesSeed());
    }

    @Test
    void getMushroomsSeed() {
        ObjectMission mission = new ObjectMission("mission1", 10, new int[]{1, 2, 3, 4, 5, 6, 7}, new int[]{1, 0, 0, 0, 0, 0, 0});
        Assertions.assertEquals(1, mission.getMushroomsSeed());
    }

    @Test
    void getParchmentsSeed() {
        ObjectMission mission = new ObjectMission("mission1", 10, new int[]{1, 2, 3, 4, 5, 6, 7}, new int[]{0, 0, 0, 0, 0, 1, 0});
        Assertions.assertEquals(1, mission.getParchmentsSeed());
    }

    @Test
    void getQuillsSeed() {
        ObjectMission mission = new ObjectMission("mission1", 10, new int[]{1, 2, 3, 4, 5, 6, 7}, new int[]{0, 0, 0, 0, 1, 0, 0});
        Assertions.assertEquals(1, mission.getQuillsSeed());
    }

    @Test
    void getSeed() {
        int[] seed = {1, 2, 3, 4, 5, 6, 7};
        ObjectMission mission = new ObjectMission("mission1", 10, new int[]{1, 2, 3, 4, 5, 6, 7}, seed);
        Assertions.assertArrayEquals(seed, mission.getSeed());
    }


    @Test
    void getWolvesSeed() {
        ObjectMission mission = new ObjectMission("mission1", 10, new int[]{1, 2, 3, 4, 5, 6, 7}, new int[]{0, 0, 1, 0, 0, 0, 0});
        Assertions.assertEquals(1, mission.getWolvesSeed());
    }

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