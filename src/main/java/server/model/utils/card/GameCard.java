package server.model.utils.card;

import org.jetbrains.annotations.NotNull;

public class GameCard extends Card {
    protected String[] corners;
    protected String type;

    public GameCard() {
    }

    public GameCard(@NotNull String id, String frontUrl, String backUrl, String missionId) {

        this.id = id;
        this.type = String.valueOf(id.charAt(0)).toUpperCase();
        this.frontUrl = frontUrl;
        this.backUrl = backUrl;
        this.missionId = missionId;
    }
    /*
    Updates the position given doing the sum of its coordinates with given values
    */

    public static String updatePosition(@NotNull String position, int xDifference, int yDifference) {
        String[] parts = position.split("\\|");
        int x = Integer.parseInt(parts[0].substring(1)) + xDifference;
        int y = Integer.parseInt(parts[1]) + yDifference;

        return STR."#\{x}|\{y}";
    }

    public String[] getCorners() {
        return corners;
    }

    public void setCorners(String[] newCorners) {
        this.corners = newCorners;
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
}

