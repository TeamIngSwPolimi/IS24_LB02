package utils;

class GameCard extends Card {
    private String[] corners;
    private String type;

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