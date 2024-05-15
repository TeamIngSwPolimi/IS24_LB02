package it.polimi.ingsw.server.model.utils.mission;

import com.google.gson.Gson;
import it.polimi.ingsw.server.model.CodexNaturalis;
import org.jetbrains.annotations.NotNull;

/**
 * Represents a simple position-based mission that calculates points based on the number of touched cards.
 */
public class SimplePositionMission extends Mission {
    /**
     * Constructor for the SimplePositionMission class.
     *
     * @param id           The ID of the mission.
     * @param points       The points associated with the mission.
     * @param requirements The array of requirements.
     */
    public SimplePositionMission(String id, int points, int[] requirements) {
        this.id = id;
        this.points = points;
        this.requirements = requirements;
    }
    /**
     * Deserializes a JSON string to a SimplePositionMission object.
     *
     * @param json The JSON string to deserialize.
     * @return The deserialized SimplePositionMission object.
     */
    public static SimplePositionMission deserialize(String json) {// needs GameController save/load testing
        Gson gson = new Gson();
        return gson.fromJson(json, SimplePositionMission.class);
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
}