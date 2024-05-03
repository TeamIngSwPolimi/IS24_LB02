package it.polimi.ingsw.server;

public class ConnectionUtil {
    public String host = "localhost";
    public int port = 8001;

    public void setPortFromCmdLine(int p) {
        port = p;
    }
}
