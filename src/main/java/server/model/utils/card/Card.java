package server.model.utils.card;

import org.jetbrains.annotations.NotNull;
import server.model.utils.mission.Mission;

import java.util.Objects;

public class Card {
    protected boolean flipped = true; // Card.getFlipped() == true means that you see its back
    protected boolean placed = false;
    protected boolean canBePlaced = false;
    protected String id;
    protected String frontUrl;
    protected String backUrl;
    protected String missionId;
    protected String position;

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

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass())
            return false;

        Card card = (Card) o;
        return Objects.equals(id, card.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }


    public Mission getMission() {
        Mission mission = new Mission(this.missionId);

        return mission;
    }
}
