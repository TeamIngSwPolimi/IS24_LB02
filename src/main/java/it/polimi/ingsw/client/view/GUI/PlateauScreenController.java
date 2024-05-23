package it.polimi.ingsw.client.view.GUI;


import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import org.jetbrains.annotations.NotNull;


public class PlateauScreenController extends GUIController {

    public ImageView bluePawn;
    public ImageView redPawn;
    public ImageView greenPawn;
    public ImageView yellowPawn;
    public Button closePlateauButton;

    public void closePlateau(@NotNull ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

}
