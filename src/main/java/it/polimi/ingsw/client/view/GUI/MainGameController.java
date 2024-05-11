package it.polimi.ingsw.client.view.GUI;

import it.polimi.ingsw.server.model.User;
import it.polimi.ingsw.server.model.utils.Board;
import it.polimi.ingsw.server.model.utils.card.Card;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import it.polimi.ingsw.server.model.utils.card.ObjectiveCard;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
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

    private ArrayList<GridPane> gridPlayers;
    private ArrayList<Label> namePlayers;
    private ArrayList<ImageView> hand;
    private ArrayList<ImageView> flippedResourceCards;
    private ArrayList<ImageView> flippedGoldCards;
    private ArrayList<ImageView> commonObjectives;

    @FXML
    public void initialize() {
        guideLabel.setVisible(true);

        gridPlayersPreparation();

        handPlayerPreparation();
        ;

        deckPreparation();

        flippedCardsPreparation();

        commonObjectivesPreparation();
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
            Image card = new Image(player.getHand().get(i).getFrontUrl());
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

    public void commonObjectivesPreparation() {
        commonObjectives = new ArrayList<>();
        commonObjectives.add(commonObjectiveOne);
        commonObjectives.add(commonObjectiveTwo);
        ObjectiveCard[] flippedGameObjectiveCards = client.getBoard().getObjectives();
        for (int i = 0; i < flippedGameObjectiveCards.length; i++) {
            System.out.println(flippedGameObjectiveCards[i].getFrontUrl());
            Image goldCard = new Image(flippedGameObjectiveCards[i].getFrontUrl());
            commonObjectives.get(i).setImage(goldCard);
        }
    }

    public void addImagesToImageViewArraylist(ArrayList<ImageView> arrayListImageView, ArrayList<GameCard> arrayListCards) {
        ArrayList<GameCard> flippedCards = client.getBoard().getFlippedResourceCards();
        for (int i = 0; i < arrayListCards.size(); i++) {
            Image goldCard = new Image(arrayListCards.get(i).getFrontUrl());
            arrayListImageView.get(i).setImage(goldCard);
        }
    }

}
