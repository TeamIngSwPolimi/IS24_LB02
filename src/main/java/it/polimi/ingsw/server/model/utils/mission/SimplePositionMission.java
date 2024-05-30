package it.polimi.ingsw.server.model.utils.mission;

import com.google.gson.Gson;
import it.polimi.ingsw.server.model.CodexNaturalis;
import org.jetbrains.annotations.NotNull;


/**
 * Represents a simple position-based mission that calculates points based on the number of touched cards.
 */
public class SimplePositionMission extends Mission {

    public SimplePositionMission(String id, int points, int[] requirements) {
        this.id = id;
        this.points = points;
        this.requirements = requirements;
    }

    /**
     * Converts a JSON string to a SimplePositionMission object.
     *
     * @param json The JSON string to deserialize.
     * @return The deserialized SimplePositionMission object.
     */
    public static SimplePositionMission deserialize(String json) {// needs GameController save/load testing
        Gson gson = new Gson();
        return gson.fromJson(json, SimplePositionMission.class);
    }
}