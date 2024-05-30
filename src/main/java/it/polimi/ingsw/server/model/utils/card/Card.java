package it.polimi.ingsw.server.model.utils.card;

import it.polimi.ingsw.server.model.utils.mission.*;
import org.jetbrains.annotations.NotNull;

import java.io.InputStreamReader;
import java.io.Serializable;
import java.util.Objects;

import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;

import java.io.IOException;


/**
 * Represents a generic Card in the game.
 */
public class Card implements Serializable {

    protected boolean isFlipped = false, isPlaceable = false; // Card.getFlipped() == false means that you see its back
    protected String id, frontUrl, backUrl, missionId, position;
    protected Mission mission;

    public Card() {
    }

    /**
     * Converts a JSON string to a Card object.
     *
     * @param json The JSON string to deserialize.
     * @return The deserialized Card object.
     */
    public static Card deserialize(String json) {
        Gson gson = new Gson();
        return gson.fromJson(json, Card.class);
    }

    /**
     * Flips the card.
     */
    public void flip() {
        this.isFlipped = !this.isFlipped;
    }

    /**
     * Calculates the hash code of the card.
     *
     * @return The hash code.
     */
    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Card card = (Card) o;
        return Objects.equals(this.id, card.id);
    }

    /**
     * Retrieves the type of the card.
     *
     * @return The type.
     */
    public char getType() {
        return this.id.charAt(0);
    }

    /**
     * Retrieves the back of the card.
     *
     * @return The back image URL.
     */
    public String getBackUrl() {
        return this.backUrl;
    }

    /**
     * Verifies if the card is flipped.
     *
     * @return True if the card is flipped, false otherwise.
     */
    public boolean isFlipped() {
        return this.isFlipped;
    }

    /**
     * Retrieves the front of the card.
     *
     * @return The front image URL.
     */
    public String getFrontUrl() {
        return this.frontUrl;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String newId) {
        this.id = newId;
    }

    /**
     * Retrieves the mission associated with the card.
     *
     * @return The mission.
     */
    public Mission getMission() {
        if (this.mission == null)
            this.mission = missionSearch(missionId);
        return this.mission;
    }

    /**
     * Searches for a mission based on the given mission ID.
     *
     * @param missionId The ID of the mission to search for.
     * @return The corresponding mission object.
     */
    protected Mission missionSearch(@NotNull String missionId) {
        Gson gson = new Gson();
        try {
            String filePath;
            Class<?> missionClass;
            switch (missionId.charAt(0)) {
                case 's':
                    filePath = "json/missions/static_missions.json";
                    missionClass = StaticMission[].class;
                    break;
                case 'o':
                    filePath = "json/missions/object_missions.json";
                    missionClass = ObjectMission[].class;
                    break;
                case 'p':
                    filePath = "json/missions/simple_position_missions.json";
                    missionClass = SimplePositionMission[].class;
                    break;
                case 'h':
                    filePath = "json/missions/hard_position_missions.json";
                    missionClass = HardPositionMission[].class;
                    break;
                default:
                    System.err.println("Invalid mission Id!");
                    return null;
            }
            try (InputStreamReader inputStreamReader = new InputStreamReader(Objects.requireNonNull(ClassLoader.getSystemResourceAsStream(filePath)))) {
                JsonReader reader = new JsonReader(inputStreamReader);
                Mission[] missions = gson.fromJson(reader, missionClass);
                for (Mission mission : missions) {
                    if (mission.getId().equals(missionId)) {
                        return mission;
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("An error occurred while reading a file: " + e.getMessage());
        }
        return null;
    }

    public String getMissionId() {
        return this.missionId;
    }

    public void setMissionId(String missionId) {
        this.missionId = missionId;
    }

    public String getPosition() {
        return this.position;
    }

    public void setPosition(String newPosition) {
        this.position = newPosition;
    }

    public boolean isPlaceable() {
        return this.isPlaceable;
    }

    public void setPlaceable(boolean isPlaceable) {
        this.isPlaceable = isPlaceable;
    }
}

