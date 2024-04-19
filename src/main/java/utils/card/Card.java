package utils.card;

import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public class Card {
    protected boolean flipped = false;
    protected boolean placed = false;
    protected boolean canBePlaced = false;
    protected  int position;
    protected String id;

    public boolean getFlipped() {
        return flipped;
    }

    public void setFlipped(boolean flip) {
        this.flipped = flip;
    }
    public void flip(Card card){
        card.flipped= !card.flipped;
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
        this.placed =place;
    }

    public boolean getCanBePlaced() {
        return canBePlaced;
    }

    public void setCanBePlaced(boolean canBe) {
        this.canBePlaced = canBe;
    }
    public int getPosition() {
        return this.position;
    }

    public void setPosition(int newPosition) {
        this.position = newPosition;
    }

public static boolean equals(@NotNull Card expected, @NotNull Card actual) {
    return Objects.equals(expected.getId(), actual.getId());
}}
