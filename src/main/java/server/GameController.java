package server;

import server.model.Game;
import server.model.User;
import server.model.utils.card.GameCard;
import server.model.utils.card.ObjectiveCard;

import java.util.ArrayList;
import java.util.List;

public class GameController {
    private Game game;
    private ArrayList<GameCard> resourceDeck;
    private ArrayList<GameCard> goldDeck;
    private ArrayList<ObjectiveCard> objectiveDeck;
    private ArrayList<User> randomOrderPlayers;

    public GameController(int playerNum, List<User> players, User host, int gameId) {
        this.game = new Game(playerNum, players, host, gameId);
    }


    //Lobby & Pregame
    //// IF LOAD START -> LOAD GAME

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

    // Game Started


    public void startGame() {
        // PointTable spawns with one token for each player
        // HOW TO

        // Shuffle resourceDeck and goldDeck
        this.resourceDeck = this.game.getBoard().shuffleDeck(this.game.getBoard().getResourceDeck());
        this.goldDeck = this.game.getBoard().shuffleDeck(this.game.getBoard().getGoldDeck());

        // Gives 2 ResourceCard and 1 GoldCard to each player
        for (User player : game.getPlayers())
            player.firstDraw(resourceDeck, goldDeck);

        // Shuffle objectiveDeck
        this.objectiveDeck = this.game.getBoard().shuffleDeck(this.game.getBoard().getObjectiveDeck());

        // Gives 2 ObjectiveCard to the game
        game.setFirstObjective(objectiveDeck.getFirst());
        objectiveDeck.removeFirst();
        game.setSecondObjective(objectiveDeck.getFirst());
        objectiveDeck.removeFirst();

        // Gives 2 ObjectiveCard to each player
        for (User player : game.getPlayers())
            player.drawSecretObjective(objectiveDeck);

        // Players order is randomized
        randomOrderPlayers = game.randomPlayers();

        // START -> NORMAL TURNs
        // HOW TO

    }

    // Player chooses one secretObjective out of the two
    public void secretObjectiveSelection(User player) {

    }

    //// IF AT ANY TIME ACTION "SAVE" creates gameDateTime.json
    public void serializeJSON() {

    }
    // Normal Turn
    // Check your hand to see if you can place each card
    // Check your CodexNaturalis to see all the available spaces
    //// IF you flip a card in your hand card.isPlaceable = true
    // Place a card
    // Calculates point given
    // UPDATES PointTable
    // Draw a card
    //// IF you draw from one of the flipped cards => the Board draws one from the deck it flips it and places it on the same spot
    //// IF score >= 20 START -> END GAME TURNs
    // AFTER DRAWING AUTOMATICALLY END TURN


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
    // Order players by player.getPoints()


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