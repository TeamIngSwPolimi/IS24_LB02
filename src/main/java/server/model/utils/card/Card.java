package server.model.utils.card;

import org.jetbrains.annotations.NotNull;
import server.model.utils.mission.*;

import java.nio.file.Paths;
import java.util.Objects;

import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;

import java.io.FileReader;
import java.io.IOException;

public class Card {
    protected boolean flipped = false; // Card.getFlipped() == false means that you see its back
    protected boolean placed = false;
    protected boolean canBePlaced = false;
    protected String id;
    protected String frontUrl;
    protected String backUrl;
    protected Mission mission;
    protected String position;

    public Card() {
    }


    protected Object missionSearch(@NotNull String missionId) { // needs testing
        Gson gson = new Gson();
        try {
            String currentDir = System.getProperty("user.dir");

            switch (missionId.charAt(0)) {
                case 's': {
                    String path = Paths.get(currentDir, "resources", "json", "missions", "static_missions.json").toString();
                    JsonReader reader = new JsonReader(new FileReader(path));
                    StaticMission[] missions = gson.fromJson(reader, StaticMission[].class);
                    for (StaticMission mission : missions) {
                        if (mission.getId().equals(missionId)) {
                            return mission;
                        }
                    }
                    break;
                }
                case 'o': {
                    String path = Paths.get(currentDir, "resources", "json", "missions", "object_missions.json").toString();
                    JsonReader reader = new JsonReader(new FileReader(path));
                    ObjectMission[] missions = gson.fromJson(reader, ObjectMission[].class);
                    for (ObjectMission mission : missions) {
                        if (mission.getId().equals(missionId)) {
                            return mission;
                        }
                    }
                    break;
                }
                case 'p': {
                    String path = Paths.get(currentDir, "resources", "json", "missions", "simple_position_missions.json").toString();
                    JsonReader reader = new JsonReader(new FileReader(path));
                    SimplePositionMission[] missions = gson.fromJson(reader, SimplePositionMission[].class);
                    for (SimplePositionMission mission : missions) {
                        if (mission.getId().equals(missionId)) {
                            return mission;
                        }
                    }
                    break;
                }
                case 'h': {
                    String path = Paths.get(currentDir, "resources", "json", "missions", "hard_position_missions.json").toString();
                    JsonReader reader = new JsonReader(new FileReader(path));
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


    public boolean getFlipped() {
        return this.flipped;
    }


    public void setFlipped(boolean flip) {
        this.flipped = flip;
    }


    public void flip() {
        this.flipped = !this.flipped;
    }


    public boolean getPlaced() {
        return placed;
    }

    public String getId() {
        return this.id;
    }


    public void setId(String newId) {
        this.id = newId;
    }


    public void setPlaced(boolean place) {
        this.placed = place;
    }

    public boolean getCanBePlaced() {
        return canBePlaced;
    }


    public void setCanBePlaced(boolean canBe) {
        this.canBePlaced = canBe;
    }


    public String getPosition() {
        return this.position;
    }


    public void setPosition(String newPosition) {
        this.position = newPosition;
    }

    public Mission getMission() {
        return this.mission;
    }


    public String getFrontUrl() {
        return this.frontUrl;
    }


    public String getBackUrl() {
        return this.backUrl;
    }


    public String getMissionId() {
        return this.mission.getId();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass())
            return false;

        Card card = (Card) o;
        return Objects.equals(this.id, card.id);
    }


    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }


}
