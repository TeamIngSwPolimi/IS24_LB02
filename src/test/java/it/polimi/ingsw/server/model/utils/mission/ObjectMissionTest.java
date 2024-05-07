package it.polimi.ingsw.server.model.utils.mission;

import it.polimi.ingsw.server.model.utils.mission.ObjectMission;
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
}