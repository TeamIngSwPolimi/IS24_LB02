package it.polimi.ingsw.client.view.GUI;

import it.polimi.ingsw.client.view.View;
import it.polimi.ingsw.server.model.CodexNaturalis;
import it.polimi.ingsw.server.model.Lobby;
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
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.StrokeType;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.*;

public class MainGameController extends GUIController implements View {

    private static final double CARD_FIT_WIDTH = 150; // 993 px
    private static final double CARD_FIT_HEIGHT = 100; // 662 px
    public AnchorPane gameScreenPane;
    public AnchorPane menuPane;
    public Button saveGameButton;
    public Button quitGameButton;
    public ScrollPane gameScrollPane;
    public VBox secretObjectivesVBox;
    public AnchorPane handPane;
    public Label guideLabel;
    public Button confirmButton;
    public Button scorePlateauButton;
    public Button aboutGameButton;
    public GridPane gridPlayerOne;
    public GridPane gridPlayerTwo;
    public GridPane gridPlayerThree;
    public GridPane gridPlayerFour;
    public Label namePlayerOne;
    public Label namePlayerTwo;
    public Label namePlayerThree;
    public Label namePlayerFour;
    public Label playerOneGameScore;
    public Label playerTwoGameScore;
    public Label playerThreeGameScore;
    public Label playerFourGameScore;
    public ImageView terrainCard;
    public ImageView commonObjectiveOne;
    public ImageView commonObjectiveTwo;
    public ImageView handCard0;
    public ImageView handCard1;
    public ImageView handCard2;
    public ImageView secretObjectiveCard;
    public ImageView randomSecretObjectiveCard1;
    public ImageView randomSecretObjectiveCard2;
    public ImageView resourceDeck;
    public ImageView randomResourceCard0;
    public ImageView randomResourceCard1;
    public ImageView goldDeck;
    public ImageView randomGoldCard0;
    public ImageView randomGoldCard1;
    public ImageView handCard0BackPlayerOne;
    public ImageView handCard1BackPlayerOne;
    public ImageView handCard2BackPlayerOne;
    public ImageView secretObjectiveCardBackPlayerOne;
    public ImageView handCard0BackPlayerTwo;
    public ImageView handCard1BackPlayerTwo;
    public ImageView handCard2BackPlayerTwo;
    public ImageView secretObjectiveCardBackPlayerTwo;
    public ImageView handCard0BackPlayerThree;
    public ImageView handCard1BackPlayerThree;
    public ImageView handCard2BackPlayerThree;
    public ImageView secretObjectiveCardBackPlayerThree;
    public ImageView handCard0BackPlayerFour;
    public ImageView handCard1BackPlayerFour;
    public ImageView handCard2BackPlayerFour;
    public ImageView secretObjectiveCardBackPlayerFour;
    public Label playerOneLeafPoints;
    public Label playerOneMushroomPoints;
    public Label playerOneWolfPoints;
    public Label playerOneButterflyPoints;
    public Label playerOneGoldenJarPoints;
    public Label playerOneGoldenPaperPoints;
    public Label playerOneGoldenFeatherPoints;
    public Label playerTwoLeafPoints;
    public Label playerTwoMushroomPoints;
    public Label playerTwoWolfPoints;
    public Label playerTwoButterflyPoints;
    public Label playerTwoGoldenJarPoints;
    public Label playerTwoGoldenPaperPoints;
    public Label playerTwoGoldenFeatherPoints;
    public Label playerThreeLeafPoints;
    public Label playerThreeMushroomPoints;
    public Label playerThreeWolfPoints;
    public Label playerThreeButterflyPoints;
    public Label playerThreeGoldenJarPoints;
    public Label playerThreeGoldenPaperPoints;
    public Label playerThreeGoldenFeatherPoints;
    public Label playerFourLeafPoints;
    public Label playerFourMushroomPoints;
    public Label playerFourWolfPoints;
    public Label playerFourButterflyPoints;
    public Label playerFourGoldenJarPoints;
    public Label playerFourGoldenPaperPoints;
    public Label playerFourGoldenFeatherPoints;
    public GridPane drawDecksPane;
    PlayerGrid playerOneGrid;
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
    private ImageView selectedCard = null;

    @FXML
    public void initialize() {

        if (stage != null) {
            stage.fullScreenProperty().addListener((observable, oldValue, newValue) -> {
                isFullScreen = newValue;
                if (isFullScreen) {
                    setFullScreenButtonText("Exit full Screen");
                } else setFullScreenButtonText("Full screen");
            });
        }

        saveGameButton.setDisable(true);

        client.setMainGameController(this);

        guideLabel.setVisible(true);

        terrainCard.setVisible(true);

        if(!client.getLobby().isPreGameEnded())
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

        goldDeck.setOnMouseClicked(event -> randomCardSelected("GOLDDECKCARDDRAWN", client.getBoard().getGoldDeck().getFirst()));
        resourceDeck.setOnMouseClicked(event -> randomCardSelected("RESOURCEDECKCARDDRAWN", client.getBoard().getResourceDeck().getFirst()));

        hand = new ArrayList<>();
        hand.add(handCard0);
        hand.add(handCard1);
        hand.add(handCard2);

        for (ImageView handCard : hand)
            handCard.setOnMouseClicked(event -> handCardClicked(handCard, event));

        this.playerOneGrid = new PlayerGrid(namePlayerOne, playerOneGameScore, playerOneLeafPoints, playerOneMushroomPoints, playerOneWolfPoints, playerOneButterflyPoints, playerOneGoldenJarPoints, playerOneGoldenPaperPoints, playerOneGoldenFeatherPoints, handCard0BackPlayerOne, handCard1BackPlayerOne, handCard2BackPlayerOne, secretObjectiveCardBackPlayerOne);
        this.playerTwoGrid = new PlayerGrid(namePlayerTwo, playerTwoGameScore, playerTwoLeafPoints, playerTwoMushroomPoints, playerTwoWolfPoints, playerTwoButterflyPoints, playerTwoGoldenJarPoints, playerTwoGoldenPaperPoints, playerTwoGoldenFeatherPoints, handCard0BackPlayerTwo, handCard1BackPlayerTwo, handCard2BackPlayerTwo, secretObjectiveCardBackPlayerTwo);
        this.playerThreeGrid = new PlayerGrid(namePlayerThree, playerThreeGameScore, playerThreeLeafPoints, playerThreeMushroomPoints, playerThreeWolfPoints, playerThreeButterflyPoints, playerThreeGoldenJarPoints, playerThreeGoldenPaperPoints, playerThreeGoldenFeatherPoints, handCard0BackPlayerThree, handCard1BackPlayerThree, handCard2BackPlayerThree, secretObjectiveCardBackPlayerThree);
        this.playerFourGrid = new PlayerGrid(namePlayerFour, playerFourGameScore, playerFourLeafPoints, playerFourMushroomPoints, playerFourWolfPoints, playerFourButterflyPoints, playerFourGoldenJarPoints, playerFourGoldenPaperPoints, playerFourGoldenFeatherPoints, handCard0BackPlayerFour, handCard1BackPlayerFour, handCard2BackPlayerFour, secretObjectiveCardBackPlayerFour);
        playersGrid = new ArrayList<>();
        playersGrid.add(playerOneGrid);
        playersGrid.add(playerTwoGrid);
        playersGrid.add(playerThreeGrid);
        playersGrid.add(playerFourGrid);

        Image terrainCardImage = new Image(client.getPlayer().getCodex().getTerrain().getFrontUrl());
        terrainCard.setImage(terrainCardImage);

        gridPlayersPreparation();

        handPlayerPreparation();

        deckPreparation();

        flippedCardsPreparation();

        setRandomCardsArrayList(flippedResourceCards, "RESOURCECARDDRAWN");
        setRandomCardsArrayList(flippedGoldCards, "GOLDCARDDRAWN");

        commonObjectiveCardsPreparation();

        if(!client.getLobby().isPreGameEnded())
            secretObjectiveCardsPreparation();

        backCardsPreparation();

        addPointsToPlayer();

        if(client.getLobby().isPreGameEnded()) {
            drawCodexNaturalis(client.getPlayer().getCodex());
            handPane.setVisible(true);
            secretObjectiveCard.setVisible(true);
            for(PlayerGrid grid: playersGrid)
                grid.secretObjectiveBack.setVisible(true);
            Image secretObjective = new Image(client.getPlayer().getCodex().getSecretObjective().getFrontUrl());
            secretObjectiveCard.setImage(secretObjective);
            confirmButton.setDisable(true);
            confirmButton.setVisible(false);
            client.sendMessage("TURNREQUEST");
        }


        User user1 = client.getPlayer(); // USE USERNAME "TestUser" to TEST
        if (Objects.equals(client.getPlayer().getUsername(), "TestUser")) {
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
        }
        gameScrollPane.setVvalue(0.5); // Terrain center
        gameScrollPane.setHvalue(0.5);

    }

    public void handCardClicked(@NotNull ImageView card, @NotNull MouseEvent event) {
        MouseButton button = event.getButton();
        String id = card.getId();
        int index = Character.getNumericValue(id.charAt(id.length() - 1));
        if (index < client.getPlayer().getHand().size()) {
            cardHandSelected = client.getPlayer().getHand().get(index);
            gameScreenPane.getChildren().removeIf(node -> node instanceof Rectangle);
            if (button == MouseButton.PRIMARY) {
                if (cardHandSelected.isPlaceable()) drawAvailablePositions(client.getPlayer().getCodex().getAvailablePositions());
            } else if (button == MouseButton.SECONDARY) {
                if (selectedCard == null && !cardHandSelected.isPlaceable() || (selectedCard!=null && (!cardHandSelected.isPlaceable() && !cardHandSelected.isFlipped() || cardHandSelected.getType() == 'r') && selectedCard.getStyleClass().toString().contains("selected")))
                    drawAvailablePositions(client.getPlayer().getCodex().getAvailablePositions());
                client.sendMessage("HANDCARDFLIPPED");
                client.sendMessage(cardHandSelected);
                client.sendMessage(index);
            }
            if (selectedCard != null && selectedCard != card) selectedCard.getStyleClass().remove("selected");
            if (selectedCard != card) {
                selectedCard = card;
                selectedCard.getStyleClass().add("selected");
            }
        }
    }



    public void setRandomCardsArrayList(@NotNull ArrayList<ImageView> arrayList, String request) {
        for (int i = 0; i < 2; i++) {
            int finalI = i;
            arrayList.get(i).setOnMouseClicked(event -> {
                ArrayList<GameCard> gameCard;
                if (Objects.equals(request, "GOLDCARDDRAWN"))
                    gameCard = client.getBoard().getFlippedGoldCards();
                else
                    gameCard = client.getBoard().getFlippedResourceCards();
                randomCardSelected(request, gameCard.get(finalI));
            });
        }
    }

    private void randomCardSelected(String request, GameCard card) {
        client.sendMessage(request);
        client.sendMessage(card);
        drawDecksPane.setDisable(true);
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

    public void addPointsToPlayer() {
        Platform.runLater(() -> {
            ArrayList<User> players = client.getLobby().getPlayers();
            for (int i = 0; i < players.size(); i++) {
                CodexNaturalis codex = players.get(i).getCodex();
                playersGrid.get(i).gameScore.setText("score: " + players.get(i).getScore());
                playersGrid.get(i).mushroomPoints.setText(Integer.toString(codex.getMushrooms()));
                playersGrid.get(i).leafPoints.setText(Integer.toString(codex.getLeaves()));
                playersGrid.get(i).wolfPoints.setText(Integer.toString(codex.getWolves()));
                playersGrid.get(i).butterflyPoints.setText(Integer.toString(codex.getButterflies()));
                playersGrid.get(i).goldenJarPoints.setText(Integer.toString(codex.getInkwells()));
                playersGrid.get(i).goldenPaperPoints.setText(Integer.toString(codex.getParchments()));
                playersGrid.get(i).goldenFeatherPoints.setText(Integer.toString(codex.getQuills()));
            }
        });
    }

    private void terrainCardClick(MouseEvent event) {
        if (!confirmButton.isDisable()) {
            MouseButton button = event.getButton();
            TerrainCard terrainPlayerCard = client.getPlayer().getCodex().getTerrain();
            String urlBackTerrainCard = terrainPlayerCard.getBackUrl();
            String urlFrontTerrainCard = terrainPlayerCard.getFrontUrl();
            if (button == MouseButton.SECONDARY) {
                String terrainCardUrl = terrainCard.getImage().getUrl();
                Image terrainGameCard;
                if (terrainCardUrl.substring(terrainCardUrl.indexOf("/images/")).equals(urlFrontTerrainCard))
                    terrainGameCard = new Image(urlBackTerrainCard);
                else
                    terrainGameCard = new Image(urlFrontTerrainCard);
                terrainCard.setImage(terrainGameCard);
                terrainPlayerCard.flip();
            }
        }
    }

    private void confirmButtonClick(MouseEvent event) {
        if (!Objects.equals(guideLabel.getText(), "GAME ENDED")) {
            confirmButton.setVisible(false);
            confirmButton.setDisable(true);
            handPane.setVisible(true);
            terrainCard.setOpacity(0.5);
            double cardWidth = CARD_FIT_WIDTH * 2;
            double cardHeight = CARD_FIT_HEIGHT * 2;
            setCardProperties(randomSecretObjectiveCard1, cardWidth, cardHeight, 2095);
            setCardProperties(randomSecretObjectiveCard2, cardWidth, cardHeight, 2605);
            gameScreenPane.getChildren().addAll(randomSecretObjectiveCard1, randomSecretObjectiveCard2);
            guideLabel.setText("CHOOSE YOUR SECRET OBJECTIVE");
            client.sendMessage("TERRAINCARDPLACED");
            client.sendMessage(client.getPlayer());
            client.sendMessage(client.getPlayer().getCodex().getTerrain().isFlipped());
        } else
            changeScene("/fxml/ResultScreen.fxml", stage);
    }

    private void setCardProperties(@NotNull ImageView card, double width, double height, double layoutX) {
        card.setFitWidth(width);
        card.setFitHeight(height);
        card.setLayoutX(layoutX);
        card.setLayoutY(1395);
        card.setVisible(true);
    }


    public void showBackSecretObjectives() {
        for (int i = 0; i < client.getLobby().getPlayers().size(); i++) {
            playersGrid.get(i).secretObjectiveBack.setVisible(true);
            Image backSecretObjective = new Image(client.getLobby().getPlayers().get(i).getCodex().getSecretObjective().getBackUrl());
            playersGrid.get(i).secretObjectiveBack.setImage(backSecretObjective);
        }
    }

    public void flippedCardsPreparation() {
        flippedResourceCards = new ArrayList<>();
        flippedResourceCards.add(randomResourceCard0);
        flippedResourceCards.add(randomResourceCard1);
        ArrayList<GameCard> flippedGameResourceCards = client.getBoard().getFlippedResourceCards();
        addImagesToImageViewArraylist(flippedResourceCards, flippedGameResourceCards);
        flippedGoldCards = new ArrayList<>();
        flippedGoldCards.add(randomGoldCard0);
        flippedGoldCards.add(randomGoldCard1);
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
        for (int i = 0; i < client.getPlayer().getHand().size(); i++) {
            GameCard handCard = client.getPlayer().getHand().get(i);
            Image card = new Image(handCard.isFlipped() ? handCard.getBackUrl() : handCard.getFrontUrl());
            hand.get(i).setVisible(true);
            hand.get(i).setImage(card);
        }
        for (int i = client.getPlayer().getHand().size(); i < hand.size(); i++)
            hand.get(i).setVisible(false);
    }

    public void gridPlayersPreparation() {
        gridPlayers = new ArrayList<>(Arrays.asList(gridPlayerOne, gridPlayerTwo, gridPlayerThree, gridPlayerFour));
        namePlayers = new ArrayList<>(Arrays.asList(namePlayerOne, namePlayerTwo, namePlayerThree, namePlayerFour));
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

    public void backCardsPreparation() {
        ArrayList<User> lobbyPlayers = client.getLobby().getPlayers();
        for (int i = 0; i < client.getLobby().getNumOfPlayers(); i++) {
            for (int j = 0; j < lobbyPlayers.get(i).getHand().size(); j++) {
                Image backCard = new Image(lobbyPlayers.get(i).getHand().get(j).getBackUrl());
                playersGrid.get(i).handCardsBack.get(j).setImage(backCard);
            }
        }
    }

    public void myTurn(boolean isEnding) {
        Platform.runLater(() -> {
            if (isEnding)
                guideLabel.setText("IT'S YOUR TURN! (LAST TURN)");
            else
                guideLabel.setText("IT'S YOUR TURN!");
            if(client.getPlayer().getHand().size()>=3) {
                drawDecksPane.setDisable(true);
                handPane.setDisable(false);
            } else {
                drawDecksPane.setDisable(false);
                handPane.setDisable(true);
                client.sendMessage("CARDALREADYPLACED");
            }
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
    private double @NotNull [] calculateLayout(int x, int y) {
        return new double[]{
                2425.00 + x * CARD_FIT_WIDTH * 0.76132930513595166163141993957704,
                1450.00 - y * CARD_FIT_HEIGHT * 0.57099697885196374622356495468278
        };
    }


    public void drawCodexNaturalis(@NotNull CodexNaturalis codex) {
        for (GameCard gameCard : codex.getField()) {
            imageView = new ImageView(new Image(gameCard.isFlipped() ? gameCard.getBackUrl() : gameCard.getFrontUrl()));
            drawCardHelper(calculateLayout(gameCard.getX(), gameCard.getY()));
        }
    }

    public void drawAvailablePositions(@NotNull Set<String> availablePositions) {
        for (String position : availablePositions) {
            Rectangle rectangle = createRectangle(position);
            gameScreenPane.getChildren().add(rectangle);
        }
    }

    private @NotNull Rectangle createRectangle(@NotNull String position) {
        double[] layout = calculateLayout(Integer.parseInt(position.split("\\|")[0].substring(1)), Integer.parseInt(position.split("\\|")[1]));
        Rectangle rectangle = new Rectangle(layout[0], layout[1], CARD_FIT_WIDTH, CARD_FIT_HEIGHT);
        rectangle.setFill(new Color(1, 1, 1, 0.5));
        rectangle.setStroke(Color.rgb(255, 215, 0, 0.5));
        rectangle.setStrokeWidth(2);
        rectangle.setStrokeType(StrokeType.OUTSIDE);
        rectangle.setOnMouseClicked(event -> drawPlaceCard(position));
        return rectangle;
    }

    public void drawPlaceCard(@NotNull String position) {
        if (selectedCard != null) {
            selectedCard.getStyleClass().remove("selected");
            selectedCard = null;
        }
        double[] layout = calculateLayout(Integer.parseInt(position.split("\\|")[0].substring(1)), Integer.parseInt(position.split("\\|")[1]));
        imageView = new ImageView(new Image(cardHandSelected.isFlipped() ? cardHandSelected.getBackUrl() : cardHandSelected.getFrontUrl()));
        drawCardHelper(layout);
        gameScreenPane.getChildren().removeIf(node -> node instanceof Rectangle);
        client.sendMessage("CARDPLACED");
        client.sendMessage(cardHandSelected);
        client.sendMessage(position);
    }

    private void drawCardHelper(double @NotNull [] layout) {
        imageView.setLayoutX(layout[0]);
        imageView.setLayoutY(layout[1]);
        imageView.setFitWidth(CARD_FIT_WIDTH);
        imageView.setFitHeight(CARD_FIT_HEIGHT);
        imageView.setPreserveRatio(true);
        imageView.setPickOnBounds(true);
        gameScreenPane.getChildren().add(imageView);
    }


    public void quitGame(ActionEvent event) throws IOException {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setHeaderText("QUIT");
        alert.setTitle("Quit Game");
        alert.setContentText("Do you want to quit the game?");
        ButtonType buttonTypeQuit = new ButtonType("Quit and close Game");
        ButtonType buttonTypeStartScreen = new ButtonType("Quit and go to Start screen");
        ButtonType buttonTypeResultScreen = new ButtonType("Quit and go to Result screen");
        ButtonType buttonTypeCancel = new ButtonType("Cancel");
        alert.getButtonTypes().setAll(buttonTypeQuit, buttonTypeStartScreen, buttonTypeResultScreen, buttonTypeCancel);
        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent())
            if (result.get() == buttonTypeQuit)
                closeWindow(event);
            else if (result.get() == buttonTypeStartScreen)
                returnToStartScreen(event);
            else if (result.get() == buttonTypeResultScreen)
                goToResutScreen(event);
    }

    private void goToResutScreen(@NotNull ActionEvent event) throws IOException {
        client.sendMessage("STOPGAME");
    }

    public void aboutGame() {
        try {
            URL resource = getClass().getResource("/rulebooks/CodexRulebookEN.pdf");
            if (resource != null) {
                File file = new File(resource.toURI());
                if (file.exists())
                    Desktop.getDesktop().open(file);
                else
                    throw new IOException("File not found");
            } else
                throw new IOException("Resource not found");
        } catch (IOException | URISyntaxException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText("Error");
            alert.setContentText("An error occurred while opening the file: " + e.getMessage());
            alert.showAndWait();
        }
    }

    private void returnToStartScreen(@NotNull ActionEvent event) throws IOException {
        client.sendMessage("QUIT");
        client.sendMessage(client.getPlayer());
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        boolean isFullScreenBefore = stage.isFullScreen();
        Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/fxml/StartScreen.fxml")));
        stage.setScene(new Scene(root));
        stage.setMinHeight(710);
        stage.setMinWidth(1100);
        stage.setFullScreen(isFullScreenBefore);
        stage.show();
    }


    public void saveGame(@NotNull ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setHeaderText("SAVE");
        alert.setTitle("Save Game");
        alert.setContentText("Are you sure you want to save the game?");
        ButtonType buttonTypeYes = new ButtonType("Yes");
        ButtonType buttonTypeCancel = new ButtonType("Cancel");
        alert.getButtonTypes().setAll(buttonTypeYes, buttonTypeCancel);
        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent())
            if (result.get() == buttonTypeYes) {
                client.sendMessage("SAVEGAME");
                showAlert("Game saved successfully !");
            }
    }


    public void showPlateauScreen(@NotNull ActionEvent event) throws IOException {

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/PlateauScoreScreen.fxml"));
        Parent root = loader.load();

        Stage stage = new Stage();

        Scene newScene = new Scene(root);
        newScene.getStylesheets().add("/css/PlateauScreen.css");
        stage.setScene(newScene);

        stage.setMinHeight(850);
        stage.setMinWidth(400);
        stage.setMaxHeight(850);
        stage.setMaxWidth(400);

        stage.show();
    }

}
