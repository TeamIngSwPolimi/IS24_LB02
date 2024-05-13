package it.polimi.ingsw.client.view;

import it.polimi.ingsw.server.model.utils.Board;
import it.polimi.ingsw.server.model.utils.card.ObjectiveCard;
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
    Board board;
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
        user1 = new User("Ash");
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
        board = game.getBoard();
        t1 = board.getTerrainDeck().get(1);
        t2 = board.getTerrainDeck().get(3);
        card1 = board.getGoldDeck().get(1);
        card2 = board.getResourceDeck().get(2);
        card3 = board.getGoldDeck().get(3);
        card4 = board.getGoldDeck().get(4);
        card5 = board.getGoldDeck().get(5);
        card6 = board.getGoldDeck().get(6);
        card7 = board.getGoldDeck().get(7);
        card8 = board.getResourceDeck().get(8);
        card9 = board.getGoldDeck().get(9);
        card10 = board.getGoldDeck().get(10);
        card11 = board.getGoldDeck().get(11);
        card12 = board.getGoldDeck().get(12);
    }

    @Test
    public void launch() {
        // OK
        CLIApplication.launch();
    }

    @Test
    void drawStartingSecretObjectives() throws IOException {
        // OK
        ArrayList<ObjectiveCard> secrets = new ArrayList<>();
        players = new ArrayList<>();
        players.add(user1);
        players.add(user2);
        players.add(user3);
        players.add(user4);
        Lobby lobby = new Lobby(players, user1, 4);
        GameController controller = new GameController(lobby);
        controller.newGame();
        for (int playerIndex = 0; playerIndex < controller.getGame().getLobby().getLobbySize(); playerIndex++)
            secrets.add(controller.getGame().getPlayers().get(playerIndex).getCodex().getSecretObjectiveCards().getFirst());
        CLIApplication.printContent(cli.drawStartingSecretObjectives(secrets));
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
        user1.getCodex().placeCard(card3, "#-1|1");
        user1.getCodex().updateCorners("#-1|1", card3);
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
        //  OK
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
        user1.getCodex().placeCard(t1, "#-1|-1");
        user1.getCodex().updateCorners("#-1|-1", card7);
        user1.getCodex().placeCard(card1, "#1|-1");
        user1.getCodex().updateCorners("#1|-1", card1);
        user1.getCodex().placeCard(card12, "#-1|1");
        user1.getCodex().updateCorners("#-1|1", card12);
        user1.getCodex().placeCard(card2, "#1|1");
        user1.getCodex().updateCorners("#1|1", card2);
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
    void drawDrawDecks() {
        // OK
        ArrayList<GameCard> resourceDeck = board.getResourceDeck();
        board.setFlippedResourceCards(resourceDeck);
        ArrayList<GameCard> flippedesourceDeck = board.getFlippedResourceCards();
        ArrayList<GameCard> goldDeck = board.getGoldDeck();
        board.setFlippedGoldCards(goldDeck);
        ArrayList<GameCard> flippedGoldDeck = board.getFlippedGoldCards();
        CLIApplication.printContent(cli.drawDrawDecks(resourceDeck, flippedesourceDeck, goldDeck, flippedGoldDeck));
    }

    @Test
    void drawHandAndObjectives() {
        // OK
        board.setObjectives(new ObjectiveCard[]{board.getObjectiveDeck().getFirst(), board.getObjectiveDeck().getLast()});
        board.removeFirstObjective();
        board.removeLastObjective();
        ObjectiveCard[] objectiveCards = board.getObjectiveCards();
        game.getPlayers().getFirst().firstDraw(board.getResourceDeck(), board.getGoldDeck());
        ArrayList<GameCard> playerHand = game.getPlayers().getFirst().getHand();
        ArrayList<ObjectiveCard> secretObjectives = new ArrayList<>(2);
        secretObjectives.add(board.getObjectiveDeck().getFirst());
        board.removeFirstObjective();
        secretObjectives.add(board.getObjectiveDeck().getFirst());
        board.removeFirstObjective();
        game.getPlayers().getFirst().getCodex().setSecretObjectives(secretObjectives);
        game.getPlayers().getFirst().getCodex().setSecretObjective(0);
        ObjectiveCard secretObjective = game.getPlayers().getFirst().getCodex().getSecretObjective();
        CLIApplication.printContent(cli.drawHandAndObjectives(objectiveCards, playerHand, secretObjective));
    }

    @Test
    void drawStatisticsBoard() throws IOException {
        // OK
        ArrayList<ArrayList<GameCard>> playersHands = new ArrayList<>();
        ArrayList<ObjectiveCard> secrets = new ArrayList<>();
        ArrayList<int[]> resources = new ArrayList<>();
        players = new ArrayList<>();
        players.add(user1);
        players.add(user2);
        players.add(user3);
        players.add(user4);
        Lobby lobby = new Lobby(players, user1, 4);
        GameController controller = new GameController(lobby);
        controller.newGame();
        for (int playerIndex = 0; playerIndex < controller.getGame().getLobby().getLobbySize(); playerIndex++) {
            playersHands.add(controller.getGame().getPlayers().get(playerIndex).getHand());
            resources.add(controller.getGame().getPlayers().get(playerIndex).getCodex().getResources());
            secrets.add(controller.getGame().getPlayers().get(playerIndex).getCodex().getSecretObjectiveCards().getFirst());
        }
        CLIApplication.printContent(cli.drawStatisticsBoard(playersHands, resources, controller.getGame().getLobby().getPlayersUsernames(), secrets));
    }

    @Test
    void drawLobby() {
        // OK
        usernames.add(user1.getUsername());
        usernames.add(user2.getUsername());
        CLIApplication.printContent(cli.drawLobby(4, usernames));
    }

    @Test
    void updateDrawLobby() {
        // OK
        usernames.add(user1.getUsername());
        usernames.add(user3.getUsername());
        ArrayList<StringBuilder> printedLobby = cli.drawLobby(3, usernames);
        CLIApplication.printContent(printedLobby);
        usernames.add(user2.getUsername());
        cli.updateLobbyFile(printedLobby, 3, usernames);
        System.out.println("----------------------");
        CLIApplication.printContent(printedLobby);
    }

    @Test
    void drawEnd() throws IOException {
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
        CLIApplication.printContent(cli.drawEnd(4, usernames, scores));
    }


}
