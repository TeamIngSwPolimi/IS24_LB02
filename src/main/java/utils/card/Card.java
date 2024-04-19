package utils.card;

public class Card {
    protected boolean flipped = false;
    protected boolean placed = false;
    protected boolean canBePlaced = false;
    protected  int position;

    public boolean getFlipped() {
        return flipped;
    }

    public void setFlipped(boolean flip) {
        this.flipped = flip;
    }

    public boolean getPlaced() {
        return placed;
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
    public int getPosition() {
        return this.position;
    }

    public void setPosition(int newPosition) {
        this.position = newPosition;
    }
}
