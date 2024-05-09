package it.polimi.ingsw.client.view.GUI;


import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;


public class ResultScreenController extends GUIController{

    @FXML
    public Button closeGameButton;
    @FXML
    public Label firstPlaceLabel;
    @FXML
    public Label secondPlaceLabel;
    @FXML
    public Label thirdPlaceLabel;
    @FXML
    public Label fourthPlaceLabel;
    @FXML
    public Label firstPlacePlayerNameLabel;
    @FXML
    public Label secondPlacePlayerName;
    @FXML
    public Label thirdPlacePlayerName;
    @FXML
    public Label fourthPlacePlayerName;
    @FXML
    public Label firstPlaceScoreLabel;
    @FXML
    public Label secondPlaceScoreLabel;
    @FXML
    public Label thirdPlaceScoreLabel;
    @FXML
    public Label fourthPlaceScoreLabel;




    @FXML
    public void closeResultWindow() {
        stage.close();
    }

}
