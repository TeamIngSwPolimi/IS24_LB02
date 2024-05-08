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
        // FIX PLACEMENT ORDER by confronting index in orderedField
    }

    @Test
    void drawCodexNaturalis1Card() {
        // OK
        System.out.println("1 Card:\n");
        user1.getCodex().setTerrain(t2);
        game.getPlayers().getFirst().getCodex().updateAvailablePositions();
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis2CardsTL() {
        // OK
        System.out.println("2 Cards TL:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(38), "#-1|1");
        game.getPlayers().getFirst().getCodex().updateAvailablePositions();
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis2CardsTR() {
        // OK
        System.out.println("2 Cards TR:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(38), "#1|1");
        game.getPlayers().getFirst().getCodex().updateAvailablePositions();
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis2CardsBL() {
        // OK
        System.out.println("2 Cards BL:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(38), "#-1|-1");
        game.getPlayers().getFirst().getCodex().updateAvailablePositions();
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis2CardsBR() {
        // OK
        System.out.println("2 Cards BR:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(38), "#1|-1");
        game.getPlayers().getFirst().getCodex().updateAvailablePositions();
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis3CardTop() {
        // OK
        System.out.println("3 Cards Top:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(38), "#1|1");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(39), "#-1|1");
        game.getPlayers().getFirst().getCodex().updateAvailablePositions();
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis3CardBottom() {
        // OK
        System.out.println("3 Cards Bottom:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(38), "#1|-1");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(39), "#-1|-1");
        game.getPlayers().getFirst().getCodex().updateAvailablePositions();
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis4CardsTop1() {
        //  NO
        System.out.println("4 Cards Top1:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(38), "#2|0");
        user1.getCodex().placeCard(t1, "#1|1");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(11), "#-1|1");
        System.out.println(game.getPlayers().getFirst().getUsername());
        game.getPlayers().getFirst().getCodex().updateAvailablePositions();
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis4CardsTop2() {
        //  NO
        System.out.println("4 Cards Top1:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(38), "#-2|0");
        user1.getCodex().placeCard(t1, "#1|1");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(11), "#-1|1");
        System.out.println(game.getPlayers().getFirst().getUsername());
        game.getPlayers().getFirst().getCodex().updateAvailablePositions();
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis4CardsTL() {
        //  OK
        System.out.println("4 Cards TL:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(38), "#1|-1");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(39), "#-1|-1");
        user1.getCodex().placeCard(t1, "#1|1");
        game.getPlayers().getFirst().getCodex().updateAvailablePositions();
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis4CardsTR() {
        //  OK
        System.out.println("4 Cards TR:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(38), "#1|-1");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(39), "#-1|-1");
        user1.getCodex().placeCard(t1, "#-1|1");
        game.getPlayers().getFirst().getCodex().updateAvailablePositions();
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis4CardsBL() {
        //  NO
        System.out.println("4 Cards BL:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(38), "#1|-1");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(39), "#1|1");
        user1.getCodex().placeCard(t1, "#-1|1");
        game.getPlayers().getFirst().getCodex().updateAvailablePositions();
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis4CardsBR() {
        //  NO
        System.out.println("4 Cards BR:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(38), "#-1|-1");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(39), "#1|1");
        user1.getCodex().placeCard(t1, "#-1|1");
        game.getPlayers().getFirst().getCodex().updateAvailablePositions();
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis5CardsCubic() {
        // OK
        System.out.println("5 Cards Cubic:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(38), "#1|-1");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(39), "#-1|-1");
        user1.getCodex().placeCard(t1, "#1|1");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(11), "#-1|1");
        game.getPlayers().getFirst().getCodex().updateAvailablePositions();
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis5Cards1() {
        // NO
        System.out.println("5 Cards A:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(38), "#1|-1");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(39), "#2|0");
        user1.getCodex().placeCard(t1, "#1|1");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(11), "#-1|1");
        game.getPlayers().getFirst().getCodex().updateAvailablePositions();
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis5Cards2() {
        // NO
        System.out.println("5 Cards B:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(38), "#1|-1");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(39), "#-2|0");
        user1.getCodex().placeCard(t1, "#1|1");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(11), "#-1|1");
        game.getPlayers().getFirst().getCodex().updateAvailablePositions();
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis5Cards3() {
        // NO
        System.out.println("5 Cards C:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(38), "#1|-1");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(39), "#-1|-1");
        user1.getCodex().placeCard(t1, "#1|1");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(11), "#-2|-2");
        game.getPlayers().getFirst().getCodex().updateAvailablePositions();
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis6Cards1() {
        // NO
        System.out.println("6 Cards A:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(38), "#1|-1");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(39), "#-2|0");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(3), "#-2|2");
        user1.getCodex().placeCard(t1, "#1|1");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(11), "#-1|1");
        game.getPlayers().getFirst().getCodex().updateAvailablePositions();
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis6Cards2() {
        // NO
        System.out.println("6 Cards B:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(38), "#1|-1");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(39), "#-2|0");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(3), "#2|2");
        user1.getCodex().placeCard(t1, "#1|1");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(11), "#-1|1");
        game.getPlayers().getFirst().getCodex().updateAvailablePositions();
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis8Cards() {
        // NO
        System.out.println("8 Cards A:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(38), "#1|-1");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(39), "#-2|0");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(3), "#2|2");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(0), "#-2|2");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(1), "#3|3");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(2), "#-1|3");
        user1.getCodex().placeCard(t1, "#1|1");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(11), "#-1|1");
        game.getPlayers().getFirst().getCodex().updateAvailablePositions();
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis9Cards() {
        // NO
        System.out.println("9 Cards:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(38), "#1|-1");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(39), "#-2|0");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(3), "#2|2");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(1), "#3|3");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(2), "#-1|3");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(0), "#0|2");
        user1.getCodex().placeCard(t1, "#1|1");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(11), "#-1|1");
        game.getPlayers().getFirst().getCodex().updateAvailablePositions();
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex()));
    }

    @Test
    void drawCodexNaturalis13Cards() {
        // NO
        System.out.println("13 Cards:\n");
        user1.getCodex().setTerrain(t2);
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(38), "#1|-1");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(34), "#-1|-1");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(39), "#-2|0");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(3), "#2|2");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(4), "#2|-2");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(13), "#-2|-2");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(0), "#-2|2");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(1), "#3|3");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(5), "#3|-3");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(2), "#-1|3");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(22), "#-1|-3");
        user1.getCodex().placeCard(t1, "#1|1");
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(11), "#-1|1");
        game.getPlayers().getFirst().getCodex().updateAvailablePositions();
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