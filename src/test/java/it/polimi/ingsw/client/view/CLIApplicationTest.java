package it.polimi.ingsw.client.view;

import it.polimi.ingsw.server.GameController;
import it.polimi.ingsw.server.model.CodexNaturalis;
import it.polimi.ingsw.server.model.Game;
import it.polimi.ingsw.server.model.Lobby;
import it.polimi.ingsw.server.model.User;
import it.polimi.ingsw.server.model.utils.Board;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import it.polimi.ingsw.server.model.utils.card.ObjectiveCard;
import it.polimi.ingsw.server.model.utils.card.TerrainCard;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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
    CodexNaturalis codex;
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
        Lobby lobby = new Lobby(players, 0, 4);
        game = new Game(lobby);
        board = game.getBoard();
        codex = user1.getCodex();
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
    /**
     * Tests the method for drawing the starting secret objective cards.
     *
     * @throws IOException            if an I/O error occurs
     * @throws InterruptedException   if the current thread is interrupted while waiting
     */
    @Test
    void drawStartingSecretObjectives() throws IOException, InterruptedException {
        // OK
        ArrayList<ObjectiveCard> secrets = new ArrayList<>();
        players = new ArrayList<>();
        players.add(user1);
        players.add(user2);
        players.add(user3);
        players.add(user4);
        Lobby lobby = new Lobby(players, 0, 4);
        GameController controller = new GameController(lobby);
        controller.newGame();
        for (int playerIndex = 0; playerIndex < controller.getGame().getLobby().getLobbySize(); playerIndex++)
            secrets.add(controller.getGame().getPlayers().get(playerIndex).getCodex().getSecretObjectiveCards().getFirst());
        CLIApplication.printContent(cli.drawStartingSecretObjectives(secrets));
    }
    /**
     * Tests the method for drawing the Codex Naturalis card with one card.
     *
     * @throws IOException            if an I/O error occurs
     * @throws InterruptedException   if the current thread is interrupted while waiting
     */
    @Test
    void drawCodexNaturalis1Card() throws IOException, InterruptedException {
        // OK
        System.out.println("1 Card:\n");
        codex.setTerrain(t2);
        cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex());
    }
    /**
     * Tests the method for drawing the Codex Naturalis card with two cards in the top left position.
     *
     * @throws IOException            if an I/O error occurs
     * @throws InterruptedException   if the current thread is interrupted while waiting
     */
    @Test
    void drawCodexNaturalis2CardsTL() throws IOException, InterruptedException {
        // OK
        System.out.println("2 Cards TL:\n");
        codex.setTerrain(t1);
        codex.placeCard(card3, "#-1|1");
        codex.updateCorners("#-1|1", card3);
        cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex());
    }
    /**
     * Tests the method for drawing the Codex Naturalis card with two cards in the top right position.
     *
     * @throws IOException            if an I/O error occurs
     * @throws InterruptedException   if the current thread is interrupted while waiting
     */
    @Test
    void drawCodexNaturalis2CardsTR() throws IOException, InterruptedException {
        // OK
        System.out.println("2 Cards TR:\n");
        codex.setTerrain(t2);
        codex.placeCard(card4, "#1|1");
        codex.updateCorners("#1|1", card4);
        cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex());
    }
    /**
     * Tests the method for drawing the Codex Naturalis card with two cards in the bottom left position.
     *
     * @throws IOException            if an I/O error occurs
     * @throws InterruptedException   if the current thread is interrupted while waiting
     */
    @Test
    void drawCodexNaturalis2CardsBL() throws IOException, InterruptedException {
        // OK
        System.out.println("2 Cards BL:\n");
        codex.setTerrain(t2);
        codex.placeCard(card9, "#-1|-1");
        codex.updateCorners("#-1|-1", card9);
        cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex());
    }

    /**
     * Tests the method for drawing the Codex Naturalis card with two cards in the bottom right position.
     *
     * @throws IOException            if an I/O error occurs
     * @throws InterruptedException   if the current thread is interrupted while waiting
     */
    @Test
    void drawCodexNaturalis2CardsBR() throws IOException, InterruptedException {
        // OK
        System.out.println("2 Cards BR:\n");
        codex.setTerrain(t2);
        codex.placeCard(card3, "#1|-1");
        codex.updateCorners("#1|-1", card3);
        cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex());
    }
    /**
     * Tests the method for drawing the Codex Naturalis card with three cards in the top position.
     *
     * @throws IOException            if an I/O error occurs
     * @throws InterruptedException   if the current thread is interrupted while waiting
     */
    @Test
    void drawCodexNaturalis3CardTop() throws IOException, InterruptedException {
        // OK
        System.out.println("3 Cards Top:\n");
        codex.setTerrain(t2);
        codex.placeCard(card7, "#1|1");
        codex.updateCorners("#1|1", card7);
        codex.placeCard(card8, "#-1|1");
        codex.updateCorners("#-1|1", card8);
        cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex());
    }
    /**
     * Tests the method for drawing the Codex Naturalis card with three cards in the bottom position (variant 1).
     *
     * @throws IOException            if an I/O error occurs
     * @throws InterruptedException   if the current thread is interrupted while waiting
     */
    @Test
    void drawCodexNaturalis3CardBottom1() throws IOException, InterruptedException {
        // OK
        System.out.println("3 Cards Bottom A:\n");
        codex.setTerrain(t2);
        codex.placeCard(card1, "#1|-1");
        codex.updateCorners("#1|-1", card1);
        codex.placeCard(card2, "#-1|-1");
        codex.updateCorners("#-1|-1", card2);
        cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex());
    }
    /**
     * Tests the method for drawing the Codex Naturalis card with three cards in the bottom position (variant 2).
     *
     * @throws IOException            if an I/O error occurs
     * @throws InterruptedException   if the current thread is interrupted while waiting
     */
    @Test
    void drawCodexNaturalis3CardBottom2() throws IOException, InterruptedException {
        // OK
        System.out.println("3 Cards Bottom B:\n");
        codex.setTerrain(t2);
        codex.placeCard(card3, "#1|-1");
        codex.updateCorners("#1|-1", card3);
        codex.placeCard(card1, "#2|0");
        codex.updateCorners("#2|0", card1);
        cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex());
    }
    /**
     * Tests the method for drawing the Codex Naturalis card with four cards in the top position (variant 1).
     *
     * @throws IOException            if an I/O error occurs
     * @throws InterruptedException   if the current thread is interrupted while waiting
     */
    @Test
    void drawCodexNaturalis4CardsTop1() throws IOException, InterruptedException {
        //  OK
        System.out.println("4 Cards Top A:\n");
        codex.setTerrain(t2);
        codex.placeCard(t1, "#1|1");
        codex.updateCorners("#1|1", t1);
        codex.placeCard(card2, "#-1|1");
        codex.updateCorners("#-1|1", card2);
        codex.placeCard(card1, "#2|0");
        codex.updateCorners("#2|0", card1);
        cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex());
    }
    /**
     * Tests the method for drawing the Codex Naturalis card with four cards in the top position (variant 2).
     *
     * @throws IOException            if an I/O error occurs
     * @throws InterruptedException   if the current thread is interrupted while waiting
     */
    @Test
    void drawCodexNaturalis4CardsTop2() throws IOException, InterruptedException {
        //  OK
        System.out.println("4 Cards Top B:\n");
        codex.setTerrain(t2);
        codex.placeCard(t1, "#1|1");
        codex.updateCorners("#1|1", t1);
        codex.placeCard(card2, "#-1|1");
        codex.updateCorners("#-1|1", card2);
        codex.placeCard(card1, "#-2|0");
        codex.updateCorners("#-2|0", card1);
        cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex());
    }
    /**
     * Tests the method for drawing the Codex Naturalis card with four cards in the top position (variant 3).
     *
     * @throws IOException            if an I/O error occurs
     * @throws InterruptedException   if the current thread is interrupted while waiting
     */
    @Test
    void drawCodexNaturalis4CardTop3() throws IOException, InterruptedException {
        // OK
        System.out.println("4 Cards Top C:\n");
        codex.setTerrain(t2);
        codex.placeCard(card7, "#1|1");
        codex.updateCorners("#1|1", card7);
        codex.placeCard(card8, "#-1|1");
        codex.updateCorners("#-1|1", card8);
        codex.placeCard(card9, "#-2|0");
        codex.updateCorners("#-2|0", card9);
        cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex());
    }
    /**
     * Tests the method for drawing the Codex Naturalis card with four cards in the top left position.
     *
     * @throws IOException            if an I/O error occurs
     * @throws InterruptedException   if the current thread is interrupted while waiting
     */
    @Test
    void drawCodexNaturalis4CardsTL() throws IOException, InterruptedException {
        //  OK
        System.out.println("4 Cards TL:\n");
        codex.setTerrain(t2);
        codex.placeCard(card9, "#1|-1");
        codex.updateCorners("#1|-1", card9);
        codex.placeCard(card2, "#-1|-1");
        codex.updateCorners("#-1|-1", card2);
        codex.placeCard(t1, "#1|1");
        codex.updateCorners("#1|1", t1);
        cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex());
    }
    /**
     * Tests the method for drawing the Codex Naturalis card with four cards in the top right position.
     *
     * @throws IOException            if an I/O error occurs
     * @throws InterruptedException   if the current thread is interrupted while waiting
     */
    @Test
    void drawCodexNaturalis4CardsTR() throws IOException, InterruptedException {
        //  OK
        System.out.println("4 Cards TR:\n");
        codex.setTerrain(t2);
        codex.placeCard(card10, "#1|-1");
        codex.updateCorners("#1|-1", card10);
        codex.placeCard(card6, "#-1|-1");
        codex.updateCorners("#-1|-1", card6);
        codex.placeCard(t1, "#-1|1");
        codex.updateCorners("#-1|1", t1);
        cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex());
    }
    /**
     * Tests the method for drawing the Codex Naturalis card with four cards in the bottom left position.
     *
     * @throws IOException            if an I/O error occurs
     * @throws InterruptedException   if the current thread is interrupted while waiting
     */
    @Test
    void drawCodexNaturalis4CardsBL() throws IOException, InterruptedException {
        //  OK
        System.out.println("4 Cards BL:\n");
        codex.setTerrain(t2);
        codex.placeCard(card4, "#1|-1");
        codex.updateCorners("#1|-1", card4);
        codex.placeCard(card11, "#1|1");
        codex.updateCorners("#1|1", card11);
        codex.placeCard(t1, "#-1|1");
        codex.updateCorners("#-1|1", t1);
        cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex());
    }
    /**
     * Tests the method for drawing the Codex Naturalis card with four cards in the bottom right position.
     *
     * @throws IOException            if an I/O error occurs
     * @throws InterruptedException   if the current thread is interrupted while waiting
     */
    @Test
    void drawCodexNaturalis4CardsBR() throws IOException, InterruptedException {
        //  OK
        System.out.println("4 Cards BR:\n");
        codex.setTerrain(t2);
        codex.placeCard(card1, "#-1|-1");
        codex.updateCorners("#-1|-1", card1);
        codex.placeCard(card11, "#1|1");
        codex.updateCorners("#1|1", card11);
        codex.placeCard(t1, "#-1|1");
        codex.updateCorners("#-1|1", t1);
        cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex());
    }

    /**
     * Tests the method for drawing the Codex Naturalis card with eight cards.
     *
     * @throws IOException            if an I/O error occurs
     * @throws InterruptedException   if the current thread is interrupted while waiting
     */
    @Test
    void drawCodexNaturalis8Cards() throws IOException, InterruptedException {
        // OK
        System.out.println("8 Cards A:\n");
        codex.setTerrain(t2);
        codex.placeCard(card1, "#1|-1");
        codex.updateCorners("#1|-1", card1);
        codex.placeCard(card2, "#-2|0");
        codex.updateCorners("#-2|0", card2);
        codex.placeCard(card3, "#2|2");
        codex.updateCorners("#2|2", card3);
        codex.placeCard(card4, "#-2|2");
        codex.updateCorners("#-2|2", card4);
        codex.placeCard(card5, "#3|3");
        codex.updateCorners("#3|3", card5);
        codex.placeCard(card6, "#-1|3");
        codex.updateCorners("#-1|3", card6);
        codex.placeCard(t1, "#1|1");
        codex.updateCorners("#1|1", t1);
        codex.placeCard(card7, "#-1|1");
        codex.updateCorners("#-1|1", card7);
        cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex());
    }
    /**
     * Tests the method for drawing the Codex Naturalis card with thirteen cards.
     *
     * @throws IOException            if an I/O error occurs
     * @throws InterruptedException   if the current thread is interrupted while waiting
     */
    @Test
    void drawCodexNaturalis13Cards() throws IOException, InterruptedException {
        // OK
        System.out.println("13 Cards:\n");
        codex.setTerrain(t2);
        codex.placeCard(t1, "#-1|-1");
        codex.updateCorners("#-1|-1", t1);
        codex.placeCard(card1, "#1|-1");
        codex.updateCorners("#1|-1", card1);
        codex.placeCard(card12, "#-1|1");
        codex.updateCorners("#-1|1", card12);
        codex.placeCard(card2, "#1|1");
        codex.updateCorners("#1|1", card2);
        codex.placeCard(card3, "#-2|0");
        codex.updateCorners("#-2|0", card3);
        codex.placeCard(card4, "#2|2");
        codex.updateCorners("#2|2", card4);
        codex.placeCard(card5, "#2|-2");
        codex.updateCorners("#2|-2", card5);
        codex.placeCard(card6, "#-2|-2");
        codex.updateCorners("#-2|-2", card6);
        codex.placeCard(card7, "#-2|2");
        codex.updateCorners("#-2|2", card7);
        codex.placeCard(card8, "#3|3");
        codex.updateCorners("#3|3", card8);
        codex.placeCard(card9, "#3|-3");
        codex.updateCorners("#3|-3", card9);
        codex.placeCard(card10, "#-1|3");
        codex.updateCorners("#-1|3", card10);
        codex.placeCard(card11, "#-1|-3");
        codex.updateCorners("#-1|-3", card11);
        cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex());
    }
    /**
     * Tests the method for drawing the Codex Naturalis card with thirteen cards in a diagonal pattern (variant 1).
     *
     * @throws IOException            if an I/O error occurs
     * @throws InterruptedException   if the current thread is interrupted while waiting
     */
    @Test
    void drawCodexNaturalis13CardsDiagonal1() throws IOException, InterruptedException {
        // OK
        System.out.println("13 Cards Diagonal A:\n");
        codex.setTerrain(t2);
        codex.placeCard(t1, "#1|1");
        codex.updateCorners("#1|1", t1);
        codex.placeCard(card1, "#2|2");
        codex.updateCorners("#2|2", card1);
        codex.placeCard(card12, "#3|3");
        codex.updateCorners("#3|3", card12);
        codex.placeCard(card2, "#4|4");
        codex.updateCorners("#4|4", card2);
        codex.placeCard(card3, "#5|5");
        codex.updateCorners("#5|5", card3);
        codex.placeCard(card4, "#6|6");
        codex.updateCorners("#6|6", card4);
        codex.placeCard(card5, "#7|7");
        codex.updateCorners("#7|7", card5);
        codex.placeCard(card6, "#8|8");
        codex.updateCorners("#8|8", card6);
        codex.placeCard(card7, "#9|9");
        codex.updateCorners("#9|9", card7);
        codex.placeCard(card8, "#10|10");
        codex.updateCorners("#10|10", card8);
        codex.placeCard(card9, "#11|11");
        codex.updateCorners("#11|11", card9);
        codex.placeCard(card10, "#12|12");
        codex.updateCorners("#12|12", card10);
        codex.placeCard(card11, "#13|13");
        codex.updateCorners("#13|13", card11);
        cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex());
    }
    /**
     * Tests the method for drawing the Codex Naturalis card with thirteen cards in a diagonal pattern (variant 2).
     *
     * @throws IOException            if an I/O error occurs
     * @throws InterruptedException   if the current thread is interrupted while waiting
     */
    @Test
    void drawCodexNaturalis13CardsDiagonal2() throws IOException, InterruptedException {
        // OK
        System.out.println("13 Cards Diagonal B:\n");
        codex.setTerrain(t2);
        codex.placeCard(t1, "#-1|-1");
        codex.updateCorners("#-1|-1", t1);
        codex.placeCard(card1, "#-2|-2");
        codex.updateCorners("#-2|-2", card1);
        codex.placeCard(card12, "#-3|-3");
        codex.updateCorners("#-3|-3", card12);
        codex.placeCard(card2, "#-4|-4");
        codex.updateCorners("#-4|-4", card2);
        codex.placeCard(card3, "#-5|-5");
        codex.updateCorners("#-5|-5", card3);
        codex.placeCard(card4, "#-6|-6");
        codex.updateCorners("#-6|-6", card4);
        codex.placeCard(card5, "#-7|-7");
        codex.updateCorners("#-7|-7", card5);
        codex.placeCard(card6, "#-8|-8");
        codex.updateCorners("#-8|-8", card6);
        codex.placeCard(card7, "#-9|-9");
        codex.updateCorners("#-9|-9", card7);
        codex.placeCard(card8, "#-10|-10");
        codex.updateCorners("#-10|-10", card8);
        codex.placeCard(card9, "#-11|-11");
        codex.updateCorners("#-11|-11", card9);
        codex.placeCard(card10, "#-12|-12");
        codex.updateCorners("#-12|-12", card10);
        codex.placeCard(card11, "#-13|-13");
        codex.updateCorners("#-13|-13", card11);
        cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex());
    }
    /**
     * Tests the method for drawing the Codex Naturalis card with thirteen cards in a diagonal pattern (variant 3).
     *
     * @throws IOException            if an I/O error occurs
     * @throws InterruptedException   if the current thread is interrupted while waiting
     */
    @Test
    void drawCodexNaturalis13CardsDiagonal3() throws IOException, InterruptedException {
        // OK
        System.out.println("13 Cards Diagonal C:\n");
        codex.setTerrain(t2);
        codex.placeCard(t1, "#-1|1");
        codex.updateCorners("#-1|1", t1);
        codex.placeCard(card1, "#-2|2");
        codex.updateCorners("#-2|2", card1);
        codex.placeCard(card12, "#-3|3");
        codex.updateCorners("#-3|3", card12);
        codex.placeCard(card2, "#-4|4");
        codex.updateCorners("#-4|4", card2);
        codex.placeCard(card3, "#-5|5");
        codex.updateCorners("#-5|5", card3);
        codex.placeCard(card4, "#-6|6");
        codex.updateCorners("#-6|6", card4);
        codex.placeCard(card5, "#-7|7");
        codex.updateCorners("#-7|7", card5);
        codex.placeCard(card6, "#-8|8");
        codex.updateCorners("#-8|8", card6);
        codex.placeCard(card7, "#-9|9");
        codex.updateCorners("#-9|9", card7);
        codex.placeCard(card8, "#-10|10");
        codex.updateCorners("#-10|10", card8);
        codex.placeCard(card9, "#-11|11");
        codex.updateCorners("#-11|11", card9);
        codex.placeCard(card10, "#-12|12");
        codex.updateCorners("#-12|12", card10);
        codex.placeCard(card11, "#-13|13");
        codex.updateCorners("#-13|13", card11);
        cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex());
    }
    /**
     * Tests the method for drawing the Codex Naturalis card with thirteen cards in a diagonal pattern (variant 4).
     *
     * @throws IOException            if an I/O error occurs
     * @throws InterruptedException   if the current thread is interrupted while waiting
     */
    @Test
    void drawCodexNaturalis13CardsDiagonal4() throws IOException, InterruptedException {
        // OK
        System.out.println("13 Cards Diagonal D:\n");
        codex.setTerrain(t2);
        codex.placeCard(t1, "#1|-1");
        codex.updateCorners("#1|-1", t1);
        codex.placeCard(card1, "#2|-2");
        codex.updateCorners("#2|-2", card1);
        codex.placeCard(card12, "#3|-3");
        codex.updateCorners("#3|-3", card12);
        codex.placeCard(card2, "#4|-4");
        codex.updateCorners("#4|-4", card2);
        codex.placeCard(card3, "#5|-5");
        codex.updateCorners("#5|-5", card3);
        codex.placeCard(card4, "#6|-6");
        codex.updateCorners("#6|-6", card4);
        codex.placeCard(card5, "#7|-7");
        codex.updateCorners("#7|-7", card5);
        codex.placeCard(card6, "#8|-8");
        codex.updateCorners("#8|-8", card6);
        codex.placeCard(card7, "#9|-9");
        codex.updateCorners("#9|-9", card7);
        codex.placeCard(card8, "#10|-10");
        codex.updateCorners("#10|-10", card8);
        codex.placeCard(card9, "#11|-11");
        codex.updateCorners("#11|-11", card9);
        codex.placeCard(card10, "#12|-12");
        codex.updateCorners("#12|-12", card10);
        codex.placeCard(card11, "#13|-13");
        codex.updateCorners("#13|-13", card11);
        cli.drawCodexNaturalis(game.getPlayers().getFirst().getCodex());
    }
    /**
     * Tests the method for drawing the draw decks.
     *
     * @throws IOException            if an I/O error occurs
     * @throws InterruptedException   if the current thread is interrupted while waiting
     */
    @Test
    void drawDrawDecks() throws IOException, InterruptedException {
        // OK
        ArrayList<GameCard> resourceDeck = board.getResourceDeck();
        board.setFlippedResourceCards(resourceDeck);
        ArrayList<GameCard> flippedesourceDeck = board.getFlippedResourceCards();
        ArrayList<GameCard> goldDeck = board.getGoldDeck();
        board.setFlippedGoldCards(goldDeck);
        ArrayList<GameCard> flippedGoldDeck = board.getFlippedGoldCards();
        CLIApplication.printContent(cli.drawDrawDecks(resourceDeck, flippedesourceDeck, goldDeck, flippedGoldDeck));
    }
    /**
     * Tests the method for drawing the hand and objectives.
     *
     * @throws IOException            if an I/O error occurs
     * @throws InterruptedException   if the current thread is interrupted while waiting
     */
    @Test
    void drawHandAndObjectives() throws IOException, InterruptedException {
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
    /**
     * Tests the method for drawing the statistics board.
     *
     * @throws IOException            if an I/O error occurs
     * @throws InterruptedException   if the current thread is interrupted while waiting
     */
    @Test
    void drawStatisticsBoard() throws IOException, InterruptedException {
        // OK
        ArrayList<ArrayList<GameCard>> playersHands = new ArrayList<>();
        ArrayList<ObjectiveCard> secrets = new ArrayList<>();
        ArrayList<int[]> resources = new ArrayList<>();
        players = new ArrayList<>();
        players.add(user1);
        players.add(user2);
        players.add(user3);
        players.add(user4);
        Lobby lobby = new Lobby(players, 0, 4);
        GameController controller = new GameController(lobby);
        controller.newGame();
        for (int playerIndex = 0; playerIndex < controller.getGame().getLobby().getLobbySize(); playerIndex++) {
            playersHands.add(controller.getGame().getPlayers().get(playerIndex).getHand());
            resources.add(controller.getGame().getPlayers().get(playerIndex).getCodex().getResources());
            secrets.add(controller.getGame().getPlayers().get(playerIndex).getCodex().getSecretObjectiveCards().getFirst());
        }
        CLIApplication.printContent(cli.drawStatisticsBoard(playersHands, resources, controller.getGame().getLobby().getPlayersUsernames(), secrets));
    }
    /**
     * Tests the method for drawing the lobby.
     *
     * @throws IOException            if an I/O error occurs
     * @throws InterruptedException   if the current thread is interrupted while waiting
     */
    @Test
    void drawLobby() throws IOException, InterruptedException {
        // OK
        usernames.add(user1.getUsername());
        usernames.add(user2.getUsername());
        CLIApplication.printContent(cli.drawLobby(4, usernames));
    }
    /**
     * Tests the method for updating the lobby.
     *
     * @throws IOException            if an I/O error occurs
     * @throws InterruptedException   if the current thread is interrupted while waiting
     */
    @Test
    void updateDrawLobby() throws IOException, InterruptedException {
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
    /**
     * Tests the method for drawing the end of the game.
     *
     * @throws IOException            if an I/O error occurs
     * @throws InterruptedException   if the current thread is interrupted while waiting
     */
    @Test
    void drawEnd() throws IOException, InterruptedException {
        // OK
        GameController g = new GameController(game.getLobby());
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
