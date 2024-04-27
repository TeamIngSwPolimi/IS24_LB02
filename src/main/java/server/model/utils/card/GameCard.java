package server.model.utils.card;

import com.google.gson.Gson;
import org.jetbrains.annotations.NotNull;
import server.model.utils.mission.Mission;
import server.model.utils.mission.ObjectMission;
import server.model.utils.mission.SimplePositionMission;
import server.model.utils.mission.StaticMission;

/**
 * Represents a Game Card (Gold Card and/or Resource Card) in the game.
 */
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
     * @param frontUrl  The URL of the front image of the card.
     * @param backUrl   The URL of the back image of the card.
     * @param corners   The corners of the card.
     * @param missionId The ID of the mission associated with the card.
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
     * Updates the position of the card.
     *
     * @param startingPosition The starting position.
     * @param xDifference      The difference in x-coordinate.
     * @param yDifference      The difference in y-coordinate.
     * @return The updated position.
     */
    public static String updatePosition(@NotNull String startingPosition, int xDifference, int yDifference) {
        int x = getX(startingPosition) + xDifference;
        int y = getY(startingPosition) + yDifference;
        return STR."#\{x}|\{y}";
    }

    /**
     * Deserializes a JSON string to a GameCard object.
     *
     * @param json The JSON string to deserialize.
     * @return The deserialized GameCard object.
     */
    public static GameCard deserialize(String json) {
        Gson gson = new Gson();
        return gson.fromJson(json, GameCard.class);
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

    /**
     * Checks if the card meets the mission requirements.
     *
     * @param fieldResources The resources on the field.
     * @return True if the requirements are met, false otherwise.
     */
    public boolean checkRequirements(int[] fieldResources) {
        int[] missionRequirements = this.mission.getRequirements();
        if (missionRequirements == null)
            return true;

        for (int i = 0; i < 4; i++)
            if (fieldResources[i] < missionRequirements[i])
                return false;

        return true;
    }

    /**
     * Retrieves the x-coordinate of the card's position.
     *
     * @return The x-coordinate.
     */
    public int getX() {
        String[] parts = this.position.split("\\|");
        return Integer.parseInt(parts[0].substring(1));
    }

    /**
     * Retrieves the y-coordinate of the card's position.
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
     * Retrieves the corners of the card.
     *
     * @return The corners.
     */
    public String[] getCorners() {
        return corners;
    }

    /**
     * Retrieves the type of the card.
     *
     * @return The type.
     */
    public String getType() {
        return type;
    }

    public String getTLCorner() {
        return this.corners[0];
    }

    /**
     * Sets the top-left corner of the card.
     *
     * @param cardId The ID of the card.
     */
    public void setTLCorner(String cardId) {
        this.corners[0] = cardId;
    }

    public String getTRCorner() {
        return this.corners[1];
    }

    /**
     * Sets the top-right corner of the card.
     *
     * @param cardId The ID of the card.
     */
    public void setTRCorner(String cardId) {
        this.corners[1] = cardId;
    }

    public String getBLCorner() {
        return this.corners[2];
    }

    /**
     * Sets the bottom-left corner of the card.
     *
     * @param cardId The ID of the card.
     */
    public void setBLCorner(String cardId) {
        this.corners[2] = cardId;
    }

    public String getBRCorner() {
        return this.corners[3];
    }

    /**
     * Sets the bottom-right corner of the card.
     *
     * @param cardId The ID of the card.
     */
    public void setBRCorner(String cardId) {
        this.corners[3] = cardId;
    }
}

