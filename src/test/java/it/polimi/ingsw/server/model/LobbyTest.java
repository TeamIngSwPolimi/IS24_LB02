package it.polimi.ingsw.server.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import it.polimi.ingsw.server.exceptions.EmptyLobbyException;
import it.polimi.ingsw.server.exceptions.NegativeOrNullSizeLobbyException;
import it.polimi.ingsw.server.exceptions.TooManyPlayerException;
import it.polimi.ingsw.server.exceptions.TooSpaciousLobbyException;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class LobbyTest {

    private Lobby lobby;
    private User master;
    private User player1;
    private User player2;

    @BeforeEach
    public void setUp() {
        master = new User("master");
        player1 = new User("testUser1");
        player2 = new User("testUser2");
        lobby = new Lobby();
    }

    @Test
    public void GetMaster() {
        lobby.setMaster(master);
        assertEquals(master, lobby.getMaster());
    }

    @Test
    public void GetPlayers() throws Exception {
        lobby.setLobbySize(3);
        lobby.addPlayerToLobby(master);
        lobby.addPlayerToLobby(player1);
        lobby.addPlayerToLobby(player2);
        assertEquals(3, lobby.getPlayers().size());
        //test first user is master
        assertEquals(master, lobby.getMaster());
    }

    @Test
    public void GetNumOfPlayers() throws Exception {
        assertEquals(0, lobby.getNumOfPlayers());
        lobby.setLobbySize(2);
        lobby.addPlayerToLobby(master);
        lobby.addPlayerToLobby(player1);
        assertEquals(2, lobby.getNumOfPlayers());
    }

    @Test
    public void GetLobbySize() {
        assertEquals(1, lobby.getLobbySize());
        try {
            lobby.setLobbySize(4);
        } catch (Exception e) {
            fail("Exception not expected: " + e.getMessage());
        }
        assertEquals(4, lobby.getLobbySize());
    }

    @Test
    public void SetLobbySizeWithInvalidSize() {
        assertThrows(NegativeOrNullSizeLobbyException.class, () -> lobby.setLobbySize(-3));
    }

    @Test
    public void testSetLobbySizeWithTooSpaciousSize() {
        assertThrows(TooSpaciousLobbyException.class, () -> lobby.setLobbySize(5));
    }

    @Test
    public void testAddPlayerToLobby() {
        try {
            lobby.setLobbySize(2);
            lobby.addPlayerToLobby(master);
            lobby.addPlayerToLobby(player1);
            assertEquals(2, lobby.getNumOfPlayers());
        } catch (TooSpaciousLobbyException | NegativeOrNullSizeLobbyException | TooManyPlayerException e) {
            fail("Exception not expected: " + e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    public void AddPlayerToLobbyWithTooManyPlayers() {
        try {
            lobby.setLobbySize(1);
            lobby.addPlayerToLobby(master);
            assertThrows(TooManyPlayerException.class, () -> lobby.addPlayerToLobby(player1));
        } catch (TooSpaciousLobbyException | NegativeOrNullSizeLobbyException e) {
            fail("Exception not expected: " + e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    public void RemovePlayerFromLobby() {
        try {
            lobby.setLobbySize(2);
            lobby.addPlayerToLobby(master);
            lobby.removePlayerFromLobby(master);
            assertEquals(0, lobby.getNumOfPlayers());
        } catch (EmptyLobbyException | TooManyPlayerException e) {
            fail("Exception not expected: " + e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    public void RemovePlayerFromEmptyLobby() {
        assertThrows(EmptyLobbyException.class, () -> lobby.removePlayerFromLobby(master));
    }

    @Test
    void setPlayers() {
        ArrayList<User> users = new ArrayList<>();
        users.add(new User("p1"));
        users.add(new User("p2"));
        lobby.setPlayers(users);
        assertEquals(users, lobby.getPlayers());
    }
    @Test
    void removeAllPlayers(){
        ArrayList<User> users = new ArrayList<>();
        users.add(master);
        users.add(player1);
        lobby.setPlayers(users);
        lobby.removeAllPlayers();
        assertEquals(0, lobby.getNumOfPlayers());
    }
    @Test
    void getPlayersUsernames(){
        ArrayList<User> users = new ArrayList<>();
        users.add(master);
        users.add(player1);
        users.add(player2);
        lobby.setPlayers(users);
        assertEquals(users.getFirst().getUsername(), lobby.getPlayersUsernames().getFirst());
        assertEquals(users.get(1).getUsername(), lobby.getPlayersUsernames().get(1));
        assertEquals(users.get(2).getUsername(), lobby.getPlayersUsernames().get(2));
    }
}
