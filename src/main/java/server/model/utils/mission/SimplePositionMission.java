package server.model.utils.mission;

import com.google.gson.Gson;
import org.jetbrains.annotations.NotNull;
import server.model.CodexNaturalis;
import server.model.utils.card.GameCard;

/**
 * Represents a simple position-based mission that calculates points based on the number of touched cards.
 */
@SuppressWarnings("SpellCheckingInspection")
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


    public int getPoints(@NotNull CodexNaturalis codex, String position) {
        return this.points * codex.countTouchedCards(position);
    }
}