package it.polimi.ingsw.server.model.utils.mission;

import com.google.gson.Gson;
import it.polimi.ingsw.server.model.CodexNaturalis;
import org.jetbrains.annotations.NotNull;
import it.polimi.ingsw.server.model.utils.card.GameCard;

import java.util.ArrayList;

/**
 * Represents a mission where points are earned based on card positions and types.
 * This mission requires specific cards to be in specific positions relative to a middle card.
 * Points are awarded if the required cards are found in the correct positions and have the correct types.
 */
@SuppressWarnings("SpellCheckingInspection")
public class HardPositionMission extends Mission {

    Character middle;
    Character firstRequirementType;
    Position firstRequirementPosition;
    Character secondRequirementType;
    Position secondRequirementPosition;

    /**
     * Constructor for the HardPositionMission class.
     *
     * @param id                        The ID of the mission.
     * @param points                    The points associated with the mission.
     * @param middle                    The middle character requirement.
     * @param firstRequirementType      The type of the first requirement.
     * @param firstRequirementPosition  The position of the first requirement.
     * @param secondRequirementType     The type of the second requirement.
     * @param secondRequirementPosition The position of the second requirement.
     */
    public HardPositionMission(String id, int points, Character middle, Character firstRequirementType, Position firstRequirementPosition, Character secondRequirementType, Position secondRequirementPosition) {
        this.id = id;
        this.points = points;
        this.middle = middle;
        this.firstRequirementType = firstRequirementType;
        this.firstRequirementPosition = firstRequirementPosition;
        this.secondRequirementType = secondRequirementType;
        this.secondRequirementPosition = secondRequirementPosition;
    }

    /**
     * Deserializes a JSON string to a HardPositionMission object.
     *
     * @param json The JSON string to deserialize.
     * @return The deserialized HardPositionMission object.
     */
    public static HardPositionMission deserialize(String json) {// needs GameController save/load testing
        Gson gson = new Gson();
        return gson.fromJson(json, HardPositionMission.class);
    }

    /**
     * Calculates the points for the mission based on the current state of the CodexNaturalis.
     *
     * @param codex The CodexNaturalis containing the game state.
     * @return The calculated points for the mission.
     */
    public int getPoints(@NotNull CodexNaturalis codex) {
        int missionPointsTop = 0;
        int missionPointsBottom = 0;
        ArrayList<String> usedPositions = new ArrayList<>();
        for (GameCard card : codex.getField()) {
            missionPointsTop = getPointsHelper(codex, missionPointsTop, usedPositions, card);
        }
        // Clear usePoition for the second iteration
        usedPositions.clear();
        for (int i = codex.getField().size() - 1; i >= 0; i--) {
            GameCard card = codex.getField().get(i);
            missionPointsBottom = getPointsHelper(codex, missionPointsBottom, usedPositions, card);
        }
        return Math.max(missionPointsBottom, missionPointsTop);
    }

    /*
        private int getPointsHelper(@NotNull CodexNaturalis codex, int missionPoints, ArrayList<String> usedPositions, @NotNull GameCard gameCard) {
            if (Character.toUpperCase(gameCard.getId().charAt(0)) == this.middle && !usedPositions.contains(gameCard.getPosition())) {
                GameCard firstCard = codex.searchCardWithPosition(GameCard.updatePosition(gameCard.getPosition(), this.firstRequirementPosition.x(), this.firstRequirementPosition.y()));
                if (firstCard == null || Character.toUpperCase(firstCard.getId().charAt(0)) != this.firstRequirementType || usedPositions.contains(firstCard.getPosition()))
                    return missionPoints;
                GameCard secondCard = codex.searchCardWithPosition(GameCard.updatePosition(gameCard.getPosition(), this.secondRequirementPosition.x(), this.secondRequirementPosition.y()));
                if (secondCard == null || Character.toUpperCase(secondCard.getId().charAt(0)) != Character.toUpperCase(this.secondRequirementType) || usedPositions.contains(secondCard.getPosition()))
                    return missionPoints;
                missionPoints += this.points;
                usedPositions.add(gameCard.getPosition());
                usedPositions.add(firstCard.getPosition());
                usedPositions.add(secondCard.getPosition());
            }
            return missionPoints;
        }

     */ // if new gives problems check out the old one
    private int getPointsHelper(@NotNull CodexNaturalis codex, int missionPoints, ArrayList<String> usedPositions, @NotNull GameCard gameCard) {
        if (Character.toUpperCase(gameCard.getId().charAt(0)) == this.middle && !usedPositions.contains(gameCard.getPosition())) {
            String firstRequirementPosition = GameCard.updatePosition(gameCard.getPosition(), this.firstRequirementPosition.x(), this.firstRequirementPosition.y());
            String secondRequirementPosition = GameCard.updatePosition(gameCard.getPosition(), this.secondRequirementPosition.x(), this.secondRequirementPosition.y());
            GameCard firstCard = codex.searchCardWithPosition(firstRequirementPosition);
            GameCard secondCard = codex.searchCardWithPosition(secondRequirementPosition);
            if (firstCard != null && secondCard != null &&
                    Character.toUpperCase(firstCard.getId().charAt(0)) == this.firstRequirementType &&
                    Character.toUpperCase(secondCard.getId().charAt(0)) == Character.toUpperCase(this.secondRequirementType) &&
                    !usedPositions.contains(firstCard.getPosition()) &&
                    !usedPositions.contains(secondCard.getPosition())) {
                missionPoints += this.points;
                usedPositions.add(gameCard.getPosition());
                usedPositions.add(firstCard.getPosition());
                usedPositions.add(secondCard.getPosition());
            }
        }
        return missionPoints;
    }

    /**
     * Represents a 2D position with x and y coordinates.
     */
    public record Position(int x, int y) {
        /**
         * Constructor for the Position class.
         *
         * @param x The x-coordinate.
         * @param y The y-coordinate.
         */

        public Position {
        }

        /**
         * Retrieves the x-coordinate.
         *
         * @return The x-coordinate.
         */
        @Override
        public int x() {
            return this.x;
        }

        /**
         * Retrieves the y-coordinate.
         *
         * @return The y-coordinate.
         */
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