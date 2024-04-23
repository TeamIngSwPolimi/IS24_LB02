package server.model.utils.card;

import server.model.utils.mission.StaticMission;

import com.google.gson.Gson;

/**
 * Represents a Terrain Card in the game.
 */
public class TerrainCard extends GameCard {
    protected int[] terrain;
    protected String[] back;

    /**
     * Constructor for the TerrainCard class.
     *
     * @param id       The ID of the terrain card.
     * @param frontUrl The URL of the front image of the card.
     * @param backUrl  The URL of the back image of the card.
     * @param corners  The corners of the card.
     * @param back     The back of the card.
     * @param terrain  The terrain data associated with the card.
     */
    public TerrainCard(String id, String frontUrl, String backUrl, String[] corners, String[] back, int[] terrain) {
        this.id = id;
        this.frontUrl = frontUrl;
        this.backUrl = backUrl;
        this.corners = corners;
        this.back = back;
        this.terrain = terrain;
        this.mission = new StaticMission("sm0", 0, null);
    }

    /**
     * Deserializes a JSON string to a TerrainCard object.
     *
     * @param json The JSON string to deserialize.
     * @return The deserialized TerrainCard object.
     */
    public static TerrainCard deserialize(String json) {
        Gson gson = new Gson();
        return gson.fromJson(json, TerrainCard.class);
    }

    /**
     * Retrieves the terrain data associated with the card.
     *
     * @return The terrain data.
     */
    public int[] getTerrain() {
        return this.terrain;
    }

    /**
     * Retrieves the back data associated with the card.
     *
     * @return The back data.
     */
    public String[] getBack() {
        return this.back;
    }
}
