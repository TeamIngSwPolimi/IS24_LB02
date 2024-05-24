package it.polimi.ingsw.server.model.utils.mission;

import com.google.gson.Gson;
import it.polimi.ingsw.server.model.CodexNaturalis;
import org.jetbrains.annotations.NotNull;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Map;

/**
 * Represents a generic mission with associated points, ID, and requirements.
 */
public class Mission implements Serializable {
    protected int points;
    protected String id;
    protected int[] requirements;

    /**
     * Default constructor for the Mission class.
     */
    public Mission() {
    }

    /**
     * Deserializes a JSON string to a Mission object.
     *
     * @param json The JSON string to deserialize.
     * @return The deserialized Mission object.
     */
    public static Mission deserialize(String json) {
        Gson gson = new Gson();
        return gson.fromJson(json, Mission.class);
    }

    /**
     * Retrieves the number of butterflies required.
     *
     * @return The number of butterflies required.
     */
    public int getButterfliesRequired() {
        return this.requirements[3];
    }

    /**
     * Retrieves the ID of the mission.
     *
     * @return The ID of the mission.
     */
    public String getId() {
        return this.id;
    }

    /**
     * Retrieves the number of leaves required.
     *
     * @return The number of leaves required.
     */
    public int getLeavesRequired() {
        return this.requirements[1];
    }

    /**
     * Retrieves the number of mushrooms required.
     *
     * @return The number of mushrooms required.
     */
    public int getMushroomsRequired() {
        return this.requirements[0];
    }

    /**
     * Retrieves the points associated with the mission.
     *
     * @return The points.
     */
    public int getPoints() {
        return this.points;
    }

    /**
     * Retrieves the points associated with the mission.
     *
     * @param codex The CodexNaturalis object containing game cards.
     * @return The points associated with the mission.
     */

    public int getPoints(CodexNaturalis codex) {
        return this.points;
    }

    /**
     * Retrieves the points associated with the mission based on touched cards.
     *
     * @param codex    The CodexNaturalis object containing game cards.
     * @param position The position to check for touched cards.
     * @return The points associated with the mission multiplied by the number of touched cards at the specified position.
     */
    public int getPoints(@NotNull CodexNaturalis codex, String position) {
        return this.points * codex.countTouchedCards(position);
    }

    /**
     * Retrieves the requirements of the mission.
     *
     * @return The list of requirements.
     */
    public int[] getRequirements() {
        return this.requirements;
    }

    /**
     * Retrieves a string representation of the requirements associated with the mission.
     *
     * @return A string representing the requirements of the mission.
     */
    public String getRequirementsToString() {
        int[] requirements = this.requirements;
        StringBuilder result = new StringBuilder();
        Map<Integer, Character> indexToChar = CodexNaturalis.generateIndexToCharMap();
        int requirementsNumber = getRequirementsNumber();
        if (requirementsNumber == 0)
            return " ";
        int count = 0;
        for (int i = 0; i < requirements.length; i++)
            while (requirements[i] > 0) {
                result.append(indexToChar.get(i));
                requirements[i]--;
                count++;
                if (count == 2 && requirementsNumber == 4)
                    result.append(" ");
            }
        return result.toString();
    }

    /**
     * Retrieves the total number of requirements associated with the mission.
     *
     * @return The total number of requirements.
     */
    public int getRequirementsNumber() {
        return this.requirements == null ? 0 : Arrays.stream(this.requirements).sum();
    }

    /**
     * Retrieves the type of the mission.
     *
     * @return The type of the mission.
     */
    public char getType() {
        return this.id.charAt(0);
    }

    /**
     * Retrieves the number of wolves required.
     *
     * @return The number of wolves required.
     */
    public int getWolvesRequired() {
        return this.requirements[2];
    }
}