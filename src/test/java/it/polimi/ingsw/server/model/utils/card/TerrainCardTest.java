package it.polimi.ingsw.server.model.utils.card;

import it.polimi.ingsw.server.model.utils.Board;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class TerrainCardTest {

    @Test
    void getTerrain() throws IOException {
        Board b = new Board();
        TerrainCard t = b.getTerrainDeck().get(5);
        System.out.println(t.getTerrainToString());
    }
}