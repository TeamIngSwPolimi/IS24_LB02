package server.model.utils.card;

import org.jetbrains.annotations.NotNull;
import server.model.utils.mission.*;

import java.util.Objects;

import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;

import java.io.FileReader;
import java.io.IOException;

/**
 * Represents a generic Card in the game.
 */
public class Card {
    protected boolean flipped = false, canBePlaced = false; // Card.getFlipped() == false means that you see its back
    protected String id, frontUrl, backUrl, missionId, position;
    protected Mission mission;

    /**
     * Default constructor for the Card class.
     */
    public Card() {
    }

    /**
     * Searches for a mission based on the given mission ID.
     *
     * @param missionId The ID of the mission to search for.
     * @return The corresponding mission object.
     */
    protected Object missionSearch(@NotNull String missionId) { // needs testing
        Gson gson = new Gson();
        try {
            switch (missionId.charAt(0)) {
                case 's': {
                    JsonReader reader = new JsonReader(new FileReader("src/main/resources/json/missions/static_missions.json"));
                    StaticMission[] missions = gson.fromJson(reader, StaticMission[].class);
                    for (StaticMission mission : missions) {
                        if (mission.getId().equals(missionId)) {
                            return mission;
                        }
                    }
                    break;
                }
                case 'o': {
                    JsonReader reader = new JsonReader(new FileReader("src/main/resources/json/missions/object_missions.json"));
                    ObjectMission[] missions = gson.fromJson(reader, ObjectMission[].class);
                    for (ObjectMission mission : missions) {
                        if (mission.getId().equals(missionId)) {
                            return mission;
                        }
                    }
                    break;
                }
                case 'p': {
                    JsonReader reader = new JsonReader(new FileReader("src/main/resources/json/missions/simple_position_missions.json"));
                    SimplePositionMission[] missions = gson.fromJson(reader, SimplePositionMission[].class);
                    for (SimplePositionMission mission : missions) {
                        if (mission.getId().equals(missionId)) {
                            return mission;
                        }
                    }
                    break;
                }
                case 'h': {
                    JsonReader reader = new JsonReader(new FileReader("src/main/resources/json/missions/hard_position_missions.json"));
                    HardPositionMission[] missions = gson.fromJson(reader, HardPositionMission[].class);
                    for (HardPositionMission mission : missions) {
                        if (mission.getId().equals(missionId)) {
                            return mission;
                        }
                    }
                    break;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Serializes the card object to a JSON string.
     *
     * @return The serialized JSON string.
     */
    public String serialize() {// needs GameController save/load testing
        Gson gson = new Gson();
        return gson.toJson(this);
    }

    /**
     * Deserializes a JSON string to a Card object.
     *
     * @param json The JSON string to deserialize.
     * @return The deserialized Card object.
     */
    public static Card deserialize(String json) {// needs GameController save/load testing
        Gson gson = new Gson();
        return gson.fromJson(json, Card.class);
    }

    /**
     * Retrieves the flipped status of the card.
     *
     * @return True if the card is flipped, false otherwise.
     */
    public boolean getFlipped() {
        return this.flipped;
    }

    /**
     * Flips the card.
     */
    public void flip() {
        this.flipped = !this.flipped;
    }

    /**
     * Retrieves the ID of the card.
     *
     * @return The card ID.
     */
    public String getId() {
        return this.id;
    }

    /**
     * Sets the ID of the card.
     *
     * @param newId The new ID to set.
     */
    public void setId(String newId) {
        this.id = newId;
    }
    public boolean isPlaceable() {
        return this.canBePlaced;
    }
    /**
     * Sets whether the card can be placed or not.
     *
     * @param canBe The flag indicating if the card can be placed.
     */
    public void setCanBePlaced(boolean canBe) {
        this.canBePlaced = canBe;
    }

    /**
     * Retrieves the position of the card.
     *
     * @return The card position.
     */
    public String getPosition() {
        return this.position;
    }

    /**
     * Sets the position of the card.
     *
     * @param newPosition The new position to set.
     */
    public void setPosition(String newPosition) {
        this.position = newPosition;
    }

    /**
     * Retrieves the mission associated with the card.
     *
     * @return The mission.
     */
    public Mission getMission() {
        if (this.mission == null)
            switch (this.missionId.charAt(0)) {
                case 's': {
                    this.mission = (StaticMission) missionSearch(missionId);
                    break;
                }
                case 'o': {
                    this.mission = (ObjectMission) missionSearch(missionId);
                    break;
                }
                case 'p': {
                    this.mission = (SimplePositionMission) missionSearch(missionId);
                    break;
                }
                case 'h': {
                    this.mission = (HardPositionMission) missionSearch(missionId);
                    break;
                }
            }
        return this.mission;
    }

    /**
     * Retrieves the URL of the front image of the card.
     *
     * @return The front image URL.
     */
    public String getFrontUrl() {
        return this.frontUrl;
    }

    /**
     * Retrieves the URL of the back image of the card.
     *
     * @return The back image URL.
     */
    public String getBackUrl() {
        return this.backUrl;
    }

    /**
     * Retrieves the ID of the associated mission.
     *
     * @return The mission ID.
     */
    public String getMissionId() {
        return this.missionId;
    }

    public void setMissionId(String missionId) {
        this.missionId = missionId;
    }

    /**
     * Checks if the card is equal to another object.
     *
     * @param o The object to compare with.
     * @return True if the objects are equal, false otherwise.
     */
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass())
            return false;

        Card card = (Card) o;
        return Objects.equals(this.id, card.id);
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


}
