package it.polimi.ingsw.client.view.GUI;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import org.jetbrains.annotations.NotNull;
import java.util.List;

public class PlateauScreenController extends GUIController {

    public ImageView bluePawn;
    public ImageView redPawn;
    public ImageView greenPawn;
    public ImageView yellowPawn;
    public Button closePlateauButton;
    private List<ImageView> pawnPlayers;


    @FXML
    public void initialize() {
        pawnPlayers = List.of(bluePawn, redPawn, greenPawn, yellowPawn);
        pawnsPlayersPreparation();
    }

    /**
     * Closes the plateau window when the close button is clicked.
     * @param event the action event triggered by clicking the close button
     */
    @FXML
    public void closePlateau(@NotNull ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    /**
     * Prepares the pawns for the players based on the number of players in the lobby.
     * Makes the necessary player grids visible.
     */
    public void pawnsPlayersPreparation() {
        for (int i = 0; i < client.getLobby().getNumOfPlayers(); i++) {
            pawnPlayers.get(i).setVisible(true);
        }
    }

    /*
    public void addPointsToPlayer() {
        Platform.runLater(() -> {
            ArrayList<User> players = client.getLobby().getPlayers();
            for (int i = 0; i < players.size(); i++) {
                CodexNaturalis codex = players.get(i).getCodex();
                playersGrid.get(i).gameScore.setText("score: " + players.get(i).getScore());
            }
        });
    }    */
}
