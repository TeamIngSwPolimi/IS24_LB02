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