package it.polimi.ingsw.server.model.utils.card;

import com.google.gson.Gson;
import org.jetbrains.annotations.NotNull;


/**
 * Represents an Objective Card in the game.
 */
public class ObjectiveCard extends Card {

    public ObjectiveCard(@NotNull String id, String frontUrl, String backUrl, @NotNull String missionId) {
        this.id = id;
        this.frontUrl = frontUrl;
        this.backUrl = backUrl;
        this.missionId = missionId;
    }

    /**
     * Converts a JSON string to an ObjectiveCard object.
     *
     * @param json The JSON string to deserialize.
     * @return The deserialized ObjectiveCard object.
     */
    public static ObjectiveCard deserialize(String json) {
        Gson gson = new Gson();
        return gson.fromJson(json, ObjectiveCard.class);
    }
}