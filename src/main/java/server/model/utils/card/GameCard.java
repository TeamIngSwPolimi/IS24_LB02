package server.model.utils.card;

import org.jetbrains.annotations.NotNull;

public class GameCard extends Card {
    protected String[] corners;
    protected String type;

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

    public void setBRCorner(String cardId) {

    }

    public void setTRCorner(String id) {
    }

    public void setBLCorner(String id) {
    }

    public void setTLCorner(String id) {
    }
}

