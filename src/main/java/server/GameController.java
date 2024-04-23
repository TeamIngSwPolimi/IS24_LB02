package server;

import org.jetbrains.annotations.NotNull;
import server.model.Game;
import server.model.User;
import server.model.utils.card.Card;
import server.model.utils.card.GameCard;
import server.model.utils.card.ObjectiveCard;

import java.util.*;

public class GameController {
    private Game game;
    private ArrayList<GameCard> resourceDeck;
    private ArrayList<GameCard> goldDeck;
    private ArrayList<ObjectiveCard> objectiveDeck;
    private ArrayList<User> orderedPlayers;
    private User currentPlayer;

    public GameController(int playerNum, List<User> players, User host, int gameId) {
        this.game = new Game(playerNum, players, host, gameId);
    }

    //Lobby & Pregame
    //// IF NEW START -> NEW GAME
    //// IF LOAD START -> LOAD GAME

    // New Game
    public void newGame() {
        // PointTable spawns with one token for each player
        // WIP

        // Shuffle resourceDeck and goldDeck
        this.resourceDeck = this.game.getBoard().shuffleDeck(this.game.getBoard().getResourceDeck());
        this.goldDeck = this.game.getBoard().shuffleDeck(this.game.getBoard().getGoldDeck());

        // Gives 2 ResourceCard and 1 GoldCard to each player
        for (User player : game.getPlayers())
            player.firstDraw(resourceDeck, goldDeck);

        // Shuffle objectiveDeck
        this.objectiveDeck = this.game.getBoard().shuffleDeck(this.game.getBoard().getObjectiveDeck());

        // Gives 2 ObjectiveCard to the game
        this.game.getBoard().setFirstObjective(this.objectiveDeck.getFirst());
        this.objectiveDeck.removeFirst();
        this.game.getBoard().setSecondObjective(this.objectiveDeck.getFirst());
        this.objectiveDeck.removeFirst();

        // Gives 2 ObjectiveCard to each player
        for (User player : this.game.getPlayers())
            player.drawSecretObjective(this.objectiveDeck);

        // Players order is randomized
        this.orderedPlayers = this.game.randomPlayers();
        this.currentPlayer = this.orderedPlayers.getFirst();
        this.currentPlayer.setTurnToken(true);

        // START -> NORMAL TURNs
        normalTurns();
    }


    // Player chooses one secretObjective out of the two
    public void secretObjectiveSelection(@NotNull User player, String cardId) {
        player.selectSecretObjectiveCard(game.getPlayerField(player).getSecretObjectiveCards(), cardId);
    }


    // Load Game
    // Sets resourceDeck, goldDeck and flipped cards
    // Sets EACH CodexNaturalis in the Board
    // Sets objectiveCards
    // Sets secretObjectiveCard for each player
    // Sets Points
    // Updates PointTable
    // Sets Hands
    // Sets playerOrder
    // Sets currentPlayer START -> NORMAL TURNs

    //// IF AT ANY TIME ACTION "SAVE" creates gameDateTime.json
    public void serializeJSON() {

    }


    // Normal Turn
    private void normalTurns() {
        // Check your hand to see if you can place each card
        this.currentPlayer.checkHandRequirements();

        // Check your CodexNaturalis to see all the available spaces
        this.currentPlayer.getField().updateAvailablePositions();

        // Turn started
        this.currentPlayer.setStartTurnToken(true);
    }

    //// IF you flip a card in your hand card.isPlaceable = true
    public void flipCard(@NotNull GameCard card) {
        card.flip();
        if (card.getFlipped())
            card.setCanBePlaced(card.getFlipped());
        else this.currentPlayer.checkCardRequirements(card);
    }

    // Place a card
    public void placeCard(@NotNull GameCard card, String position) {
        card.flip();
        if (this.currentPlayer.getField().getAvailablePositions().contains(position))
            this.currentPlayer.placeCard(card, position);
        else
            throw new RuntimeException(STR."Position is not available: \{position}");

        // UPDATES PointTable
        // WIP
    }


    // Draw a card
    public void drawCard(GameCard card, @NotNull ArrayList<GameCard> deck) { // There will be GameController.get for the deck in the caller
        //// IF you draw from one of the flipped cards => the Board draws one from the deck it flips it and places it on the same spot
        if (deck.getFirst().getFlipped()) {
            card.flip();
            currentPlayer.drawCard(card);
            deck.remove(card);
            if (Objects.equals(card.getType(), "G")) {
                GameCard newFlippedCard = goldDeck.getFirst();
                deck.add(newFlippedCard);
                goldDeck.removeFirst();
            } else {
                GameCard newFlippedCard = resourceDeck.getFirst();
                deck.add(newFlippedCard);
                resourceDeck.removeFirst();
            }
        } else {
            currentPlayer.drawCard(deck);
            deck.removeFirst();
        }


        // AFTER DRAWING AUTOMATICALLY END TURN
        this.currentPlayer.setStartTurnToken(false);
        this.currentPlayer.setTurnToken(false);

        // Next Player
        //// IF score >= 20 START -> END GAME TURNs
        // if (currentPlayer.getScore() >= 20)

    }


    // End Game Turn
    // Check your hand to see if you can place each card
    // Check your CodexNaturalis to see all the available spaces
    //// IF you flip a card in your hand card.isPlaceable = true
    // Place a card
    // END TURN
    // Calculates point given
    // Calculates secretPoints
    // Calculates objectivePoints
    // player.Points += secretPoints + objectivePoints
    // UPDATES PointTable
    //// IF player is the last player -> END GAME

    // End Game
    // Order players by player.getScore()
    public void reorderPlayersByScore() {
        this.orderedPlayers.sort(Comparator.comparingInt(User::getScore).reversed());
    }


    public ArrayList<GameCard> getResourceDeck() {
        return resourceDeck;
    }

    public void setResourceDeck(ArrayList<GameCard> resourceDeck) {
        this.resourceDeck = resourceDeck;
    }

    public ArrayList<GameCard> getGoldDeck() {
        return goldDeck;
    }

    public void setGoldDeck(ArrayList<GameCard> goldDeck) {
        this.goldDeck = goldDeck;
    }

    public ArrayList<ObjectiveCard> getObjectiveDeck() {
        return objectiveDeck;
    }

    public void setObjectiveDeck(ArrayList<ObjectiveCard> objectiveDeck) {
        this.objectiveDeck = objectiveDeck;
    }


}