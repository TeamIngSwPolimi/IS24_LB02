package it.polimi.ingsw.server;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import it.polimi.ingsw.server.model.Game;
import it.polimi.ingsw.server.model.Lobby;
import it.polimi.ingsw.server.model.User;
import org.jetbrains.annotations.NotNull;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import it.polimi.ingsw.server.model.utils.card.ObjectiveCard;
import it.polimi.ingsw.server.model.utils.card.TerrainCard;
import it.polimi.ingsw.server.model.utils.mission.HardPositionMission;
import it.polimi.ingsw.server.model.utils.mission.ObjectMission;
import it.polimi.ingsw.server.model.utils.mission.SimplePositionMission;

import java.io.*;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * GameController class handles the game logic and state transitions.
 */
@SuppressWarnings("SpellCheckingInspection")
public class GameController {
    private Game game;
    private int currentPlayer;
    private boolean endToken;


    public GameController(Lobby lobby) {
        this.game = new Game(lobby);
        this.game.getLobby().setPlayers(this.game.randomPlayers());
        endToken = false;
    }

    /**
     * Draws a card from the deck.
     *
     * @param card Card to draw.
     * @param deck Deck to draw from.
     */
    // Draw a card
    public void drawCard(@NotNull GameCard card, @NotNull ArrayList<GameCard> deck) {
        // There will be GameController.get for the deck in the caller
        //// IF you draw from one of the flipped cards => the Board draws one from the deck it flips it and places it on the same spot
        if (card.getFlipped()) {
            card.flip();
            this.game.getLobby().getPlayers().get(currentPlayer).drawCard(card);
            deck.remove(card);
            if (Objects.equals(card.getType(), 'g')) {
                GameCard newFlippedCard = this.game.getBoard().getGoldDeck().getFirst();
                deck.add(newFlippedCard);
                this.game.getBoard().removeFirstGold();
            } else {
                GameCard newFlippedCard = this.game.getBoard().getResourceDeck().getFirst();
                deck.add(newFlippedCard);
                this.game.getBoard().removeFirstResource();
            }
        } else {
            this.game.getLobby().getPlayers().get(currentPlayer).drawCard(deck);
            deck.removeFirst();
        }
        saveGame(false);
        // AFTER DRAWING AUTOMATICALLY END TURN
        // Next Player
        turnManager();
    }

    /**
     * Ends the game and calculates scores.
     */
    // End Game
    private void endGame() {
        for (User player : this.game.getPlayers()) {
            // Calculates secretPoints
            player.getCodex().secretObjectivePointsUpdater();
            // Calculates objectivePoints
            player.getCodex().publicObjectivePointsUpdater();
            // player.Points += secretPoints + objectivePoints
            player.setScore(player.getScore() + player.getCodex().getSecretObjectivePoints() + player.getCodex().getObjectivePoints());
            saveGame(false);
        }

        // Order players by player.getScore()
        reorderPlayersByScore();
        saveGame(false);
    }

    //Lobby & Pregame
    //// IF NEW START -> NEW GAME
    //// IF LOAD START -> LOAD GAME

    /**
     * Flips a card.
     *
     * @param card Card to flip.
     */
    //// IF you flip a card in your hand card.isPlaceable = true
    public void flipCard(@NotNull GameCard card) {
        card.flip();
        if (!(card instanceof TerrainCard)) {
            if (card.getFlipped()) card.setCanBePlaced(true);
            else this.game.getLobby().getPlayers().get(currentPlayer).checkCardRequirements(card);
        }
    }

    /**
     * Loads a game state from a file.
     *
     * @param fileName Path to the saved game file.
     */
    // Load Game
    public void loadGame(String fileName) {
        deserializeJSON(fileName);
        turnOnLoadManager();
    } // ------- needs testing

    private void deserializeJSON(String fileName) {
        Gson gson = new Gson();
        Type gameType = new TypeToken<Game>() {
        }.getType();
        Type intType = new TypeToken<Integer>() {
        }.getType();

        try (BufferedReader reader = new BufferedReader(new FileReader("saves/" + fileName))) {
            JsonObject jsonData = gson.fromJson(reader, JsonObject.class);

            // Deserialize game
            game = gson.fromJson(jsonData.get("game"), gameType);

            // Deserialize currentPlayer
            Integer currentPlayerValue = gson.fromJson(jsonData.get("currentPlayer"), intType);
            currentPlayer = Objects.requireNonNullElse(currentPlayerValue, 0);
        } catch (IOException | NullPointerException e) {
            System.err.println("Error: " + e);
        }
    }


    /**
     * Manages turns during game loading.
     */
    private void turnOnLoadManager() {
        if (this.game.getLobby().getPlayers().get(currentPlayer).getTurnStartToken()) return;
        if (this.game.getLobby().getPlayers().get(currentPlayer).getTurnToken()) startTurn();
    }

    /**
     * Starts a player's turn.
     */
    // Start Turn
    private void startTurn() {
        // Check your hand to see if you can place each card
        this.game.getLobby().getPlayers().get(currentPlayer).checkHandRequirements();

        // Check your CodexNaturalis to see all the available spaces
        this.game.getLobby().getPlayers().get(currentPlayer).getCodex().updateAvailablePositions();

        // Turn started
        this.game.getLobby().getPlayers().get(currentPlayer).setStartTurnToken(true);
        saveGame(false);
    }

    /**
     * Saves the current game state to a file.
     */
    //// IF AT ANY TIME ACTION "SAVE" creates gameDateTime.json
    public void saveGame(boolean createNewFile) { // true if create new file, false if saving automatically the game
        if (createNewFile) {
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMdd_HHmmss");
            String currentTimeStamp = dateFormat.format(new Date());
            String filePath = "saves/gamesave_" + currentTimeStamp + ".json";
            serializeJSON(filePath);
        } else {
            String filePath = "saves/autosave.json"; // Path to existing file
            serializeJSON(filePath);
        }
    }

    private void serializeJSON(String filePath) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, false))) {
            // Pass false to FileWriter to overwrite existing file

            JsonObject jsonData = new JsonObject();

            // Serialize game
            jsonData.add("game", gson.toJsonTree(game));

            // Serialize currentPlayer
            jsonData.addProperty("currentPlayer", currentPlayer);

            // Write JSON data to file
            writer.write(gson.toJson(jsonData));
        } catch (IOException e) {
            System.err.println("Error: " + e);
        }
    }


    /**
     * Starts a new game.
     */
    // New Game
    public void newGame() {
        // Shuffle resourceDeck and goldDeck
        this.game.getBoard().setResourceDeck(this.game.getBoard().shuffleDeck(this.game.getBoard().getResourceDeck()));
        this.game.getBoard().setGoldDeck(this.game.getBoard().shuffleDeck(this.game.getBoard().getGoldDeck()));

        // Draws 2 Cards per deck and flips them
        this.game.getBoard().setFlippedResourceCards(this.game.getBoard().createFlippedCardsBoard(this.game.getBoard().getResourceDeck()));
        this.game.getBoard().setFlippedGoldCards(this.game.getBoard().createFlippedCardsBoard(this.game.getBoard().getGoldDeck()));

        // Gives 2 ResourceCard and 1 GoldCard to each player
        for (User player : game.getPlayers())
            player.firstDraw(this.game.getBoard().getResourceDeck(), this.game.getBoard().getGoldDeck());

        // Shuffle objectiveDeck
        this.game.getBoard().setObjectiveDeck(this.game.getBoard().shuffleDeck(this.game.getBoard().getObjectiveDeck()));

        // Gives 2 ObjectiveCard to the game
        this.game.getBoard().setFirstObjective(this.game.getBoard().getObjectiveDeck().getFirst());
        this.game.getBoard().removeFirstObjective();
        this.game.getBoard().setSecondObjective(this.game.getBoard().getObjectiveDeck().getFirst());
        this.game.getBoard().removeFirstObjective();

        // Gives 2 (Secret) ObjectiveCards to each player
        for (User player : this.game.getPlayers()) {
            ArrayList<ObjectiveCard> secretObjectives = new ArrayList<>(2);
            secretObjectives.add(this.game.getBoard().getObjectiveDeck().getFirst());
            this.game.getBoard().removeFirstObjective();
            secretObjectives.add(this.game.getBoard().getObjectiveDeck().getFirst());
            this.game.getBoard().removeFirstObjective();
            player.getCodex().setSecretObjectives(secretObjectives);
        }

        // Each player gets a terrain
        for (User player : this.game.getPlayers()) {
            player.getCodex().setTerrain(this.game.getBoard().getTerrainDeck().getFirst());
        }

        // First player gets set
        currentPlayer = 0;
        this.game.getLobby().getPlayers().get(currentPlayer).setTurnToken(true);

        // START -> NORMAL TURNs
        startTurn();
    }

    /**
     * Places a card on the board.
     *
     * @param card     Card to place.
     * @param position Position to place the card.
     * @param corner   Corner of the card.
     */
    // Place a card
    public void placeCard(@NotNull GameCard card, String position, int corner) {
        card.setFlip(true);

        if (this.game.getLobby().getPlayers().get(currentPlayer).getCodex().getAvailablePositions().contains(position))
            this.game.getLobby().getPlayers().get(currentPlayer).placeCard(card, position);
        else throw new RuntimeException("Position is not available: " + position);

        this.game.getLobby().getPlayers().get(currentPlayer).getCodex().resourcesUpdater();
        switch (card.getMission().getId().charAt(0)) {
            case 's': {
                this.game.getLobby().getPlayers().get(currentPlayer).setScore(this.game.getLobby().getPlayers().get(currentPlayer).getScore() + card.getMission().getPoints());
                break;
            }
            case 'o': {
                this.game.getLobby().getPlayers().get(currentPlayer).setScore(this.game.getLobby().getPlayers().get(currentPlayer).getScore() + ((ObjectMission) card.getMission()).getPoints(this.game.getLobby().getPlayers().get(currentPlayer).getCodex()));
                break;
            }
            case 'p': {
                this.game.getLobby().getPlayers().get(currentPlayer).setScore(this.game.getLobby().getPlayers().get(currentPlayer).getScore() + ((SimplePositionMission) card.getMission()).getPoints(this.game.getLobby().getPlayers().get(currentPlayer).getCodex(), position));
                break;
            }
            case 'h': {
                this.game.getLobby().getPlayers().get(currentPlayer).setScore(this.game.getLobby().getPlayers().get(currentPlayer).getScore() + ((HardPositionMission) card.getMission()).getPoints(this.game.getLobby().getPlayers().get(currentPlayer).getCodex()));
                break;
            }
            default:
                System.err.println("Invalid mission Id");
                break;
        }
        saveGame(false);
        if (this.game.isEnding()) turnManager();
    }

    /**
     * Reorders players based on their scores.
     */
    public void reorderPlayersByScore() {
        this.game.getLobby().getPlayers().sort(Comparator.comparingInt(User::getScore).reversed());
    }

    /**
     * Player selects a secret objective.
     *
     * @param player   Player selecting the objective.
     * @param position position of the selected card.
     */
    // Player chooses one secretObjective out of the two
    public void secretObjectiveSelection(@NotNull User player, int position) {
        player.selectSecretObjectiveCard(game.getPlayerCodex(player).getSecretObjectiveCards(), position);
    }

    /**
     * Manages turns during the game.
     */
    private void turnManager() {
        this.game.getLobby().getPlayers().get(currentPlayer).setStartTurnToken(false);
        this.game.getLobby().getPlayers().get(currentPlayer).setTurnToken(false);

        //// IF player is the last player AND THE GAME IS ENDING -> END GAME
        if (this.endToken && this.game.isEnding() && currentPlayer == this.game.getLobby().getPlayers().size() - 1)
            endGame();

        //// IF score >= 20 START && this.game.getLobby().getPlayers().get(currentPlayer) == this.orderedPlayers.getLast() -> END GAME TURNs
        if (this.game.getLobby().getPlayers().get(currentPlayer).getScore() >= 20) this.endToken = true;

        if (this.endToken && currentPlayer == this.game.getLobby().getPlayers().size() - 1)
            this.game.setIsEnding(true); // THIS DISABLES THE ABILITY TO DRAW AND ENDS THE ROUND AFTER PLACING A CARD

        if (currentPlayer == this.game.getLobby().getPlayers().size() - 1)
            currentPlayer = 0;
        else currentPlayer++;
    }

    public User getCurrentPlayer() {
        return this.game.getLobby().getPlayers().get(currentPlayer);
    }

    public Game getGame() {
        return this.game;
    }

    public ArrayList<User> getOrderedPlayers() {
        return this.game.getLobby().getPlayers();
    }

    public void setOrderedPlayers(ArrayList<User> users) {
        this.game.getLobby().setPlayers(users);
    }
}