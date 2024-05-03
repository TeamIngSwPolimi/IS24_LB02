package it.polimi.ingsw.server.model.utils.mission;

import it.polimi.ingsw.server.model.utils.mission.HardPositionMission;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import it.polimi.ingsw.server.model.User;
import it.polimi.ingsw.server.model.utils.Board;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import it.polimi.ingsw.server.model.utils.card.ObjectiveCard;
import it.polimi.ingsw.server.model.utils.card.TerrainCard;

class HardPositionMissionTest {
    private User user;
    private HardPositionMission mission1;
    private HardPositionMission mission2;

    @BeforeEach
    void setUp() {
        user = new User("TestUser");
        Board board = new Board();
        GameCard testCard1 = board.getResourceDeck().getFirst();
        GameCard testCard5 = board.getResourceDeck().get(1);
        GameCard testCard6 = board.getResourceDeck().get(3);
        GameCard testCard2 = board.getResourceDeck().get(4);
        GameCard testCard3 = board.getResourceDeck().get(2);
        GameCard testCard4 = board.getResourceDeck().get(10);
        TerrainCard terrainCard = board.getTerrainDeck().getFirst();
        user.getCodex().setTerrain(terrainCard);
        user.getCodex().placeCard(testCard1, "#0|2");
        user.getCodex().placeCard(testCard2, "#-1|1");
        user.getCodex().placeCard(testCard5, "#-2|0");
        user.getCodex().placeCard(testCard3, "#1|3");
        user.getCodex().placeCard(testCard6, "#0|4");
        user.getCodex().placeCard(testCard4, "#1|1");
        // MMM
        ObjectiveCard card1 = new ObjectiveCard("ob0", "src/main/resource/images/cards/objective/ob0.png", "src/main/resource/images/cards/objective/obb.png", "hm0");
        mission1 = (HardPositionMission) card1.getMission();
        // MML
        ObjectiveCard card2 = new ObjectiveCard("ob4", "src/main/resource/images/cards/objective/ob4.png", "src/main/resource/images/cards/objective/obb.png", "hm4");
        mission2 = (HardPositionMission) card2.getMission();
    }

    @Test
    void getPoints() {
        System.out.println(mission1.getPoints(user.getCodex()));
        System.out.println(mission2.getPoints(user.getCodex()));
    }
}