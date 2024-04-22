package server.model.utils.card;

import server.model.utils.mission.StaticMission;

import java.util.List;

public class TerrainCard extends GameCard {
    List<String> terrain;
    protected String[] back;

    /**
     * Constructor for the TerrainCard class.
     *
     * @param id       The ID of the terrain card.
     * @param frontUrl The URL for the front image of the card.
     * @param backUrl  The URL for the back image of the card.
     * @param corners  The corner values of the card.
     * @param back     The back values of the card.
     * @param terrain  The terrain values of the card.
     */
    public TerrainCard(String id, String frontUrl, String backUrl, String[] corners, String[] back, List<String> terrain) {
        this.id = id;
        this.frontUrl = frontUrl;
        this.backUrl = backUrl;
        this.corners = corners;
        this.back = back;
        this.terrain = terrain;
        this.mission = new StaticMission("sm0", 0, null);
    }

    /**
     * Retrieves the terrain values of the card.
     *
     * @return The terrain values.
     */
    public List<String> getTerrain() {
        return this.terrain;
    }

    /**
     * Retrieves the back values of the card.
     *
     * @return The back values.
     */
    public String[] getBack() {
        return this.back;
    }
}
