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
    /**
     * Sets up the test environment before each test method runs.
     * It initializes Mission objects for testing purposes.
     * @throws IOException If an I/O error occurs.
     */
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
    /**
     * Tests the {@code getRequirementsToString} method of the Mission class.
     * It verifies the string representation of mission requirements.
     */
    @Test
    void getRequirementsToString() {
        System.out.println(mission1.getRequirementsToString());
        System.out.println(mission2.getRequirementsToString());
        System.out.println(mission3.getRequirementsToString());
        System.out.println(mission4.getRequirementsToString());
    }
    /**
     * Tests the {@code getRequirementsNumber} method of the Mission class.
     * It verifies the total number of mission requirements.
     */
    @Test
    void getRequirementsNumber() {
        assertEquals(3, mission1.getRequirementsNumber());
        assertEquals(0, mission2.getRequirementsNumber());
        assertEquals(4, mission3.getRequirementsNumber());
    }
    /**
     * Tests the {@code deserialize} method of the Mission class.
     * It verifies whether a JSON string representation of a mission can be correctly deserialized.
     */
    @Test
    void deserializeValidJsonReturnsMissionObject() {
        String json = "{\"points\": 10, \"id\": \"mission1\", \"requirements\": [2, 3, 1, 0]}";
        Mission mission = Mission.deserialize(json);
        assertNotNull(mission);
        assertEquals(10, mission.getPoints());
        assertEquals("mission1", mission.getId());
        assertArrayEquals(new int[]{2, 3, 1, 0}, mission.getRequirements());
    }
    /**
     * Tests the {@code getButterfliesRequired} method of the Mission class.
     * It verifies whether the correct number of butterflies required is returned.
     */
    @Test
    void getButterfliesRequiredValidRequirementsReturnsCorrectValue() {
        Mission mission = new Mission();
        mission.requirements = new int[]{0, 2, 0, 3}; // Assuming butterflies requirement is at index 3
        assertEquals(3, mission.getButterfliesRequired());
    }
    /**
     * Tests the {@code getLeavesRequired} method of the Mission class.
     * It verifies whether the correct number of leaves required is returned.
     */
    @Test
    void getLeavesRequiredValidRequirementsReturnsCorrectValue() {
        Mission mission = new Mission();
        mission.requirements = new int[]{0, 2, 4, 3}; // Assuming leaves requirement is at index 1
        assertEquals(2, mission.getLeavesRequired());
    }
    /**
     * Tests the {@code getMushroomsRequired} method of the Mission class.
     * It verifies whether the correct number of mushrooms required is returned.
     */
    @Test
    void getMushroomsRequiredValidRequirementsReturnsCorrectValue() {
        Mission mission = new Mission();
        mission.requirements = new int[]{3, 2, 4, 1}; // Assuming mushrooms requirement is at index 0
        assertEquals(3, mission.getMushroomsRequired());
    }
    /**
     * Tests the {@code getWolvesRequired} method of the Mission class.
     * It verifies whether the correct number of wolves required is returned.
     */
    @Test
    void getWolvesRequiredValidRequirementsReturnsCorrectValue() {
        Mission mission = new Mission();
        mission.requirements = new int[]{0, 2, 4, 3}; // Assuming wolves requirement is at index 2
        assertEquals(4, mission.getWolvesRequired());
    }
    /**
     * Tests the {@code getRequirementsToString} method of the Mission class.
     * It verifies whether the string representation of requirements is correct.
     */
    @Test
    void getRequirementsToStringValidRequirementsReturnsCorrectString() {
        Mission mission = new Mission();
        mission.requirements = new int[]{2, 3, 1, 0}; // Sample requirements
        assertEquals("MMLLLW", mission.getRequirementsToString());
    }
    /**
     * Tests the {@code getRequirementsNumber} method of the Mission class.
     * It verifies whether the total number of requirements is correct.
     */
    @Test
    void getRequirementsNumberNullRequirements_ReturnsZero() {
        Mission mission = new Mission();
        mission.requirements = null;
        assertEquals(0, mission.getRequirementsNumber());
    }
    /**
     * Tests the {@code getRequirementsNumber} method of the Mission class.
     * It verifies whether it returns zero when requirements are null.
     */
    @Test
    void getRequirementsNumberValidRequirementsReturnsSum() {
        Mission mission = new Mission();
        mission.requirements = new int[]{2, 3, 1, 0}; // Sample requirements
        assertEquals(6, mission.getRequirementsNumber());
    }
    /**
     * Tests the {@code getPoints} method of the Mission class.
     * It verifies whether the correct points are returned based on a CodexNaturalis object.
     */
    @Test
    void getPoints() {
        Mission mission = new Mission();
        mission.points = 5;
        int points = mission.getPoints(new CodexNaturalis());
        assertEquals(5, points);
    }
    @Test
    void getSimpleSeed(){
        assertEquals("Q", mission1.getSimpleSeed());
    }
}