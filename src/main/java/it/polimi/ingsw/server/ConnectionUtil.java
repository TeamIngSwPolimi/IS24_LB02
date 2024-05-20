package it.polimi.ingsw.server;

public class ConnectionUtil {
    public String host = "localhost";
    public int port = 8001;

    public void setPort(int p) {
        port = p;
    }

    public void setHost(String host) {
        this.host = host;
    }
}
