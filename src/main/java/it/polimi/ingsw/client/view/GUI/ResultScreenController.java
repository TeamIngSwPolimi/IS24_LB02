package it.polimi.ingsw.client.view.GUI;


import it.polimi.ingsw.server.model.User;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.util.ArrayList;
import java.util.Comparator;


public class ResultScreenController extends GUIController {

    public Label firstPlaceLabel;
    public Label secondPlaceLabel;
    public Label thirdPlaceLabel;
    public Label fourthPlaceLabel;
    public Label firstPlacePlayerNameLabel;
    public Label secondPlacePlayerNameLabel;
    public Label thirdPlacePlayerNameLabel;
    public Label fourthPlacePlayerNameLabel;
    public Label firstPlaceScoreLabel;
    public Label secondPlaceScoreLabel;
    public Label thirdPlaceScoreLabel;
    public Label fourthPlaceScoreLabel;

    public ArrayList<Label> placeLabel;
    public ArrayList<Label> playersName;
    public ArrayList<Label> playersScore;

    @FXML
    public void initialize() {
        placeLabel = new ArrayList<>();
        placeLabel.add(firstPlaceLabel);
        placeLabel.add(secondPlaceLabel);
        placeLabel.add(thirdPlaceLabel);
        placeLabel.add(fourthPlaceLabel);

        playersName = new ArrayList<>();
        playersName.add(firstPlacePlayerNameLabel);
        playersName.add(secondPlacePlayerNameLabel);
        playersName.add(thirdPlacePlayerNameLabel);
        playersName.add(fourthPlacePlayerNameLabel);

        playersScore = new ArrayList<>();
        playersScore.add(firstPlaceScoreLabel);
        playersScore.add(secondPlaceScoreLabel);
        playersScore.add(thirdPlaceScoreLabel);
        playersScore.add(fourthPlaceScoreLabel);

        for(int i=0; i<client.getLobby().getNumOfPlayers(); i++) {
            placeLabel.get(i).setVisible(true);
            playersName.get(i).setVisible(true);
            playersScore.get(i).setVisible(true);
        }

        client.getLobby().getPlayers().sort(Comparator.comparing(User::getScore).reversed());
        for(int i=0; i<client.getLobby().getNumOfPlayers(); i++) {
            User user = client.getLobby().getPlayers().get(i);
            playersName.get(i).setText(user.getUsername());
            playersScore.get(i).setText(Integer.toString(user.getScore()));
        }
    }


}
