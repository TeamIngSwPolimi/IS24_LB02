package server.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import server.model.utils.card.GameCard;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {
    private User user;
    private User user1;
    private User user2;
    private Game game;
    private ArrayList<User> player;
    @BeforeEach
    public void setUp() {
        user = new User("TestUser");
        user1 = new User("Soscaso");
        user2 = new User("Sasfoot");
        player = new ArrayList<>();
        player.add(user);
        player.add(user1);
        player.add(user2);
        game=new Game(3,player,user);
    }

    @Test
    void randomPlayers() {
        for(User u:player){
            System.out.println(player.indexOf(u));
        }
        ArrayList<User> randomPlayers = new ArrayList<>();
        randomPlayers= game.randomPlayers();
        for(User u:randomPlayers){
            System.out.println(randomPlayers.indexOf(u));
        }
    }

    @Test
    void getPlayerField() {
        user.getCodex().addCardTable(new GameCard("mr7","src/main/resource/images/cards/resource/mr7.png","src/main/resource/images/cards/resource/mrb", new String[]{"V", "M", "V", "N"},"sm1" ));
        assertEquals(user.getCodex().getField().getFirst().getId(), game.getPlayerField(user).getField().getFirst().getId());
    }

}