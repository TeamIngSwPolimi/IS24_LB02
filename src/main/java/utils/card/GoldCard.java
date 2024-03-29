package utils.card;

import utils.mission.Mission;

public class GoldCard extends GameCard {
    private final Mission mission;

    public GoldCard(String[] corners, String type, Mission mission) {
        this.corners = corners;
        this.type = type;
        this.mission = mission;
    }

    public Mission getMission() {
        return mission;
    }
}
