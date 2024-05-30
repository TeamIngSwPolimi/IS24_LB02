package it.polimi.ingsw.server.model;

import com.google.gson.Gson;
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

    public CodexNaturalis() {
        this.field = new ArrayList<>();
        this.secretObjectives = new ArrayList<>();
        this.availablePositions = new LinkedHashSet<>();
        this.resources = new int[]{0, 0, 0, 0, 0, 0, 0};
    }

    /**
     * Converts a JSON string to a CodexNaturalis object.
     *
     * @param json The JSON string to deserialize.
     * @return The deserialized CodexNaturalis object.
     */
    public static CodexNaturalis deserialize(String json) { // needs GameController save/load testing
        Gson gson = new Gson();
        return gson.fromJson(json, CodexNaturalis.class);
    }

    /**
     * Generates a mapping of integer indices to characters representing card types.
     *
     * @return A map where integer indices are mapped to characters representing card types.
     */
    public static @NotNull Map<Integer, Character> generateIndexToCharMap() {
        Map<Integer, Character> indexToChar = new HashMap<>();
        indexToChar.put(0, 'M');
        indexToChar.put(1, 'L');
        indexToChar.put(2, 'W');
        indexToChar.put(3, 'B');
        indexToChar.put(4, 'Q');
        indexToChar.put(5, 'P');
        indexToChar.put(6, 'I');
        return indexToChar;
    }

    /**
     * Counts the number of cards touched at the given position.
     *
     * @param position The position to check for touched cards.
     * @return The count of cards touched at the specified position.
     */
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

    /**
     * Retrieves the card at the position offset by the specified values.
     *
     * @param position The initial position.
     * @param offsetX  The offset in the x-direction.
     * @param offsetY  The offset in the y-direction.
     * @return The card at the relative position.
     */
    private GameCard getCardAtRelativePosition(@NotNull String position, int offsetX, int offsetY) {
        String[] parts = position.split("\\|");
        int newX = Integer.parseInt(parts[0].substring(1)) + offsetX;
        int newY = Integer.parseInt(parts[1]) + offsetY;
        return searchCardWithPosition("#" + newX + "|" + newY);
    }

    public void placeCard(@NotNull GameCard card, String position) {
        card.setPosition(position);
        if (card.isFlipped())
            card.setCorners(new String[]{" ", " ", " ", " "});
        addCardTable(card);
    }

    public void updateCorners(String position, GameCard placingCard) {
        GameCard[] corners = {searchCardWithPosition(GameCard.updatePosition(position, -1, 1)), searchCardWithPosition(GameCard.updatePosition(position, 1, 1)), searchCardWithPosition(GameCard.updatePosition(position, -1, -1)), searchCardWithPosition(GameCard.updatePosition(position, 1, -1))};
        if (corners[0] != null) corners[0].setBRCorner(placingCard.getId());
        if (corners[1] != null) corners[1].setBLCorner(placingCard.getId());
        if (corners[2] != null) corners[2].setTRCorner(placingCard.getId());
        if (corners[3] != null) corners[3].setTLCorner(placingCard.getId());
    }

    public void addCardTable(GameCard card) {
        this.field.add(card);
    }

    public void resourcesUpdater() {
        Arrays.fill(this.resources, 0);
        for (GameCard card : field) {
            for (String cornerValue : card.getCorners())
                updateResourceCount(cornerValue);
            if(card.isFlipped()) updateResourceCount(String.valueOf(card.getSeed()).toUpperCase());
        }
        if (!this.terrainCard.isFlipped())
            for (int resourceIndex = 0; resourceIndex < 4; resourceIndex++)
                this.resources[resourceIndex] += this.terrainCard.getTerrain()[resourceIndex];
    }

    private void updateResourceCount(@NotNull String resourceValue) {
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

    public void secretObjectivePointsUpdater() {
        this.secretObjectivePoints = this.secretObjectives.getFirst().getMission().getPoints(this);
    }

    public void updateAvailablePositions() {
        this.availablePositions = searchAvailablePositions();
    }

    private @NotNull Set<String> searchAvailablePositions() {
        Set<String> availablePositions = new LinkedHashSet<>();
        for (GameCard card : field)
            for (int cornerNumber = 0; cornerNumber < 4; cornerNumber++) {
                String cornerValue = card.getCorners()[cornerNumber];
                if (("N".equals(cornerValue) && !card.isFlipped()) || cornerValue.length() > 1) continue;
                if (isValidPosition(card, cornerNumber)) {
                    int offsetX = (cornerNumber == 0 || cornerNumber == 2) ? -1 : 1;
                    int offsetY = (cornerNumber == 0 || cornerNumber == 1) ? 1 : -1;
                    availablePositions.add("#" + (card.getX() + offsetX) + "|" + (card.getY() + offsetY));
                }
            }
        return availablePositions;
    }

    public boolean isValidPosition(@NotNull GameCard card, int cornerNumber) {
        GameCard cardTop = getCardAtRelativePosition(card, 0, 2);
        GameCard cardBottom = getCardAtRelativePosition(card, 0, -2);
        GameCard cardLeft = getCardAtRelativePosition(card, -2, 0);
        GameCard cardRight = getCardAtRelativePosition(card, 2, 0);
        String thisAngle = card.getCorners()[cornerNumber];
        return switch (cornerNumber) {
            case 0 -> isValidCorner(card, cardTop, cardLeft, thisAngle,1,2,3, -1, 1);
            case 1 -> isValidCorner(card, cardTop, cardRight, thisAngle, 0,3,2,1, 1);
            case 2 -> isValidCorner(card, cardBottom, cardLeft, thisAngle, 3,0,1,-1, -1);
            case 3 -> isValidCorner(card, cardBottom, cardRight, thisAngle, 2,1,0,1, -1);
            default -> false;
        };
    }

    private boolean isValidCorner(GameCard card, GameCard cardY, GameCard cardX, String thisAngle,int cornerIndexX, int cornerIndexY,int cornerIndexAngle, int offsetX, int offsetY) {
        if (getCardAtRelativePosition(card, offsetX, offsetY) != null) return false;
        GameCard cardAngle = getCardAtRelativePosition(card, offsetX*2, offsetY*2);
        String cornerAngle = (cardAngle != null) ? cardAngle.getCorners()[cornerIndexAngle] : " ";
        String cornerY = (cardY != null) ? cardY.getCorners()[cornerIndexY] : " ";
        String cornerX = (cardX != null) ? cardX.getCorners()[cornerIndexX] : " ";
        return !cornerY.equals("N") && !cornerX.equals("N") && !thisAngle.equals("N") && !cornerAngle.equals("N") && cornerY.length() == 1 && cornerX.length() == 1 && thisAngle.length() == 1 && cornerAngle.length() == 1;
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

    public Set<String> getAvailablePositions() {
        return this.availablePositions = (this.availablePositions.isEmpty()) ? searchAvailablePositions() : this.availablePositions;
    }

    public int getButterflies() {
        return this.resources[3];
    }

    public ArrayList<GameCard> getField() {
        return this.field;
    }

    public int getInkwells() {
        return this.resources[6];
    }

    public int getLeaves() {
        return this.resources[1];
    }

    public int getMushrooms() {
        return this.resources[0];
    }

    public int getObjectivePoints() {
        return this.objectivePoints;
    }

    public void setObjectivePoints(int objectivePoint) {
        this.objectivePoints = objectivePoint;
    }

    public int getParchments() {
        return this.resources[5];
    }

    public int getQuills() {
        return this.resources[4];
    }

    public int[] getRequirementResources() {
        return Arrays.copyOfRange(this.resources, 0, 4);
    }

    public int[] getResources() {
        return this.resources;
    }

    public void setResources(int[] resources) {
        this.resources = resources;
    }

    public ArrayList<ObjectiveCard> getSecretObjectiveCards() {
        return this.secretObjectives;
    }

    public int getSecretObjectivePoints() {
        return this.secretObjectivePoints;
    }

    public int getWolves() {
        return this.resources[2];
    }

    public ObjectiveCard getSecretObjective() {
        return this.secretObjectives.getFirst();
    }

    public void setSecretObjective(int indexSecret) {
        this.secretObjectives.remove(indexSecret == 0 ? 1 : 0);
    }

    public void setSecretObjectives(ArrayList<ObjectiveCard> secretObjectives) {
        this.secretObjectives = secretObjectives;
    }

    public TerrainCard getTerrain() {
        return this.terrainCard;
    }

    public void setTerrain(@NotNull TerrainCard terrain) {
        terrain.setPosition("#0|0");
        this.field.add(terrain);
        this.terrainCard = terrain;
    }
}
