package server.model.utils.card;

public class GameCard extends Card {
    protected String[] corners;
    protected String type;

    public String[] getCorners() {
        return corners;
    }

    public void setCorners(String[] newCorners) {
        this.corners = newCorners;
    }

    public String getType() {
        return type;
    }
}