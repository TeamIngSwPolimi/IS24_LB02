package it.polimi.ingsw.client.view.GUI;

import it.polimi.ingsw.client.view.View;
import it.polimi.ingsw.server.model.CodexNaturalis;
import it.polimi.ingsw.server.model.User;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import it.polimi.ingsw.server.model.utils.card.ObjectiveCard;
import it.polimi.ingsw.server.model.utils.card.TerrainCard;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.StrokeType;
import javafx.stage.Stage;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Optional;
import java.util.Set;

public class MainGameController extends GUIController implements View {

    @FXML
    public ScrollPane gameScreenPane;
    @FXML
    public AnchorPane menuPane;
    @FXML
    public GridPane drawDecksPane;
    @FXML
    public GridPane handPane;
    @FXML
    public Label guideLabel;
    @FXML
    public StackPane stackPane;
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
    @FXML
    public Button confirmButton;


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

    private GameCard cardHandSelected;


    @FXML
    public void initialize() {
        client.setMainGameController(this);

        guideLabel.setVisible(true);

        terrainCard.setOnMouseClicked(this::terrainCardClick);

        confirmButton.setOnMouseClicked(this::confirmButtonClick);
        confirmButton.setVisible(true);

        secretObjectiveCards = new ArrayList<>();
        secretObjectiveCards.add(randomSecretObjectiveCard1);
        secretObjectiveCards.add(randomSecretObjectiveCard2);
        for (int i = 0; i < 2; i++) {
            int finalI = i;
            secretObjectiveCards.get(i).setOnMouseClicked(event -> secretObjectiveCardSelected(secretObjectiveCards.get(finalI), finalI));
        }

        hand = new ArrayList<>();
        hand.add(handCard0);
        hand.add(handCard1);
        hand.add(handCard2);
        // client.getPlayer().getCodex().updateAvailablePositions(); to be placed somewhere after terrain selection
        for (ImageView handCard : hand)
            handCard.setOnMouseClicked(mouseEvent -> {
                String id = handCard.getId();
                cardHandSelected = client.getPlayer().getHand().get(Character.getNumericValue(id.charAt(id.length() - 1)));
                drawAvailablePositions(client.getPlayer().getCodex().getAvailablePositions());
            });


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

        stackPane.getChildren().add(terrainCard);

        gameScreenPane.setContent(stackPane);
        gameScreenPane.layout();
        gameScreenPane.setHvalue(0.5);
        gameScreenPane.setVvalue(0.5);

        /*User user1 = client.getPlayer();
        GameCard card1 = client.getBoard().getGoldDeck().get(1);
        card1.flip();
        GameCard card2 = client.getBoard().getResourceDeck().get(2);
        card2.flip();

        user1.getCodex().placeCard(card1, "#-1|-1");
        user1.getCodex().updateCorners("#-1|-1", card1);
        user1.getCodex().placeCard(card2, "#1|1");
        user1.getCodex().updateCorners("#1|1", card2);

        drawCodexNaturalis(user1.getCodex());
        drawAvailablePositions(user1.getCodex().getAvailablePositions());

        System.out.println(user1.getCodex().getAvailablePositions());*/


    }

    private void secretObjectiveCardSelected(@NotNull ImageView secretObjective, int index) {
        secretObjectiveCard.setImage(secretObjective.getImage());
        objectiveCardSelectedGraphicManagement();
        client.sendMessage("SECRETOBJECTIVESELECTED");
        client.sendMessage(index);
    }

    private void objectiveCardSelectedGraphicManagement() {
        for (ImageView card : secretObjectiveCards)
            card.setVisible(false);
        secretObjectiveCard.setVisible(true);
        terrainCard.setOpacity(1.0);
        randomSecretObjectiveCard1.setVisible(false);
        randomSecretObjectiveCard2.setVisible(false);
        guideLabel.setText("WAITING OTHER PLAYERS...");
        client.sendMessage("READYTOSTARTTURN");
    }

    private void terrainCardClick(MouseEvent event) {
        if (!confirmButton.isDisable()) {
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

        handPane.setVisible(true);

        terrainCard.setOpacity(0.5);
        double cardWidth = 300;
        double cardHeight = 400;
        randomSecretObjectiveCard1.setFitWidth(cardWidth);
        randomSecretObjectiveCard1.setFitHeight(cardHeight);
        randomSecretObjectiveCard1.setTranslateX(-300);
        randomSecretObjectiveCard1.setTranslateY(0);
        randomSecretObjectiveCard2.setFitWidth(cardWidth);
        randomSecretObjectiveCard2.setFitHeight(cardHeight);
        randomSecretObjectiveCard2.setTranslateX(300);
        randomSecretObjectiveCard2.setTranslateY(0);
        stackPane.getChildren().addAll(randomSecretObjectiveCard1, randomSecretObjectiveCard2);

        randomSecretObjectiveCard1.setVisible(true);
        randomSecretObjectiveCard2.setVisible(true);
        guideLabel.setText("CHOOSE YOU SECRET OBJECTIVE");
        client.sendMessage("TERRAINCARDPLACED");
        client.sendMessage(client.getPlayer());
        client.sendMessage(client.getPlayer().getCodex().getTerrain().isFlipped());
    }

    public void addPointsToPlayer() {
        Platform.runLater(() -> {
            ArrayList<User> players = client.getLobby().getPlayers();
            for (int i = 0; i < players.size(); i++) {
                playersGrid.get(i).gameScore.setText("score: " + players.get(i).getScore());
                playersGrid.get(i).mushroomPoints.setText(Integer.toString(players.get(i).getCodex().getMushrooms()));
                playersGrid.get(i).leafPoints.setText(Integer.toString(players.get(i).getCodex().getLeaves()));
                playersGrid.get(i).wolfPoints.setText(Integer.toString(players.get(i).getCodex().getWolves()));
                playersGrid.get(i).butterflyPoints.setText(Integer.toString(players.get(i).getCodex().getButterflies()));
                playersGrid.get(i).goldenJarPoints.setText(Integer.toString(players.get(i).getCodex().getQuills()));
                playersGrid.get(i).goldenPaperPoints.setText(Integer.toString(players.get(i).getCodex().getParchments()));
                playersGrid.get(i).goldenFeatherPoints.setText(Integer.toString(players.get(i).getCodex().getInkwells()));
            }
        });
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

        for (int i = 0; i < client.getLobby().getNumOfPlayers(); i++) {
            namePlayers.get(i).setText(client.getLobby().getPlayers().get(i).getUsername());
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
        for (int i = 0; i < client.getLobby().getNumOfPlayers(); i++)
            for (int j = 0; j < lobbyPlayers.get(i).getHand().size(); j++) {
                Image backCard = new Image(lobbyPlayers.get(i).getHand().get(j).getBackUrl());
                playersGrid.get(i).handCardsBack.get(j).setImage(backCard);
            }
    }

    public void myTurn() {
        Platform.runLater(() -> {
            guideLabel.setText("IT'S YOUR TURN!");
            handPane.setDisable(false);
            drawDecksPane.setDisable(false);
        });
    }

    public void waitYourTurn(String username) {
        Platform.runLater(() -> {
            guideLabel.setText("IT'S " + username.toUpperCase() + "'S TURN");
            handPane.setDisable(true);
            drawDecksPane.setDisable(true);
        });
    }

    @Contract(pure = true)
    private double @NotNull [] calculateLayout(double x, double y, double fitWidth, double fitHeight) {
        double[] layout = new double[2];
        layout[0] = 2500.00 + x * fitWidth * 0.76132930513595166163141993957704;
        layout[1] = 1500.00 + y * fitHeight * 0.57099697885196374622356495468278;
        return layout;
    }

    public void drawCodexNaturalis(@NotNull CodexNaturalis codex) {
        double fitWidth = 150; // 993 px
        double fitHeight = 100; // 662 px
        for (GameCard ignored : codex.getField())
            cardDrawHelper(fitWidth, fitHeight);
    }

    private @NotNull Rectangle createRectangle(double @NotNull [] layout, double fitWidth, double fitHeight, String position) {
        Rectangle rectangle = new Rectangle();
        rectangle.setLayoutX(layout[0]);
        rectangle.setLayoutY(layout[1]);
        rectangle.setWidth(fitWidth); // corner is 237 px
        rectangle.setHeight(fitHeight); // corner is 284 px
        rectangle.setFill(new Color(1, 1, 1, 0.5)); // RGBA: (1, 1, 1, 0.5) -> White with 50% opacity
        rectangle.setStroke(Color.rgb(255, 215, 0, 0.5)); // Setting golden border -> White with 50% opacity
        rectangle.setStrokeWidth(2); // Border thickness
        rectangle.setStrokeType(StrokeType.OUTSIDE); // Border type

        // WIP
        rectangle.setId(position); // Set ID based on position
        rectangle.setOnMouseClicked(event -> drawPlaceCard(rectangle.getId()));    // Add a click event
        // CHECK IF NEEDED SETID

        return rectangle;
    }

    public void drawAvailablePositions(@NotNull Set<String> availablePositions) {
        double fitWidth = 150; // 993 px
        double fitHeight = 100; // 662 px
        for (String position : availablePositions) {
            String[] parts = position.split("\\|");
            int x = Integer.parseInt(parts[0].substring(1));
            int y = Integer.parseInt(parts[1]);
            double[] layout = calculateLayout(x, y, fitWidth, fitHeight);
            Rectangle rectangle = createRectangle(layout, fitWidth, fitHeight, position);
            ((StackPane) gameScreenPane.getContent()).getChildren().add(rectangle); // stackpane ? anchorpane gave errors
        }
    }

    public void drawPlaceCard(String position) {
        double fitWidth = 150; // 993 px
        double fitHeight = 100; // 662 px
        cardDrawHelper(fitWidth, fitHeight); // needs to be changed
        ((StackPane) gameScreenPane.getContent()).getChildren().removeIf(node -> node instanceof Rectangle); // stackpane ? anchorpane gave errors
        client.getPlayer().placeCard(cardHandSelected, position);

        // Call to server to add card on codex
    }

    private void cardDrawHelper(double fitWidth, double fitHeight) {
        imageView = new ImageView(new Image(cardHandSelected.isFlipped() ? cardHandSelected.getBackUrl() : cardHandSelected.getFrontUrl()));
        double[] layout = calculateLayout(cardHandSelected.getX(), cardHandSelected.getY(), fitWidth, fitHeight);
        imageView.setLayoutX(layout[0]);
        imageView.setLayoutY(layout[1]);
        imageView.setFitWidth(fitWidth);
        imageView.setFitHeight(fitHeight);
        imageView.setPreserveRatio(true);
        imageView.setPickOnBounds(true);
        ((StackPane) gameScreenPane.getContent()).getChildren().add(imageView); // stackpane ? anchorpane gave errors
    }

    public void quitGame(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setHeaderText("QUIT");
        alert.setTitle("Quit Game");
        alert.setContentText("Do you want to quit the game?");

        ButtonType buttonTypeQuit = new ButtonType("Quit");
        ButtonType buttonTypeStartScreen = new ButtonType("Return to Start Screen");
        ButtonType buttonTypeCancel = new ButtonType("Cancel");

        alert.getButtonTypes().setAll(buttonTypeQuit, buttonTypeStartScreen, buttonTypeCancel);

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent()) {
            if (result.get() == buttonTypeQuit) {
                closeGame(event);
            } else if (result.get() == buttonTypeStartScreen) {
                returnToStartScreen(event);
            }
        }
    }

    private void closeGame(@NotNull ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    private void returnToStartScreen(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/StartScreen.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

            boolean isFullScreenBefore = stage.isFullScreen();
            Scene newScene = new Scene(root);

            stage.setScene(newScene);
            stage.setMinHeight(710);
            stage.setMinWidth(1100);
            stage.setFullScreen(isFullScreenBefore);
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
