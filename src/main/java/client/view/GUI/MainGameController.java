package client.view.GUI;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;

import java.awt.*;
import java.io.File;
import java.io.IOException;

public class MainGameController extends GameViewController{
 /*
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
    public Label firstPlaceScore;
    @FXML
    public Label secondPlaceScore;
    @FXML
    public Label thirdPlaceScore;
    @FXML
    public Label fourthPlaceScore;
    @FXML
    public Label firstPlacePlayerName;
    @FXML
    public Label secondPlacePlayerName;
    @FXML
    public Label thirdPlacePlayerName;
    @FXML
    public Label fourthPlacePlayerName;



    public void saveGame(ActionEvent event) {

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setHeaderText("SAVE GAME");
        alert.setContentText("Are you sure you want to save the game?");

        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) { System.out.println("Game saved."); }
        });
    }

    public void aboutGame(ActionEvent event) {
        try {
            File file = new File("");
            Desktop.getDesktop().open(file);
        } catch (IOException e) {
            showAlert("An error occurred while opening the file.");
        }
    }

    public void endGame(ActionEvent event) {
        if (isPlayerMaster()) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setHeaderText("End Game");
            alert.setContentText("Are you sure you want to end the game?");

            ButtonType yesButtonType = new ButtonType("Yes");
            ButtonType noButtonType = new ButtonType("No");

            alert.getButtonTypes().setAll(yesButtonType, noButtonType);

            alert.showAndWait().ifPresent(response -> {
                if (yesButtonType == response) {
                    Alert saveAlert = new Alert(Alert.AlertType.CONFIRMATION);
                    saveAlert.setHeaderText("Save Game");
                    saveAlert.setContentText("Do you want to save the game before exiting?");

                    ButtonType saveButtonType = new ButtonType("Save");
                    ButtonType exitButtonType = new ButtonType("Exit without saving");

                    saveAlert.getButtonTypes().setAll(saveButtonType, exitButtonType);

                    saveAlert.showAndWait().ifPresent(saveResponse -> {
                        if (saveResponse == saveButtonType) {
                            saveGame(null); // Chiamata al metodo per salvare il gioco
                        }
                        // Codice per terminare il gioco
                        System.out.println("Game ended.");
                    });
                }
            });
        } else {
            showAlert("Only the player master can end the game.");
        }
    }

    public void quitGame(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setHeaderText("Quit Game");
        alert.setContentText("Are you sure you want to quit the game?");

        ButtonType okButtonType = new ButtonType("OK");
        ButtonType cancelButtonType = new ButtonType("Cancel");

        alert.getButtonTypes().setAll(okButtonType, cancelButtonType);

        alert.showAndWait().ifPresent(response -> {
            if (response == okButtonType) {
                System.out.println("Game exited.");
            }
        });
    }

    private boolean isPlayerMaster() {
        return false;
    }


    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }*/
}



