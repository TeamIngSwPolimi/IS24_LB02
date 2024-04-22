package server.model.utils.card;

import org.jetbrains.annotations.NotNull;
import server.model.utils.mission.*;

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

    /**
     * Retrieves the flipped status of the card.
     *
     * @return {@code true} if the card is flipped, {@code false} otherwise.
     */
    public boolean getFlipped() {
        return this.flipped;
    }

    /**
     * Sets the flipped status of the card.
     *
     * @param flip The new flipped status.
     */
    public void setFlipped(boolean flip) {
        this.flipped = flip;
    }

    /**
     * Toggles the flipped status of the card.
     */
    public void flip() {
        this.flipped = !this.flipped;
    }

    /**
     * Retrieves the placed status of the card.
     *
     * @return {@code true} if the card is placed, {@code false} otherwise.
     */
    public boolean getPlaced() {
        return placed;
    }

    /**
     * Retrieves the ID of the card.
     *
     * @return The ID of the card.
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
     * Sets the placed status of the card.
     *
     * @param place The new placed status.
     */
    public void setPlaced(boolean place) {
        this.placed = place;
    }

    /**
     * Retrieves the canBePlaced status of the card.
     *
     * @return {@code true} if the card can be placed, {@code false} otherwise.
     */
    public boolean getCanBePlaced() {
        return canBePlaced;
    }

    /**
     * Sets the canBePlaced status of the card.
     *
     * @param canBe The new canBePlaced status.
     */
    public void setCanBePlaced(boolean canBe) {
        this.canBePlaced = canBe;
    }

    /**
     * Retrieves the position of the card.
     *
     * @return The position of the card.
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

    // WIP
    public Mission getMission() {
        switch (this.missionId.charAt(0)) {
            case 's':
                // return new StaticMission();
            case 'o':
                // return new ObjectMission();
            case 'p':
                //  return new SimplePositionMission();
            case 'h':
                // return new HardPositionMission();
            default:
                return new Mission();
        }
    }


    /**
     * Retrieves the URL for the front image of the card.
     *
     * @return The URL for the front image.
     */
    public String getFrontUrl() {
        return this.frontUrl;
    }

    /**
     * Retrieves the URL for the back image of the card.
     *
     * @return The URL for the back image.
     */
    public String getBackUrl() {
        return this.backUrl;
    }

    /**
     * Retrieves the mission ID associated with the card.
     *
     * @return The mission ID.
     */
    public String getMissionId() {
        return this.missionId;
    }

    /**
     * Checks if this card is equal to another object.
     *
     * @param o The object to compare to.
     * @return {@code true} if the cards are equal, {@code false} otherwise.
     */
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass())
            return false;

        Card card = (Card) o;
        return Objects.equals(id, card.id);
    }

    /**
     * Generates a hash code for the card based on its ID.
     *
     * @return The hash code.
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }


}
