package server.model.utils.mission;

import java.util.List;

public class StaticMission extends Mission {
    /**
     * Constructor for the StaticPointMission class.
     *
     * @param points       The points associated with the mission.
     * @param requirements The requirements of the mission.
     */
    public StaticMission(String id, int points, List<String> requirements) {
        this.id = id;
        this.points = points;
        this.requirements = requirements;
    }
}
