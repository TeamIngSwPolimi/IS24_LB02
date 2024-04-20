package server.model;

import server.model.utils.card.Card;

import java.util.ArrayList;
import java.util.List;

/*
there will be a CodexNaturalis per User since its basically it's gaming field
 */
public class CodexNaturalis {
    private boolean isEnded;
    private final List<Card> field;
    private final User user;

    public CodexNaturalis(User user) {
        this.field = new ArrayList<>();
        this.isEnded = false;
        this.user = user;
    }

    public List<Card> getField() {
        return field;
    }

    // WIP
/*
 Checks if your round ended
 */
    public boolean checkEnd() {
        if (true) { //Condition to be created and defined
            this.isEnded = false;
            return this.isEnded;
        }
        this.isEnded = true;
        return this.isEnded;
    }

    /*
        Checks if we made more point (via objectives) and in case we did it adds them
     */
    int checkPublicObjectivePoints(int oldTotal) {
        int total = oldTotal;
        // WIP
        return total;
    }

    /*
    Checks if we made more point (via secret objectives) and in case we did it adds them to our secret point total
     */
    int checkSecretObjectivePoints(int oldTotal) {
        int total = oldTotal;
        // WIP
        return total;
    }

    /*
    Searches all available placing positions for a card
     */
    private List<String> searchFreePositions() {
        ArrayList<String> availablePositions = new ArrayList<>();
        // WIP
        return availablePositions;
    }

    public Card searchCardWithPosition(String position) {
        return field.stream()
                .filter(card -> card.getPosition().equals(position))
                .findFirst()
                .orElse(null);
    }

    public void addCardTable(Card card) {
        field.add(card);
    }
}
