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
@SuppressWarnings("SpellCheckingInspection")
public class Mission implements Serializable {

    protected int points;
    protected int[] requirements;
    protected String id;

    public Mission() {
    }

    /**
     * Converts a JSON string to a Mission object.
     *
     * @param json The JSON string to deserialize.
     * @return The deserialized Mission object.
     */
    public static Mission deserialize(String json) {
        Gson gson = new Gson();
        return gson.fromJson(json, Mission.class);
    }

    public int getButterfliesRequired() {
        return this.requirements[3];
    }

    public String getId() {
        return this.id;
    }

    public int getLeavesRequired() {
        return this.requirements[1];
    }

    public int getMushroomsRequired() {
        return this.requirements[0];
    }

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
     * Retrieves the points associated with the mission if cards are placed and linked.
     *
     * @param codex    The CodexNaturalis object containing game cards.
     * @param position The position to check for touched cards.
     * @return The points associated with the mission multiplied by the number of touched cards at the specified position.
     */
    public int getPoints(@NotNull CodexNaturalis codex, String position) {
        return this.points * codex.countTouchedCards(position);
    }

    public int[] getRequirements() {
        return this.requirements;
    }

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

    public String getSimpleSeed() {
        return "";
    }

    public int getRequirementsNumber() {
        return this.requirements == null ? 0 : Arrays.stream(this.requirements).sum();
    }

    public char getType() {
        return this.id.charAt(0);
    }

    public int getWolvesRequired() {
        return this.requirements[2];
    }
}