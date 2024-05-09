package it.polimi.ingsw.server.model.utils.card;

import it.polimi.ingsw.server.model.utils.mission.*;
import org.jetbrains.annotations.NotNull;

import java.io.Serializable;
import java.util.Objects;

import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;

import java.io.FileReader;
import java.io.IOException;

/**
 * Represents a generic Card in the game.
 */
public class Card implements Serializable {
    protected boolean flipped = false, canBePlaced = false; // Card.getFlipped() == false means that you see its back
    protected String id, frontUrl, backUrl, missionId, position;
    protected Mission mission;

    /**
     * Default constructor for the Card class.
     */
    public Card() {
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
     * Flips the card.
     */
    public void flip() {
        this.flipped = !this.flipped;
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

    /**
     * Checks if the card is equal to another object.
     *
     * @param o The object to compare with.
     * @return True if the objects are equal, false otherwise.
     */
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Card card = (Card) o;
        return Objects.equals(this.id, card.id);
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
     * Retrieves the flipped status of the card.
     *
     * @return True if the card is flipped, false otherwise.
     */
    public boolean isFlipped() {
        return this.flipped;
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

    /**
     * Retrieves the mission associated with the card.
     *
     * @return The mission.
     */
    public Mission getMission() {
        if (this.mission == null)
            this.mission = (Mission) missionSearch(missionId);
        return this.mission;
    }


    /**
     * Searches for a mission based on the given mission ID.
     *
     * @param missionId The ID of the mission to search for.
     * @return The corresponding mission object.
     */
    /*
    protected Object missionSearch(@NotNull String missionId) {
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
                default:
                    System.err.println("Invalid mission Id!");
                    break;
            }
        } catch (IOException e) {
            System.err.println("An error occurred while reading a file: " + e.getMessage());
        }
        return null;
    }

     */ // check old code if new one gives problems
    protected Object missionSearch(@NotNull String missionId) {
        Gson gson = new Gson();
        try {
            String filePath = "";
            Class<?> missionClass = null;

            switch (missionId.charAt(0)) {
                case 's':
                    filePath = "src/main/resources/json/missions/static_missions.json";
                    missionClass = StaticMission[].class;
                    break;
                case 'o':
                    filePath = "src/main/resources/json/missions/object_missions.json";
                    missionClass = ObjectMission[].class;
                    break;
                case 'p':
                    filePath = "src/main/resources/json/missions/simple_position_missions.json";
                    missionClass = SimplePositionMission[].class;
                    break;
                case 'h':
                    filePath = "src/main/resources/json/missions/hard_position_missions.json";
                    missionClass = HardPositionMission[].class;
                    break;
                default:
                    System.err.println("Invalid mission Id!");
                    return null;
            }

            JsonReader reader = new JsonReader(new FileReader(filePath));
            Object[] missions = gson.fromJson(reader, missionClass);

            for (Object mission : missions) {
                if (mission instanceof Mission && ((Mission) mission).getId().equals(missionId)) {
                    return mission;
                }
            }

        } catch (IOException e) {
            System.err.println("An error occurred while reading a file: " + e.getMessage());
        }
        return null;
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


}
