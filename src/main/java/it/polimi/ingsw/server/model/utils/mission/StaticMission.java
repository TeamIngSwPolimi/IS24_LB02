package it.polimi.ingsw.server.model.utils.mission;

import com.google.gson.Gson;


/**
 * Represents a static mission with fixed points and requirements.
 */
public class StaticMission extends Mission {

    public StaticMission(String id, int points, int[] requirements) {
        this.id = id;
        this.points = points;
        this.requirements = requirements;
    }

    /**
     * Converts a JSON string to a StaticMission object.
     *
     * @param json The JSON string to deserialize.
     * @return The deserialized StaticMission object.
     */
    public static StaticMission deserialize(String json) {// needs GameController save/load testing
        Gson gson = new Gson();
        return gson.fromJson(json, StaticMission.class);
    }
}
