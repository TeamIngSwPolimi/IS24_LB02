package it.polimi.ingsw.server;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import it.polimi.ingsw.server.model.CodexNaturalis;
import it.polimi.ingsw.server.model.Game;
import it.polimi.ingsw.server.model.Lobby;
import it.polimi.ingsw.server.model.User;
import it.polimi.ingsw.server.model.utils.Board;
import org.jetbrains.annotations.NotNull;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import it.polimi.ingsw.server.model.utils.card.ObjectiveCard;
import it.polimi.ingsw.server.model.utils.card.TerrainCard;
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


    public GameController(Lobby lobby) throws IOException {
        this.game = new Game(lobby);
        this.game.getLobby().setPlayers(this.game.randomPlayers());
        endToken = false;
    }

    //Lobby & Pregame
    //// IF NEW START -> NEW GAME
    //// IF LOAD START -> LOAD GAME

    /**
     * Starts a new game.
     */
    // NEW GAME
    public void newGame() {
        Board board = this.game.getBoard();
        shuffleDecks(board);

        drawAndFlipCards(board);

        giveCardsToPlayers(board);

        shuffleObjectiveDeck(board);
        giveObjectivesToGame(board);

        giveSecretObjectivesToPlayers(board);

        giveTerrainToPlayers(board);

        setFirstPlayer();
        startTurn();
    }

    private void shuffleDecks(@NotNull Board board) {
        board.setResourceDeck(board.shuffleDeck(board.getResourceDeck()));
        board.setGoldDeck(board.shuffleDeck(board.getGoldDeck()));
        board.setObjectiveDeck(board.shuffleDeck(board.getObjectiveDeck()));
    }

    private void drawAndFlipCards(@NotNull Board board) {
        board.setFlippedResourceCards(board.createFlippedCardsBoard(board.getResourceDeck()));
        board.setFlippedGoldCards(board.createFlippedCardsBoard(board.getGoldDeck()));
    }

    private void giveCardsToPlayers(Board board) {
        for (User player : game.getPlayers())
            player.firstDraw(board.getResourceDeck(), board.getGoldDeck());
    }

    private void shuffleObjectiveDeck(@NotNull Board board) {
        board.setObjectiveDeck(board.shuffleDeck(board.getObjectiveDeck()));
    }

    private void giveObjectivesToGame(@NotNull Board board) {
        board.setFirstObjective(board.getObjectiveDeck().getFirst());
        board.removeFirstObjective();
        board.setSecondObjective(board.getObjectiveDeck().getFirst());
        board.removeFirstObjective();
    }

    private void giveSecretObjectivesToPlayers(Board board) {
        for (User player : this.game.getPlayers()) {
            ArrayList<ObjectiveCard> secretObjectives = new ArrayList<>(2);
            secretObjectives.add(board.getObjectiveDeck().getFirst());
            board.removeFirstObjective();
            secretObjectives.add(board.getObjectiveDeck().getFirst());
            board.removeFirstObjective();
            player.getCodex().setSecretObjectives(secretObjectives);
        }
    }

    private void giveTerrainToPlayers(Board board) {
        for (User player : this.game.getPlayers())
            player.getCodex().setTerrain(board.getTerrainDeck().getFirst());
    }

    private void setFirstPlayer() {
        currentPlayer = 0;
        this.game.getLobby().getPlayers().get(currentPlayer).setTurnToken(true);
    }

    // LOAD GAME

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
        Type booleanType = new TypeToken<Boolean>() {
        }.getType();
        try (BufferedReader reader = new BufferedReader(new FileReader("saves/" + fileName))) {
            JsonObject jsonData = gson.fromJson(reader, JsonObject.class);
            this.game = gson.fromJson(jsonData.get("game"), gameType); // Deserialize game
            Integer currentPlayerValue = gson.fromJson(jsonData.get("currentPlayer"), intType); // Deserialize currentPlayer
            this.currentPlayer = Objects.requireNonNullElse(currentPlayerValue, 0);
            Boolean endTokenValue = gson.fromJson(jsonData.get("endToken"), booleanType); // Deserialize endToken
            this.endToken = Objects.requireNonNullElse(endTokenValue, false);
        } catch (IOException | NullPointerException e) {
            System.err.println("Error: " + e);
        }
    }


    /**
     * Manages turns during game loading.
     */
    private void turnOnLoadManager() {
        User player = this.game.getLobby().getPlayers().get(currentPlayer);
        if (player.getTurnStartToken()) return;
        if (player.getTurnToken()) startTurn();
    }

    /**
     * Starts a player's turn.
     */
    // START TURN
    private void startTurn() {
        User player = this.game.getLobby().getPlayers().get(currentPlayer);
        player.checkHandRequirements(); // Check your hand to see if you can place each card
        player.getCodex().updateAvailablePositions();  // Check your CodexNaturalis to see all the available spaces
        player.setStartTurnToken(true); // Turn started
        saveGame(false);
    }

    // SECRET OBJECTIVES SELECTION

    /**
     * Player selects a secret objective.
     *
     * @param player   Player selecting the objective.
     * @param position position of the selected card.
     */
    // Player chooses one secretObjective out of the two
    public void secretObjectiveSelection(@NotNull User player, int position) {
        player.selectSecretObjectiveCard(position);
    }

    // IF FLIP THE TERRAIN
    private void flipTerrain() {
        CodexNaturalis codex = this.game.getLobby().getPlayers().get(currentPlayer).getCodex();
        if (codex.getField().size() > 1) return;
        TerrainCard playerTerrain = codex.getTerrain();
        codex.getField().removeFirst();
        playerTerrain.flip();
        codex.setTerrain(playerTerrain);
    }

    // FLIP A CARD

    /**
     * Flips a card.
     *
     * @param card Card to flip.
     */
    //// IF you flip a card in your hand card.isPlaceable = true
    public void flipCard(@NotNull GameCard card) {
        card.flip();
        if (card.getId().charAt(0) != 't') {
            if (card.isFlipped()) card.setCanBePlaced(true);
            else this.game.getLobby().getPlayers().get(currentPlayer).checkCardRequirements(card);
        }
    }

    // DRAW CARD
    /*
    // Draw a card
    public void drawCard(@NotNull GameCard card, @NotNull ArrayList<GameCard> deck) {
        User player = this.game.getLobby().getPlayers().get(currentPlayer);
        Board board = this.game.getBoard();
        // There will be GameController.get for the deck in the caller
        //// IF you draw from one of the flipped cards => the Board draws one from the deck it flips it and places it on the same spot
        if (card.isFlipped()) {
            card.flip();
            player.drawCard(card);
            deck.remove(card);
            if (Objects.equals(card.getType(), 'g')) {
                GameCard newFlippedCard = board.getGoldDeck().getFirst();
                deck.add(newFlippedCard);
                board.removeFirstGold();
            } else {
                GameCard newFlippedCard = board.getResourceDeck().getFirst();
                deck.add(newFlippedCard);
                board.removeFirstResource();
            }
        } else {
            player.drawCard(deck);
            deck.removeFirst();
        }
        saveGame(false);
        // AFTER DRAWING AUTOMATICALLY END TURN
        // Next Player
        turnManager();
    }
     */

    /**
     * Draws a card from the deck.
     *
     * @param card Card to draw.
     * @param deck Deck to draw from.
     */
    public void drawCard(@NotNull GameCard card, @NotNull ArrayList<GameCard> deck) {
        User player = this.game.getLobby().getPlayers().get(currentPlayer);
        Board board = this.game.getBoard();
        if (card.isFlipped())
            handleFlippedCardDraw(card, deck, player, board);
        else
            handleRegularCardDraw(deck, player);
        saveGame(false);
        turnManager();
    }

    private void handleFlippedCardDraw(@NotNull GameCard card, @NotNull ArrayList<GameCard> deck, @NotNull User player, Board board) {
        card.flip();
        player.drawCard(card);
        deck.remove(card);
        GameCard newFlippedCard = card.getType() == 'g' ? board.getGoldDeck().getFirst() : board.getResourceDeck().getFirst();
        deck.add(newFlippedCard);
        if (card.getType() == 'g')
            board.removeFirstGold();
        else
            board.removeFirstResource();
    }

    private void handleRegularCardDraw(ArrayList<GameCard> deck, @NotNull User player) {
        player.drawCard(deck);
        deck.removeFirst();
    }

    // PLACE CARD
    /*
    public void placeCard(@NotNull GameCard card, String position) {
        char missionId = card.getMission().getId().charAt(0);
        User player = this.game.getLobby().getPlayers().get(currentPlayer);
        if (player.getCodex().getAvailablePositions().contains(position))
            player.placeCard(card, position);
        else throw new RuntimeException("Position is not available: " + position);
        player.getCodex().resourcesUpdater();
        switch (missionId) {
            case 's':
                player.setScore(player.getScore() + card.getMission().getPoints());
                break;
            case 'p':
                int points = ((SimplePositionMission) card.getMission()).getPoints(player.getCodex(), position);
                player.setScore(player.getScore() + points);
                break;
            default: // 'o' and 'h'
                player.setScore(player.getScore() + card.getMission().getPoints(player.getCodex()));
                break;
        }
        saveGame(false);
        if (this.game.isEnding()) turnManager();
    }

     */

    /**
     * Places a card on the board.
     *
     * @param card     Card to place.
     * @param position Position to place the card.
     */
    public void placeCard(@NotNull GameCard card, String position) {
        User player = this.game.getLobby().getPlayers().get(currentPlayer);
        if (!player.getCodex().getAvailablePositions().contains(position))
            throw new RuntimeException("Position is not available: " + position);
        player.placeCard(card, position);
        player.getCodex().resourcesUpdater();
        char missionId = card.getMission().getId().charAt(0);
        int pointsToAdd = switch (missionId) {
            case 's' -> card.getMission().getPoints();
            case 'p' -> ((SimplePositionMission) card.getMission()).getPoints(player.getCodex(), position);
            default -> card.getMission().getPoints(player.getCodex()); // 'o' and 'h'
        };
        player.setScore(player.getScore() + pointsToAdd);
        saveGame(false);
        if (this.game.isEnding())
            turnManager();
    }

    /**
     * Ends the game and calculates scores.
     */
    // End Game
    private void endGame() {
        CodexNaturalis codex;
        for (User player : this.game.getPlayers()) {
            codex = player.getCodex();
            codex.secretObjectivePointsUpdater(); // Calculates secretPoints
            codex.publicObjectivePointsUpdater();  // Calculates objectivePoints
            player.setScore(player.getScore() + codex.getSecretObjectivePoints() + codex.getObjectivePoints()); // player.Points += secretPoints + objectivePoints
            saveGame(false);
        }
        reorderPlayersByScore(); // Order players by player.getScore()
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
            String filePath = "saves/autosave.json"; // Path to existing "autosave" file
            serializeJSON(filePath);
        }
    }

    private void serializeJSON(String filePath) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, false))) { // Pass false to FileWriter to overwrite existing file
            JsonObject jsonData = new JsonObject();
            jsonData.add("game", gson.toJsonTree(game));      // Serialize game
            jsonData.addProperty("currentPlayer", currentPlayer); // Serialize currentPlayer
            jsonData.addProperty("endToken", endToken); // Serialize endToken
            writer.write(gson.toJson(jsonData));  // Write JSON data to file
        } catch (IOException e) {
            System.err.println("Error: " + e);
        }
    }

    /*
    private void turnManager() {
        User player = this.game.getLobby().getPlayers().get(currentPlayer);
        int last = this.game.getLobby().getPlayers().size() - 1;
        player.setStartTurnToken(false);
        player.setTurnToken(false);
        //// IF player is the last player AND THE GAME IS ENDING -> END GAME
        if (this.endToken && this.game.isEnding() && currentPlayer == last)
            endGame();
        //// IF score >= 20 START && this.game.getLobby().getPlayers().get(currentPlayer) == this.orderedPlayers.getLast() -> END GAME TURNs
        if (player.getScore() >= 20) this.endToken = true;
        if (this.endToken && currentPlayer == last)
            this.game.setIsEnding(true); // THIS DISABLES THE ABILITY TO DRAW AND ENDS THE ROUND AFTER PLACING A CARD
      // if (currentPlayer == last)
      //      currentPlayer = 0;
      // else currentPlayer++;
        this.currentPlayer = (this.currentPlayer + 1) % this.game.getLobby().getPlayers().size(); // if it doesn't work just use commented code instead
    }
     */ // check old if any new problem emerge

    /**
     * Manages turns during the game.
     */
    private void turnManager() {
        int lastPlayerIndex = this.game.getLobby().getPlayers().size() - 1;
        User currentPlayer = this.game.getLobby().getPlayers().get(this.currentPlayer);
        currentPlayer.setStartTurnToken(false);
        currentPlayer.setTurnToken(false);
        if (this.endToken && this.game.isEnding() && this.currentPlayer == lastPlayerIndex)
            endGame();
        if (currentPlayer.getScore() >= 20)
            this.endToken = true;
        if (this.endToken && this.currentPlayer == lastPlayerIndex)
            this.game.setIsEnding(true);
        this.currentPlayer = (this.currentPlayer + 1) % (lastPlayerIndex + 1);
    }

    /**
     * Reorders players based on their scores.
     */
    public void reorderPlayersByScore() {
        this.game.getLobby().getPlayers().sort(Comparator.comparingInt(User::getScore).reversed());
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