package it.polimi.ingsw.server.model.utils.card;

import com.google.gson.Gson;
import org.jetbrains.annotations.NotNull;


/**
 * Represents a Game Card (Gold Card and/or Resource Card) in the game.
 */
public class GameCard extends Card {

    protected String[] corners;

    public GameCard() {
    }

    public GameCard(@NotNull String id, String frontUrl, String backUrl, String[] corners, @NotNull String missionId) {
        this.id = id;
        this.frontUrl = frontUrl;
        this.backUrl = backUrl;
        this.corners = corners;
        this.missionId = missionId;
    }

    /**
     * Updates the position of the card.
     *
     * @param startingPosition The starting position.
     * @param xDifference      The difference in x-coordinate.
     * @param yDifference      The difference in y-coordinate.
     * @return The updated position.
     */
    public static @NotNull String updatePosition(String startingPosition, int xDifference, int yDifference) {
        return "#" + (getX(startingPosition) + xDifference) + "|" + (getY(startingPosition) + yDifference);
    }

    public static int getX(@NotNull String position) {
        String[] parts = position.split("\\|");
        return Integer.parseInt(parts[0].substring(1));
    }

    public static int getY(@NotNull String position) {
        String[] parts = position.split("\\|");
        return Integer.parseInt(parts[1]);
    }

    /**
     * Converts a JSON string to a GameCard object.
     *
     * @param json The JSON string to deserialize.
     * @return The deserialized GameCard object.
     */
    public static GameCard deserialize(String json) {
        Gson gson = new Gson();
        return gson.fromJson(json, GameCard.class);
    }

    /**
     * Checks if the card meets the mission requirements.
     *
     * @param fieldResources The resources on the field.
     * @return True if the requirements are met, false otherwise.
     */
    public boolean checkRequirements(int[] fieldResources) {
        int[] missionRequirements = getMission().getRequirements();
        if (missionRequirements == null) return true;
        for (int i = 0; i < 4; i++) if (fieldResources[i] < missionRequirements[i]) return false;
        return true;
    }

    public String getBLCorner() {
        return this.corners[2];
    }

    public void setBLCorner(String cardId) {
        this.corners[2] = cardId;
    }

    public String getBRCorner() {
        return this.corners[3];
    }

    public void setBRCorner(String cardId) {
        this.corners[3] = cardId;
    }

    public String[] getCorners() {
        return this.corners;
    }

    public void setCorners(String[] corners) {
        this.corners = corners;
    }

    public String getTLCorner() {
        return this.corners[0];
    }

    public void setTLCorner(String cardId) {
        this.corners[0] = cardId;
    }

    public String getTRCorner() {
        return this.corners[1];
    }

    public void setTRCorner(String cardId) {
        this.corners[1] = cardId;
    }

    public char getSeed() {
        return this.id.charAt(1);
    }

    public int getX() {
        String[] parts = this.position.split("\\|");
        return Integer.parseInt(parts[0].substring(1));
    }

    public int getY() {
        String[] parts = this.position.split("\\|");
        return Integer.parseInt(parts[1]);
    }

    public void setFlip(boolean flip) {
        this.isFlipped = flip;
    }

}

