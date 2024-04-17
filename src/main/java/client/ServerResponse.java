package client;

import java.io.Serializable;

public enum ServerResponse implements Serializable {
    CREATEGAMERESPONSE("CREATEGAME", "response to create a new lobby"),
    JOINGAMERESPONSE("JOINGAME", "response to join an existing lobby"),
    PING("PING", "ping the client"),
    ;

    private final String request;
    private final String function;

    ServerResponse(String request, String function) {
        this.request = request;
        this.function = function;
    }

    public String getFunction() {
        return this.function;
    }
}
