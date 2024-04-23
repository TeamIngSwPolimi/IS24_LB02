package server.model.utils.card;

import server.model.utils.mission.StaticMission;


import com.google.gson.Gson;

public class TerrainCard extends GameCard {
    protected int[] terrain;
    protected String[] back;

    public TerrainCard(String id, String frontUrl, String backUrl, String[] corners, String[] back, int[] terrain) {
        this.id = id;
        this.frontUrl = frontUrl;
        this.backUrl = backUrl;
        this.corners = corners;
        this.back = back;
        this.terrain = terrain;
        this.mission = new StaticMission("sm0", 0, null);
    }


    public static TerrainCard deserialize(String json) {
        Gson gson = new Gson();
        return gson.fromJson(json, TerrainCard.class);
    }

    public int[] getTerrain() {
        return this.terrain;
    }


    public String[] getBack() {
        return this.back;
    }
}
