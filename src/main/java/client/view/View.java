package client.view;

import java.awt.*;
import java.util.List;
// import javafx.*;
public class View {
    private List<Button> placeButtons;
    private Button flipButton;
    private Image[] handImages;
    private Label[] scoreLabels;
    private List<Image>[] fieldImages;
    private Image[] decksFieldImages;
    private Image boardImage;
    private Image[] pawnImages;
    private TextField chatBox;

    public List<Button> getPlaceButtons() {
        return placeButtons;
    }

    public void setPlaceButtons(List<Button> placeButtons) {
        this.placeButtons = placeButtons;
    }

    public Button getFlipButton() {
        return flipButton;
    }

    public Image[] getHandImages() {
        return handImages;
    }

    public void setHandImages(Image[] handImages) {
        this.handImages = handImages;
    }

    public Label[] getScoreLabels() {
        return scoreLabels;
    }

    public void setScoreLabels(Label[] scoreLabels) {
        this.scoreLabels = scoreLabels;
    }

    public List<Image>[] getFieldImages() {
        return fieldImages;
    }

    public void setFieldImages(List<Image>[] fieldImages) {
        this.fieldImages = fieldImages;
    }

    public Image[] getDecksFieldImages() {
        return decksFieldImages;
    }

    public void setDecksFieldImages(Image[] decksFieldImages) {
        this.decksFieldImages = decksFieldImages;
    }

    public Image getBoardImage() {
        return boardImage;
    }

    public void setBoardImage(Image boardImage) {
        this.boardImage = boardImage;
    }

    public Image[] getPawnImages() {
        return pawnImages;
    }

    public void setPawnImages(Image[] pawnImages) {
        this.pawnImages = pawnImages;
    }

    public TextField getChatBox() {
        return chatBox;
    }

    public void setChatBox(TextField chatBox) {
        this.chatBox = chatBox;
    }
}