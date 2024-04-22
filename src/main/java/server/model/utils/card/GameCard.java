package server.model.utils.card;

import com.google.gson.stream.JsonReader;
import org.jetbrains.annotations.NotNull;
import server.model.utils.mission.ObjectMission;
import server.model.utils.mission.SimplePositionMission;
import server.model.utils.mission.StaticMission;

import java.io.FileReader;

public class GameCard extends Card {
    protected String[] corners;
    protected String type;

    /**
     * Default constructor for the GameCard class.
     */
    public GameCard() {
    }

    /**
     * Constructor for the GameCard class.
     *
     * @param id        The ID of the game card.
     * @param frontUrl  The URL for the front image of the card.
     * @param backUrl   The URL for the back image of the card.
     * @param corners   The corner values of the card.
     * @param missionId The mission ID associated with the card.
     */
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

    /**
     * Updates the position of a card based on the provided differences.
     *
     * @param startingPosition The current position of the card.
     * @param xDifference      The difference in the x-coordinate.
     * @param yDifference      The difference in the y-coordinate.
     * @return The updated position of the card.
     */
    public static String updatePosition(@NotNull String startingPosition, int xDifference, int yDifference) {
        int x = getX(startingPosition) + xDifference;
        int y = getY(startingPosition) + yDifference;
        return STR."#\{x}|\{y}";
    }

    /**
     * Retrieves the x-coordinate from the current position string.
     *
     * @return The x-coordinate.
     */
    public int getX() {
        String[] parts = this.position.split("\\|");
        return Integer.parseInt(parts[0].substring(1));
    }

    /**
     * Retrieves the y-coordinate from the current position string.
     *
     * @return The y-coordinate.
     */
    public int getY() {
        String[] parts = this.position.split("\\|");
        return Integer.parseInt(parts[1]);
    }

    /**
     * Retrieves the x-coordinate from a given position string.
     *
     * @param position The position string.
     * @return The x-coordinate.
     */
    public static int getX(@NotNull String position) {
        String[] parts = position.split("\\|");
        return Integer.parseInt(parts[0].substring(1));
    }

    /**
     * Retrieves the y-coordinate from a given position string.
     *
     * @param position The position string.
     * @return The y-coordinate.
     */
    public static int getY(@NotNull String position) {
        String[] parts = position.split("\\|");
        return Integer.parseInt(parts[1]);
    }

    /**
     * Retrieves the corner values of the card.
     *
     * @return The corner values.
     */
    public String[] getCorners() {
        return corners;
    }

    /**
     * Sets the corner values of the card.
     *
     * @param newCorners The new corner values to set.
     */
    public void setCorners(String[] newCorners) {
        this.corners = newCorners;
    }

    /**
     * Retrieves the type of the card.
     *
     * @return The type of the card.
     */
    public String getType() {
        return type;
    }

    /**
     * Sets the top-left corner value of the card.
     *
     * @param cardId The ID of the card to set.
     */
    public void setTLCorner(String cardId) {
        this.corners[0] = cardId;
    }

    /**
     * Sets the top-right corner value of the card.
     *
     * @param cardId The ID of the card to set.
     */
    public void setTRCorner(String cardId) {
        this.corners[1] = cardId;
    }

    /**
     * Sets the bottom-left corner value of the card.
     *
     * @param cardId The ID of the card to set.
     */
    public void setBLCorner(String cardId) {
        this.corners[2] = cardId;
    }

    /**
     * Sets the bottom-right corner value of the card.
     *
     * @param cardId The ID of the card to set.
     */
    public void setBRCorner(String cardId) {
        this.corners[3] = cardId;
    }
}

