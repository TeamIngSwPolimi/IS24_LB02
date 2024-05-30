package it.polimi.ingsw.server.model;

import com.google.gson.Gson;
import it.polimi.ingsw.server.model.utils.Board;

import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Random;


/**
 * Represents the actual game with its rules and state.
 */
@SuppressWarnings("SpellCheckingInspection")
public class Game implements Serializable {

    private boolean isEnding;
    private Board board;
    private Lobby lobby;

    public Game(Lobby lobby) throws IOException {
        this.isEnding = false;
        this.lobby = lobby;
        this.board = new Board();
    }

    /**
     * Converts a JSON string to a Game object.
     *
     * @param json The JSON string to deserialize.
     * @return The deserialized Game object.
     */
    public static Game deserialize(String json) { // needs GameController save/load testing
        Gson gson = new Gson();
        return gson.fromJson(json, Game.class);
    }

    public CodexNaturalis getPlayerCodex(User player) {
        return this.lobby.getPlayers().stream().filter(p -> p.equals(player)).findFirst().map(User::getCodex).orElseThrow(() -> new RuntimeException("Player field not found for the specified player"));
    }

    public Board getBoard() {
        return this.board;
    }

    public void setBoard(Board board) {
        this.board = board;
    }

    public Lobby getLobby() {
        return this.lobby;
    }

    public void setLobby(Lobby lobby) {
        this.lobby = lobby;
    }

    public ArrayList<User> getPlayers() {
        return this.lobby.getPlayers();
    }

    public boolean isEnding() {
        return this.isEnding;
    }

    public void setIsEnding(boolean isEnding) {
        this.isEnding = isEnding;
    }
}
