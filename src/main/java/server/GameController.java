package server;

import server.model.User;
import client.view.View;
import server.model.utils.card.Card;
import server.model.utils.card.GoldCard;
import server.model.utils.card.ObjectiveCard;
import server.model.utils.card.ResourceCard;

import java.util.List;

public class GameController {
    private User player;
    private View view;
    private List<ResourceCard> resourceDeck;
    private List<GoldCard> goldDeck;
    private List<ObjectiveCard> objectiveDeck;


    public GameController(User player, View view, List<ResourceCard> resourceDeck, List<GoldCard> goldDeck, List<ObjectiveCard> objectiveDeck) {
        this.player = player;
        this.view = view;
        this.resourceDeck = resourceDeck;
        this.goldDeck = goldDeck;
        this.objectiveDeck = objectiveDeck;
    }

    public User getPlayer() {
        return player;
    }

    public void setPlayer(User player) {
        this.player = player;
    }

    public View getView() {
        return view;
    }

    public void setView(View view) {
        this.view = view;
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