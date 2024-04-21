package server;

import server.model.Game;
import server.model.User;
import server.model.utils.card.Card;
import server.model.utils.card.GoldCard;
import server.model.utils.card.ObjectiveCard;
import server.model.utils.card.ResourceCard;

import java.util.List;

public class GameController {
    private Game game;
    private List<ResourceCard> resourceDeck;
    private List<GoldCard> goldDeck;
    private List<ObjectiveCard> objectiveDeck;


    public GameController(int playerNum, User host, int gameId, List<ResourceCard> resourceDeck, List<GoldCard> goldDeck, List<ObjectiveCard> objectiveDeck) {
        this.game = new Game(playerNum, host, gameId);
        this.resourceDeck = resourceDeck;
        this.goldDeck = goldDeck;
        this.objectiveDeck = objectiveDeck;
    }

    public void startGame() {
        // WIP
    }

    public List<ResourceCard> getResourceDeck() {
        return resourceDeck;
    }

    public void setResourceDeck(List<ResourceCard> resourceDeck) {
        this.resourceDeck = resourceDeck;
    }

    public List<GoldCard> getGoldDeck() {
        return goldDeck;
    }

    public void setGoldDeck(List<GoldCard> goldDeck) {
        this.goldDeck = goldDeck;
    }

    public List<ObjectiveCard> getObjectiveDeck() {
        return objectiveDeck;
    }

    public void setObjectiveDeck(List<ObjectiveCard> objectiveDeck) {
        this.objectiveDeck = objectiveDeck;
    }


}