package client.view;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import server.model.Game;
import server.model.User;
import server.model.utils.card.GameCard;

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

    @BeforeEach
    public void setUp() {
        user1 = new User("TestUser");
        user2 = new User("Soscaso");
        user3 = new User("Sas");
        user4 = new User("Marcoo");
        players = new ArrayList<>();
        players.add(user1);
        players.add(user2);
        players.add(user3);
        players.add(user4);
        game = new Game(4, players, user1);
        user1.getCodex().setTerrain(game.getBoard().getTerrainDeck().getFirst());
        user1.getCodex().placeCard(game.getBoard().getResourceDeck().get(1), "#1|1");
        user1.getCodex().placeCard(game.getBoard().getResourceDeck().get(3), "#-1|1");
        user1.getCodex().placeCard(game.getBoard().getResourceDeck().get(4), "#-1|-1");
        user1.getCodex().placeCard(game.getBoard().getResourceDeck().get(5), "#1|-1");
        cli = new CLIApplication();
    }

    @Test
    void drawCodexNaturalis() {
        System.out.println(game.getPlayers().getFirst().getUsername());
        game.getPlayers().getFirst().getCodex().updateAvailablePositions();
        System.out.println(game.getPlayers().getFirst().getCodex().getAvailablePositions());
        for (GameCard card : game.getPlayers().getFirst().getCodex().getField())
            System.out.println(card.getPosition());
        CLIApplication.printContent(cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex().getField()));
    }


    @Test
    void getStartingFile() {
    }

    @Test
    void sortCardsField() {
    }


    @Test
    void testToString() {
    }

    @Test
    void toStringObjective() {
    }

    @Test
    void replacerMissionPoints() {
    }

    @Test
    void replacerHelper() {
    }

    @Test
    void drawDrawDecks() {
    }

    @Test
    void drawHandAndObjectives() {
    }

    @Test
    void drawStatisticsBoard() {
    }

    @Test
    void lobby() {
    }

    @Test
    void updateLobbyFile() {
    }

    @Test
    void end() {
    }
}