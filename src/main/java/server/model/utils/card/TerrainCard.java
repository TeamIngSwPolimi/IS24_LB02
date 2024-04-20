package server.model.utils.card;

import java.util.List;

public class TerrainCard extends GameCard {
    List<String> terrain;

    public TerrainCard(String[] corners, List<String> terrain) {
        this.corners = corners;
        this.terrain = terrain;
    }

    public List<String> getTerrain() {
        return this.terrain;
    }
}
