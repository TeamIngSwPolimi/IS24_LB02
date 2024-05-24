package it.polimi.ingsw.client.view.GUI;

import it.polimi.ingsw.server.model.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.HPos;
import javafx.geometry.VPos;
import javafx.scene.Node;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.util.Pair;
import org.jetbrains.annotations.NotNull;

import java.util.*;

public class PlateauScreenController extends GUIController {

    @FXML
    private ImageView bluePawn;
    @FXML
    private ImageView redPawn;
    @FXML
    private ImageView greenPawn;
    @FXML
    private ImageView yellowPawn;

    private List<ImageView> pawnPlayers;
    private final Map<Integer, Pair<Integer, Integer>> scorePositions;

    private static final double X_OFFSET = 3;
    private static final double Y_OFFSET = 3;

    public PlateauScreenController() {
        scorePositions = initializeScorePositions();
    }

    @FXML
    public void initialize() {
        pawnPlayers = List.of(redPawn, greenPawn, yellowPawn, bluePawn);
        pawnsPlayersPreparation();
        movePlayerPawns();
    }

    private Map<Integer, Pair<Integer, Integer>> initializeScorePositions() {
        Map<Integer, Pair<Integer, Integer>> positions = new HashMap<>();
        positions.put(1, new Pair<>(9, 3));
        positions.put(2, new Pair<>(9, 5));
        positions.put(3, new Pair<>(8, 6));
        positions.put(4, new Pair<>(8, 4));
        positions.put(5, new Pair<>(8, 2));
        positions.put(6, new Pair<>(8, 0));
        positions.put(7, new Pair<>(7, 0));
        positions.put(8, new Pair<>(7, 2));
        positions.put(9, new Pair<>(7, 4));
        positions.put(10, new Pair<>(7, 6));
        positions.put(11, new Pair<>(6, 6));
        positions.put(12, new Pair<>(6, 4));
        positions.put(13, new Pair<>(6, 2));
        positions.put(14, new Pair<>(6, 0));
        positions.put(15, new Pair<>(5, 0));
        positions.put(16, new Pair<>(5, 2));
        positions.put(17, new Pair<>(5, 4));
        positions.put(18, new Pair<>(5, 6));
        positions.put(19, new Pair<>(4, 6));
        positions.put(20, new Pair<>(3, 3));
        positions.put(21, new Pair<>(4, 0));
        positions.put(22, new Pair<>(2, 0));
        positions.put(23, new Pair<>(1, 0));
        positions.put(24, new Pair<>(1, 1));
        positions.put(25, new Pair<>(0, 3));
        positions.put(26, new Pair<>(5, 5));
        positions.put(27, new Pair<>(1, 6));
        positions.put(28, new Pair<>(2, 6));
        positions.put(29, new Pair<>(1, 3));
        return Collections.unmodifiableMap(positions);
    }

    /**
     * Closes the plateau window when the close button is clicked.
     * @param event the action event triggered by clicking the close button
     */
    public void closePlateau(@NotNull ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    /**
     * Prepares the pawns for the players based on the number of players in the lobby.
     * Makes the necessary player grids visible.
     */
    private void pawnsPlayersPreparation() {
        int numOfPlayers = client.getLobby().getNumOfPlayers();
        for (int i = 0; i < numOfPlayers; i++) {
            pawnPlayers.get(i).setVisible(true);
        }
    }

    /**
     * Moves the player pawns to their respective positions on the board based on their scores.
     */
    private void movePlayerPawns() {
        List<User> players = client.getLobby().getPlayers();

        for (int i = 0; i < players.size(); i++) {
            User player = players.get(i);
            int score = player.getScore();
            Pair<Integer, Integer> position = scorePositions.get(score);

            if (position != null) {
                int rowIndex = position.getKey();
                int columnIndex = position.getValue();
                ImageView pawn = pawnPlayers.get(i);

                GridPane.setRowIndex(pawn, rowIndex);
                GridPane.setColumnIndex(pawn, columnIndex);
                GridPane.setHalignment(pawn, HPos.CENTER);
                GridPane.setValignment(pawn, VPos.CENTER);
                pawn.setTranslateX(i * X_OFFSET);
                pawn.setTranslateY(i * Y_OFFSET);
            }
        }
    }
}
