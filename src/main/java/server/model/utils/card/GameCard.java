package server.model.utils.card;

import com.google.gson.Gson;
import org.jetbrains.annotations.NotNull;
import server.model.utils.mission.ObjectMission;
import server.model.utils.mission.SimplePositionMission;
import server.model.utils.mission.StaticMission;

public class GameCard extends Card {
    protected String[] corners;
    protected String type;


    public GameCard() {
    }


    public GameCard(@NotNull String id, String frontUrl, String backUrl, String[] corners, @NotNull String missionId) {
        this.id = id;
        this.type = String.valueOf(id.charAt(0)).toUpperCase();
        this.frontUrl = frontUrl;
        this.backUrl = backUrl;
        this.corners = corners;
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


    public static String updatePosition(@NotNull String startingPosition, int xDifference, int yDifference) {
        int x = getX(startingPosition) + xDifference;
        int y = getY(startingPosition) + yDifference;
        return STR."#\{x}|\{y}";
    }

    public static GameCard deserialize(String json) {
        Gson gson = new Gson();
        return gson.fromJson(json, GameCard.class);
    }

    public int getX() {
        String[] parts = this.position.split("\\|");
        return Integer.parseInt(parts[0].substring(1));
    }


    public int getY() {
        String[] parts = this.position.split("\\|");
        return Integer.parseInt(parts[1]);
    }


    public static int getX(@NotNull String position) {
        String[] parts = position.split("\\|");
        return Integer.parseInt(parts[0].substring(1));
    }


    public static int getY(@NotNull String position) {
        String[] parts = position.split("\\|");
        return Integer.parseInt(parts[1]);
    }

    public String[] getCorners() {
        return corners;
    }


    public String getType() {
        return type;
    }

    public void setTLCorner(String cardId) {
        this.corners[0] = cardId;
    }


    public void setTRCorner(String cardId) {
        this.corners[1] = cardId;
    }


    public void setBLCorner(String cardId) {
        this.corners[2] = cardId;
    }


    public void setBRCorner(String cardId) {
        this.corners[3] = cardId;
    }

    public boolean checkRequirements(int[] fieldResources) {
        int[] missionRequirements = this.mission.getRequirements();
        if (missionRequirements == null)
            return true;

        for (int i = 0; i < 4; i++)
            if (fieldResources[i] < missionRequirements[i])
                return false;

        return true;
    }

}

