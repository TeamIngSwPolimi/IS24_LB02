package it.polimi.ingsw.client.view.GUI;

import it.polimi.ingsw.server.model.User;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.HPos;
import javafx.geometry.VPos;
import javafx.scene.Node;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.util.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;
import java.util.*;


/**
 * Controller class for the plateau score screen.
 * Extends {@link GUIController}, which provides basic functionality for game-related views.
 * This controller handles user interactions and data manipulation specific to the plateau score screen.
 */
public class PlateauScreenController extends GUIController {

    @FXML
    private ImageView bluePawn;
    @FXML
    private ImageView redPawn;
    @FXML
    private ImageView greenPawn;
    @FXML
    private ImageView yellowPawn;
    @FXML
    public AnchorPane plateauPane;
    private  List<ImageView> pawnPlayers;
    public Map<Integer, Pair<Integer, Integer>> scorePositions;
    private static final double X_OFFSET = 2;
    private static final double Y_OFFSET = 2;


    /**
     * Initializes the PlateauScreenController by preparing the player pawns and setting their positions.
     */
    @FXML
    public void initialize() {
        pawnPlayers = List.of(redPawn, greenPawn, yellowPawn, bluePawn);
        pawnsPlayersPreparation();
        movePlayerPawns();
    }


    public PlateauScreenController() {
        scorePositions = initializeScorePositions();
    }


    /**
     * Initializes the positions on the board for each possible score.
     *
     * @return an unmodifiable map of score positions
     */
    private @Unmodifiable Map<Integer, Pair<Integer, Integer>> initializeScorePositions() {
        return Map.ofEntries(Map.entry(1, new Pair<>(9, 3)), Map.entry(2, new Pair<>(9, 5)), Map.entry(3, new Pair<>(8, 6)), Map.entry(4, new Pair<>(8, 4)), Map.entry(5, new Pair<>(8, 2)), Map.entry(6, new Pair<>(8, 0)), Map.entry(7, new Pair<>(7, 0)), Map.entry(8, new Pair<>(7, 2)), Map.entry(9, new Pair<>(7, 4)), Map.entry(10, new Pair<>(7, 6)), Map.entry(11, new Pair<>(6, 6)), Map.entry(12, new Pair<>(6, 4)), Map.entry(13, new Pair<>(6, 2)), Map.entry(14, new Pair<>(6, 0)), Map.entry(15, new Pair<>(5, 0)), Map.entry(16, new Pair<>(5, 2)), Map.entry(17, new Pair<>(5, 4)), Map.entry(18, new Pair<>(5, 6)), Map.entry(19, new Pair<>(4, 6)), Map.entry(20, new Pair<>(3, 3)), Map.entry(21, new Pair<>(4, 0)), Map.entry(22, new Pair<>(2, 0)), Map.entry(23, new Pair<>(1, 0)), Map.entry(24, new Pair<>(0, 1)), Map.entry(25, new Pair<>(0, 3)), Map.entry(26, new Pair<>(0, 5)), Map.entry(27, new Pair<>(1, 6)), Map.entry(28, new Pair<>(2, 6)), Map.entry(29, new Pair<>(1, 3)));
    }


    /**
     * Method that prepares the pawns for the players based on the number of players in the lobby.
     * Makes the necessary player grids visible.
     */
    private void pawnsPlayersPreparation() {
        int numOfPlayers = client.getLobby().getNumOfPlayers();
        for (int i = 0; i < numOfPlayers; i++) {
            pawnPlayers.get(i).setVisible(true);
        }
    }


    /**
     * Method that moves the player pawns to their respective positions on the board based on their scores.
     */
    public void movePlayerPawns() {
        Platform.runLater(() -> {
            List<User> players = client.getLobby().getPlayers();

            // Debug: log the number of players
            System.out.println("Number of players: " + players.size());

            for (int i = 0; i < players.size(); i++) {
                User player = players.get(i);
                int score = player.getScore();

                // Debug: log each player's score
                System.out.println("Player " + i + " score: " + score);

                Pair<Integer, Integer> position = score >= 29
                        ? scorePositions.get(29)
                        : scorePositions.get(score);

                if (position != null) {
                    int rowIndex = position.getKey();
                    int columnIndex = position.getValue();

                    // Debug: log the target position
                    System.out.println("Moving player " + i + " to row " + rowIndex + ", column " + columnIndex);

                    if(pawnPlayers != null && i < pawnPlayers.size()) {
                        ImageView pawn = pawnPlayers.get(i);

                        // Check if the pawn is not null
                        if (pawn != null) {
                            GridPane.setRowIndex(pawn, rowIndex);
                            GridPane.setColumnIndex(pawn, columnIndex);
                            GridPane.setHalignment(pawn, HPos.CENTER);
                            GridPane.setValignment(pawn, VPos.CENTER);
                            pawn.setTranslateX(i * X_OFFSET);
                            pawn.setTranslateY(i * Y_OFFSET);

                            // Debug: confirm the pawn was moved
                            System.out.println("Player " + i + " pawn moved.");
                        } else {
                            System.err.println("Pawn for player " + i + " is null.");
                        }
                    } else {
                        System.err.println("pawnPlayers list is null or index " + i + " out of bounds.");
                    }
                } else {
                    System.err.println("Position for score " + score + " is null.");
                }
            }

            // Force layout update
            plateauPane.requestLayout();
        });
    }


    /**
     * Method that closes the plateau window when the close button is clicked.
     * @param event the action event triggered by clicking the close button
     */
    public void closePlateau(@NotNull ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
}
