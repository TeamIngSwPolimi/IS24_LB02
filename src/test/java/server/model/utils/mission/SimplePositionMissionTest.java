package server.model.utils.mission;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import server.model.User;
import server.model.utils.Board;
import server.model.utils.card.GameCard;
import server.model.utils.card.TerrainCard;

import static org.junit.jupiter.api.Assertions.*;

class SimplePositionMissionTest {
    private User user;
    SimplePositionMission mission;

    @BeforeEach
    public void setUp() {
        user = new User("TestUser");
        Board board = new Board();
        GameCard testCard1 = board.getResourceDeck().getFirst();
        GameCard testCard2 = board.getResourceDeck().get(1);
        GameCard testCard3 = board.getResourceDeck().get(2);
        GameCard testMissionCard = new GameCard("mg3", "s", "s", new String[]{"V", "V", "N", "V"}, "pm9");
        TerrainCard terrainCard = board.getTerrainDeck().getFirst();
        user.drawCard(testCard1);
        user.drawCard(testCard2);
        user.drawCard(testCard3);
        user.getCodex().setTerrain(terrainCard);
        user.getCodex().placeCard(testCard1, "#0|2");
        user.getCodex().placeCard(testCard2, "#-2|0");
        mission = (SimplePositionMission) testMissionCard.getMission();
    }

    @Test
    void getPoints() {
        assertEquals(6, mission.getPoints(user.getCodex(), "#-1|1"));
    }
}