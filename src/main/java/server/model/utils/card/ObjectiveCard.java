package server.model.utils.card;

import org.jetbrains.annotations.NotNull;
import server.model.utils.mission.Mission;

public class ObjectiveCard extends Card {


    public ObjectiveCard(@NotNull String id, String frontUrl, String backUrl, String missionId) {
        this.id = id;
        this.frontUrl = frontUrl;
        this.backUrl = backUrl;
        this.missionId = missionId;
    }
}