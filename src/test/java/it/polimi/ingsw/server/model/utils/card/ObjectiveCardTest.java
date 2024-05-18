package it.polimi.ingsw.server.model.utils.card;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ObjectiveCardTest {
    /**
     * Tests the deserialization of an ObjectiveCard object from a JSON string.
     * It verifies that the deserialized ObjectiveCard object has the expected attributes.
     */
    @Test
    void deserialize() {
        String json = "{\"id\":\"1\", \"frontUrl\":\"front.jpg\", \"backUrl\":\"back.jpg\", \"missionId\":\"mission1\"}";
        ObjectiveCard objectiveCard = ObjectiveCard.deserialize(json);
        assertNotNull(objectiveCard);
        assertEquals("1", objectiveCard.getId());
        assertEquals("front.jpg", objectiveCard.getFrontUrl());
        assertEquals("back.jpg", objectiveCard.getBackUrl());
        assertEquals("mission1", objectiveCard.getMissionId());
    }
}