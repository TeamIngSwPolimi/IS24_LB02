package it.polimi.ingsw.server.model.utils.mission;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StaticMissionTest {
    /**
     * Tests the deserialize method of the StaticMission class.
     */
    @Test
     void deserialize() {
        String json = "{\"id\":\"mission1\",\"points\":10,\"requirements\":[1,2,3]}";

        StaticMission mission = new StaticMission("sfa",5,new int[]{1,2,3});
        mission=StaticMission.deserialize(json);

        Assertions.assertEquals("mission1", mission.getId());
        Assertions.assertEquals(10, mission.getPoints());
        Assertions.assertArrayEquals(new int[]{1, 2, 3}, mission.getRequirements());
    }
}