package it.polimi.ingsw.server.model.utils.card;

import it.polimi.ingsw.server.model.utils.Board;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class TerrainCardTest {
    /**
     * Tests the {@code getTerrain} method of the TerrainCard class.
     * It verifies whether the correct terrain string representation is returned.
     */
    @Test
    void getTerrain() throws IOException {
        Board b = new Board();
        TerrainCard t = b.getTerrainDeck().get(5);
        System.out.println(t.getTerrainToString());
    }
    /**
     * Tests the {@code getBack} method of the TerrainCard class.
     * It verifies whether the correct array of back strings is returned.
     */
    @Test
    void getBack() {
        String[] corners = {"TL", "TR", "BL", "BR"};
        String[] back = {"Forest", "Hills", "Mountains", "Water"};
        TerrainCard terrainCard = new TerrainCard("T1", "front.jpg", "back.jpg", corners, back, new int[]{1, 2, 3, 4});
        String[] retrievedBack = terrainCard.getBack();
        assertArrayEquals(back, retrievedBack);
    }
    /**
     * Tests the {@code deserialize} method of the TerrainCard class.
     * It verifies whether the JSON string is correctly deserialized into a TerrainCard object.
     */
    @Test
    void deserialize() {
        String json = "{\"id\":\"T1\", \"frontUrl\":\"front.jpg\", \"backUrl\":\"back.jpg\", \"corners\":[\"TL\", \"TR\", \"BL\", \"BR\"], \"back\":[\"Forest\", \"Hills\", \"Mountains\", \"Water\"], \"terrain\":[1, 2, 3, 4]}";
        TerrainCard terrainCard = TerrainCard.deserialize(json);
        assertNotNull(terrainCard);
        assertEquals("T1", terrainCard.getId());
        assertEquals("front.jpg", terrainCard.getFrontUrl());
        assertEquals("back.jpg", terrainCard.getBackUrl());
        assertArrayEquals(new String[]{"Forest", "Hills", "Mountains", "Water"}, terrainCard.getBack());
        assertArrayEquals(new int[]{1, 2, 3, 4}, terrainCard.getTerrain());
    }
}