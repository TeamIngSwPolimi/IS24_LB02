package it.polimi.ingsw.server.model.utils.card;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CardTest {

    @Test
    void setId() {
        Card card = new Card();
        card.setId("newId");
        assertEquals("newId", card.getId());
    }

    @Test
    void deserialize() {
        String json = "{\"id\":\"1\", \"frontUrl\":\"front.jpg\", \"backUrl\":\"back.jpg\", \"missionId\":\"mission1\"}";
        Card card = Card.deserialize(json);
        assertNotNull(card);
        assertEquals("1", card.getId());
        assertEquals("front.jpg", card.getFrontUrl());
        assertEquals("back.jpg", card.getBackUrl());
        assertEquals("mission1", card.getMissionId());
    }
}