package server.model.utils.mission;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import server.model.User;
import server.model.utils.Board;
import server.model.utils.card.GameCard;

import static org.junit.jupiter.api.Assertions.*;

class MissionTest {
    private User user;
    private GameCard testCard1;
    private GameCard testCard2;
    private GameCard testCard3;
    private Board board;
    private Mission mission;
    private Mission mission2;
    private Mission mission3;
    @BeforeEach
    public void setUp() {
        user = new User("TestUser");
        board = new Board();
        testCard1 = board.getGoldDeck().getFirst();
        testCard2 = new GameCard("mr7","src/main/resource/images/cards/resource/mr7.png","src/main/resource/images/cards/resource/mrb", new String[]{"V", "M", "V", "N"},"sm1" );
        testCard3 = new GameCard("mg5","src/main/resource/images/cards/resource/mg5.png","src/main/resource/images/cards/resource/mgb", new String[]{"V", "N", "V", "V"},"pm11" );
        mission=testCard1.getMission();
        mission2=testCard2.getMission();
        mission3=testCard3.getMission();
    }

    @Test
    void getRequirementsToString() {
        System.out.println(mission.getRequirementsToString());
        System.out.println(mission2.getRequirementsToString());
        System.out.println(mission3.getRequirementsToString());
    }

    @Test
    void getRequirementsNumber() {
        assertEquals(3,mission.getRequirementsNumber());
        assertEquals(0,mission2.getRequirementsNumber());
        assertEquals(4,mission3.getRequirementsNumber());
    }

}