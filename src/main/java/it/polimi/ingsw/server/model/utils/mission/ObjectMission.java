package it.polimi.ingsw.server.model.utils.mission;

import com.google.gson.Gson;
import it.polimi.ingsw.server.model.CodexNaturalis;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

/**
 * Represents an object-based mission that calculates points based on the least common denominator (LCD) of the planted resources and seeds.
 */
@SuppressWarnings("SpellCheckingInspection")
public class ObjectMission extends Mission {
    int[] seed;

    /**
     * Constructor for the ObjectMission class.
     *
     * @param id           The ID of the mission.
     * @param points       The points associated with the mission.
     * @param requirements The array of requirements.
     * @param seed         The seed array.
     */
    public ObjectMission(String id, int points, int[] requirements, int[] seed) {
        this.id = id;
        this.points = points;
        this.requirements = requirements;
        this.seed = seed;
    }
    /**
     * Retrieves a string representation of the requirements associated with the mission.
     *
     * @return A string representing the requirements of the mission.
     */
    public String getRequirementsToString() {
        int[] seed = this.seed;
        StringBuilder result = new StringBuilder();
        Map<Integer, Character> indexToChar = CodexNaturalis.generateIndexToCharMap();
        int count = 1;
        for (int i = 0; i < seed.length; i++) {
            int seedAmount = seed[i];
            if (seedAmount != 0)
                result.append(indexToChar.get(i));
            while (seedAmount > 1) {
                count++;
                seedAmount--;
            }
        }
        if (count != 1)
            return count + "x" + result;
        return result.toString();
    }

    /**
     * Deserializes a JSON string to an ObjectMission object.
     *
     * @param json The JSON string to deserialize.
     * @return The deserialized ObjectMission object.
     */
    public static ObjectMission deserialize(String json) { // needs GameController save/load testing
        Gson gson = new Gson();
        return gson.fromJson(json, ObjectMission.class);
    }

    /**
     * Calculates the points based on the current state of the CodexNaturalis.
     *
     * @param codex The CodexNaturalis containing the game state.
     * @return The calculated points for the mission.
     */
    public int getPoints(@NotNull CodexNaturalis codex) {
        return this.points * lcdOfArrays(codex.getResources(), this.seed);
    }

    /**
     * Calculates the least common denominator (LCD) of two arrays.
     *
     * @param resourcesPlanted The array of planted resources.
     * @param seeds            The array of seeds.
     * @return The LCD of the arrays.
     */
    private static int lcdOfArrays(int[] resourcesPlanted, int @NotNull [] seeds) {
        int lcd = Integer.MAX_VALUE;
        boolean validLCDExists = false;
        for (int i = 0; i < seeds.length; i++) {
            if (seeds[i] != 0) {
                int tempLCD = resourcesPlanted[i] / seeds[i];
                lcd = Math.min(lcd, tempLCD);
                validLCDExists = true;
            }
        }
        return validLCDExists ? lcd : 0;
    }

    /**
     * Retrieves the number of butterflies seeds required.
     *
     * @return The number of butterflies seeds required.
     */
    public int getButterfliesSeed() {
        return this.seed[3];
    }

    /**
     * Retrieves the number of inkwells seeds required.
     *
     * @return The number of inkwells seeds required.
     */
    public int getInkWellsSeed() {
        return this.seed[6];
    }

    /**
     * Retrieves the number of leaves seeds required.
     *
     * @return The number of leaves seeds required.
     */
    public int getLeavesSeed() {
        return this.seed[1];
    }

    /**
     * Retrieves the number of mushrooms seeds required.
     *
     * @return The number of mushrooms seeds required.
     */
    public int getMushroomsSeed() {
        return this.seed[0];
    }

    /**
     * Retrieves the number of parchments seeds required.
     *
     * @return The number of parchments seeds required.
     */
    public int getParchmentsSeed() {
        return this.seed[5];
    }

    /**
     * Retrieves the number of quills seeds required.
     *
     * @return The number of quills seeds required.
     */
    public int getQuillsSeed() {
        return this.seed[4];
    }

    /**
     * Retrieves the seed array containing resource requirements.
     *
     * @return The seed array.
     */
    @SuppressWarnings("unused")
    public int[] getSeed() {
        return this.seed;
    }
    /**
     * Retrieves the simple seed of the mission.
     *
     * @return The simple seed of the mission.
     */
    public String getSimpleSeed() {
        int simpleSeed = 0;
        for (int seedIndex = 4; seedIndex < 7; seedIndex++)
            if (this.seed[seedIndex] != 0) {
                simpleSeed = seedIndex;
                break;
            }
        return switch (simpleSeed) {
            case 4 -> "Q";
            case 5 -> "P";
            case 6 -> "I";
            default -> throw new IllegalStateException("Invalid simpleSeed value: " + simpleSeed);
        };
    }

    /**
     * Retrieves the number of wolves seeds required.
     *
     * @return The number of wolves seeds required.
     */
    public int getWolvesSeed() {
        return this.seed[2];
    }
}
