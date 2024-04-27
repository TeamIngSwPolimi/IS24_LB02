package server.model.utils.card;

import org.jetbrains.annotations.NotNull;
import server.model.utils.mission.*;
import com.google.gson.Gson;

/**
 * Represents an Objective Card in the game.
 */
public class ObjectiveCard extends Card {
    /**
     * Constructor for the ObjectiveCard class.
     *
     * @param id        The ID of the objective card.
     * @param frontUrl  The URL of the front image of the card.
     * @param backUrl   The URL of the back image of the card.
     * @param missionId The ID of the mission associated with the card.
     */
    public ObjectiveCard(@NotNull String id, String frontUrl, String backUrl, @NotNull String missionId) {
        this.id = id;
        this.frontUrl = frontUrl;
        this.backUrl = backUrl;
        switch (missionId.charAt(0)) {
            case 's': {
                this.mission = (StaticMission) missionSearch(missionId);
                break;
            }
            case 'o': {
                this.mission = (ObjectMission) missionSearch(missionId);
                break;
            }
            case 'p': {
                this.mission = (SimplePositionMission) missionSearch(missionId);
                break;
            }
            case 'h': {
                this.mission = (HardPositionMission) missionSearch(missionId);
                break;
            }
        }
    }

    /**
     * Deserializes a JSON string to an ObjectiveCard object.
     *
     * @param json The JSON string to deserialize.
     * @return The deserialized ObjectiveCard object.
     */
    public static ObjectiveCard deserialize(String json) {
        Gson gson = new Gson();
        return gson.fromJson(json, ObjectiveCard.class);
    }

    /**
     * Retrieves the mission associated with the card.
     *
     * @return The mission.
     */
    @Override
    public Mission getMission() {
        return this.mission;
    }

    /**
     * Retrieves the ID of the associated mission.
     *
     * @return The mission ID.
     */
    @Override
    public String getMissionId() {
        return this.mission.getId();
    }
}