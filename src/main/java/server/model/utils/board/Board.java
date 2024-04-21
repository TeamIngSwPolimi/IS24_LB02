package server.model.utils.board;


import java.io.FileReader;
import java.util.ArrayList;

import server.model.utils.card.*;

import java.util.ArrayList;
import java.util.List;

/*
the Board class is the mix of all 4 players' Gaming Field
 */
public class Board {
    protected List<List<GameCard>> arena;
    protected ArrayList<GameCard> resourceDeck;
    protected ArrayList<GameCard> flippedResources;
    protected ArrayList<GameCard> goldDeck;
    protected ArrayList<GameCard> flippedGolds;
    protected ArrayList<ObjectiveCard> objectiveDeck;
    protected ArrayList<TerrainCard> terrainDeck;

    public Board() {
        // this.resourceDeck = createDeck("resource_cards.json", "resource");
        this.flippedResources = createFlippedCardsBoard(this.resourceDeck);
        //this.goldDeck = createDeck("gold_cards.json", "gold");
        this.flippedGolds = createFlippedCardsBoard(this.goldDeck);
        // this.objectiveDeck = createDeck("objective_cards.json", "objective");
        // this.terrainDeck = createDeck("terrain_cards.json", "terrain");
    }

    private ArrayList<GameCard> createFlippedCardsBoard(ArrayList<GameCard> deck) {
        ArrayList<GameCard> flippedDeck = new ArrayList<>();
        flippedDeck.add(deck.getFirst());
        flippedDeck.getFirst().flip();
        deck.removeFirst();
        flippedDeck.add(deck.getFirst());
        flippedDeck.getFirst().flip();
        deck.removeFirst();
        return flippedDeck;
    }

    private ArrayList<Card> createDeck(String fileName, String type) {
        ArrayList<Card> deck = new ArrayList<>();
        return deck;
    }

    public List<GameCard> getPlayerField(int playerIndex) {
        return this.arena.get(playerIndex);
    }
}
