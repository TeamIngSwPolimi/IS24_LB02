package server.model.utils.card;

import org.jetbrains.annotations.NotNull;
import server.model.utils.mission.Mission;

public class ObjectiveCard extends Card {
    /**
     * Constructor for the ObjectiveCard class.
     *
     * @param id        The ID of the objective card.
     * @param frontUrl  The URL for the front image of the card.
     * @param backUrl   The URL for the back image of the card.
     * @param missionId The mission ID associated with the card.
     */
    public ObjectiveCard(@NotNull String id, String frontUrl, String backUrl, String missionId) {
        this.id = id;
        this.frontUrl = frontUrl;
        this.backUrl = backUrl;
        this.missionId = missionId;
    }
}