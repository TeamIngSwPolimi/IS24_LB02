package it.polimi.ingsw.client.view.GUI;

import it.polimi.ingsw.client.view.View;
import it.polimi.ingsw.server.model.CodexNaturalis;
import it.polimi.ingsw.server.model.User;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import it.polimi.ingsw.server.model.utils.card.ObjectiveCard;
import it.polimi.ingsw.server.model.utils.card.TerrainCard;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class MainGameController extends GUIController implements View {

    @FXML
    public ScrollPane gamescreenPane;
    @FXML
    public AnchorPane menuPane;
    @FXML
    public VBox secretObjectivesVBox;
    @FXML
    public AnchorPane handPane;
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
    @FXML
    public ImageView terrainCard;
    @FXML
    public ImageView commonObjectiveOne;
    @FXML
    public ImageView commonObjectiveTwo;
    @FXML
    public ImageView handCard0;
    @FXML
    public ImageView handCard1;
    @FXML
    public ImageView handCard2;
    @FXML
    public ImageView secretObjectiveCard;
    @FXML
    public ImageView randomSecretObjectiveCard1;
    @FXML
    public ImageView randomSecretObjectiveCard2;
    @FXML
    public ImageView resourceDeck;
    @FXML
    public ImageView randomResourceCard1;
    @FXML
    public ImageView randomResourceCard2;
    @FXML
    public ImageView goldDeck;
    @FXML
    public ImageView randomGoldCard1;
    @FXML
    public ImageView randomGoldCard2;

    @FXML
    public ImageView handCard0BackPlayerMaster;
    @FXML
    public ImageView handCard1BackPlayerMaster;
    @FXML
    public ImageView handCard2BackPlayerMaster;

    @FXML
    public ImageView handCard0BackPlayerTwo;
    @FXML
    public ImageView handCard1BackPlayerTwo;
    @FXML
    public ImageView handCard2BackPlayerTwo;

    @FXML
    public ImageView handCard0BackPlayerThree;
    @FXML
    public ImageView handCard1BackPlayerThree;
    @FXML
    public ImageView handCard2BackPlayerThree;

    @FXML
    public ImageView handCard0BackPlayerFour;
    @FXML
    public ImageView handCard1BackPlayerFour;
    @FXML
    public ImageView handCard2BackPlayerFour;

    @FXML
    public Label playerMasterLeafPoints;
    @FXML
    public Label playerMasterMushroomPoints;
    @FXML
    public Label playerMasterWolfPoints;
    @FXML
    public Label playerMasterButterflyPoints;
    @FXML
    public Label playerMasterGoldenJarPoints;
    @FXML
    public Label playerMasterGoldenPaperPoints;
    @FXML
    public Label playerMasterGoldenFeatherPoints;

    @FXML
    public Label playerTwoLeafPoints;
    @FXML
    public Label playerTwoMushroomPoints;
    @FXML
    public Label playerTwoWolfPoints;
    @FXML
    public Label playerTwoButterflyPoints;
    @FXML
    public Label playerTwoGoldenJarPoints;
    @FXML
    public Label playerTwoGoldenPaperPoints;
    @FXML
    public Label playerTwoGoldenFeatherPoints;

    @FXML
    public Label playerThreeLeafPoints;
    @FXML
    public Label playerThreeMushroomPoints;
    @FXML
    public Label playerThreeWolfPoints;
    @FXML
    public Label playerThreeButterflyPoints;
    @FXML
    public Label playerThreeGoldenJarPoints;
    @FXML
    public Label playerThreeGoldenPaperPoints;
    @FXML
    public Label playerThreeGoldenFeatherPoints;

    @FXML
    public Label playerFourLeafPoints;
    @FXML
    public Label playerFourMushroomPoints;
    @FXML
    public Label playerFourWolfPoints;
    @FXML
    public Label playerFourButterflyPoints;
    @FXML
    public Label playerFourGoldenJarPoints;
    @FXML
    public Label playerFourGoldenPaperPoints;
    @FXML
    public Label playerFourGoldenFeatherPoints;


    PlayerGrid playerMasterGrid;
    PlayerGrid playerTwoGrid;
    PlayerGrid playerThreeGrid;
    PlayerGrid playerFourGrid;

    ArrayList<PlayerGrid> playersGrid;

    private ArrayList<GridPane> gridPlayers;
    private ArrayList<Label> namePlayers;
    private ArrayList<ImageView> hand;
    private ArrayList<ImageView> flippedResourceCards;
    private ArrayList<ImageView> flippedGoldCards;
    private ArrayList<ImageView> commonObjectives;
    private ArrayList<ImageView> secretObjectiveCards;

    private Button confirmButton;

    @FXML
    public void initialize() {
        guideLabel.setVisible(true);

        terrainCard.setOnMouseClicked(this::terrainCardClick);

        this.confirmButton = new Button();
        this.confirmButton.setText("Confirm");
        this.confirmButton.setLayoutX(785);
        menuPane.getChildren().add(this.confirmButton);

        confirmButton.setOnMouseClicked(this::confirmButtonClick);

        this.playerMasterGrid = new PlayerGrid(namePlayerMaster, playerMasterGameScore, playerMasterLeafPoints, playerMasterMushroomPoints, playerMasterWolfPoints, playerMasterButterflyPoints, playerMasterGoldenJarPoints, playerMasterGoldenPaperPoints, playerMasterGoldenFeatherPoints, handCard0BackPlayerMaster, handCard1BackPlayerMaster, handCard2BackPlayerMaster);
        this.playerTwoGrid = new PlayerGrid(namePlayerTwo, playerTwoGameScore, playerTwoLeafPoints, playerTwoMushroomPoints, playerTwoWolfPoints, playerTwoButterflyPoints, playerTwoGoldenJarPoints, playerTwoGoldenPaperPoints, playerTwoGoldenFeatherPoints, handCard0BackPlayerTwo, handCard1BackPlayerTwo, handCard2BackPlayerTwo);
        this.playerThreeGrid = new PlayerGrid(namePlayerThree, playerThreeGameScore, playerThreeLeafPoints, playerThreeMushroomPoints, playerThreeWolfPoints, playerThreeButterflyPoints, playerThreeGoldenJarPoints, playerThreeGoldenPaperPoints, playerThreeGoldenFeatherPoints, handCard0BackPlayerThree, handCard1BackPlayerThree, handCard2BackPlayerThree);
        this.playerFourGrid = new PlayerGrid(namePlayerFour, playerFourGameScore, playerFourLeafPoints, playerFourMushroomPoints, playerFourWolfPoints, playerFourButterflyPoints, playerFourGoldenJarPoints, playerFourGoldenPaperPoints, playerFourGoldenFeatherPoints, handCard0BackPlayerFour, handCard1BackPlayerFour, handCard2BackPlayerFour);

        playersGrid = new ArrayList<>();
        playersGrid.add(playerMasterGrid);
        playersGrid.add(playerTwoGrid);
        playersGrid.add(playerThreeGrid);
        playersGrid.add(playerFourGrid);

        Image terrainCardImage = new Image(client.getPlayer().getCodex().getTerrain().getFrontUrl());
        terrainCard.setImage(terrainCardImage);

        gridPlayersPreparation();

        handPlayerPreparation();

        deckPreparation();

        flippedCardsPreparation();

        commonObjectiveCardsPreparation();

        secretObjectiveCardsPreparation();

        backCardsPreparation();

    }

    private void terrainCardClick(MouseEvent event) {
        if(!confirmButton.isDisable()) {
            MouseButton button = event.getButton();
            TerrainCard terrainPlayerCard = client.getPlayer().getCodex().getTerrain();
            String urlBackTerrainCard = terrainPlayerCard.getBackUrl();
            String urlFrontTerrainCard = terrainPlayerCard.getFrontUrl();
            if (button == MouseButton.SECONDARY) {
                String terrainCardUrl = terrainCard.getImage().getUrl();
                if (terrainCardUrl.substring(terrainCardUrl.indexOf("/images/")).equals(urlFrontTerrainCard)) {
                    Image terrainGameCard = new Image(urlBackTerrainCard);
                    terrainCard.setImage(terrainGameCard);
                } else {
                    Image terrainGameCard = new Image(urlFrontTerrainCard);
                    terrainCard.setImage(terrainGameCard);
                }
                terrainPlayerCard.flip();
            }
        }
    }

    private void confirmButtonClick(MouseEvent event) {
        confirmButton.setVisible(false);
        confirmButton.setDisable(true);
        secretObjectivesVBox.setVisible(true);
        guideLabel.setText("CHOOSE YOU SECRET OBJECTIVE");
        //client.sendMessage("UPDATELOBBYONCLIENTHANDLER");
        //client.sendMessage(terrainCard);
    }


    public void flippedCardsPreparation() {
        flippedResourceCards = new ArrayList<>();
        flippedResourceCards.add(randomResourceCard1);
        flippedResourceCards.add(randomResourceCard2);
        ArrayList<GameCard> flippedGameResourceCards = client.getBoard().getFlippedResourceCards();
        addImagesToImageViewArraylist(flippedResourceCards, flippedGameResourceCards);

        flippedGoldCards = new ArrayList<>();
        flippedGoldCards.add(randomGoldCard1);
        flippedGoldCards.add(randomGoldCard2);
        ArrayList<GameCard> flippedGameGoldCards = client.getBoard().getFlippedGoldCards();
        addImagesToImageViewArraylist(flippedGoldCards, flippedGameGoldCards);
    }

    public void deckPreparation() {
        Image backResourceDeck = new Image(client.getBoard().getResourceDeck().getFirst().getBackUrl());
        resourceDeck.setImage(backResourceDeck);
        Image backGoldDeck = new Image(client.getBoard().getGoldDeck().getFirst().getBackUrl());
        goldDeck.setImage(backGoldDeck);
    }

    public void handPlayerPreparation() {
        hand = new ArrayList<>();
        hand.add(handCard0);
        hand.add(handCard1);
        hand.add(handCard2);

        for (int i = 0; i < hand.size(); i++) {
            Image card = new Image(client.getPlayer().getHand().get(i).getFrontUrl());
            hand.get(i).setImage(card);
        }
    }

    public void gridPlayersPreparation() {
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

        for (int i = 0; i < lobby.getNumOfPlayers(); i++) {
            namePlayers.get(i).setText(lobby.getPlayers().get(i).getUsername());
            gridPlayers.get(i).setVisible(true);
        }
    }

    public void commonObjectiveCardsPreparation() {
        commonObjectives = new ArrayList<>();
        commonObjectives.add(commonObjectiveOne);
        commonObjectives.add(commonObjectiveTwo);
        ObjectiveCard[] flippedGameObjectiveCards = client.getBoard().getObjectives();
        for (int i = 0; i < flippedGameObjectiveCards.length; i++) {
            Image goldCard = new Image(flippedGameObjectiveCards[i].getFrontUrl());
            commonObjectives.get(i).setImage(goldCard);
        }
    }

    public void secretObjectiveCardsPreparation() {
        secretObjectiveCards = new ArrayList<>();
        secretObjectiveCards.add(randomSecretObjectiveCard1);
        secretObjectiveCards.add(randomSecretObjectiveCard2);
        ArrayList<ObjectiveCard> secretGameObjectiveCards = client.getPlayer().getCodex().getSecretObjectiveCards();
        for (int i = 0; i < secretGameObjectiveCards.size(); i++) {
            Image secretObjectiveCard = new Image(secretGameObjectiveCards.get(i).getFrontUrl());
            secretObjectiveCards.get(i).setImage(secretObjectiveCard);
        }
    }

    public void addImagesToImageViewArraylist(ArrayList<ImageView> arrayListImageView, @NotNull ArrayList<GameCard> arrayListCards) {
        for (int i = 0; i < arrayListCards.size(); i++) {
            Image goldCard = new Image(arrayListCards.get(i).getFrontUrl());
            arrayListImageView.get(i).setImage(goldCard);
        }
    }

    private void backCardsPreparation() {
        ArrayList<User> lobbyPlayers = client.getLobby().getPlayers();
        for (int i = 0; i < client.getLobby().getLobbySize(); i++) {
            for (int j = 0; j < lobbyPlayers.get(i).getHand().size(); j++) {
                Image backCard = new Image(lobbyPlayers.get(i).getHand().get(j).getBackUrl());
                playersGrid.get(i).handCardsBack.get(j).setImage(backCard);
            }
        }
    }

    public void drawCodexNaturalis(@NotNull CodexNaturalis codex) {
        int codexSize = codex.getField().size();
        if (codexSize == 1) return;
        double width = terrainCard.getFitWidth();
        double height = terrainCard.getFitHeight();
        double x0 = terrainCard.getLayoutX();
        double y0 = terrainCard.getLayoutY();

        for (int cardIndex = 1; cardIndex < codexSize; cardIndex++) {
            GameCard gameCard = codex.getField().get(cardIndex);
            ImageView imageView = new ImageView();

            double imageX = gameCard.getX() * width;
            double imageY = gameCard.getY() * height;

            if (gameCard.getX() > 0)
                imageView.setLayoutX(x0 + imageX + width);
            else
                imageView.setLayoutX(x0 - imageX - width);
            if (gameCard.getY() > 0)
                imageView.setLayoutY(y0 + imageY + height);
            else
                imageView.setLayoutY(y0 - imageY - height);


            imageView.setImage(new Image(gameCard.getFrontUrl()));
            imageView.setFitHeight(135.0);
            imageView.setFitWidth(155.0);
            imageView.setPickOnBounds(true);
            imageView.setPreserveRatio(true);
            ((AnchorPane) gamescreenPane.getContent()).getChildren().add(imageView);
        }
    }
}
