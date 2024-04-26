package server.model.utils.mission;

import com.google.gson.Gson;

import java.util.HashMap;
import java.util.Map;

/**
 * Represents a generic mission with associated points, ID, and requirements.
 */
public class Mission {
    protected int points;
    protected String id;
    protected int[] requirements;

    /**
     * Default constructor for the Mission class.
     */
    public Mission() {
    }

    /**
     * Serializes the Mission object to a JSON string.
     *
     * @return The serialized JSON string representation of the Mission object.
     */
    public String serialize() {
        Gson gson = new Gson();
        return gson.toJson(this);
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
     * Retrieves the points associated with the mission.
     *
     * @return The points.
     */
    public int getPoints() {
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
    public String getRequirementsToString() {
        int[] requirements = this.requirements;
        StringBuilder result = new StringBuilder();

        Map<Integer, Character> indexToChar = new HashMap<>();
        indexToChar.put(0, 'M');
        indexToChar.put(1, 'L');
        indexToChar.put(2, 'W');
        indexToChar.put(3, 'B');

        switch (getRequirementsNumber()) {
            case 3:
            case 5:
                boolean adjacent = false;
                for (int i = 0; i < requirements.length; i++) {
                    if (requirements[i] > 0) {
                        result.append(indexToChar.get(i));
                        adjacent = !adjacent;
                        if (adjacent) {
                            result.append(" ");
                        }
                    }
                }
                break;
            case 4:
                int count = 0;
                for (int i = 0; i < requirements.length; i++) {
                    if (requirements[i] > 0) {
                        result.append(indexToChar.get(i));
                        count++;
                        if (count == 2) {
                            result.append(" ");
                        }
                    }
                }
                break;
            default:
                throw new IllegalArgumentException(STR."Invalid requirements number: \{getRequirementsNumber()}");
        }

        return result.toString();
    }
    public int getRequirementsNumber() {
        int sum = 0;
        for (int num : this.requirements) {
            sum += num;
        }
        return sum;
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
     * Retrieves the number of leaves required.
     *
     * @return The number of leaves required.
     */
    @SuppressWarnings("unused")
    public int getLeavesRequired() {
        return this.requirements[1];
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
}