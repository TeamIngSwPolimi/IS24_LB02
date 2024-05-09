package it.polimi.ingsw.client.view.GUI;

import it.polimi.ingsw.server.model.User;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

import java.util.ArrayList;

public class MainGameController extends GUIController {

    @FXML
    public Label guideLabel;
    @FXML
    public GridPane gridPlayerMaster;
    @FXML
    public GridPane gridPlayerTwo;
    @FXML
    public GridPane gridPlayerThree;
    @FXML
    public GridPane gridPlayerFour;
    @FXML
    public Label namePlayerMaster;
    @FXML
    public Label namePlayerTwo;
    @FXML
    public Label namePlayerThree;
    @FXML
    public Label namePlayerFour;
    @FXML
    public Label playerMasterGameScore;
    @FXML
    public Label playerTwoGameScore;
    @FXML
    public Label playerThreeGameScore;
    @FXML
    public Label playerFourGameScore;

    private ArrayList<GridPane> gridPlayers;
    private ArrayList<Label> namePlayers;

    @FXML
    public void initialize() {
        guideLabel.setVisible(true);

        gridPlayers = new ArrayList<>();
        gridPlayers.add(gridPlayerMaster);
        gridPlayers.add(gridPlayerTwo);
        gridPlayers.add(gridPlayerThree);
        gridPlayers.add(gridPlayerFour);

        namePlayers = new ArrayList<>();
        namePlayers.add(namePlayerMaster);
        namePlayers.add(namePlayerTwo);
        namePlayers.add(namePlayerThree);
        namePlayers.add(namePlayerFour);

        for(int i=0; i<lobby.getNumOfPlayers(); i++) {
            namePlayers.get(i).setText(lobby.getPlayers().get(i).getUsername());
            gridPlayers.get(i).setVisible(true);
        }
    }

}
