package server.model.utils.mission;

import org.jetbrains.annotations.NotNull;
import server.model.CodexNaturalis;
import server.model.utils.card.GameCard;

public class SimplePositionMission extends Mission {
    public SimplePositionMission(String id, int points, int[] requirements) {
        this.id = id;
        this.points = points;
        this.requirements = requirements;
    }

    public int getPoints(@NotNull CodexNaturalis codex, GameCard card, int corner) {
        return this.points * codex.countTouchedCards(card, corner);
    }
}
