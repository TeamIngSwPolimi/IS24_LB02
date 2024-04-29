package server.model.utils.mission;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import server.model.User;
import server.model.utils.Board;
import server.model.utils.card.GameCard;

import static org.junit.jupiter.api.Assertions.*;

class ObjectMissionTest {
    private User user;
    private GameCard testCard1;
    private Board board;
    private ObjectMission mission;
    @BeforeEach
    public void setUp() {
        user = new User("TestUser");
        board = new Board();
        testCard1 = board.getGoldDeck().getFirst();
        mission=(ObjectMission) testCard1.getMission();
    }

    @Test
    void getSimpleSeed() {
        assertEquals("Q", mission.getSimpleSeed());
    }

    @Test
    void getPoints() {
        user.getCodex().setResources(new int[]{9, 9, 9, 9, 9, 9, 9});
        assertEquals(9, mission.getPoints(user.getCodex()));
    }
}