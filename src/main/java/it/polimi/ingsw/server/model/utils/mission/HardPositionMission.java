package it.polimi.ingsw.server.model.utils.mission;

import com.google.gson.Gson;
import it.polimi.ingsw.server.model.CodexNaturalis;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import org.jetbrains.annotations.NotNull;

import java.io.Serializable;
import java.util.ArrayList;


/**
 * Represents a mission where points are earned based on card positions and types.
 * This mission requires specific cards to be in specific positions relative to a middle card.
 * Points are awarded if the required cards are found in the correct positions and have the correct types.
 */
@SuppressWarnings("SpellCheckingInspection")
public class HardPositionMission extends Mission implements Serializable {

    Character middle;
    Character firstRequirementType;
    Character secondRequirementType;
    Position firstRequirementPosition;
    Position secondRequirementPosition;

    public HardPositionMission(String id, int points, Character middle, Character firstRequirementType, Position firstRequirementPosition, Character secondRequirementType, Position secondRequirementPosition) {
        this.id = id;
        this.points = points;
        this.middle = middle;
        this.firstRequirementType = firstRequirementType;
        this.secondRequirementType = secondRequirementType;
        this.firstRequirementPosition = firstRequirementPosition;
        this.secondRequirementPosition = secondRequirementPosition;
    }

    /**
     * Converts a JSON string to a HardPositionMission object.
     *
     * @param json The JSON string to deserialize.
     * @return The deserialized HardPositionMission object.
     */
    public static HardPositionMission deserialize(String json) {
        Gson gson = new Gson();
        return gson.fromJson(json, HardPositionMission.class);
    }

    /**
     * Calculates the points for the mission based on the current state of the CodexNaturalis.
     *
     * @param codex The CodexNaturalis containing the game state.
     * @return The calculated points for the mission.
     */
    @Override
    public int getPoints(@NotNull CodexNaturalis codex) {
        int missionPointsTop = 0;
        int missionPointsBottom = 0;
        ArrayList<String> usedPositions = new ArrayList<>();
        for (GameCard card : codex.getField()) {
            missionPointsTop = getPointsHelper(codex, missionPointsTop, usedPositions, card);
        }
        usedPositions.clear();
        for (int i = codex.getField().size() - 1; i >= 0; i--) {
            GameCard card = codex.getField().get(i);
            missionPointsBottom = getPointsHelper(codex, missionPointsBottom, usedPositions, card);
        }
        return Math.max(missionPointsBottom, missionPointsTop);
    }

    /**
     * Helper method that calculates points based on certain conditions.
     *
     * @param codex         The CodexNaturalis object containing game cards.
     * @param missionPoints The current mission points.
     * @param usedPositions The list of used positions.
     * @param gameCard      The game card to check for conditions.
     * @return The updated mission points.
     */
    private int getPointsHelper(@NotNull CodexNaturalis codex, int missionPoints, ArrayList<String> usedPositions, @NotNull GameCard gameCard) {
        String cardPosition = gameCard.getPosition();
        if (Character.toUpperCase(gameCard.getSeed()) == this.middle && !usedPositions.contains(cardPosition)) {
            String firstRequirementPosition = GameCard.updatePosition(cardPosition, this.firstRequirementPosition.x(), this.firstRequirementPosition.y());
            String secondRequirementPosition = GameCard.updatePosition(cardPosition, this.secondRequirementPosition.x(), this.secondRequirementPosition.y());
            GameCard firstCard = codex.searchCardWithPosition(firstRequirementPosition);
            GameCard secondCard = codex.searchCardWithPosition(secondRequirementPosition);
            if (firstCard != null && secondCard != null &&
                    Character.toUpperCase(firstCard.getSeed()) == this.firstRequirementType &&
                    Character.toUpperCase(secondCard.getSeed()) == Character.toUpperCase(this.secondRequirementType) &&
                    !usedPositions.contains(firstCard.getPosition()) &&
                    !usedPositions.contains(secondCard.getPosition())) {
                missionPoints += this.points;
                usedPositions.add(cardPosition);
                usedPositions.add(firstCard.getPosition());
                usedPositions.add(secondCard.getPosition());
            }
        }
        return missionPoints;
    }

    /**
     * Represents a 2D position with x and y coordinates.
     */
    public record Position(int x, int y) implements Serializable {

        public Position {}

        @Override
        public int x() {
            return this.x;
        }

        @Override
        public int y() {
            return this.y;
        }
    }

    public Character getFirstRequirementType() {
        return this.firstRequirementType;
    }

    public Character getMiddle() {
        return this.middle;
    }

    public Character getSecondRequirementType() {
        return this.secondRequirementType;
    }

    public int getXFirstRequirementPosition() {
        return this.firstRequirementPosition.x();
    }

    public int getXSecondRequirementPosition() {
        return this.secondRequirementPosition.x();
    }
}