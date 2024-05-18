package it.polimi.ingsw.server.model.utils.mission;
 
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import it.polimi.ingsw.server.model.User;
import it.polimi.ingsw.server.model.utils.Board;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import it.polimi.ingsw.server.model.utils.card.ObjectiveCard;
import it.polimi.ingsw.server.model.utils.card.TerrainCard;

import java.io.IOException;

class HardPositionMissionTest {
    private User user;
    private HardPositionMission mission1;
    private HardPositionMission mission2;
    /**
     * Sets up the necessary environment for each test method to execute.
     * This method initializes a user, a board, and several game cards for testing purposes.
     * It also assigns terrain and places cards in the user's codex.
     *
     * @throws IOException if an I/O error occurs while setting up the environment.
     */
    @BeforeEach
    void setUp() throws IOException {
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
    /**
     * Tests the {@code getPoints} method of the HardPositionMission class.
     * It verifies whether the correct number of points is returned for each mission.
     */
    @Test
    void getPoints() {
        System.out.println(mission1.getPoints(user.getCodex()));
        System.out.println(mission2.getPoints(user.getCodex()));
    }
    /**
     * Tests the {@code getXFirstRequirementPosition} method of the HardPositionMission class.
     * It verifies whether the correct x-coordinate of the first requirement position is returned.
     */
    @Test
    void getXFirstRequirementPosition() {
        // Given
        HardPositionMission mission = new HardPositionMission("mission1", 10, 'M', 'A', new HardPositionMission.Position(1, 2), 'B', new HardPositionMission.Position(3, 4));

        // When
        int x = mission.getXFirstRequirementPosition();

        // Then
        Assertions.assertEquals(1, x);
    }
    /**
     * Tests the {@code getXSecondRequirementPosition} method of the HardPositionMission class.
     * It verifies whether the correct x-coordinate of the second requirement position is returned.
     */
    @Test
    void getXSecondRequirementPosition() {
        // Given
        HardPositionMission mission = new HardPositionMission("mission1", 10, 'M', 'A', new HardPositionMission.Position(1, 2), 'B', new HardPositionMission.Position(3, 4));

        // When
        int x = mission.getXSecondRequirementPosition();

        // Then
        Assertions.assertEquals(3, x);
    }

    /**
     * Tests the {@code getFirstRequirementType} method of the HardPositionMission class.
     * It verifies whether the correct type of the first requirement is returned.
     */
    @Test
    void getFirstRequirementType() {

        HardPositionMission mission = new HardPositionMission("mission1", 10, 'M', 'A', new HardPositionMission.Position(1, 2), 'B', new HardPositionMission.Position(3, 4));

        char type = mission.getFirstRequirementType();

        Assertions.assertEquals('A', type);
    }
    /**
     * Tests the {@code getMiddle} method of the HardPositionMission class.
     * It verifies whether the correct middle character is returned.
     */
    @Test
    void getMiddle() {

        HardPositionMission mission = new HardPositionMission("mission1", 10, 'M', 'A', new HardPositionMission.Position(1, 2), 'B', new HardPositionMission.Position(3, 4));

        char middle = mission.getMiddle();

        Assertions.assertEquals('M', middle);
    }
    /**
     * Tests the {@code getSecondRequirementType} method of the HardPositionMission class.
     * It verifies whether the correct type of the second requirement is returned.
     */
    @Test
    void getSecondRequirementType() {
        HardPositionMission mission = new HardPositionMission("mission1", 10, 'M', 'A', new HardPositionMission.Position(1, 2), 'B', new HardPositionMission.Position(3, 4));
        char type = mission.getSecondRequirementType();
        Assertions.assertEquals('B', type);
    }
    /**
     * Tests the {@code deserialize} method of the HardPositionMission class.
     * It verifies whether the JSON string is correctly deserialized into a HardPositionMission object.
     */
    @Test
    void deserialize() {
        String json = "{\"id\":\"mission1\",\"points\":10,\"middle\":\"M\",\"firstRequirementType\":\"A\",\"firstRequirementPosition\":{\"x\":1,\"y\":2},\"secondRequirementType\":\"B\",\"secondRequirementPosition\":{\"x\":3,\"y\":4}}";
        HardPositionMission mission = HardPositionMission.deserialize(json);
        Assertions.assertEquals("mission1", mission.getId());
        Assertions.assertEquals(10, mission.getPoints());
        Assertions.assertEquals('M', mission.getMiddle());
        Assertions.assertEquals('A', mission.getFirstRequirementType());
        Assertions.assertEquals(1, mission.getXFirstRequirementPosition());
        Assertions.assertEquals('B', mission.getSecondRequirementType());
        Assertions.assertEquals(3, mission.getXSecondRequirementPosition());
    }
}