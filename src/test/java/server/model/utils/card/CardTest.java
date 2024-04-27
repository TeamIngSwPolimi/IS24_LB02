package server.model.utils.card;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import server.model.User;
import server.model.utils.Board;
import server.model.utils.mission.Mission;
import server.model.utils.mission.StaticMission;

import static org.junit.jupiter.api.Assertions.*;

class CardTest {

    private Mission mission;
    private Card testCard1;
    private Card testCard2;
    private Card testCard3;

    @BeforeEach
    public void setUp() {
        testCard1 = new GameCard("mg1", "gafwegwerg", "gsndfwoegbnep", new String[]{"W", "W", "L", "M"}, "sm1");
        testCard2 = new GameCard("mr1", "gafwegwergf", "gsndfwoegbnepf", new String[]{"W", "W", "M", "M"}, "sm2");
        testCard3 = new GameCard("mr2", "gafwegwergfs", "gsndfwoegbnepfs", new String[]{"W", "W", "M", "M"}, "sm3");
    }

    @Test
    void missionSearch() {
        mission = (StaticMission) testCard1.missionSearch("sm0");
        assertEquals("sm0", mission.getId());
        assertEquals("sm0", mission.getId());
    }

    @Test
    void serialize() {
    }

    @Test
    void deserialize() {
    }

    @Test
    void getFlipped() {
    }

    @Test
    void flip() {
    }

    @Test
    void getId() {
    }

    @Test
    void setId() {
    }

    @Test
    void setCanBePlaced() {
    }

    @Test
    void getPosition() {
    }

    @Test
    void setPosition() {
    }

    @Test
    void getMission() {
    }

    @Test
    void getFrontUrl() {
    }

    @Test
    void getBackUrl() {
    }

    @Test
    void getMissionId() {
    }

    @Test
    void testEquals() {
    }

    @Test
    void testHashCode() {
    }
}