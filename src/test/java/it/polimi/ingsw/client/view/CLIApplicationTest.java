package it.polimi.ingsw.client.view;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import it.polimi.ingsw.server.GameController;
import it.polimi.ingsw.server.model.Game;
import it.polimi.ingsw.server.model.Lobby;
import it.polimi.ingsw.server.model.User;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import it.polimi.ingsw.server.model.utils.card.TerrainCard;

import java.io.IOException;
import java.util.ArrayList;

@SuppressWarnings("SpellCheckingInspection")
class CLIApplicationTest {
    User user1;
    User user2;
    User user3;
    User user4;
    ArrayList<User> players;
    Game game;
    CLIApplication cli;
    ArrayList<String> usernames;
    ArrayList<Integer> scores;
    TerrainCard t1;
    TerrainCard t2;
    GameCard card1;
    GameCard card2;
    GameCard card3;
    GameCard card4;
    GameCard card5;
    GameCard card6;
    GameCard card7;
    GameCard card8;
    GameCard card9;
    GameCard card10;
    GameCard card11;
    GameCard card12;

    @BeforeEach
    public void setUp() throws IOException {
        cli = new CLIApplication();
        user1 = new User("TestUser");
        user2 = new User("Soscaso");
        user3 = new User("Sas");
        user4 = new User("Marco");
        usernames = new ArrayList<>();
        players = new ArrayList<>();
        players.add(user1);
        players.add(user2);
        players.add(user3);
        players.add(user4);
        user1.setScore(10);
        user2.setScore(2);
        user3.setScore(25);
        user4.setScore(12);
        scores = new ArrayList<>();
        Lobby lobby = new Lobby(players, user1, 4);
        game = new Game(lobby);
        t1 = game.getBoard().getTerrainDeck().get(1);
        t2 = game.getBoard().getTerrainDeck().get(3);
        card1 = game.getBoard().getGoldDeck().get(1);
        card2 = game.getBoard().getResourceDeck().get(2);
        card3 = game.getBoard().getGoldDeck().get(3);
        card4 = game.getBoard().getGoldDeck().get(4);
        card5 = game.getBoard().getGoldDeck().get(5);
        card6 = game.getBoard().getGoldDeck().get(6);
        card7 = game.getBoard().getGoldDeck().get(7);
        card8 = game.getBoard().getResourceDeck().get(8);
        card9 = game.getBoard().getGoldDeck().get(9);
        card10 = game.getBoard().getGoldDeck().get(10);
        card11 = game.getBoard().getGoldDeck().get(11);
        card12 = game.getBoard().getGoldDeck().get(12);
    }

    @Test
    void drawCodexNaturalis1Card() {
        // OK
        System.out.println("1 Card:\n");
        user1.getCodex().setTerrain(t2);
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis2CardsTL() {
        // OK
        System.out.println("2 Cards TL:\n");
        user1.getCodex().setTerrain(t1);
        user1.getCodex().placeCard(card1, "#-1|1");
        user1.getCodex().updateCorners("#-1|1", card1);
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis2CardsTR() {
        // OK
        System.out.println("2 Cards TR:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(card4, "#1|1");
        user1.getCodex().updateCorners("#1|1", card4);
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis2CardsBL() {
        // OK
        System.out.println("2 Cards BL:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(card9, "#-1|-1");
        user1.getCodex().updateCorners("#-1|-1", card9);
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis2CardsBR() {
        // OK
        System.out.println("2 Cards BR:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(card3, "#1|-1");
        user1.getCodex().updateCorners("#1|-1", card3);
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis3CardTop() {
        // OK
        System.out.println("3 Cards Top:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(card7, "#1|1");
        user1.getCodex().updateCorners("#1|1", card7);
        user1.getCodex().placeCard(card8, "#-1|1");
        user1.getCodex().updateCorners("#-1|1", card8);
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis3CardBottom1() {
        // OK
        System.out.println("3 Cards Bottom A:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(card1, "#1|-1");
        user1.getCodex().updateCorners("#1|-1", card1);
        user1.getCodex().placeCard(card2, "#-1|-1");
        user1.getCodex().updateCorners("#-1|-1", card2);
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis3CardBottom2() {
        // OK
        System.out.println("3 Cards Bottom B:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(card3, "#1|-1");
        user1.getCodex().updateCorners("#1|-1", card3);
        user1.getCodex().placeCard(card1, "#2|0");
        user1.getCodex().updateCorners("#2|0", card1);
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis4CardsTop1() {
        //  OK
        System.out.println("4 Cards Top A:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(t1, "#1|1");
        user1.getCodex().updateCorners("#1|1", t1);
        user1.getCodex().placeCard(card2, "#-1|1");
        user1.getCodex().updateCorners("#-1|1", card2);
        user1.getCodex().placeCard(card1, "#2|0");
        user1.getCodex().updateCorners("#2|0", card1);
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis4CardsTop2() {
        //  NO
        System.out.println("4 Cards Top B:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(t1, "#1|1");
        user1.getCodex().updateCorners("#1|1", t1);
        user1.getCodex().placeCard(card2, "#-1|1");
        user1.getCodex().updateCorners("#-1|1", card2);
        user1.getCodex().placeCard(card1, "#-2|0");
        user1.getCodex().updateCorners("#-2|0", card1);
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis4CardTop3() {
        // OK
        System.out.println("4 Cards Top C:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(card7, "#1|1");
        user1.getCodex().updateCorners("#1|1", card7);
        user1.getCodex().placeCard(card8, "#-1|1");
        user1.getCodex().updateCorners("#-1|1", card8);
        user1.getCodex().placeCard(card9, "#-2|0");
        user1.getCodex().updateCorners("#-2|0", card9);
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis4CardsTL() {
        //  OK
        System.out.println("4 Cards TL:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(card9, "#1|-1");
        user1.getCodex().updateCorners("#1|-1", card9);
        user1.getCodex().placeCard(card2, "#-1|-1");
        user1.getCodex().updateCorners("#-1|-1", card2);
        user1.getCodex().placeCard(t1, "#1|1");
        user1.getCodex().updateCorners("#1|1", t1);
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis4CardsTR() {
        //  OK
        System.out.println("4 Cards TR:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(card10, "#1|-1");
        user1.getCodex().updateCorners("#1|-1", card10);
        user1.getCodex().placeCard(card6, "#-1|-1");
        user1.getCodex().updateCorners("#-1|-1", card6);
        user1.getCodex().placeCard(t1, "#-1|1");
        user1.getCodex().updateCorners("#-1|1", t1);
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis4CardsBL() {
        //  OK
        System.out.println("4 Cards BL:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(card4, "#1|-1");
        user1.getCodex().updateCorners("#1|-1", card4);
        user1.getCodex().placeCard(card11, "#1|1");
        user1.getCodex().updateCorners("#1|1", card11);
        user1.getCodex().placeCard(t1, "#-1|1");
        user1.getCodex().updateCorners("#-1|1", t1);
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis4CardsBR() {
        //  OK
        System.out.println("4 Cards BR:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(card1, "#-1|-1");
        user1.getCodex().updateCorners("#-1|-1", card1);
        user1.getCodex().placeCard(card11, "#1|1");
        user1.getCodex().updateCorners("#1|1", card11);
        user1.getCodex().placeCard(t1, "#-1|1");
        user1.getCodex().updateCorners("#-1|1", t1);
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }


    @Test
    void drawCodexNaturalis8Cards() {
        // OK
        System.out.println("8 Cards A:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(card1, "#1|-1");
        user1.getCodex().updateCorners("#1|-1", card1);
        user1.getCodex().placeCard(card2, "#-2|0");
        user1.getCodex().updateCorners("#-2|0", card2);
        user1.getCodex().placeCard(card3, "#2|2");
        user1.getCodex().updateCorners("#2|2", card3);
        user1.getCodex().placeCard(card4, "#-2|2");
        user1.getCodex().updateCorners("#-2|2", card4);
        user1.getCodex().placeCard(card5, "#3|3");
        user1.getCodex().updateCorners("#3|3", card5);
        user1.getCodex().placeCard(card6, "#-1|3");
        user1.getCodex().updateCorners("#-1|3", card6);
        user1.getCodex().placeCard(t1, "#1|1");
        user1.getCodex().updateCorners("#1|1", t1);
        user1.getCodex().placeCard(card7, "#-1|1");
        user1.getCodex().updateCorners("#-1|1", card7);
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis13Cards() {
        // OK
        System.out.println("13 Cards:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(t1, "#1|1");
        user1.getCodex().updateCorners("#1|1", card7);
        user1.getCodex().placeCard(card1, "#1|-1");
        user1.getCodex().updateCorners("#1|-1", card1);
        user1.getCodex().placeCard(card12, "#-1|1");
        user1.getCodex().updateCorners("#-1|1", card12);
        user1.getCodex().placeCard(card2, "#-1|-1");
        user1.getCodex().updateCorners("#-1|-1", card2);
        user1.getCodex().placeCard(card3, "#-2|0");
        user1.getCodex().updateCorners("#-2|0", card3);
        user1.getCodex().placeCard(card4, "#2|2");
        user1.getCodex().updateCorners("#2|2", card4);
        user1.getCodex().placeCard(card5, "#2|-2");
        user1.getCodex().updateCorners("#2|-2", card5);
        user1.getCodex().placeCard(card6, "#-2|-2");
        user1.getCodex().updateCorners("#-2|-2", card6);
        user1.getCodex().placeCard(card7, "#-2|2");
        user1.getCodex().updateCorners("#-2|2", card7);
        user1.getCodex().placeCard(card8, "#3|3");
        user1.getCodex().updateCorners("#3|3", card8);
        user1.getCodex().placeCard(card9, "#3|-3");
        user1.getCodex().updateCorners("#3|-3", card9);
        user1.getCodex().placeCard(card10, "#-1|3");
        user1.getCodex().updateCorners("#-1|3", card10);
        user1.getCodex().placeCard(card11, "#-1|-3");
        user1.getCodex().updateCorners("#-1|-3", card11);
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void sortCardsField() {
        // OK
        ArrayList<GameCard> unorderedField = game.getPlayers().getFirst().getCodex().getField();
        for (GameCard card : unorderedField)
            System.out.println(card.getPosition());
        System.out.println("----------");
        ArrayList<GameCard> orderedField = cli.sortCardsField(unorderedField);
        for (GameCard card : orderedField)
            System.out.println(card.getPosition());
    }
/*
    @Test
    void drawDrawDecks() {
        ArrayList<GameCard> resourceDeck = game.getBoard().getResourceDeck();
        game.getBoard().setFlippedResourceCards(resourceDeck);
        ArrayList<GameCard> flippedesourceDeck = game.getBoard().getFlippedResourceCards();
        ArrayList<GameCard> goldDeck = game.getBoard().getGoldDeck();
        game.getBoard().setFlippedGoldCards(goldDeck);
        ArrayList<GameCard> flippedGoldDeck = game.getBoard().getFlippedGoldCards();

        CLIApplication.printContent(cli.drawDrawDecks(resourceDeck, flippedesourceDeck, goldDeck, flippedGoldDeck));
    }

 */

    @Test
    void drawHandAndObjectives() {
        // WIP
    }

    @Test
    void drawStatisticsBoard() {
        // WIP
        //  CLIApplication.printContent(CLIApplication.drawStatisticsBoard(game.getHands()));
    }
/*
    @Test
    void lobby() {
        // OK
        usernames.add(user1.getUsername());
        usernames.add(user1.getUsername());
        // usernames.add(user1.getUsername());
        // usernames.add(user1.getUsername());
        CLIApplication.printContent(CLIApplication.lobby(4, usernames));
    }

    @Test
    void updateLobbyFile() {
        // OK
        usernames.add(user1.getUsername());
        usernames.add(user3.getUsername());
        ArrayList<StringBuilder> printedLobby = CLIApplication.lobby(3, usernames);
        CLIApplication.printContent(printedLobby);
        usernames.add(user2.getUsername());
        CLIApplication.updateLobbyFile(printedLobby, 3, usernames);
        System.out.println("----------------------");
        CLIApplication.printContent(printedLobby);
    }

    @Test
    void end() {
        // OK
        GameController g = new GameController(game.getLobby());
        g.setOrderedPlayers(this.game.randomPlayers());
        g.reorderPlayersByScore();
        scores.add(g.getOrderedPlayers().getFirst().getScore());
        scores.add(g.getOrderedPlayers().get(1).getScore());
        scores.add(g.getOrderedPlayers().get(2).getScore());
        scores.add(g.getOrderedPlayers().get(3).getScore());
        usernames.add(g.getOrderedPlayers().getFirst().getUsername());
        usernames.add(g.getOrderedPlayers().get(1).getUsername());
        usernames.add(g.getOrderedPlayers().get(2).getUsername());
        usernames.add(g.getOrderedPlayers().get(3).getUsername());
        CLIApplication.printContent(CLIApplication.end(4, usernames, scores));
    }

 */
}