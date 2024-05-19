package it.polimi.ingsw.client;

public interface Client {
    abstract void pongServer();
    abstract void close();
}
