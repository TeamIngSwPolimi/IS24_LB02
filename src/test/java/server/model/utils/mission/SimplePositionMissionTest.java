package server.model.utils.mission;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import server.model.User;
import server.model.utils.Board;
import server.model.utils.card.GameCard;

import static org.junit.jupiter.api.Assertions.*;

class SimplePositionMissionTest {
    private User user;
    private GameCard testCard1;
    private Board board;
    @BeforeEach
    public void setUp() {
        user = new User("TestUser");
        board = new Board();
        testCard1 = board.getGoldDeck().getFirst();
    }

    @Test
    void getPoints() {

    }
}