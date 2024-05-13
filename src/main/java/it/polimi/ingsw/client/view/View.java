package it.polimi.ingsw.client.view;

import it.polimi.ingsw.server.model.CodexNaturalis;

/**
 * View Interface. Contains the methods that are implemented by the CLI and GUI classes.
 */
public interface View {
    default void drawCodexNaturalis(CodexNaturalis codex) {
    }
}