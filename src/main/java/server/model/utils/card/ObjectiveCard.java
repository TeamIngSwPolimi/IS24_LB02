package server.model.utils.card;

import server.model.utils.mission.Mission;

public class ObjectiveCard extends Card {
    private final Mission mission;

    public ObjectiveCard(Mission mission) {
        this.mission = mission;
    }

    public Mission getMission() {
        return mission;
    }
}