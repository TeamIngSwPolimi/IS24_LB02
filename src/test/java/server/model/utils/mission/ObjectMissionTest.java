package server.model.utils.mission;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import server.model.User;
import server.model.utils.Board;
import server.model.utils.card.GameCard;

import static org.junit.jupiter.api.Assertions.*;

class ObjectMissionTest {
    private User user;
    private ObjectMission mission;

    @BeforeEach
    public void setUp() {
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
}