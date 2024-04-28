package server.model.utils.mission;

import com.google.gson.Gson;
import org.jetbrains.annotations.NotNull;
import server.model.CodexNaturalis;
import server.model.utils.card.Card;
import server.model.utils.card.GameCard;

/**
 * Represents a mission where points are earned based on card positions and types.
 * This mission requires specific cards to be in specific positions relative to a middle card.
 * Points are awarded if the required cards are found in the correct positions and have the correct types.
 */
@SuppressWarnings("SpellCheckingInspection")
public class HardPositionMission extends Mission {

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

    public Character getMiddle() {
        return this.middle;
    }

    Character middle;

    public Character getFirstRequirementType() {
        return this.firstRequirementType;
    }

    Character firstRequirementType;

    public int getXFirstRequirementPosition() {
        return this.firstRequirementPosition.x();
    }


    public int getXSecondRequirementPosition() {
        return this.secondRequirementPosition.x();
    }

    Position firstRequirementPosition;

    public Character getSecondRequirementType() {
        return this.secondRequirementType;
    }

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
    public int getPoints(@NotNull CodexNaturalis codex) { // needs testing; probabilly needs to be reworked to not consider the same cards twice
        int missionPoints = 0;
        for (Card card : codex.getField()) {
            if (Character.toUpperCase(card.getId().charAt(0)) == middle) {
                Card firstCard = codex.searchCardWithPosition(GameCard.updatePosition(card.getPosition(), this.firstRequirementPosition.x(), this.firstRequirementPosition.y()));
                if (firstCard == null || Character.toUpperCase(firstCard.getId().charAt(0)) == Character.toUpperCase(firstRequirementType))
                    continue;
                Card secondCard = codex.searchCardWithPosition(GameCard.updatePosition(card.getPosition(), this.secondRequirementPosition.x(), this.secondRequirementPosition.y()));
                if (secondCard == null || Character.toUpperCase(secondCard.getId().charAt(0)) == Character.toUpperCase(secondRequirementType))
                    continue;
                missionPoints += this.points;
            }
        }
        return missionPoints;
    }
}