package server;

import java.io.Serializable;

public enum ClientRequests implements Serializable {
    CREATEGAME("CREATEGAME", "create a new lobby"),
    JOINGAME("JOINGAME", "join an existing lobby"),
    ENDGAME("ENDGAME", "stop the match"),
    CHAT("CHAT", "send message to all players"),
    PRIVATECHAT("PRIVATECHAT", "send message to a specific player"),
    RESTART("RESTART", "restart the game"),
    PONG("PONG", "pong the server"),
    ;

    private final String request;
    private final String function;

    ClientRequests(String request, String function) {
        this.request = request;
        this.function = function;
    }

    public String getFunction() {
        return this.function;
    }
}
