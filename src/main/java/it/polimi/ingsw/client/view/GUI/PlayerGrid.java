package it.polimi.ingsw.client.view.GUI;

import javafx.scene.control.Label;
import javafx.scene.image.ImageView;

import java.util.ArrayList;

public class PlayerGrid {
    public Label username;
    public Label gameScore;
    public Label leafPoints;
    public Label mushroomPoints;
    public Label wolfPoints;
    public Label butterflyPoints;
    public Label goldenJarPoints;
    public Label goldenPaperPoints;
    public Label goldenFeatherPoints;

    public ImageView secretObjectiveBack;

    public ArrayList<ImageView> handCardsBack;


    public PlayerGrid(Label username, Label gameScore, Label leafPoints, Label mushroomPoints, Label wolfPoints, Label butterflyPoints, Label goldenJarPoints, Label goldenPaperPoints, Label goldenFeatherPoints, ImageView handCard0Back, ImageView handCard1Back, ImageView handCard2Back, ImageView secretObjectiveBack) {
        this.username = username;
        this.gameScore = gameScore;
        this.leafPoints = leafPoints;
        this.mushroomPoints = mushroomPoints;
        this.wolfPoints = wolfPoints;
        this.butterflyPoints = butterflyPoints;
        this.goldenJarPoints = goldenJarPoints;
        this.goldenPaperPoints = goldenPaperPoints;
        this.goldenFeatherPoints = goldenFeatherPoints;

        this.secretObjectiveBack = secretObjectiveBack;

        this.handCardsBack = new ArrayList<>();
        this.handCardsBack.add(handCard0Back);
        this.handCardsBack.add(handCard1Back);
        this.handCardsBack.add(handCard2Back);
    }
}
