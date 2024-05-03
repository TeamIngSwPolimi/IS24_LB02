package it.polimi.ingsw.server.model;

import it.polimi.ingsw.server.model.Game;
import it.polimi.ingsw.server.model.Lobby;
import it.polimi.ingsw.server.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import it.polimi.ingsw.server.model.utils.card.GameCard;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

@SuppressWarnings("SpellCheckingInspection")
class GameTest {
    private User user;
    private Game game;
    private ArrayList<User> player;

    @BeforeEach
    public void setUp() {
        user = new User("TestUser");
        User user1 = new User("Soscaso");
        User user2 = new User("Sas");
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
    void getPlayerField() {
        user.getCodex().addCardTable(new GameCard("mr7", "src/main/resource/images/cards/resource/mr7.png", "src/main/resource/images/cards/resource/mrb", new String[]{"V", "M", "V", "N"}, "sm1"));
        assertEquals(user.getCodex().getField().getFirst().getId(), game.getPlayerCodex(user).getField().getFirst().getId());
    }

}