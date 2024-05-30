package it.polimi.ingsw.client.view.GUI;

import it.polimi.ingsw.server.model.User;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;

import java.util.ArrayList;
import java.util.Arrays;


/**
 * Controller class for the result screen.
 * Extends {@link GUIController}, which provides basic functionality for game-related views.
 * This controller handles user interactions and data manipulation specific to the result screen.
 */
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
    public Button closeGameButton;


    /**
     * Initializes the result screen by setting the visibility and text of labels
     * based on the player rankings and scores.
     */
    @FXML
    public void initialize() {
        ArrayList<User> playersRanking = client.getLobby().getRanking();
        client.setResultScreenController(this);
        ArrayList<Label> placeLabel = new ArrayList<>(Arrays.asList(firstPlaceLabel, secondPlaceLabel, thirdPlaceLabel, fourthPlaceLabel));
        ArrayList<Label> playersName = new ArrayList<>(Arrays.asList(firstPlacePlayerNameLabel, secondPlacePlayerNameLabel, thirdPlacePlayerNameLabel, fourthPlacePlayerNameLabel));
        ArrayList<Label> playersScore = new ArrayList<>(Arrays.asList(firstPlaceScoreLabel, secondPlaceScoreLabel, thirdPlaceScoreLabel, fourthPlaceScoreLabel));

        for (int i = 0; i < playersRanking.size(); i++) {
            placeLabel.get(i).setVisible(true);
            playersName.get(i).setVisible(true);
            playersScore.get(i).setVisible(true);
            User user = playersRanking.get(i);
            playersName.get(i).setText(user.getUsername());
            playersScore.get(i).setText(Integer.toString(user.getScore()));
        }
        closeGameButton.setOnMouseClicked(this::closeGame);
    }


    /**
     * Method that handles the closing of the game.
     * Sends a message to the server to either reset the lobby or
     * check if the lobby is empty, and then changes the scene to the start screen.
     *
     * @param event the mouse event that triggered this method
     */
    private void closeGame(MouseEvent event) {
        if (!client.getPlayer().getGameClosed())
            client.sendMessages("RESETLOBBY");
        else
            client.sendMessages("ASKIFEMPTYLOBBY");
        GUIController.changeScene("/fxml/StartScreen.fxml", GUIController.stage, "/css/MainGameScreen.css");
    }
}
