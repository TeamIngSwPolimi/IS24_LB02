package it.polimi.ingsw.server.model;

import com.google.gson.Gson;
import it.polimi.ingsw.server.GameController;
import it.polimi.ingsw.server.model.utils.Board;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import it.polimi.ingsw.server.exceptions.EmptyLobbyException;
import it.polimi.ingsw.server.exceptions.NegativeOrNullSizeLobbyException;
import it.polimi.ingsw.server.exceptions.TooManyPlayerException;
import it.polimi.ingsw.server.exceptions.TooSpaciousLobbyException;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class LobbyTest {

    private Lobby lobby;
    private User master;
    private User player1;
    private User player2;
    private GameController gameController;
    private Board board;

    /**
     * Sets up the test environment before each test method is executed.
     * Initializes users for the lobby and creates a lobby instance.
     */
    @BeforeEach
    public void setUp() throws IOException {
        master = new User("master");
        player1 = new User("testUser1");
        player2 = new User("testUser2");
        lobby = new Lobby();
        board = new Board();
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
        assertEquals(2, lobby.getLobbySize());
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
    /**
     * Test to verify that the lobby is not in a waiting state.
     */
    @Test
    void isWaiting(){
        assertFalse(lobby.isWaiting());
    }
    /**
     * Test to set the lobby to a waiting state and verify the change.
     */
    @Test
    void setWaiting(){
        lobby.setWaiting(true);
        assertTrue(lobby.isWaiting());
    }
    /**
     * Test to verify that the lobby is not in a game state.
     */
    @Test
    void isInGame(){
        assertFalse(lobby.isInGame());
    }
    /**
     * Test to set the lobby to a game state and verify the change.
     */
    @Test
    void setIsInGame(){
        lobby.setIsInGame(true);
        assertTrue(lobby.isInGame());
    }
    /**
     * Test to retrieve all resources from the players in the lobby and verify the correctness of the retrieved resources.
     */
    @Test
    void getAllResources(){
        master.getCodex().setResources(new int[]{1,1,1,1,1,1,1});
        player1.getCodex().setResources(new int[]{2,2,3,3,4,4,69});
        player2.getCodex().setResources(new int[]{6,2,3,3,4,4,9});
        ArrayList<User> users = new ArrayList<>();
        users.add(master);
        users.add(player1);
        users.add(player2);
        lobby.setPlayers(users);
        assertEquals(master.getCodex().getResources(),lobby.getAllResources().getFirst());
        assertEquals(player1.getCodex().getResources(),lobby.getAllResources().get(1));
        assertEquals(player2.getCodex().getResources(),lobby.getAllResources().get(2));
    }
    /**
     * Test to retrieve all hands from the players in the lobby and verify the correctness of the retrieved hands.
     */
    @Test
    void getAllHands(){
        ArrayList<User> users = new ArrayList<>();
        users.add(master);
        users.add(player1);
        users.add(player2);
        lobby.setPlayers(users);
        assertEquals(master.getHand(),lobby.getAllHands().getFirst());
        assertEquals(player1.getHand(),lobby.getAllHands().get(1));
        assertEquals(player2.getHand(),lobby.getAllHands().get(2));
    }
    /**
     * Test to retrieve the back URLs of all secret objective cards from the players in the lobby and verify the correctness of the retrieved URLs.
     */
    @Test
    void getAllSecretsBack() throws IOException {
        ArrayList<User> users = new ArrayList<>();
        users.add(master);
        users.add(player1);
        users.add(player2);
        lobby.setPlayers(users);
        gameController=new GameController(lobby);
        gameController.newGame();
        gameController.getGame().getPlayers().getFirst().selectSecretObjectiveCard(1);
        gameController.getGame().getPlayers().get(1).selectSecretObjectiveCard(1);
        gameController.getGame().getPlayers().get(2).selectSecretObjectiveCard(1);
        assertEquals(master.getCodex().getSecretObjective().getBackUrl(),lobby.getAllSecretsBack().getFirst().getBackUrl());
        assertEquals(player1.getCodex().getSecretObjective().getBackUrl(),lobby.getAllSecretsBack().get(1).getBackUrl());
        assertEquals(player2.getCodex().getSecretObjective().getBackUrl(),lobby.getAllSecretsBack().get(2).getBackUrl());
    }
    /**
     * Test to set the master of the lobby and verify the change.
     */
    @Test
    void setMaster(){
        ArrayList<User> users = new ArrayList<>();
        users.add(master);
        users.add(player1);
        users.add(player2);
        lobby.setPlayers(users);
        lobby.setMaster(2);
        assertEquals(player2, lobby.getMaster());
    }
    /**
     * Test to deserialize a valid JSON string into a Lobby object and verify the correctness of the deserialized object.
     */
    @Test
    void deserializeValidJson() {

        String json = "{"
                + "\"players\":[{\"username\":\"player1\"}, {\"username\":\"player2\"}],"
                + "\"master\":0,"
                + "\"lobbySize\":2,"
                + "\"isPreGameEnded\":0,"
                + "\"isWaiting\":false,"
                + "\"isInGame\":false"
                + "}";
        Gson gson = new Gson();
        Lobby lobby = gson.fromJson(json, Lobby.class);
        assertNotNull(lobby);
        assertEquals(2, lobby.getLobbySize());
        assertEquals(lobby.getPlayers().getFirst(), lobby.getMaster());
        assertFalse(lobby.isWaiting());
        assertFalse(lobby.isInGame());
        assertEquals(2, lobby.getNumOfPlayers());
        assertEquals("player1", lobby.getPlayers().get(0).getUsername());
        assertEquals("player2", lobby.getPlayers().get(1).getUsername());
    }
    /**
     * Test to verify that the pre-game phase has not ended in the lobby.
     */
    @Test
    void isPreGameEnded(){
        ArrayList<User> users = new ArrayList<>();
        users.add(master);
        users.add(player1);
        users.add(player2);
        lobby.setPlayers(users);
        assertFalse(lobby.isPreGameEnded());
    }
    /**
     * Tests the {@code setPlayer} method of the {@code Lobby} class.
     * Verifies that a player can be set at a specific position in the lobby.
     *
     * @throws Exception if an error occurs while setting the player
     */
    @Test
    void setPlayer() throws Exception {
        ArrayList<User> users = new ArrayList<>();
        users.add(master);
        users.add(player1);
        lobby.setLobbySize(2);
        lobby.setPlayers(users);
        lobby.setPlayer(player2,1);
        assertEquals(player2,lobby.getPlayers().get(1));
    }
    /**
     * Tests the {@code resetPreGameEnded} method of the {@code Lobby} class.
     * Verifies that the pre-game ended status is reset.
     */
    @Test
    void resetPreGameEnded(){
        lobby.resetPreGameEnded();
        assertFalse(lobby.isPreGameEnded());
    }
    /**
     * Tests the {@code getRanking} method of the {@code Lobby} class.
     * Verifies that the ranking of players in the lobby is returned correctly.
     *
     * @throws Exception if an error occurs while setting the ranking
     */
    @Test
    void getRanking() throws Exception {
        lobby.setLobbySize(2);
        ArrayList<User> users = new ArrayList<>();
        users.add(master);
        users.add(player1);
        lobby.setPlayers(users);
        lobby.setRanking(users);
        assertEquals(master,lobby.getRanking().getFirst());
        assertEquals(player1,lobby.getRanking().get(1));
    }
    @Test
    void getAllScores() throws Exception {
        lobby.setLobbySize(2);
        ArrayList<User> users = new ArrayList<>();
        users.add(master);
        users.add(player1);
        lobby.setPlayers(users);
        lobby.getPlayers().getFirst().setScore(10);
        lobby.getPlayers().get(1).setScore(6);
        assertEquals(10,lobby.getAllScores().getFirst());
        assertEquals(6,lobby.getAllScores().get(1));
    }
    @Test
    void deserialize() throws IOException {
        // Il JSON di esempio che rappresenta un oggetto Lobby
        String json =  """
        {
            "players": [
                {"username": "player1"},
                {"username": "player2"}
            ],
            "master": 0,
            "lobbySize": 2,
            "isPreGameEnded": 0,
            "isWaiting": false,
            "isInGame": false
        }
        """;
            Lobby lobby = Lobby.deserialize(json);

            // Verifichiamo che il Lobby deserializzato non sia null e i suoi campi siano corretti
            assertNotNull(lobby);
            assertEquals(2, lobby.getPlayers().size());
            assertEquals(0, lobby.getRanking().size());
            assertEquals("player1", lobby.getMaster().getUsername());
            assertEquals(2, lobby.getLobbySize());
            assertFalse(lobby.isPreGameEnded());
            assertFalse(lobby.isWaiting());
            assertFalse(lobby.isInGame());

    }
}
