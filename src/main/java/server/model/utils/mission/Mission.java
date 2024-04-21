package server.model.utils.mission;

import java.util.List;

public class Mission {
    protected int points;
    protected String id;
    protected List<String> requirements;

    public Mission(String id) {
        this.id = id;
    }


    public int getPoints() {
        return this.points;
    }

    public List<String> getRequirements() {
        return requirements;
    }
}