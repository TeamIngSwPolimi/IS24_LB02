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
import it.polimi.ingsw.server.model.utils.card.GameCard;
import it.polimi.ingsw.server.model.utils.card.ObjectiveCard;
import it.polimi.ingsw.server.model.utils.card.TerrainCard;
import org.jetbrains.annotations.NotNull;

import java.io.*;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * GameController class handles the game logic and state transitions.
 */
@SuppressWarnings("SpellCheckingInspection")
public class GameController {
    private Game game;
    private int currentPlayer;
    private boolean isEnded;
    private boolean endToken;

    /**
     * Constructs a new {@code GameController} with a given {@code Lobby}.
     * Initializes a new {@code Game}.
     *
     * @param lobby the lobby from which the game is created
     * @throws IOException if an I/O error occurs
     */
    public GameController(Lobby lobby) throws IOException {
        this.game = new Game(lobby);
        endToken = false;
        isEnded = false;
        currentPlayer = 0;
    }

    /**
     * Constructs a new {@code GameController} by loading a game state from a file.
     *
     * @param fileName the name of the file containing the saved game state
     */
    public GameController(String fileName) {
        loadGame(fileName);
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
        giveObjectivesToGame(board);
        giveSecretObjectivesToPlayers(board);
        giveTerrainToPlayers(board);
        this.game.getLobby().getPlayers().get(currentPlayer).setTurnToken(true);
        startTurn();
    }

    /**
     * Shuffles all the decks in the game.
     *
     * @param board the game board containing the decks to shuffle
     */
    private void shuffleDecks(@NotNull Board board) {
        board.setResourceDeck(board.shuffleDeck(board.getResourceDeck()));
        board.setGoldDeck(board.shuffleDeck(board.getGoldDeck()));
        board.setObjectiveDeck(board.shuffleDeck(board.getObjectiveDeck()));
        board.setTerrainDeck(board.shuffleDeck(board.getTerrainDeck()));
    }

    /**
     * Draws and flips cards from the resource and gold decks.
     *
     * @param board the game board from which to draw and flip cards
     */
    private void drawAndFlipCards(@NotNull Board board) {
        board.setFlippedResourceCards(board.createFlippedCardsBoard(board.getResourceDeck()));
        board.setFlippedGoldCards(board.createFlippedCardsBoard(board.getGoldDeck()));
    }

    /**
     * Gives initial cards to all players.
     *
     * @param board the game board containing the decks
     */
    public void giveCardsToPlayers(Board board) {
        for (User player : game.getPlayers())
            player.firstDraw(board.getResourceDeck(), board.getGoldDeck());
    }

    /**
     * Sets the objective cards for the game.
     *
     * @param board the game board containing the objective deck
     */
    private void giveObjectivesToGame(@NotNull Board board) {
        board.setObjectives(new ObjectiveCard[]{board.getObjectiveDeck().getFirst(), board.getObjectiveDeck().getLast()});
        board.removeFirstObjective();
        board.removeLastObjective();
    }

    /**
     * Gives secret objectives to each player.
     *
     * @param board the game board containing the objective deck
     */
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

    /**
     * Gives terrain cards to each player.
     *
     * @param board the game board containing the terrain deck
     */
    public void giveTerrainToPlayers(Board board) {
        for (User player : this.game.getPlayers()) {
            player.getCodex().setTerrain(board.getTerrainDeck().getFirst());
            board.getTerrainDeck().removeFirst();
        }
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
    }

    /**
     * Deserializes the game state from a JSON file.
     *
     * @param fileName Path to the JSON file.
     */
    private void deserializeJSON(String fileName) {
        Gson gson = new Gson();
        Type gameType = new TypeToken<Game>() {
        }.getType();
        Type intType = new TypeToken<Integer>() {
        }.getType();
        Type booleanType = new TypeToken<Boolean>() {
        }.getType();
        String filePath = "saves/" + fileName;
        File file = new File(filePath);
        if (!file.exists()) {
            System.err.println("Error: File " + fileName + " not found.");
            return;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            JsonObject jsonData = gson.fromJson(reader, JsonObject.class);
            this.game = gson.fromJson(jsonData.get("game"), gameType); // Deserialize game
            Integer currentPlayerValue = gson.fromJson(jsonData.get("currentPlayer"), intType); // Deserialize currentPlayer
            this.currentPlayer = Objects.requireNonNullElse(currentPlayerValue, 0);
            Boolean endTokenValue = gson.fromJson(jsonData.get("endToken"), booleanType); // Deserialize endToken
            this.endToken = Objects.requireNonNullElse(endTokenValue, false);
            Boolean isEndedValue = gson.fromJson(jsonData.get("isEnded"), booleanType); // Deserialize isEnded
            this.endToken = Objects.requireNonNullElse(isEndedValue, false);
        } catch (IOException | NullPointerException e) {
            System.err.println("Error: " + e); // change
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
        if (!this.game.isEnding())
            saveGame(false);
    }

    // SECRET OBJECTIVES SELECTION

    /**
     * Player selects a secret objective.
     *
     * @param player   Player selecting the objective.
     * @param position position of the selected card.
     */

    public void secretObjectiveSelection(@NotNull User player, int position) { // Player chooses one secretObjective out of the two
        player.selectSecretObjectiveCard(position);
        this.game.getLobby().preGameEnded();
    }

    /**
     * Flips a terrain card for the player if certain conditions are met.
     *
     * @param isFlipped indicates if the terrain card is flipped
     * @param player    the player flipping the terrain card
     */
    //// FLIP A CARD
    // IF FLIP THE TERRAIN
    public void flipTerrain(boolean isFlipped, @NotNull User player) {
        CodexNaturalis codex = player.getCodex();
        if (codex.getField().size() > 1) return;
        if (isFlipped) {
            TerrainCard playerTerrain = codex.getTerrain();
            codex.getField().removeFirst();
            playerTerrain.flip();
            codex.setTerrain(playerTerrain);
            codex.updateAvailablePositions();
        }
        codex.resourcesUpdater();
    }

    /**
     * Flips a card.
     *
     * @param card Card to flip.
     */
    //// IF you flip a card in your hand card.isPlaceable = true
    public void flipCard(@NotNull GameCard card) {
        card.flip();
        if (card.isFlipped()) card.setPlaceable(true);
        else this.game.getLobby().getPlayers().get(currentPlayer).checkCardRequirements(card);
    }

    // DRAW CARD

    /**
     * Draws a card from the deck.
     *
     * @param card Card to draw.
     * @param deck Deck to draw from.
     */
    public void drawCard(@NotNull GameCard card, @NotNull ArrayList<GameCard> deck) {
        User player = this.game.getLobby().getPlayers().get(currentPlayer);
        Board board = this.game.getBoard();
        if (!deck.isEmpty()) {
            if (card.isFlipped())
                handleFlippedCardDraw(card, deck, player, board);
            else
                handleRegularCardDraw(deck, player);
            turnManager();
        }
    }

    /**
     * Handles the drawing of a flipped card by a player.
     *
     * @param card   The card to be drawn.
     * @param deck   The deck from which the card is drawn.
     * @param player The player drawing the card.
     */
    public void handleFlippedCardDraw(@NotNull GameCard card, @NotNull ArrayList<GameCard> deck, @NotNull User player, Board board) {
        deck.remove(card);
        card.flip();
        player.drawCard(card);
        GameCard addingCard;
        ArrayList<GameCard> baseDeck;
        if (card.getType() == 'g') {
            baseDeck = board.getGoldDeck();
            if (!baseDeck.isEmpty()) {
                addingCard = baseDeck.getFirst();
                board.removeFirstGold();
                addingCard.setFlip(true);
                deck.add(addingCard);
            }
        } else {
            baseDeck = board.getResourceDeck();
            if (!baseDeck.isEmpty()) {
                addingCard = baseDeck.getFirst();
                board.removeFirstResource();
                addingCard.setFlip(true);
                deck.add(addingCard);
            }
        }
    }

    /**
     * Handles the drawing of a regular card by a player.
     *
     * @param deck   The deck from which the card is drawn.
     * @param player The player drawing the card.
     */
    private void handleRegularCardDraw(ArrayList<GameCard> deck, @NotNull User player) {
        player.drawCard(deck);
        deck.removeFirst();
    }


    // PLACE CARD

    /**
     * Places a card on the board.
     *
     * @param card     Card to place.
     * @param position Position to place the card.
     */
    public void placeCard(@NotNull GameCard card, String position) {
        User player = this.game.getLobby().getPlayers().get(currentPlayer);
        if (!player.getCodex().getAvailablePositions().contains(position))
            throw new RuntimeException("Position is not available: " + position); // change
        player.placeCard(card, position);
        if (!card.isFlipped()) {
            char missionId = card.getMission().getType();
            int pointsToAdd = switch (missionId) {
                case 's' -> card.getMission().getPoints();
                case 'p' -> card.getMission().getPoints(player.getCodex(), position);
                default -> card.getMission().getPoints(player.getCodex()); // 'o' and 'h'
            };
            player.setScore(player.getScore() + pointsToAdd);
        }
        if (!this.game.isEnding())
            saveGame(false);
    }

    /**
     * Ends the game and calculates scores.
     */
    // End Game
    public void endGame() {
        CodexNaturalis codex;
        for (User player : this.game.getPlayers()) {
            codex = player.getCodex();
            codex.secretObjectivePointsUpdater(); // Calculates secretPoints
            this.game.getBoard().publicObjectivePointsUpdater(codex);  // Calculates objectivePoints
            player.setScore(player.getScore() + codex.getSecretObjectivePoints() + codex.getObjectivePoints()); // player.Points += secretPoints + objectivePoints
        }
        this.game.setIsEnding(false);
        reorderPlayersByScore(); // Order players by player.getScore()
    }


    /**
     * Saves the current game state to a file.
     */
    //// IF AT ANY TIME ACTION "SAVE" creates gameDateTime.json
    public void saveGame(boolean createNewFile) {
        String savesDirectory = "saves/";
        String filePath;
        if (createNewFile) {
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMdd_HHmmss");
            String currentTimeStamp = dateFormat.format(new Date());
            filePath = savesDirectory + "gamesave_" + currentTimeStamp + ".json";
        } else
            filePath = savesDirectory + "autosave.json"; // Path to existing "autosave" file
        serializeJSON(filePath);
    }

    /**
     * Serializes the game state to a JSON file.
     *
     * @param filePath Path to the JSON file.
     */
    private void serializeJSON(String filePath) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, false))) { // Pass false to FileWriter to overwrite existing file
            JsonObject jsonData = new JsonObject();
            jsonData.add("game", gson.toJsonTree(this.game));      // Serialize game
            jsonData.addProperty("currentPlayer", this.currentPlayer); // Serialize currentPlayer
            jsonData.addProperty("endToken", this.endToken); // Serialize endToken
            jsonData.addProperty("isEnded", this.isEnded); // Serialize isEnded
            writer.write(gson.toJson(jsonData));  // Write JSON data to file
        } catch (IOException e) {
            System.err.println("Error: " + e); // change
        }
    }

    /**
     * Manages turns during the game.
     */
    private void turnManager() {
        int lastPlayerIndex = this.game.getLobby().getPlayers().size() - 1;
        boolean isLastPlayer = this.currentPlayer == lastPlayerIndex;
        User currentPlayer = this.game.getLobby().getPlayers().get(this.currentPlayer);
        currentPlayer.setStartTurnToken(false);
        currentPlayer.setTurnToken(false);
        if (!this.isEnded && this.endToken && this.game.isEnding() && isLastPlayer)
            this.isEnded = true;
        if (!this.endToken && currentPlayer.getScore() >= 20)
            this.endToken = true;
        if (!this.game.isEnding() && this.endToken && isLastPlayer)
            this.game.setIsEnding(true);
        this.currentPlayer = (this.currentPlayer + 1) % (lastPlayerIndex + 1);
        startTurn();
    }

    /**
     * Reorders players based on their scores.
     */
    public void reorderPlayersByScore() {
        this.game.getLobby().setRanking(
                this.game.getLobby().getPlayers().stream()
                        .sorted(Comparator.comparingInt(User::getScore).reversed())
                        .collect(Collectors.toCollection(ArrayList::new))
        );
    }

    /**
     * Gets the current player.
     *
     * @return the current player
     */
    public User getCurrentPlayer() {
        return this.game.getLobby().getPlayers().get(currentPlayer);
    }

    /**
     * Gets the game instance.
     *
     * @return the game instance
     */
    public Game getGame() {
        return this.game;
    }

    /**
     * Gets the ordered list of players.
     *
     * @return the ordered list of players
     */
    public ArrayList<User> getOrderedPlayers() {
        return this.game.getLobby().getPlayers();
    }

    /**
     * Sets the ordered list of players.
     *
     * @param users the new list of players
     */
    public void setOrderedPlayers(ArrayList<User> users) {
        this.game.getLobby().setPlayers(users);
    }

    /**
     * Checks if the game has ended.
     *
     * @return true if the game has ended, false otherwise
     */
    public boolean isEnded() {
        return this.isEnded;
    }


}