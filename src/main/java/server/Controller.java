package server;

import client.User;
import client.view.View;

import javax.smartcardio.Card;

public class Controller {
    private User player;
    private View view;
    private Card[] resourceDeck;
    private Card[] goldDeck;
    private Card[] objectiveDeck;
    private int[] shuffledIndexes;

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

    public void setShuffledIndexes(int[] shuffledIndexes) {
        this.shuffledIndexes = shuffledIndexes;
    }

    public int[] shuffle() {
        int[] shuffledIndexes = new int[20]; //to be changed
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