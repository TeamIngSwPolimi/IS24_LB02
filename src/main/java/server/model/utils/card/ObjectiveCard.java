package server.model.utils.card;

import org.jetbrains.annotations.NotNull;
import server.model.utils.mission.ObjectMission;
import server.model.utils.mission.SimplePositionMission;
import server.model.utils.mission.StaticMission;
import com.google.gson.Gson;

public class ObjectiveCard extends Card {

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
        }
    }


    public static ObjectiveCard deserialize(String json) {
        Gson gson = new Gson();
        return gson.fromJson(json, ObjectiveCard.class);
    }
}