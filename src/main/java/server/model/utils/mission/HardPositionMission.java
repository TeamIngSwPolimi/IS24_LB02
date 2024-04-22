package server.model.utils.mission;

import org.jetbrains.annotations.NotNull;
import server.model.CodexNaturalis;
import server.model.utils.card.Card;
import server.model.utils.card.GameCard;

import java.util.List;

public class HardPositionMission extends Mission {
    /**
     * Represents a 2D position with x and y coordinates.
     */
    public static class Position {
        private int x;
        private int y;

        /**
         * Constructor for the Position class.
         *
         * @param x The x-coordinate.
         * @param y The y-coordinate.
         */

        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }

        /**
         * Retrieves the x-coordinate.
         *
         * @return The x-coordinate.
         */
        public int getX() {
            return this.x;
        }

        /**
         * Sets the x-coordinate.
         *
         * @param x The new x-coordinate.
         */
        public void setX(int x) {
            this.x = x;
        }

        /**
         * Retrieves the y-coordinate.
         *
         * @return The y-coordinate.
         */
        public int getY() {
            return this.y;
        }

        /**
         * Sets the y-coordinate.
         *
         * @param y The new y-coordinate.
         */
        public void setY(int y) {
            this.y = y;
        }
    }

    Character middle;
    String firstRequirementType;
    Position firstRequirementPosition;
    String secondRequirementType;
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
    public HardPositionMission(String id, int points, Character middle, String firstRequirementType, Position firstRequirementPosition, String secondRequirementType, Position secondRequirementPosition) {
        this.id = id;
        this.points = points;
        this.middle = middle;
        this.firstRequirementType = firstRequirementType;
        this.firstRequirementPosition = firstRequirementPosition;
        this.secondRequirementType = secondRequirementType;
        this.secondRequirementPosition = secondRequirementPosition;
    }

    /**
     * Calculates the points for the mission based on the current state of the CodexNaturalis.
     *
     * @param codex The CodexNaturalis containing the game state.
     * @return The calculated points for the mission.
     */
    public int getPoints(@NotNull CodexNaturalis codex) { // needs testing
        int missionPoints = 0;
        for (Card card : codex.getField()) {
            if (Character.toUpperCase(card.getId().charAt(0)) == middle) {
                Card firstCard = codex.searchCardWithPosition(GameCard.updatePosition(card.getPosition(), this.firstRequirementPosition.x, this.firstRequirementPosition.y));
                if (firstCard == null || Character.toUpperCase(firstCard.getId().charAt(0)) == Character.toUpperCase(firstRequirementType.charAt(0)))
                    continue;
                Card secondCard = codex.searchCardWithPosition(GameCard.updatePosition(card.getPosition(), this.secondRequirementPosition.x, this.secondRequirementPosition.y));
                if (secondCard == null || Character.toUpperCase(secondCard.getId().charAt(0)) == Character.toUpperCase(secondRequirementType.charAt(0)))
                    continue;
                missionPoints += this.points;
            }
        }
        return missionPoints;
    }
}
