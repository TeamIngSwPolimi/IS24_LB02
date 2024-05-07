package it.polimi.ingsw.server.model;

import it.polimi.ingsw.server.model.utils.Board;
import it.polimi.ingsw.server.model.utils.card.ObjectiveCard;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import it.polimi.ingsw.server.model.utils.card.GameCard;

import java.awt.event.HierarchyBoundsAdapter;
import java.io.IOException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

@SuppressWarnings("SpellCheckingInspection")
class GameTest {
    private User user;
    private Game game;
    private ObjectiveCard objectiveCard1;
    private ObjectiveCard objectiveCard2;
    private ArrayList<User> player;
    private Board board;

    @BeforeEach
    public void setUp() throws IOException {
        user = new User("TestUser");
        User user1 = new User("Soscaso");
        User user2 = new User("Sas");
        board = new Board();
        objectiveCard1 = board.getObjectiveDeck().get(0);
        objectiveCard2 = board.getObjectiveDeck().get(1);
        player = new ArrayList<>();
        player.add(user);
        player.add(user1);
        player.add(user2);
        Lobby lobby = new Lobby(player, user, 3);
        game = new Game(lobby);
    }

    @Test
    void randomPlayers() {
        for (User u : player)
            System.out.println(u.getUsername());
        System.out.println("----------");
        ArrayList<User> randomPlayers = game.randomPlayers();
        for (User u : randomPlayers)
            System.out.println(u.getUsername());
    }

    @Test
    void getBoard() {
        board.setFirstObjective(objectiveCard1);
        board.setSecondObjective(objectiveCard2);
        assertEquals(objectiveCard1, game.getBoard().getObjectiveCards()[0]);
        assertEquals(objectiveCard2, game.getBoard().getObjectiveCards()[1]);

    }

    @Test
    void setBoard() throws IOException {
        Board board1 = new Board();
        board1.setFirstObjective(objectiveCard2);
        board1.setSecondObjective(objectiveCard1);
        game.setBoard(board1);
        assertEquals(objectiveCard2, game.getBoard().getObjectiveCards()[0]);
        assertEquals(objectiveCard1, game.getBoard().getObjectiveCards()[1]);
    }

    @Test
    void getLobby() {
        assertEquals(3, game.getLobby().getPlayers().size());
    }

    @Test
    void setLobby() {
        player.remove(2);
        Lobby lobby1 = new Lobby(player, user, 2);
        game.setLobby(lobby1);
        assertEquals(lobby1, game.getLobby());
    }

    @Test
    void getPlayerField() {
        user.getCodex().addCardTable(new GameCard("mr7", "src/main/resource/images/cards/resource/mr7.png", "src/main/resource/images/cards/resource/mrb", new String[]{" ", "M", " ", "N"}, "sm1"));
        assertEquals(user.getCodex().getField().getFirst().getId(), game.getPlayerCodex(user).getField().getFirst().getId());
    }

    @Test
    void getPlayers() {
        assertEquals(player, game.getPlayers());
    }

    @Test
    void isEnding() {
        assertFalse(game.isEnding());
    }

    @Test
    void setIsEnding() {
        game.setIsEnding(true);
        assertTrue(game.isEnding());
    }

}