package utils.card;

import utils.mission.Mission;

public class ObjectiveCard extends Card {
    private final Mission mission;

    public ObjectiveCard(Mission mission) {
        this.mission = mission;
    }

    public Mission getMission() {
        return mission;
    }
}