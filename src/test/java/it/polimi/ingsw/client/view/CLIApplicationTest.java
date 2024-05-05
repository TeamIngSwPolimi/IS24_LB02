package it.polimi.ingsw.client.view;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import it.polimi.ingsw.server.GameController;
import it.polimi.ingsw.server.model.Game;
import it.polimi.ingsw.server.model.Lobby;
import it.polimi.ingsw.server.model.User;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import it.polimi.ingsw.server.model.utils.card.TerrainCard;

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

    @BeforeEach
    public void setUp() {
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
        TerrainCard t1 = game.getBoard().getTerrainDeck().get(1);
        TerrainCard t2 = game.getBoard().getTerrainDeck().get(3);
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(38), "#1|-1");     // NEEDS FIX    //|
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(39), "#-1|-1");    // OK           //|OK
        user1.getCodex().placeCard(t1, "#1|1");                                         // NEEDS FIX          //|
        user1.getCodex().placeCard(game.getBoard().getGoldDeck().get(11), "#-1|1");     // OK                 //| NEEDS FIX

        // CREATE FIRST TOP DRAWER
        // CHECk IF FIRST DRAWED CARD IS AT LOWEST X POSSIBLE

        //  user1.getCodex().placeCard(t2, "#0|0");
        user1.getCodex().setTerrain(t2);
    }

    @Test
    void drawCodexNaturalis() {
        // WIP
        System.out.println(game.getPlayers().getFirst().getUsername());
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

    @Test
    void drawDrawDecks() {
        // WIP
    }

    @Test
    void drawHandAndObjectives() {
        // WIP
    }

    @Test
    void drawStatisticsBoard() {
        // WIP
        //  CLIApplication.printContent(CLIApplication.drawStatisticsBoard(game.getHands()));
    }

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
}