package server.model.utils.mission;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import server.model.CodexNaturalis;

import java.util.List;

public class ObjectMission extends Mission {
    private int points;
    private String sign;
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
     * Retrieves the type of the mission.
     *
     * @return The type of the mission.
     */
    public String getType() {
        if (id != null && !id.isEmpty()) {
            return id.substring(0, 1);
        }
        return null;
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
     * Retrieves the number of leaves seeds required.
     *
     * @return The number of leaves seeds required.
     */
    public int getLeavesSeed() {
        return this.seed[1];
    }

    /**
     * Retrieves the number of wolves seeds required.
     *
     * @return The number of wolves seeds required.
     */
    public int getWolvesSeed() {
        return this.seed[2];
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
     * Retrieves the number of quills seeds required.
     *
     * @return The number of quills seeds required.
     */
    public int getQuillsSeed() {
        return this.seed[4];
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
     * Retrieves the number of inkwells seeds required.
     *
     * @return The number of inkwells seeds required.
     */
    public int getInkWellsSeed() {
        return this.seed[6];
    }

    /**
     * Retrieves the seed array containing resource requirements.
     *
     * @return The seed array.
     */
    public int[] getSeed() {
        return this.seed;
    }

    /**
     * Calculates the least common denominator (LCD) of two arrays.
     *
     * @param resourcesPlanted The array of planted resources.
     * @param seeds            The array of seeds.
     * @return The LCD of the arrays.
     */
    public static int lcdOfArrays(int[] resourcesPlanted, int @NotNull [] seeds) {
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
     * Calculates the points based on the current state of the CodexNaturalis.
     *
     * @param codex The CodexNaturalis containing the game state.
     * @return The calculated points for the mission.
     */
    public int getPoints(@NotNull CodexNaturalis codex) {  // need testing
        return this.points * lcdOfArrays(codex.getResources(), this.seed);
    }
}
