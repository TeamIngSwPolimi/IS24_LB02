package server.model.utils.mission;

import java.util.List;

public class ObjectPointMission extends Mission {
    private final int points;
    private String sign;

    public ObjectPointMission(int points, List<String> requirements) {
        this.points = points;
        this.requirements = requirements;
    }

    @Override
    public int getPoints() {
        return this.points;
    }

    public String getSign() {
        return sign;
    }
}
