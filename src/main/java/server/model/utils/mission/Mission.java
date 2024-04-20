package server.model.utils.mission;

import java.util.List;
public abstract class Mission {
    protected int points;
    protected List<String> requirements;

    public abstract int getPoints();

    public List<String> getRequirements() {
        return requirements;
    }
}