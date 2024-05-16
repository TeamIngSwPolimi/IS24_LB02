package it.polimi.ingsw.client.view.GUI;


import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import org.jetbrains.annotations.NotNull;


public class ResultScreenController extends GUIController{

    @FXML
    public Button closeGameButton;
    public Label firstPlaceLabel;
    public Label secondPlaceLabel;
    public Label thirdPlaceLabel;
    public Label fourthPlaceLabel;
    public Label firstPlacePlayerNameLabel;
    public Label secondPlacePlayerName;
    public Label thirdPlacePlayerName;
    public Label fourthPlacePlayerName;
    public Label firstPlaceScoreLabel;
    public Label secondPlaceScoreLabel;
    public Label thirdPlaceScoreLabel;
    public Label fourthPlaceScoreLabel;


    @FXML
    public void closeResultWindow(@NotNull ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

}
