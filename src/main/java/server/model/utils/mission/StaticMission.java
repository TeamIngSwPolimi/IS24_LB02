package server.model.utils.mission;

import com.google.gson.Gson;


public class StaticMission extends Mission {
    /**
     * Constructor for the StaticPointMission class.
     *
     * @param points       The points associated with the mission.
     * @param requirements The requirements of the mission.
     */
    public StaticMission(String id, int points, int[] requirements) {
        this.id = id;
        this.points = points;
        this.requirements = requirements;
    }

    public static StaticMission deserialize(String json) {
        Gson gson = new Gson();
        return gson.fromJson(json, StaticMission.class);
    }
}
