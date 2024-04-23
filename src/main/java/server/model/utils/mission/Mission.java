package server.model.utils.mission;

import com.google.gson.Gson;

public class Mission {
    protected int points;
    protected String id;
    protected int[] requirements;

    /**
     * Default constructor for the Mission class.
     */
    public Mission() {
    }

    @SuppressWarnings("unused")
    public String serialize() {
        Gson gson = new Gson();
        return gson.toJson(this);
    }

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