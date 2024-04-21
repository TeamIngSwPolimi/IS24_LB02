package server.model.utils.card;

import java.util.List;

public class TerrainCard extends GameCard {
    List<String> terrain;
    protected String[] back;

    public TerrainCard(String id, String[] corners, String[] back, List<String> terrain) {
        this.id = id;

        this.corners = corners;
        this.back = back;
        this.terrain = terrain;
    }

    public List<String> getTerrain() {
        return this.terrain;
    }
}
