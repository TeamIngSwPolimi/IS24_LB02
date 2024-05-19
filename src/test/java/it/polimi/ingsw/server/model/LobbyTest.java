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

    /**
     * Sets up the test environment before each test method is executed.
     * Initializes users for the lobby and creates a lobby instance.
     */
    @BeforeEach
    public void setUp() {
        master = new User("master");
        player1 = new User("testUser1");
        player2 = new User("testUser2");
        lobby = new Lobby();
    }

    /**
     * Tests the {@code getMaster} method.
     * It verifies that the master user of the lobby is correctly retrieved.
     */
    @Test
    public void GetMaster() throws TooManyPlayerException {
        lobby.addPlayerToLobby(master);
        assertEquals(lobby.getPlayers().getFirst(), lobby.getMaster());
    }

    /**
     * Tests the {@code getPlayers} method.
     * It ensures that the list of players in the lobby is correctly retrieved.
     *
     * @throws Exception if an error occurs
     */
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

    /**
     * Tests the {@code getNumOfPlayers} method.
     * It checks if the number of players in the lobby is correctly retrieved.
     *
     * @throws Exception if an error occurs
     */
    @Test
    public void GetNumOfPlayers() throws Exception {
        assertEquals(0, lobby.getNumOfPlayers());
        lobby.setLobbySize(2);
        lobby.addPlayerToLobby(master);
        lobby.addPlayerToLobby(player1);
        assertEquals(2, lobby.getNumOfPlayers());
    }

    /**
     * Tests the {@code getLobbySize} method.
     * It ensures that the size of the lobby is correctly retrieved.
     */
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

    /**
     * Tests the {@code setLobbySize} method with an invalid size.
     * It verifies that setting the lobby size with a negative or null value throws an exception.
     */
    @Test
    public void SetLobbySizeWithInvalidSize() {
        assertThrows(NegativeOrNullSizeLobbyException.class, () -> lobby.setLobbySize(-3));
    }

    /**
     * Tests the {@code setLobbySize} method with a lobby size that is too spacious.
     * It ensures that setting the lobby size beyond the maximum allowed throws an exception.
     */
    @Test
    public void testSetLobbySizeWithTooSpaciousSize() {
        assertThrows(TooSpaciousLobbyException.class, () -> lobby.setLobbySize(5));
    }

    /**
     * Tests the {@code addPlayerToLobby} method.
     * It verifies that a player can be successfully added to the lobby.
     */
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

    /**
     * Tests the {@code addPlayerToLobby} method with too many players.
     * It checks that attempting to add a player to a full lobby throws an exception.
     */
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

    /**
     * Tests the {@code removePlayerFromLobby} method.
     * It verifies that a player can be successfully removed from the lobby.
     */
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

    /**
     * Tests the {@code removePlayerFromLobby} method with an empty lobby.
     * It checks that attempting to remove a player from an empty lobby throws an exception.
     */
    @Test
    public void RemovePlayerFromEmptyLobby() {
        assertThrows(EmptyLobbyException.class, () -> lobby.removePlayerFromLobby(master));
    }

    /**
     * Tests the {@code setPlayers} method.
     * It ensures that the list of players in the lobby can be correctly set.
     */
    @Test
    void setPlayers() {
        ArrayList<User> users = new ArrayList<>();
        users.add(new User("p1"));
        users.add(new User("p2"));
        lobby.setPlayers(users);
        assertEquals(users, lobby.getPlayers());
    }

    /**
     * Tests the {@code removeAllPlayers} method.
     * It verifies that all players are successfully removed from the lobby.
     */
    @Test
    void removeAllPlayers() {
        ArrayList<User> users = new ArrayList<>();
        users.add(master);
        users.add(player1);
        lobby.setPlayers(users);
        lobby.removeAllPlayers();
        assertEquals(0, lobby.getNumOfPlayers());
    }

    /**
     * Tests the {@code getPlayersUsernames} method.
     * It checks if the usernames of all players in the lobby are correctly retrieved.
     */
    @Test
    void getPlayersUsernames() {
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
