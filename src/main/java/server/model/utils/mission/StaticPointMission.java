package server.model.utils.mission;

import java.util.List;

public class StaticPointMission extends Mission {
    public StaticPointMission(int points, List<String> requirements) {
        this.points = points;
        this.requirements = requirements;
    }
    @Override
    public int getPoints() {
        return this.points;
    }
}
