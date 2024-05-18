package it.polimi.ingsw.server.model.utils.card;

import com.google.gson.Gson;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;
/**
 * Represents a Game Card (Gold Card and/or Resource Card) in the game.
 */
public class GameCard extends Card {
    protected String[] corners;

    public GameCard() {
    }

    /**
     * Constructor for the GameCard class.*
     *
     * @param id        The ID of the game card.
     * @param frontUrl  The URL of the front image of the card.
     * @param backUrl   The URL of the back image of the card.
     * @param corners   The corners of the card.
     * @param missionId The ID of the mission associated with the card.
     */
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

    /**
     * Sets the bottom-left corner of the card.
     *
     * @param cardId The ID of the card.
     */
    public void setBLCorner(String cardId) {
        this.corners[2] = cardId;
    }
    /**
     * Retrieves the bottom-right corner of the card.
     *
     * @return The bottom-right corner of the card.
     */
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

    /**
     * Retrieves the corners of the card.
     *
     * @return The corners.
     */
    public String[] getCorners() {
        return this.corners;
    }
    /**
     * Sets the corners of the card.
     *
     * @param corners An array containing the corners to be set.
     */
    public void setCorners(String[] corners) {
        this.corners = corners;
    }
    /**
     * Retrieves the top-left corner of the card.
     *
     * @return The top-left corner of the card.
     */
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
    /**
     * Retrieves the top-right corner of the card.
     *
     * @return The top-right corner of the card.
     */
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
    /**
     * Retrieves the seed of the card.
     *
     * @return The seed of the card.
     */
    public char getSeed() {
        return this.id.charAt(1);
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
     * Sets the flip status of the card.
     *
     * @param flip True if the card is flipped, false otherwise.
     */
    public void setFlip(boolean flip) {
        this.isFlipped = flip;
    }
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        GameCard gameCard = (GameCard) o;
        return Objects.equals(id, gameCard.id);
    }

}

