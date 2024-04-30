package server.model;

import com.google.gson.Gson;
import org.jetbrains.annotations.NotNull;
import server.model.utils.Board;
import server.model.utils.card.GameCard;
import server.model.utils.card.ObjectiveCard;
import server.model.utils.card.TerrainCard;

import java.io.Serializable;
import java.util.*;

/**
 * Represents the CodexNaturalis, which is the gaming field for each user.
 */
@SuppressWarnings("SpellCheckingInspection")
public class CodexNaturalis implements Serializable {
    private int objectivePoints, secretObjectivePoints;
    private ArrayList<ObjectiveCard> secretObjectives;
    private ArrayList<String> availablePositions;
    private int[] resources;
    private final List<GameCard> field;
    private TerrainCard terrainCard;
    private Board board;

    /**
     * Default constructor for CodexNaturalis.
     */
    public CodexNaturalis() {
        this.field = new ArrayList<>();
        this.resources = new int[]{0, 0, 0, 0, 0, 0, 0};
    }

    /**
     * Retrieves the game field.
     *
     * @return The game field.
     */
    public List<GameCard> getField() {
        return this.field;
    }

    /**
     * Updates the public objective points based on the board.
     */
    public void publicObjectivePointsUpdater() {
        this.objectivePoints = this.getBoard().getObjectives()[0].getMission().getPoints() + this.getBoard().getObjectives()[1].getMission().getPoints();
    }

    /**
     * Updates the secret objective points based on the secret objectives.
     */
    public void secretObjectivePointsUpdater() {
        this.secretObjectivePoints = this.secretObjectives.getFirst().getMission().getPoints();
    }

    /**
     * Resets the resources array.
     */
    public void resourceResetter() {
        Arrays.fill(this.resources, 0);
    }

    /**
     * Updates the resources based on the cards in the field.
     */
    public void resourcesUpdater() { // -------------- test needed
        resourceResetter();

        for (GameCard card : field) {
            for (int cornerNumber = 0; cornerNumber < 4; cornerNumber++) {
                String cornerValue = card.getCorners()[cornerNumber];
                updateResourceCount(cornerValue);
            }
        }
        addTerrainResources();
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
        }
    }

    /**
     * Adds terrain resources to the total resources.
     */
    public void addTerrainResources() {
        for (int resourceIndex = 0; resourceIndex < 4; resourceIndex++)
            if (this.terrainCard.getFlipped()) {
                this.resources[resourceIndex] += this.terrainCard.getTerrain()[resourceIndex];
                updateResourceCount(this.terrainCard.getBack()[resourceIndex]);
            } else updateResourceCount(this.terrainCard.getCorners()[resourceIndex]);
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
     * Retrieves the number of leaves.
     *
     * @return The number of leaves.
     */
    @SuppressWarnings("unused")
    public int getLeaves() {
        return this.resources[1];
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
     * Retrieves the number of quills.
     *
     * @return The number of quills.
     */
    @SuppressWarnings("unused")
    public int getQuills() {
        return this.resources[4];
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
     * Retrieves the number of inkwells.
     *
     * @return The number of inkwells.
     */
    @SuppressWarnings("unused")
    public int getInkwells() {
        return this.resources[6];
    }

    /**
     * Retrieves the board associated with this CodexNaturalis.
     *
     * @return The board.
     */
    private Board getBoard() {
        return this.board;
    }

    /**
     * Sets the board for this CodexNaturalis.
     *
     * @param board The new board.
     */
    public void setBoard(Board board) {
        this.board = board;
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
     * @return List of available positions.
     */
    public ArrayList<String> searchAvailablePositions() {
        ArrayList<String> availablePositions = new ArrayList<>();

        for (GameCard card : field) {
            for (int cornerNumber = 0; cornerNumber < 4; cornerNumber++) {
                String cornerValue = card.getCorners()[cornerNumber];

                if ("N".equals(cornerValue) || cornerValue.length() > 1)
                    continue;

                if (isValidPosition(card, cornerNumber))
                    switch (cornerNumber) {
                        case 0:
                            availablePositions.add(STR."#\{card.getX() - 1}|\{card.getY() + 1}");
                            break;
                        case 1:
                            availablePositions.add(STR."#\{card.getX() + 1}|\{card.getY() + 1}");
                            break;
                        case 2:
                            availablePositions.add(STR."#\{card.getX() - 1}|\{card.getY() - 1}");
                            break;
                        case 3:
                            availablePositions.add(STR."#\{card.getX() + 1}|\{card.getY() - 1}");
                            break;
                }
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
    public boolean isValidPosition(@NotNull GameCard card, int cornerNumber) {
        GameCard cardTop = getCardAtRelativePosition(card, 0, 2);
        GameCard cardBottom = getCardAtRelativePosition(card, 0, -2);
        GameCard cardLeft = getCardAtRelativePosition(card, -2, 0);
        GameCard cardRight = getCardAtRelativePosition(card, 2, 0);

        String thisAngle;
        if (card instanceof TerrainCard && card.getFlipped())
            thisAngle = ((TerrainCard) card).getBack()[cornerNumber];
        else
            thisAngle = (card.getFlipped()) ? "V" : card.getCorners()[cornerNumber];

         switch (cornerNumber) {
            case 0 : {
                if(getCardAtRelativePosition(card, -1, 1)!= null) return false;
                GameCard cardTopLeft = getCardAtRelativePosition(card, -2, 2);
                String cornerCardTopLeft = (cardTopLeft != null) ? cardTopLeft.getCorners()[3] : " ";
                String topCorner = (cardTop != null) ? cardTop.getCorners()[2] : " ";
                String leftCorner = (cardLeft != null) ? cardLeft.getCorners()[1] : " ";
            return !topCorner.equals("N") && !cornerCardTopLeft.equals("N") && !leftCorner.equals("N") && !thisAngle.equals("N") && topCorner.length() == 1 && cornerCardTopLeft.length() == 1 && leftCorner.length() == 1 && thisAngle.length() == 1;            }
            case 1 : {
                if(getCardAtRelativePosition(card, 1, 1)!= null) return false;
                GameCard cardTopRight = getCardAtRelativePosition(card, 2, 2) ;
                String cornerCardTopRight = (cardTopRight != null) ? cardTopRight.getCorners()[2] : " ";
                String topCorner= (cardTop != null) ? cardTop.getCorners()[3] : " ";
                String rightCorner = (cardRight != null) ? cardRight.getCorners()[0] : " ";
            return !topCorner.equals("N") && !cornerCardTopRight.equals("N") && !rightCorner.equals("N") && !thisAngle.equals("N") && topCorner.length() == 1 && cornerCardTopRight.length() == 1 && rightCorner.length() == 1 && thisAngle.length() == 1;            }
            case 2 : {
                if(getCardAtRelativePosition(card, -1, -1)!= null) return false;
                GameCard cardBottomLeft = getCardAtRelativePosition(card, -2, -2) ;
                String cornerCardBottomLeft = (cardBottomLeft != null) ? cardBottomLeft.getCorners()[1] : " ";
                String bottomCorner = (cardBottom != null) ? cardBottom.getCorners()[0] : " ";
                String leftCorner = (cardLeft != null ) ? cardLeft.getCorners()[3] : " ";
               return !bottomCorner.equals("N") && !cornerCardBottomLeft.equals("N") && !leftCorner.equals("N") && !thisAngle.equals("N") && bottomCorner.length() == 1 && cornerCardBottomLeft.length() == 1 && leftCorner.length() == 1 && thisAngle.length() == 1;
            }
            case 3 : {
                if(getCardAtRelativePosition(card, 1, -1)!= null) return false;
                GameCard cardBottomRight = getCardAtRelativePosition(card, 2, -2) ;
                String cornerCardBottomRight = (cardBottomRight != null) ? cardBottomRight.getCorners()[0] : " ";
                String bottomCorner = (cardBottom != null ) ? cardBottom.getCorners()[1] : " ";
                String rightCorner = (cardRight != null ) ? cardRight.getCorners()[2] : " ";
                return !bottomCorner.equals("N") && !cornerCardBottomRight.equals("N") && !rightCorner.equals("N") && !thisAngle.equals("N") && bottomCorner.length() == 1 && cornerCardBottomRight.length() == 1 && rightCorner.length() == 1 && thisAngle.length() == 1;
            }
             default: return false;
        }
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
        int newX = baseCard.getX() + offsetX;
        int newY = baseCard.getY() + offsetY;
        return searchCardWithPosition(STR."#\{newX}|\{newY}");
    }

    /**
     * Counts the number of cards touching a given card at a specific corner.
     *
     * @param card         The card to check.
     * @param cornerNumber The corner number to check.
     * @return The number of touching cards.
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
     * Searches for a card with a specific position.
     *
     * @param position The position to search for.
     * @return The card with the specified position or null if not found.
     */
    public GameCard searchCardWithPosition(String position) {
        for (GameCard card : this.field) {
            if (card.getPosition().equals(position))
                return card;
        }
        return null;
    }

    /**
     * Places a card on the gaming field.
     *
     * @param card     The card to place.
     * @param position The position to place the card.
     */
    public void placeCard(@NotNull GameCard card, String position) {
        card.setPosition(position);
        addCardTable(card);
    }

    /**
     * Serializes the CodexNaturalis object to JSON.
     *
     * @return The JSON representation of the CodexNaturalis object.
     */
    public String serialize() { // needs GameController save/load testing
        Gson gson = new Gson();
        return gson.toJson(this);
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

    /**
     * Adds a card to the field.
     *
     * @param card The card to add.
     */
    public void addCardTable(GameCard card) {
        field.add(card);
    }

    public static @NotNull Map<Integer, Character> generateIndexToCharMap() {
        Map<Integer, Character> indexToChar = new HashMap<>();
        indexToChar.put(0, 'M');
        indexToChar.put(1, 'L');
        indexToChar.put(2, 'W');
        indexToChar.put(3, 'B');
        return indexToChar;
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
     * Retrieves the resources array.
     *
     * @return The resources array.
     */
    public int[] getResources() {
        return this.resources;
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
     * Retrieves the secret objective cards.
     *
     * @return The secret objective cards.
     */
    public ArrayList<ObjectiveCard> getSecretObjectiveCards() {
        return this.secretObjectives;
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

    /**
     * Sets a secret objective as completed.
     *
     * @param objectiveCard The secret objective to set as completed.
     */
    public void setSecretObjective(ObjectiveCard objectiveCard) {
        this.secretObjectives.remove(objectiveCard);
    }

    /**
     * Retrieves the available positions.
     *
     * @return The available positions.
     */
    public ArrayList<String> getAvailablePositions() {
        return availablePositions;
    }

    /**
     * Retrieves the secret objective points.
     *
     * @return The secret objective points.
     */
    public int getSecretObjectivePoints() {
        return this.secretObjectivePoints;
    }

    public void setResources(int[] resources) {
        this.resources = resources;
    }
}
