package server.model.utils.mission;

import java.util.List;

public class ObjectMission extends Mission {
    private final int points;
    private String sign;

    public ObjectMission(String id, int points, List<String> requirements) {
        this.id = id;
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
