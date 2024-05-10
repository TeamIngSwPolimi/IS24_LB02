package it.polimi.ingsw.server.model.utils.mission;


import it.polimi.ingsw.server.model.CodexNaturalis;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import it.polimi.ingsw.server.model.utils.Board;
import it.polimi.ingsw.server.model.utils.card.GameCard;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class MissionTest {
    private Mission mission1;
    private Mission mission2;
    private Mission mission3;
    private Mission mission4;

    @BeforeEach
    public void setUp() throws IOException {
        Board board = new Board();
        GameCard testCard1 = board.getGoldDeck().getFirst();
        GameCard testCard2 = new GameCard("mr7", "src/main/resource/images/cards/resource/mr7.png", "src/main/resource/images/cards/resource/mrb", new String[]{" ", "M", " ", "N"}, "sm0");
        GameCard testCard3 = new GameCard("mg5", "src/main/resource/images/cards/resource/mg5.png", "src/main/resource/images/cards/resource/gmb", new String[]{" ", "N", " ", " "}, "pm11");
        mission1 = testCard1.getMission();
        mission2 = testCard2.getMission();
        mission3 = testCard3.getMission();
        mission4 = new GameCard("mr7", "src/main/resource/images/cards/resource/mr7.png", "src/main/resource/images/cards/resource/mrb", new String[]{" ", "M", " ", "N"}, "sm3").getMission();
    }

    @Test
    void getRequirementsToString() {
        System.out.println(mission1.getRequirementsToString());
        System.out.println(mission2.getRequirementsToString());
        System.out.println(mission3.getRequirementsToString());
        System.out.println(mission4.getRequirementsToString());
    }

    @Test
    void getRequirementsNumber() {
        assertEquals(3, mission1.getRequirementsNumber());
        assertEquals(0, mission2.getRequirementsNumber());
        assertEquals(4, mission3.getRequirementsNumber());
    }
    @Test
    void deserializeValidJsonReturnsMissionObject() {
        String json = "{\"points\": 10, \"id\": \"mission1\", \"requirements\": [2, 3, 1, 0]}";
        Mission mission = Mission.deserialize(json);
        assertNotNull(mission);
        assertEquals(10, mission.getPoints());
        assertEquals("mission1", mission.getId());
        assertArrayEquals(new int[]{2, 3, 1, 0}, mission.getRequirements());
    }

    @Test
    void getButterfliesRequiredValidRequirementsReturnsCorrectValue() {
        Mission mission = new Mission();
        mission.requirements = new int[]{0, 2, 0, 3}; // Assuming butterflies requirement is at index 3
        assertEquals(3, mission.getButterfliesRequired());
    }

    @Test
    void getLeavesRequiredValidRequirementsReturnsCorrectValue() {
        Mission mission = new Mission();
        mission.requirements = new int[]{0, 2, 4, 3}; // Assuming leaves requirement is at index 1
        assertEquals(2, mission.getLeavesRequired());
    }

    @Test
    void getMushroomsRequiredValidRequirementsReturnsCorrectValue() {
        Mission mission = new Mission();
        mission.requirements = new int[]{3, 2, 4, 1}; // Assuming mushrooms requirement is at index 0
        assertEquals(3, mission.getMushroomsRequired());
    }

    @Test
    void getWolvesRequiredValidRequirementsReturnsCorrectValue() {
        Mission mission = new Mission();
        mission.requirements = new int[]{0, 2, 4, 3}; // Assuming wolves requirement is at index 2
        assertEquals(4, mission.getWolvesRequired());
    }

    @Test
    void getRequirementsToStringValidRequirementsReturnsCorrectString() {
        Mission mission = new Mission();
        mission.requirements = new int[]{2, 3, 1, 0}; // Sample requirements
        assertEquals("MMLLLW", mission.getRequirementsToString());
    }

    @Test
    void getRequirementsNumberNullRequirements_ReturnsZero() {
        Mission mission = new Mission();
        mission.requirements = null;
        assertEquals(0, mission.getRequirementsNumber());
    }

    @Test
    void getRequirementsNumberValidRequirementsReturnsSum() {
        Mission mission = new Mission();
        mission.requirements = new int[]{2, 3, 1, 0}; // Sample requirements
        assertEquals(6, mission.getRequirementsNumber());
    }
    @Test
    void getPoints() {
        Mission mission = new Mission();
        mission.points = 5;
        int points = mission.getPoints(new CodexNaturalis());
        assertEquals(5, points);
    }
}