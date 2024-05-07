package it.polimi.ingsw.server.model.utils.card;

import it.polimi.ingsw.server.model.CodexNaturalis;
import it.polimi.ingsw.server.model.utils.mission.StaticMission;

import com.google.gson.Gson;

import java.util.Arrays;
import java.util.Map;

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
        this.missionId = "sm0";
        this.mission = new StaticMission(this.missionId, 0, null);
        this.canBePlaced = true;
    }

    /**
     * Deserializes a JSON string to a TerrainCard object.
     *
     * @param json The JSON string to deserialize.
     * @return The deserialized TerrainCard object.
     */
    public static TerrainCard deserialize(String json) {// needs GameController save/load testing
        Gson gson = new Gson();
        return gson.fromJson(json, TerrainCard.class);
    }

    /**
     * Retrieves the back data associated with the card.
     *
     * @return The back data.
     */
    public String[] getBack() {
        return this.back;
    }

    /**
     * Retrieves the terrain data associated with the card.
     *
     * @return The terrain data.
     */
    public int[] getTerrain() {
        return this.terrain;
    }

    /*
        public String getTerrainToString() {
            StringBuilder result = new StringBuilder();
            Map<Integer, Character> indexToChar = CodexNaturalis.generateIndexToCharMap();
            if (!this.flipped) switch (getTerrainSum()) {
                case 1:
                case 3:
                    for (int i = 0; i < this.terrain.length; i++)
                        if (this.terrain[i] > 0) result.append(indexToChar.get(i));
                    break;
                case 2:
                    int count = 0;
                    for (int i = 0; i < this.terrain.length; i++)
                        if (this.terrain[i] > 0) {
                            result.append(indexToChar.get(i));
                            count++;
                            if (count == 1) result.append(" ");
                        }
                    break;
                default:
                    throw new IllegalArgumentException("Invalid terrain sum");
            }
            else result.append(" ");
            return result.toString();
        }

     */ // check old code id any problem appears
    public String getTerrainToString() {
        StringBuilder result = new StringBuilder();
        Map<Integer, Character> indexToChar = CodexNaturalis.generateIndexToCharMap();
        if (!this.flipped)
            if (getTerrainSum() == 2)
                appendNonZeroTerrainCharsWithSpace(result, indexToChar);
            else
                appendNonZeroTerrainChars(result, indexToChar);
        else
            result.append(" ");
        return result.toString();
    }

    private void appendNonZeroTerrainChars(StringBuilder result, Map<Integer, Character> indexToChar) {
        for (int i = 0; i < this.terrain.length; i++)
            if (this.terrain[i] > 0)
                result.append(indexToChar.get(i));
    }

    private void appendNonZeroTerrainCharsWithSpace(StringBuilder result, Map<Integer, Character> indexToChar) {
        int count = 0;
        for (int i = 0; i < this.terrain.length; i++)
            if (this.terrain[i] > 0) {
                result.append(indexToChar.get(i));
                count++;
                if (count == 1)
                    result.append(" ");
            }
    }

    /*
        private int getTerrainSum() {
            int sum = 0;
            for (int value : terrain) {
                sum += value;
            }
            return sum;
        }

     */ // if new code gives problems check out the old one
    private int getTerrainSum() {
        return Arrays.stream(terrain).sum();
    }

    @Override
    public void flip() {
        for (int i = 0; i < 4; i++) {
            String temp = corners[i];
            corners[i] = back[i];
            back[i] = temp;
        }
        super.flip();
    }
}
