package server.model;

import server.exceptions.EmptyLobbyException;
import server.exceptions.NegativeOrNullSizeLobbyException;
import server.exceptions.TooManyPlayerException;
import server.exceptions.TooSpaciousLobbyException;
import server.model.User;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Lobby implements Serializable {
    private List<User> players = new ArrayList<>();
    private User master;
    private int lobbySize;

    /**
     * return the lobby master
     */
    public User getMaster() {
        return this.master;
    }



    /**
     * return the players list of the lobby
     */
    public List<User> getPlayers() {
        return this.players;
    }

    /**
     * return the number of players that have joined the lobby
     */
    public int getNumOfPlayers() {
        return players.size();
    }

    /**
     * return the lobby size limit set by the master
     */
    public int getLobbySize() {
        return this.lobbySize;
    }

    /**
     * set the lobby size
     * @param lobbySize is the lobby size set by the master
     * @throws TooSpaciousLobbyException
     * @throws NegativeOrNullSizeLobbyException
     */
    public void setLobbySize(int lobbySize) throws TooSpaciousLobbyException, NegativeOrNullSizeLobbyException {
        if(lobbySize <= 4) {
            if(lobbySize > 0) {
                this.lobbySize = lobbySize;
            } else {
                throw new NegativeOrNullSizeLobbyException("invalid lobby size: " + lobbySize + " players");
            }
        } else {
            throw new TooSpaciousLobbyException("too spacious lobby: " + lobbySize + " players");
        }
    }
    /**
     * set the lobby master
     */
    public void setMaster(User master) {
        this.master = master;
    }

    /**
     * add player to the lobby
     * @param player is the username of the player
     * @throws TooManyPlayerException
     */
    public void addPlayerToLobby(User player) throws TooManyPlayerException {
        if(players.size() < this.lobbySize) {
            if(players.isEmpty()) {
                this.master = player;
            }
            players.add(player);
        } else {
            throw new TooManyPlayerException("too many players");
        }
    }

    /**
     * remove player from lobby
     * @param player is the username of the player
     * @throws EmptyLobbyException
     */
    public void removePlayerFromLobby(User player) throws EmptyLobbyException {
        if(!players.isEmpty()) {
            players.remove(player);
        } else {
            throw new EmptyLobbyException("empty lobby");
        }
    }
}
