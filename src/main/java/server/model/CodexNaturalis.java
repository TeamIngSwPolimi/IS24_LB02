package server.model;

import org.jetbrains.annotations.NotNull;
import server.model.utils.card.Card;
import server.model.utils.card.GameCard;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * There will be a CodexNaturalis per User since its basically it's gaming field
 */
public class CodexNaturalis {
    private boolean isEnded;
    private int objectivePoints;
    private int secretCard;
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
     * Checks if we made more point (via objectives) and in case we did it adds them
     */
    public void publicObjectivePointsUpdater(Card publicObjectiveCard) {
        // Needs Mission section developed
    }

    /**
     * Checks if we made more point (via secret objectives) and in case we did it adds them to our secret point total
     */
    public void secretObjectivePointsCounter(Card secretObjectiveCard) {
        // Needs Mission section developed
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
     * Retrieves the number of leafs.
     *
     * @return The number of leafs.
     */
    public int getLeafs() {
        return this.resources[1];
    }

    /**
     * Retrieves the number of wolfs.
     *
     * @return The number of wolfs.
     */
    public int getWolfs() {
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
        GameCard cardTop = searchCardWithPosition(GameCard.updatePosition(card.getPosition(), 0, 2));
        GameCard cardBottom = searchCardWithPosition(GameCard.updatePosition(card.getPosition(), 0, -2));
        GameCard cardLeft = searchCardWithPosition(GameCard.updatePosition(card.getPosition(), -2, 0));
        GameCard cardRight = searchCardWithPosition(GameCard.updatePosition(card.getPosition(), 2, 0));

        String cardTopLeft = cardTop.getCorners()[3];
        String cardTopRight = cardTop.getCorners()[2];
        String cardBottomLeft = cardBottom.getCorners()[1];
        String cardBottomRight = cardBottom.getCorners()[0];

        return switch (cornerNumber) {
            case 0 ->
                    !"N".equals(cardTop.getCorners()[2]) && cardTopLeft.length() <= 1 && !"N".equals(cardLeft.getCorners()[1]) && cardLeft.getCorners()[1].length() <= 1;
            case 1 ->
                    !"N".equals(cardTop.getCorners()[3]) && cardTopRight.length() <= 1 && !"N".equals(cardRight.getCorners()[0]) && cardRight.getCorners()[0].length() <= 1;
            case 2 ->
                    !"N".equals(cardBottom.getCorners()[0]) && cardBottomLeft.length() <= 1 && !"N".equals(cardLeft.getCorners()[3]) && cardLeft.getCorners()[3].length() <= 1;
            case 3 ->
                    !"N".equals(cardBottom.getCorners()[1]) && cardBottomRight.length() <= 1 && !"N".equals(cardRight.getCorners()[2]) && cardRight.getCorners()[2].length() <= 1;
            default -> false;
        };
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
}
