package server.model.utils.mission;

import java.util.List;

public class PositionPointMission extends Mission {
    public PositionPointMission(int points, List<String> requirements) {
        this.points = points;
        this.requirements = requirements;
    }
    @Override
    public int getPoints() {
        return this.points;
    }
}
