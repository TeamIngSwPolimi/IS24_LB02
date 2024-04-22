package server;

import server.model.Game;
import server.model.User;
import server.model.utils.card.GameCard;
import server.model.utils.card.ObjectiveCard;

import java.util.List;

public class GameController {
    private Game game;
    private List<GameCard> resourceDeck;
    private List<GameCard> goldDeck;
    private List<ObjectiveCard> objectiveDeck;


    public GameController(int playerNum, List<User> players, User host, int gameId, List<GameCard> resourceDeck, List<GameCard> goldDeck, List<ObjectiveCard> objectiveDeck) {
        this.game = new Game(playerNum, players, host, gameId);
        this.resourceDeck = resourceDeck;
        this.goldDeck = goldDeck;
        this.objectiveDeck = objectiveDeck;
    }

    public void startGame() {
        // WIP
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
    // PointTable spawns with one token for each player
    // Shuffle resourceDeck and goldDeck
    // Gives 2 ResourceCard and 1 GoldCard to each player
    // Shuffle objectiveDeck
    // Gives 2 ObjectiveCard to the board
    // Gives 2 ObjectiveCard to each player who chooses one secretObjective out of the two
    // Players order is randomized
    // START -> NORMAL TURNs

    //// IF AT ANY TIME ACTION "SAVE" creates gameDateTime.json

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


    public List<GameCard> getResourceDeck() {
        return resourceDeck;
    }

    public void setResourceDeck(List<GameCard> resourceDeck) {
        this.resourceDeck = resourceDeck;
    }

    public List<GameCard> getGoldDeck() {
        return goldDeck;
    }

    public void setGoldDeck(List<GameCard> goldDeck) {
        this.goldDeck = goldDeck;
    }

    public List<ObjectiveCard> getObjectiveDeck() {
        return objectiveDeck;
    }

    public void setObjectiveDeck(List<ObjectiveCard> objectiveDeck) {
        this.objectiveDeck = objectiveDeck;
    }


}