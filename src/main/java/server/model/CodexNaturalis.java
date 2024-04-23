package server.model;

import com.google.gson.Gson;
import org.jetbrains.annotations.NotNull;
import server.model.utils.Board;
import server.model.utils.card.GameCard;
import server.model.utils.card.ObjectiveCard;
import server.model.utils.card.TerrainCard;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * There will be a CodexNaturalis per User since its basically it's gaming field
 */
@SuppressWarnings("SpellCheckingInspection")
public class CodexNaturalis {
    private int objectivePoints;
    private ArrayList<ObjectiveCard> secretObjectives;
    private ArrayList<String> availablePositions;
    private final int[] resources;
    private final List<GameCard> field;
    private TerrainCard terrainCard;
    private Board board;
    private int secretObjectivePoints;


    public CodexNaturalis() {
        this.field = new ArrayList<>();
        this.resources = new int[]{0, 0, 0, 0, 0, 0, 0};
    }


    public List<GameCard> getField() {
        return field;
    }


    public void publicObjectivePointsUpdater() {
        this.objectivePoints = this.getBoard().getObjectives()[0].getMission().getPoints() + this.getBoard().getObjectives()[1].getMission().getPoints();
    }


    public void secretObjectivePointsUpdater() {
        this.secretObjectivePoints = this.secretObjectives.getFirst().getMission().getPoints();
    }


    public void resourceResetter() {
        Arrays.fill(resources, 0);
    }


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


    public void addTerrainResources() {
        for (int resourceIndex = 0; resourceIndex < 4; resourceIndex++)
            this.resources[resourceIndex] += this.terrainCard.getTerrain()[resourceIndex];
    }

    @SuppressWarnings("unused")
    public int getMushrooms() {
        return this.resources[0];
    }

    @SuppressWarnings("unused")
    public int getLeaves() {
        return this.resources[1];
    }

    @SuppressWarnings("unused")
    public int getWolves() {
        return this.resources[2];
    }

    @SuppressWarnings("unused")
    public int getButterflies() {
        return this.resources[3];
    }

    @SuppressWarnings("unused")
    public int getQuills() {
        return this.resources[4];
    }

    @SuppressWarnings("unused")
    public int getParchments() {
        return this.resources[5];
    }

    @SuppressWarnings("unused")
    public int getInkwells() {
        return this.resources[6];
    }

    private Board getBoard() {
        return this.board;
    }

    public void setBoard(Board board) {
        this.board = board;
    }

    public void updateAvailablePositions() {
        this.availablePositions = searchAvailablePositions();
    }

    public ArrayList<String> searchAvailablePositions() { // -------------- test needed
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


    private GameCard getCardAtRelativePosition(@NotNull GameCard baseCard, int offsetX, int offsetY) {
        int newX = baseCard.getX() + offsetX;
        int newY = baseCard.getY() + offsetY;
        return searchCardWithPosition(STR."#\{newX}|\{newY}");
    }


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


    public GameCard searchCardWithPosition(String position) {
        return field.stream()
                .filter(card -> card.getPosition().equals(position))
                .findFirst()
                .orElse(null);
    }


    public void placeCard(@NotNull GameCard card, String position) {
        card.setPosition(position);
        addCardTable(card);
    }

    public String serialize() {
        Gson gson = new Gson();
        return gson.toJson(this);
    }

    public static CodexNaturalis deserialize(String json) {
        Gson gson = new Gson();
        return gson.fromJson(json, CodexNaturalis.class);
    }

    public void addCardTable(GameCard card) {
        field.add(card);
    }


    public int getObjectivePoints() {
        return this.objectivePoints;
    }


    public int[] getResources() {
        return this.resources;
    }

    public int[] getRequirementResources() {
        return Arrays.copyOfRange(this.resources, 0, 4);
    }

    public ArrayList<ObjectiveCard> getSecretObjectiveCards() {
        return this.secretObjectives;
    }

    public void setSecretObjectives(ArrayList<ObjectiveCard> secretObjectives) {
        this.secretObjectives = secretObjectives;
    }

    public void setTerrain(TerrainCard terrain) {
        this.terrainCard = terrain;
    }

    public void setSecretObjective(ObjectiveCard objectiveCard) {
        this.secretObjectives.remove(objectiveCard);
    }

    public ArrayList<String> getAvailablePositions() {
        return availablePositions;
    }


    public int getSecretObjectivePoints() {
        return this.secretObjectivePoints;
    }
}
