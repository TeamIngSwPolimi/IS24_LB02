package server.model.utils.mission;

import java.util.List;

public class SimplePositionMission extends Mission {
    public SimplePositionMission(String id, int points, List<String> requirements) {
        this.id = id;
        this.points = points;
        this.requirements = requirements;
    }

    @Override
    public int getPoints() {
        return this.points;
    }
}
