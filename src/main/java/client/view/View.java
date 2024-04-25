package client.view;

import server.model.utils.card.GameCard;

import java.util.ArrayList;

/**
 * View Interface. Contains the methods that are implemented by the CLI and GUI classes.
 */
public interface View {

    public default void sortCardsField(ArrayList<GameCard> field) {
    }


}