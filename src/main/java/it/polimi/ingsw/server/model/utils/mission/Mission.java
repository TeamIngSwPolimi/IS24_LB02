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
    @SuppressWarnings("unused")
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
    @SuppressWarnings("unused")
    public int getLeavesRequired() {
        return this.requirements[1];
    }

    /**
     * Retrieves the number of mushrooms required.
     *
     * @return The number of mushrooms required.
     */
    @SuppressWarnings("unused")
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

    public int getPoints(CodexNaturalis codex) {
        return this.points;
    }

    /**
     * Retrieves the requirements of the mission.
     *
     * @return The list of requirements.
     */
    public int[] getRequirements() {
        return this.requirements;
    }

    /*
        public String getRequirementsToString() {
            int count;
            int[] requirements = this.requirements;
            StringBuilder result = new StringBuilder();
            Map<Integer, Character> indexToChar = CodexNaturalis.generateIndexToCharMap();
            switch (getRequirementsNumber()) {
                case 0:
                    return "";
                case 2:
                    count = 0;
                    for (int i = 0; i < requirements.length; i++)
                        while (requirements[i] > 0) {
                            result.append(indexToChar.get(i));
                            requirements[i]--;
                            count++;
                            if (count == 1) result.append(" ");
                        }
                    break;
                case 4:
                    count = 0;
                    for (int i = 0; i < requirements.length; i++)
                        while (requirements[i] > 0) {
                            result.append(indexToChar.get(i));
                            requirements[i]--;
                            count++;
                            if (count == 2) result.append(" ");
                        }
                    break;
                default: // 3 and 5
                    for (int i = 0; i < requirements.length; i++)
                        while (requirements[i] > 0) {
                            result.append(indexToChar.get(i));
                            requirements[i]--;
                        }
                    break;
            }


            return result.toString();
        }

     */ // if new code gives problems check out the old one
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

    /*
        public int getRequirementsNumber() {
            if (this.requirements == null) {
                return 0;
            }
            int sum = 0;
            for (int num : this.requirements) {
                sum += num;
            }
            return sum;
        }

     */ // if new code gives problems check out the old one
    public int getRequirementsNumber() {
        return this.requirements == null ? 0 : Arrays.stream(this.requirements).sum();
    }

    /**
     * Retrieves the number of wolves required.
     *
     * @return The number of wolves required.
     */
    @SuppressWarnings("unused")
    public int getWolvesRequired() {
        return this.requirements[2];
    }
}