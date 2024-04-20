package server;

import server.model.User;
import client.view.View;
import server.model.utils.card.Card;

public class GameController {
    private User player;
    private View view;
    private Card[] resourceDeck;
    private Card[] goldDeck;
    private Card[] objectiveDeck;
    private int[] shuffledIndexes;

    public GameController(User player, View view, Card[] resourceDeck, Card[] goldDeck, Card[] objectiveDeck) {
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

    public Card[] getResourceDeck() {
        return resourceDeck;
    }

    public void setResourceDeck(Card[] resourceDeck) {
        this.resourceDeck = resourceDeck;
    }

    public Card[] getGoldDeck() {
        return goldDeck;
    }

    public void setGoldDeck(Card[] goldDeck) {
        this.goldDeck = goldDeck;
    }

    public Card[] getObjectiveDeck() {
        return objectiveDeck;
    }

    public void setObjectiveDeck(Card[] objectiveDeck) {
        this.objectiveDeck = objectiveDeck;
    }

    public int[] getShuffledIndexes() {
        return shuffledIndexes;
    }

    public int[] shuffle() {
        shuffledIndexes = new int[20]; //to be changed
        // creation shuffledIndexes
        return shuffledIndexes;
    }

    public void distribute() {
    }

    public void placeCard() {
    }

    public Card drawFromDeck(Card[] deck) {
        return deck[0];
    }
}