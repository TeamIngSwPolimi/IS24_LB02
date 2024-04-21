package server.model.utils.mission;

import java.util.List;

public class Mission {
    protected int points;
    protected String id;
    protected List<String> requirements;

    /**
     * Default constructor for the Mission class.
     */
    public Mission() {
    }

    /**
     * Constructor for the Mission class.
     *
     * @param id The ID of the mission.
     */
    public Mission(String id) {
        this.id = id;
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
    public List<String> getRequirements() {
        return requirements;
    }
}