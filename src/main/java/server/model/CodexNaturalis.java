package server.model;

import org.jetbrains.annotations.NotNull;
import server.model.utils.card.Card;
import server.model.utils.card.GameCard;
import server.model.utils.card.ObjectiveCard;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * There will be a CodexNaturalis per User since its basically it's gaming field
 */
public class CodexNaturalis {
    private boolean isEnded;
    private int objectivePoints;
    private int secretPoints;
    int[] resources;
    private List<GameCard> field;
    private User user;

    /**
     * Constructor for the CodexNaturalis class. Initializes the game field, user, and resources.
     *
     * @param user The user associated with the game.
     */
    public CodexNaturalis(User user) {
        this.field = new ArrayList<>();
        this.isEnded = false;
        this.user = user;
        this.resources = new int[]{0, 0, 0, 0, 0, 0, 0};
    }

    /**
     * Retrieves the current field of game cards.
     *
     * @return The list of game cards representing the current field.
     */
    public List<GameCard> getField() {
        return field;
    }

    /**
     * Checks if the game has ended based on the user's score.
     *
     * @return {@code true} if the game has ended, {@code false} otherwise.
     */
    public boolean checkEnd() {
        if (this.user.getScore() < 20)
            return this.isEnded = false;
        return this.isEnded = true;
    }

    /**
     * Checks if we made more point (via objectives)
     */
    public void publicObjectivePointsUpdater(Card publicObjectiveCard) {
        this.objectivePoints = user.getObjectiveCard().getMission().getPoints();
    }

    /**
     * Checks if we made more point (via secret objectives)
     */
    public void secretObjectivePointsCounter(Card secretObjectiveCard) {
        this.secretPoints = user.getSecretObjectiveCard().getMission().getPoints();
    }


    /**
     * Resets the resources array to all zeros.
     */
    public void resourceResetter() {
        Arrays.fill(resources, 0);
    }

    /**
     * Updates resources based on the corners of the cards in the field.
     */
    public void resourcesUpdater() { // -------------- test needed
        resourceResetter();

        for (GameCard card : field) {
            for (int cornerNumber = 0; cornerNumber < 4; cornerNumber++) {
                String cornerValue = card.getCorners()[cornerNumber];
                updateResourceCount(cornerValue);
            }
        }
    }

    /**
     * Updates the resource count based on the given corner value.
     *
     * @param resourceValue the value of the corner
     */
    private void updateResourceCount(@NotNull String resourceValue) { // -------------- test needed
        switch (resourceValue) {
            case "M":
                resources[0]++;
                break;
            case "L":
                resources[1]++;
                break;
            case "W":
                resources[2]++;
                break;
            case "B":
                resources[3]++;
                break;
            case "Q":
                resources[4]++;
                break;
            case "P":
                resources[5]++;
                break;
            case "I":
                resources[6]++;
                break;
        }
    }

    /**
     * Adds resources based on the terrain values of the user's terrain card.
     */
    public void addTerrainResources() {
        for (String value : user.getTerrainCard().getTerrain()) {
            updateResourceCount(value);
        }
    }

    /**
     * Retrieves the number of mushrooms.
     *
     * @return The number of mushrooms.
     */
    public int getMushrooms() {
        return this.resources[0];
    }

    /**
     * Retrieves the number of leaves.
     *
     * @return The number of leaves.
     */
    public int getLeaves() {
        return this.resources[1];
    }

    /**
     * Retrieves the number of wolves.
     *
     * @return The number of wolves.
     */
    public int getWolves() {
        return this.resources[2];
    }

    /**
     * Retrieves the number of butterflies.
     *
     * @return The number of butterflies.
     */
    public int getButterflies() {
        return this.resources[3];
    }

    /**
     * Retrieves the number of quills.
     *
     * @return The number of quills.
     */
    public int getQuills() {
        return this.resources[4];
    }

    /**
     * Retrieves the number of parchments.
     *
     * @return The number of parchments.
     */
    public int getParchments() {
        return this.resources[5];
    }

    /**
     * Retrieves the number of inkwells.
     *
     * @return The number of inkwells.
     */
    public int getInkwells() {
        return this.resources[6];
    }

    /**
     * Searches for available positions on the game field based on the current cards.
     * An available position is defined as a position where a card can be placed
     * without violating the corner matching rules.
     *
     * @return a list of available positions on the game field
     */
    public List<String> searchAvailablePositions() { // -------------- test needed
        ArrayList<String> availablePositions = new ArrayList<>();

        for (GameCard card : field) {
            for (int cornerNumber = 0; cornerNumber < 4; cornerNumber++) {
                String cornerValue = card.getCorners()[cornerNumber];

                if ("N".equals(cornerValue) || cornerValue.length() > 1)
                    continue;

                if (isValidPosition(card, cornerNumber))
                    availablePositions.add(card.getPosition());

            }
        }

        return availablePositions;
    }

    /**
     * Checks if a given position on a card is valid based on the matching corner rules.
     *
     * @param card         the game card to check
     * @param cornerNumber the corner number to check (0 for top-left, 1 for top-right,
     *                     2 for bottom-left, 3 for bottom-right)
     * @return true if the position is valid, false otherwise
     */
    private boolean isValidPosition(@NotNull GameCard card, int cornerNumber) { // -------------- test needed
        GameCard cardTop = getCardAtRelativePosition(card, 0, 2);
        GameCard cardBottom = getCardAtRelativePosition(card, 0, -2);
        GameCard cardLeft = getCardAtRelativePosition(card, -2, 0);
        GameCard cardRight = getCardAtRelativePosition(card, 2, 0);

        String cardTopLeft = getCardAtRelativePosition(card, -2, 2).getCorners()[3];
        String cardTopRight = getCardAtRelativePosition(card, 2, 2).getCorners()[2];
        String cardBottomLeft = getCardAtRelativePosition(card, -2, -2).getCorners()[1];
        String cardBottomRight = getCardAtRelativePosition(card, 2, -2).getCorners()[0];

        return switch (cornerNumber) {
            case 0 ->
                    !"N".equals(cardTop.getCorners()[2]) && !"N".equals(cardTopLeft) && !"N".equals(cardLeft.getCorners()[1]) && cardTop.getCorners()[2].length() == 1 && cardTopLeft.length() == 1 && cardLeft.getCorners()[1].length() == 1;
            case 1 ->
                    !"N".equals(cardTop.getCorners()[3]) && !"N".equals(cardTopRight) && !"N".equals(cardRight.getCorners()[0]) && cardTop.getCorners()[3].length() == 1 && cardTopRight.length() == 1 && cardRight.getCorners()[0].length() == 1;
            case 2 ->
                    !"N".equals(cardBottom.getCorners()[0]) && !"N".equals(cardBottomLeft) && !"N".equals(cardLeft.getCorners()[3]) && cardBottom.getCorners()[0].length() == 1 && cardBottomLeft.length() == 1 && cardLeft.getCorners()[3].length() == 1;
            case 3 ->
                    !"N".equals(cardBottom.getCorners()[1]) && !"N".equals(cardBottomRight) && !"N".equals(cardRight.getCorners()[2]) && cardBottom.getCorners()[1].length() == 1 && cardBottomRight.length() == 1 && cardRight.getCorners()[2].length() == 1;
            default -> false;
        };
    }

    /**
     * Retrieves the card at a relative position to the base card.
     *
     * @param baseCard The base card to start from.
     * @param offsetX  The offset in the x-direction.
     * @param offsetY  The offset in the y-direction.
     * @return The card at the relative position, or null if not found.
     */
    private GameCard getCardAtRelativePosition(@NotNull GameCard baseCard, int offsetX, int offsetY) {
        int newX = baseCard.getX() + offsetX;
        int newY = baseCard.getY() + offsetY;
        return searchCardWithPosition(STR."#\{newX}|\{newY}");
    }

    /**
     * Counts the number of cards touched by the given card's corner.
     *
     * @param card         The card to check.
     * @param cornerNumber The corner number to check (0-3).
     * @return The count of touched cards.
     */
    public int countTouchedCards(@NotNull GameCard card, int cornerNumber) { // -------------- test needed
        int countTouched = 1;
        GameCard cardTop = getCardAtRelativePosition(card, 0, 2);
        GameCard cardBottom = getCardAtRelativePosition(card, 0, -2);
        GameCard cardLeft = getCardAtRelativePosition(card, -2, 0);
        GameCard cardRight = getCardAtRelativePosition(card, 2, 0);

        GameCard cardTopLeft = getCardAtRelativePosition(card, -2, 2);
        GameCard cardTopRight = getCardAtRelativePosition(card, 2, 2);
        GameCard cardBottomLeft = getCardAtRelativePosition(card, -2, -2);
        GameCard cardBottomRight = getCardAtRelativePosition(card, 2, -2);


        switch (cornerNumber) {
            case 0:
                if (cardTop != null)
                    countTouched++;
                if (cardTopLeft != null)
                    countTouched++;
                if (cardLeft != null)
                    countTouched++;
                break;
            case 1:
                if (cardTop != null)
                    countTouched++;
                if (cardTopRight != null)
                    countTouched++;
                if (cardRight != null)
                    countTouched++;
                break;
            case 2:
                if (cardBottom != null)
                    countTouched++;
                if (cardBottomLeft != null)
                    countTouched++;
                if (cardLeft != null)
                    countTouched++;
                break;
            case 3:
                if (cardBottom != null)
                    countTouched++;
                if (cardBottomRight != null)
                    countTouched++;
                if (cardRight != null)
                    countTouched++;
                break;
        }
        return countTouched;
    }

    /**
     * Searches for a game card with the specified position.
     *
     * @param position The position of the card to search for.
     * @return The game card with the specified position, or {@code null} if not found.
     */

    public GameCard searchCardWithPosition(String position) {
        return field.stream()
                .filter(card -> card.getPosition().equals(position))
                .findFirst()
                .orElse(null);
    }

    /**
     * Adds a game card to the table field.
     *
     * @param card The game card to add.
     */
    public void addCardTable(GameCard card) {
        field.add(card);
    }

    /**
     * Retrieves the objective points.
     *
     * @return The objective points.
     */
    public int getObjectivePoints() {
        return this.objectivePoints;
    }

    /**
     * Retrieves the array of resources.
     *
     * @return The array of resources.
     */
    public int[] getResources() {
        return this.resources;
    }


}
