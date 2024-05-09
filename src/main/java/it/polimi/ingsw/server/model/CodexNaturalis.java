package it.polimi.ingsw.server.model;

import com.google.gson.Gson;
import it.polimi.ingsw.server.model.utils.Board;
import org.jetbrains.annotations.NotNull;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import it.polimi.ingsw.server.model.utils.card.ObjectiveCard;
import it.polimi.ingsw.server.model.utils.card.TerrainCard;

import java.io.Serializable;
import java.util.*;

/**
 * Represents the CodexNaturalis, which is the gaming field for each user.
 */
@SuppressWarnings("SpellCheckingInspection")
public class CodexNaturalis implements Serializable {
    private final ArrayList<GameCard> field;
    private int objectivePoints, secretObjectivePoints;
    private ArrayList<ObjectiveCard> secretObjectives;
    private Set<String> availablePositions;
    private int[] resources;
    private TerrainCard terrainCard;

    /**
     * Default constructor for CodexNaturalis.
     */
    public CodexNaturalis() {
        this.field = new ArrayList<>();
        this.secretObjectives = new ArrayList<>();
        this.availablePositions = new LinkedHashSet<>();
        this.resources = new int[]{0, 0, 0, 0, 0, 0, 0};
    }

    /**
     * Deserializes a JSON string to a CodexNaturalis object.
     *
     * @param json The JSON string to deserialize.
     * @return The deserialized CodexNaturalis object.
     */
    public static CodexNaturalis deserialize(String json) { // needs GameController save/load testing
        Gson gson = new Gson();
        return gson.fromJson(json, CodexNaturalis.class);
    }

    public static @NotNull Map<Integer, Character> generateIndexToCharMap() {
        Map<Integer, Character> indexToChar = new HashMap<>();
        indexToChar.put(0, 'M');
        indexToChar.put(1, 'L');
        indexToChar.put(2, 'W');
        indexToChar.put(3, 'B');
        return indexToChar;
    }

    public int countTouchedCards(String position) {
        int countTouched = 0;
        GameCard[] cards = {getCardAtRelativePosition(position, -1, 1),   // TopLeft
                getCardAtRelativePosition(position, 1, 1),    // TopRight
                getCardAtRelativePosition(position, -1, -1),  // BottomLeft
                getCardAtRelativePosition(position, 1, -1)    // BottomRight
        };
        for (int cardIndex = 0; cardIndex < 4; cardIndex++)
            if (cards[cardIndex] != null) countTouched++;
        return countTouched;
    }

    private GameCard getCardAtRelativePosition(@NotNull String position, int offsetX, int offsetY) {
        String[] parts = position.split("\\|");
        int newX = Integer.parseInt(parts[0].substring(1)) + offsetX;
        int newY = Integer.parseInt(parts[1]) + offsetY;
        return searchCardWithPosition("#" + newX + "|" + newY);
    }

    /**
     * Places a card on the gaming field.
     *
     * @param card     The card to place.
     * @param position The position to place the card.
     */
    public void placeCard(@NotNull GameCard card, String position) {
        card.setPosition(position);
        if (card.isFlipped())       // if (card.isFlipped() && card.getId().charAt(0) != 't')
            card.setCorners(new String[]{" ", " ", " ", " "});
        addCardTable(card);
    }

    /**
     * Updates the corner information for the placing card.
     *
     * @param position    The position of the card.
     * @param placingCard The card being placed.
     */
    public void updateCorners(String position, GameCard placingCard) {
        GameCard[] corners = {searchCardWithPosition(GameCard.updatePosition(position, -1, 1)), searchCardWithPosition(GameCard.updatePosition(position, 1, 1)), searchCardWithPosition(GameCard.updatePosition(position, -1, -1)), searchCardWithPosition(GameCard.updatePosition(position, 1, -1))};
        if (corners[0] != null) corners[0].setBRCorner(placingCard.getId());
        if (corners[1] != null) corners[1].setBLCorner(placingCard.getId());
        if (corners[2] != null) corners[2].setTRCorner(placingCard.getId());
        if (corners[3] != null) corners[3].setTLCorner(placingCard.getId());
    }

    /**
     * Adds a card to the field.
     *
     * @param card The card to add.
     */
    public void addCardTable(GameCard card) {
        this.field.add(card);
    }

    /**
     * Updates the public objective points based on the board.
     */
    public void publicObjectivePointsUpdater() {
        this.objectivePoints = Board.getObjectives()[0].getMission().getPoints(this)
                + Board.getObjectives()[1].getMission().getPoints(this);
    }

    /**
     * Updates the resources based on the cards in the field.
     */
    public void resourcesUpdater() {
        Arrays.fill(this.resources, 0);
        for (GameCard card : field)
            for (String cornerValue : card.getCorners())
                updateResourceCount(cornerValue);
        if (!this.terrainCard.isFlipped())
            for (int resourceIndex = 0; resourceIndex < 4; resourceIndex++)
                this.resources[resourceIndex] += this.terrainCard.getTerrain()[resourceIndex];
    }


    /**
     * Updates the count of a specific resource.
     *
     * @param resourceValue The value of the resource to update.
     */
    private void updateResourceCount(@NotNull String resourceValue) { // -------------- test needed
        switch (resourceValue) {
            case "M":
                this.resources[0]++;
                break;
            case "L":
                this.resources[1]++;
                break;
            case "W":
                this.resources[2]++;
                break;
            case "B":
                this.resources[3]++;
                break;
            case "Q":
                this.resources[4]++;
                break;
            case "P":
                this.resources[5]++;
                break;
            case "I":
                this.resources[6]++;
                break;
            default:
                break;
        }
    }

    /**
     * Updates the secret objective points based on the secret objectives.
     */
    public void secretObjectivePointsUpdater() {
        this.secretObjectivePoints = this.secretObjectives.getFirst().getMission().getPoints(this);
    }


    /**
     * Updates the available positions on the board.
     */
    public void updateAvailablePositions() {
        this.availablePositions = searchAvailablePositions();
    }

    /**
     * Searches and retrieves available positions on the board.
     *
     * @return Set<String> of available positions.
     */
/*
    public Set<String> searchAvailablePositions() {
        Set<String> availablePositions = new LinkedHashSet<>();

        for (GameCard card : field) {
            for (int cornerNumber = 0; cornerNumber < 4; cornerNumber++) {
                String cornerValue = card.getCorners()[cornerNumber];

                if ("N".equals(cornerValue) || cornerValue.length() > 1) continue;

                if (isValidPosition(card, cornerNumber)) {
                    switch (cornerNumber) {
                        case 0:
                            availablePositions.add("#" + (card.getX() - 1) + "|" + (card.getY() + 1));
                            break;
                        case 1:
                            availablePositions.add("#" + (card.getX() + 1) + "|" + (card.getY() + 1));
                            break;
                        case 2:
                            availablePositions.add("#" + (card.getX() - 1) + "|" + (card.getY() - 1));
                            break;
                        case 3:
                            availablePositions.add("#" + (card.getX() + 1) + "|" + (card.getY() - 1));
                            break;
                        default: // Handle invalid corner
                            throw new IllegalArgumentException("Invalid corner!");
                    }

                }
            }
        }

        return availablePositions;
    }


 */ // if new code gives problems check the old one
    public Set<String> searchAvailablePositions() {
        Set<String> availablePositions = new LinkedHashSet<>();
        for (GameCard card : field)
            for (int cornerNumber = 0; cornerNumber < 4; cornerNumber++) {
                String cornerValue = card.getCorners()[cornerNumber];
                if ("N".equals(cornerValue) || cornerValue.length() > 1) continue;
                if (isValidPosition(card, cornerNumber)) {
                    int offsetX = (cornerNumber == 0 || cornerNumber == 2) ? -1 : 1;
                    int offsetY = (cornerNumber == 0 || cornerNumber == 1) ? 1 : -1;
                    availablePositions.add("#" + (card.getX() + offsetX) + "|" + (card.getY() + offsetY));
                }
            }
        return availablePositions;
    }

    /**
     * Checks if a position is valid for a given card and corner.
     *
     * @param card         The card to check.
     * @param cornerNumber The corner number to check.
     * @return True if the position is valid, false otherwise.
     */
    /*
    public boolean isValidPosition(@NotNull GameCard card, int cornerNumber) {
        GameCard cardTop = getCardAtRelativePosition(card, 0, 2);
        GameCard cardBottom = getCardAtRelativePosition(card, 0, -2);
        GameCard cardLeft = getCardAtRelativePosition(card, -2, 0);
        GameCard cardRight = getCardAtRelativePosition(card, 2, 0);

        String thisAngle;
        if (card instanceof TerrainCard && card.isFlipped()) thisAngle = ((TerrainCard) card).getBack()[cornerNumber];
        else thisAngle = card.getCorners()[cornerNumber];

        switch (cornerNumber) {
            case 0: {
                if (getCardAtRelativePosition(card, -1, 1) != null) return false;
                GameCard cardTopLeft = getCardAtRelativePosition(card, -2, 2);
                String cornerCardTopLeft = (cardTopLeft != null) ? cardTopLeft.getCorners()[3] : " ";
                String topCorner = (cardTop != null) ? cardTop.getCorners()[2] : " ";
                String leftCorner = (cardLeft != null) ? cardLeft.getCorners()[1] : " ";
                return !topCorner.equals("N") && !cornerCardTopLeft.equals("N") && !leftCorner.equals("N") && !thisAngle.equals("N") && topCorner.length() == 1 && cornerCardTopLeft.length() == 1 && leftCorner.length() == 1 && thisAngle.length() == 1;
            }
            case 1: {
                if (getCardAtRelativePosition(card, 1, 1) != null) return false;
                GameCard cardTopRight = getCardAtRelativePosition(card, 2, 2);
                String cornerCardTopRight = (cardTopRight != null) ? cardTopRight.getCorners()[2] : " ";
                String topCorner = (cardTop != null) ? cardTop.getCorners()[3] : " ";
                String rightCorner = (cardRight != null) ? cardRight.getCorners()[0] : " ";
                return !topCorner.equals("N") && !cornerCardTopRight.equals("N") && !rightCorner.equals("N") && !thisAngle.equals("N") && topCorner.length() == 1 && cornerCardTopRight.length() == 1 && rightCorner.length() == 1 && thisAngle.length() == 1;
            }
            case 2: {
                if (getCardAtRelativePosition(card, -1, -1) != null) return false;
                GameCard cardBottomLeft = getCardAtRelativePosition(card, -2, -2);
                String cornerCardBottomLeft = (cardBottomLeft != null) ? cardBottomLeft.getCorners()[1] : " ";
                String bottomCorner = (cardBottom != null) ? cardBottom.getCorners()[0] : " ";
                String leftCorner = (cardLeft != null) ? cardLeft.getCorners()[3] : " ";
                return !bottomCorner.equals("N") && !cornerCardBottomLeft.equals("N") && !leftCorner.equals("N") && !thisAngle.equals("N") && bottomCorner.length() == 1 && cornerCardBottomLeft.length() == 1 && leftCorner.length() == 1 && thisAngle.length() == 1;
            }
            case 3: {
                if (getCardAtRelativePosition(card, 1, -1) != null) return false;
                GameCard cardBottomRight = getCardAtRelativePosition(card, 2, -2);
                String cornerCardBottomRight = (cardBottomRight != null) ? cardBottomRight.getCorners()[0] : " ";
                String bottomCorner = (cardBottom != null) ? cardBottom.getCorners()[1] : " ";
                String rightCorner = (cardRight != null) ? cardRight.getCorners()[2] : " ";
                return !bottomCorner.equals("N") && !cornerCardBottomRight.equals("N") && !rightCorner.equals("N") && !thisAngle.equals("N") && bottomCorner.length() == 1 && cornerCardBottomRight.length() == 1 && rightCorner.length() == 1 && thisAngle.length() == 1;
            }
            default:
                return false;
        }
    }
     */ // old code; if new doesn't work use parts of the old one
    public boolean isValidPosition(@NotNull GameCard card, int cornerNumber) {
        GameCard cardTop = getCardAtRelativePosition(card, 0, 2);
        GameCard cardBottom = getCardAtRelativePosition(card, 0, -2);
        GameCard cardLeft = getCardAtRelativePosition(card, -2, 0);
        GameCard cardRight = getCardAtRelativePosition(card, 2, 0);
        String thisAngle = card.getCorners()[cornerNumber];
        return switch (cornerNumber) {
            case 0 -> isValidCorner(card, cardTop, cardLeft, thisAngle, -1, 1);
            case 1 -> isValidCorner(card, cardTop, cardRight, thisAngle, 1, 1);
            case 2 -> isValidCorner(card, cardBottom, cardLeft, thisAngle, -1, -1);
            case 3 -> isValidCorner(card, cardBottom, cardRight, thisAngle, 1, -1);
            default -> false;
        };
    }

    private boolean isValidCorner(GameCard card, GameCard adjacentCard1, GameCard adjacentCard2, String thisAngle, int offsetX, int offsetY) {
        if (getCardAtRelativePosition(card, offsetX, offsetY) != null) return false;
        if (adjacentCard1 != null && adjacentCard1.getCorners().length > (3 - offsetX)) return false;
        if (adjacentCard2 != null && adjacentCard2.getCorners().length > (2 + offsetY)) return false;
        String adjacentCorner1 = (adjacentCard1 != null) ? adjacentCard1.getCorners()[3 - Math.abs(offsetX)] : " ";
        String adjacentCorner2 = (adjacentCard2 != null) ? adjacentCard2.getCorners()[2 + offsetY] : " ";
        return !adjacentCorner1.equals("N") && !adjacentCorner2.equals("N") && !thisAngle.equals("N") && adjacentCorner1.length() == 1 && adjacentCorner2.length() == 1 && thisAngle.length() == 1;
    }


    /**
     * Retrieves the card at a relative position to a base card.
     *
     * @param baseCard The base card.
     * @param offsetX  The offset in the x direction.
     * @param offsetY  The offset in the y direction.
     * @return The card at the relative position.
     */
    private GameCard getCardAtRelativePosition(@NotNull GameCard baseCard, int offsetX, int offsetY) {
        return searchCardWithPosition("#" + (baseCard.getX() + offsetX) + "|" + (baseCard.getY() + offsetY));
    }


    /**
     * Searches for a card with a specific position.
     *
     * @param position The position to search for.
     * @return The card with the specified position or null if not found.
     */
    public GameCard searchCardWithPosition(String position) {
        return this.field.stream()
                .filter(card -> card.getPosition().equals(position))
                .findFirst()
                .orElse(null);
    }

    /**
     * Retrieves the available positions.
     *
     * @return The available positions.
     */
    public Set<String> getAvailablePositions() {
        return this.availablePositions;
    }


    /**
     * Retrieves the number of butterflies.
     *
     * @return The number of butterflies.
     */
    @SuppressWarnings("unused")
    public int getButterflies() {
        return this.resources[3];
    }

    /**
     * Retrieves the game field.
     *
     * @return The game field.
     */
    public ArrayList<GameCard> getField() {
        return this.field;
    }

    /**
     * Retrieves the number of inkwells.
     *
     * @return The number of inkwells.
     */
    @SuppressWarnings("unused")
    public int getInkwells() {
        return this.resources[6];
    }

    /**
     * Retrieves the number of leaves.
     *
     * @return The number of leaves.
     */
    @SuppressWarnings("unused")
    public int getLeaves() {
        return this.resources[1];
    }

    /**
     * Retrieves the number of mushrooms.
     *
     * @return The number of mushrooms.
     */
    @SuppressWarnings("unused")
    public int getMushrooms() {
        return this.resources[0];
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
     * Retrieves the number of parchments.
     *
     * @return The number of parchments.
     */
    @SuppressWarnings("unused")
    public int getParchments() {
        return this.resources[5];
    }

    /**
     * Retrieves the number of quills.
     *
     * @return The number of quills.
     */
    @SuppressWarnings("unused")
    public int getQuills() {
        return this.resources[4];
    }

    /**
     * Retrieves the resource requirements.
     *
     * @return The resource requirements.
     */
    public int[] getRequirementResources() {
        return Arrays.copyOfRange(this.resources, 0, 4);
    }

    /**
     * Retrieves the resources array.
     *
     * @return The resources array.
     */
    public int[] getResources() {
        return this.resources;
    }

    public void setResources(int[] resources) {
        this.resources = resources;
    }

    /**
     * Retrieves the secret objective cards.
     *
     * @return The secret objective cards.
     */
    public ArrayList<ObjectiveCard> getSecretObjectiveCards() {
        return this.secretObjectives;
    }

    /**
     * Retrieves the secret objective points.
     *
     * @return The secret objective points.
     */
    public int getSecretObjectivePoints() {
        return this.secretObjectivePoints;
    }

    /**
     * Retrieves the number of wolves.
     *
     * @return The number of wolves.
     */
    @SuppressWarnings("unused")
    public int getWolves() {
        return this.resources[2];
    }

    public void setSecretObjective(int indexSecret) {
        this.secretObjectives.remove(indexSecret == 0 ? 1 : 0);
    }

    public ObjectiveCard getSecretObjective() {
        return this.secretObjectives.getFirst();
    }

    /**
     * Sets the secret objectives.
     *
     * @param secretObjectives The secret objectives to set.
     */
    public void setSecretObjectives(ArrayList<ObjectiveCard> secretObjectives) {
        this.secretObjectives = secretObjectives;
    }

    /**
     * Sets the terrain card.
     *
     * @param terrain The terrain card to set.
     */
    public void setTerrain(@NotNull TerrainCard terrain) {
        terrain.setPosition("#0|0");
        this.field.add(terrain);
        this.terrainCard = terrain;
    }

    public TerrainCard getTerrain() {
        return this.terrainCard;
    }
}
