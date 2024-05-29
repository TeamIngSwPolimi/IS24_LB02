package it.polimi.ingsw.client.view.GUI;

import it.polimi.ingsw.server.model.CodexNaturalis;
import it.polimi.ingsw.server.model.User;
import it.polimi.ingsw.server.model.utils.card.GameCard;
import it.polimi.ingsw.server.model.utils.card.ObjectiveCard;
import it.polimi.ingsw.server.model.utils.card.TerrainCard;
import javafx.application.HostServices;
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
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.StrokeType;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.net.URL;
import java.util.*;


/**
 * Controller class for the main game screen.
 * Extends {@link GUIController}, which provides basic functionality for game-related views.
 * This controller handles user interactions and data manipulation specific to the main game screen.
 */
public class MainGameController extends GUIController {

    private static final double CARD_FIT_WIDTH = 150; // 993 px
    private static final double CARD_FIT_HEIGHT = 100; // 662 px
    public AnchorPane gameScreenPane;
    public AnchorPane menuPane;
    public AnchorPane handPane;
    public GridPane drawDecksPane;
    public GridPane gridPlayerOne;
    public GridPane gridPlayerTwo;
    public GridPane gridPlayerThree;
    public GridPane gridPlayerFour;
    public ScrollPane gameScrollPane;
    public Button saveGameButton;
    public Button quitGameButton;
    public Button confirmButton;
    public Button aboutGameButton;
    public VBox secretObjectivesVBox;
    public Label guideLabel;
    public Label namePlayerOne;
    public Label namePlayerTwo;
    public Label namePlayerThree;
    public Label namePlayerFour;
    public Label playerOneGameScore;
    public Label playerTwoGameScore;
    public Label playerThreeGameScore;
    public Label playerFourGameScore;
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
    public ImageView spyEyePlayerOne;
    public ImageView spyEyePlayerTwo;
    public ImageView spyEyePlayerThree;
    public ImageView spyEyePlayerFour;
    PlayerGrid playerOneGrid;
    PlayerGrid playerTwoGrid;
    PlayerGrid playerThreeGrid;
    PlayerGrid playerFourGrid;
    ArrayList<PlayerGrid> playersGrid;
    private ImageView selectedCard = null;
    private List<ImageView> spyEyes;
    private ArrayList<ImageView> hand;
    private ArrayList<ImageView> flippedResourceCards;
    private ArrayList<ImageView> flippedGoldCards;
    private ArrayList<ImageView> secretObjectiveCards;
    private ArrayList<ImageView> handCards;
    private GameCard cardHandSelected;
    private Stage plateauStage;



    /**
     * Initializes the game interface upon loading.
     * - Disables the save game button initially.
     * - Prepares player grids and card decks for the game.
     * - Sets up spy eyes for each player.
     * - Adjusts the size of hand cards when toggling fullscreen.
     */
    @FXML
    public void initialize() {

        saveGameButton.setDisable(true);
        client.setMainGameController(this);
        guideLabel.setVisible(true);
        terrainCard.setVisible(true);

        if (!client.getLobby().isPreGameEnded() && client.getLobby().isInGame()) {
            terrainCard.setOnMouseClicked(this::terrainCardClick);
            Image terrainCardImage = new Image(client.getPlayer().getCodex().getTerrain().getFrontUrl());
            terrainCard.setImage(terrainCardImage);
            commonObjectiveOne.setVisible(false);
            commonObjectiveTwo.setVisible(false);
        }
        confirmButton.setOnMouseClicked(this::confirmButtonClick);
        confirmButton.setVisible(true);

        secretObjectiveCards = new ArrayList<>(Arrays.asList(randomSecretObjectiveCard1, randomSecretObjectiveCard2));

        for (int i = 0; i < 2; i++) {
            int finalI = i;
            secretObjectiveCards.get(i).setOnMouseClicked(event -> secretObjectiveCardSelected(secretObjectiveCards.get(finalI), finalI));
        }

        goldDeck.setOnMouseClicked(event -> randomCardSelected("GOLDDECKCARDDRAWN", client.getBoard().getGoldDeck().getFirst()));
        resourceDeck.setOnMouseClicked(event -> randomCardSelected("RESOURCEDECKCARDDRAWN", client.getBoard().getResourceDeck().getFirst()));
        hand = new ArrayList<>(List.of(handCard0, handCard1, handCard2));
        handCards = new ArrayList<>(List.of(handCard0, handCard1, handCard2, commonObjectiveOne, commonObjectiveTwo, secretObjectiveCard));

        for (ImageView handCard : hand)
            handCard.setOnMouseClicked(event -> handCardClicked(handCard, event));

        this.playerOneGrid = new PlayerGrid(playerOneGameScore, playerOneLeafPoints, playerOneMushroomPoints, playerOneWolfPoints, playerOneButterflyPoints, playerOneGoldenJarPoints, playerOneGoldenPaperPoints, playerOneGoldenFeatherPoints, handCard0BackPlayerOne, handCard1BackPlayerOne, handCard2BackPlayerOne, secretObjectiveCardBackPlayerOne);
        this.playerTwoGrid = new PlayerGrid(playerTwoGameScore, playerTwoLeafPoints, playerTwoMushroomPoints, playerTwoWolfPoints, playerTwoButterflyPoints, playerTwoGoldenJarPoints, playerTwoGoldenPaperPoints, playerTwoGoldenFeatherPoints, handCard0BackPlayerTwo, handCard1BackPlayerTwo, handCard2BackPlayerTwo, secretObjectiveCardBackPlayerTwo);
        this.playerThreeGrid = new PlayerGrid(playerThreeGameScore, playerThreeLeafPoints, playerThreeMushroomPoints, playerThreeWolfPoints, playerThreeButterflyPoints, playerThreeGoldenJarPoints, playerThreeGoldenPaperPoints, playerThreeGoldenFeatherPoints, handCard0BackPlayerThree, handCard1BackPlayerThree, handCard2BackPlayerThree, secretObjectiveCardBackPlayerThree);
        this.playerFourGrid = new PlayerGrid(playerFourGameScore, playerFourLeafPoints, playerFourMushroomPoints, playerFourWolfPoints, playerFourButterflyPoints, playerFourGoldenJarPoints, playerFourGoldenPaperPoints, playerFourGoldenFeatherPoints, handCard0BackPlayerFour, handCard1BackPlayerFour, handCard2BackPlayerFour, secretObjectiveCardBackPlayerFour);
        playersGrid = new ArrayList<>(Arrays.asList(playerOneGrid, playerTwoGrid, playerThreeGrid, playerFourGrid));

        gridPlayersPreparation();
        handPlayerPreparation();
        deckPreparation();
        flippedCardsPreparation();

        setRandomCardsArrayList(flippedResourceCards, "RESOURCECARDDRAWN");
        setRandomCardsArrayList(flippedGoldCards, "GOLDCARDDRAWN");
        commonObjectiveCardsPreparation();

        if (!client.getLobby().isPreGameEnded())
            secretObjectiveCardsPreparation();

        backCardsPreparation();
        addPointsToPlayer();

        if (client.getLobby().isPreGameEnded()) {
            drawCodexNaturalis(client.getPlayer().getCodex());
            handPane.setVisible(true);
            secretObjectiveCard.setVisible(true);
            showBackSecretObjectives();
            Image secretObjective = new Image(client.getPlayer().getCodex().getSecretObjective().getFrontUrl());
            secretObjectiveCard.setImage(secretObjective);
            confirmButton.setDisable(true);
            confirmButton.setVisible(false);
            client.sendMessages("TURNREQUEST");
        }

        gameScrollPane.setVvalue(0.5);
        gameScrollPane.setHvalue(0.5);

        spyEyes = new ArrayList<>(Arrays.asList(spyEyePlayerOne, spyEyePlayerTwo, spyEyePlayerThree, spyEyePlayerFour));

        for (int i = 0; i < client.getLobby().getNumOfPlayers(); i++)
            setUpSpyEye(spyEyes.get(i), client.getLobby().getPlayers().get(i).getUsername());

        for (int i = 0; i < client.getLobby().getNumOfPlayers(); i++)
            if (Objects.equals(client.getLobby().getPlayers().get(i).getUsername(), client.getPlayer().getUsername())) {
                spyEyes.get(i).setDisable(true);
                spyEyes.get(i).setOpacity(0.3);
            }

        if (stage != null) {
            stage.fullScreenProperty().addListener((obs, wasFullScreen, isNowFullScreen) -> {
                if (isNowFullScreen)
                    scaleHandCards(handCards, 1.5); // Increase size by 50%
                else
                    scaleHandCards(handCards, 1.0); // Reset to original size

            });
        }
    }


    /**
     * Scales the six main cards in the game screen: hand cards and objective cards.
     *
     * @param cards The cards to scale.
     * @param scale The scale factor to apply.
     */
    private void scaleHandCards(@NotNull List<ImageView> cards, double scale) {
        for (ImageView card : cards) {
            card.setScaleX(scale);
            card.setScaleY(scale);
        }
    }

    /**
     * Handles the event when a hand card is chosen to place.
     * Depending on the mouse button clicked, it either shows available positions or flips the card.
     *
     * @param card  The clicked image view representing the hand card.
     * @param event The mouse event associated with the click.
     */
    public void handCardClicked(@NotNull ImageView card, @NotNull MouseEvent event) {
        MouseButton button = event.getButton();
        String id = card.getId();
        int index = Character.getNumericValue(id.charAt(id.length() - 1));
        if (index < client.getPlayer().getHand().size()) {
            cardHandSelected = client.getPlayer().getHand().get(index);
            gameScreenPane.getChildren().removeIf(node -> node instanceof Rectangle);
            if (button == MouseButton.PRIMARY) {
                if (cardHandSelected.isPlaceable())
                    drawAvailablePositions(client.getPlayer().getCodex().getAvailablePositions());
            } else if (button == MouseButton.SECONDARY) {

                client.sendMessages("HANDCARDFLIPPED", cardHandSelected, index);
                if (!cardHandSelected.isPlaceable() || (cardHandSelected.isPlaceable() && !cardHandSelected.isFlipped()) || cardHandSelected.getType() == 'r')
                    drawAvailablePositions(client.getPlayer().getCodex().getAvailablePositions());
            }
            if (selectedCard != null && selectedCard != card) selectedCard.getStyleClass().remove("selected");
            if (selectedCard != card) {
                selectedCard = card;
                selectedCard.getStyleClass().add("selected");
            }
        }
    }


    /**
     * Sets up random cards from the deck.
     *
     * @param arrayList The list of image views representing the random cards.
     * @param request   The request type for the cards (e.g., "GOLDCARDDRAWN").
     */
    public void setRandomCardsArrayList(@NotNull ArrayList<ImageView> arrayList, String request) {
        for (int i = 0; i < 2; i++) {
            int finalI = i;
            arrayList.get(i).setOnMouseClicked(event -> {
                ArrayList<GameCard> gameCard;
                if (Objects.equals(request, "GOLDCARDDRAWN")) {
                    gameCard = client.getBoard().getFlippedGoldCards();
                    if (client.getBoard().getGoldDeck().isEmpty())
                        client.sendMessages("FLIPPEDGOLDCARDINVISIBLE", finalI);
                } else {
                    gameCard = client.getBoard().getFlippedResourceCards();
                    if (client.getBoard().getResourceDeck().isEmpty()) {
                        client.sendMessages("FLIPPEDRESOURCECARDINVISIBLE", finalI);
                    }
                }
                randomCardSelected(request, gameCard.get(gameCard.size() > 1 ? finalI : 0));
            });
        }
    }


    /**
     * Sends a message to the client with the specified request type and game card selected from the deck.
     *
     * @param request The type of request (e.g., "GOLDCARDDRAWN").
     * @param card    The card selected.
     */
    private void randomCardSelected(String request, GameCard card) {
        client.sendMessages(request, card);
        drawDecksPane.setDisable(true);
    }


    /**
     * Updates the selected secret objective card image and sends a message to the client with the index of the selected card.
     *
     * @param secretObjective The ImageView representing the selected secret objective card.
     * @param index           The index of the selected card.
     */
    private void secretObjectiveCardSelected(@NotNull ImageView secretObjective, int index) {
        secretObjectiveCard.setImage(secretObjective.getImage());
        objectiveCardSelectedGraphicManagement();
        client.sendMessages("SECRETOBJECTIVESELECTED", index);
    }


    /**
     * Manages the graphic display after selecting an objective card.
     * Hides the secret objective cards, displays the selected card, adjusts opacity of the terrain card,
     * updates the guide label, and sends a message to indicate readiness to start the turn.
     */
    private void objectiveCardSelectedGraphicManagement() {
        for (ImageView card : secretObjectiveCards)
            card.setVisible(false);
        secretObjectiveCard.setVisible(true);
        terrainCard.setOpacity(1.0);
        randomSecretObjectiveCard1.setVisible(false);
        randomSecretObjectiveCard2.setVisible(false);
        guideLabel.setText("WAITING OTHER PLAYERS...");
        client.sendMessages("READYTOSTARTTURN");
    }


    /**
     * Updates the UI with the points scored by each player.
     * Retrieves the players' scores and respective CodexNaturalis objects, then updates the UI components
     * with the corresponding points for mushrooms, leaves, wolves, butterflies, inkwells, parchments, and quills.
     */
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


    /**
     * Handles the click event on the terrain card.
     * If the confirmation button is not disabled, checks if the secondary mouse button is clicked.
     * If so, toggles the display of the terrain card between its front and back images.
     *
     * @param event The MouseEvent representing the click event.
     */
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


    /**
     * Handles the click event on the confirm button.
     * If the game has not ended, performs the following actions:
     * - Hides and disables the confirm button.
     * - Sets the visibility of the common objective cards to true.
     * - Adjusts the opacity of the terrain card.
     * - Sets properties and adds the random secret objective cards to the game screen pane.
     * - Updates the guide label text to prompt the player to choose their secret objective.
     * - Sends a message to the client indicating that the terrain card is placed.
     * If the game has ended, changes the scene to the result screen.
     *
     * @param event The MouseEvent representing the click event on the confirm button.
     */
    private void confirmButtonClick(MouseEvent event) {
        if (!Objects.equals(guideLabel.getText(), "GAME ENDED")) {
            confirmButton.setVisible(false);
            confirmButton.setDisable(true);
            commonObjectiveOne.setVisible(true);
            commonObjectiveTwo.setVisible(true);
            terrainCard.setOpacity(0.5);
            double cardWidth = CARD_FIT_WIDTH * 2;
            double cardHeight = CARD_FIT_HEIGHT * 2;
            setCardProperties(randomSecretObjectiveCard1, cardWidth, cardHeight, 2095);
            setCardProperties(randomSecretObjectiveCard2, cardWidth, cardHeight, 2605);
            gameScreenPane.getChildren().addAll(randomSecretObjectiveCard1, randomSecretObjectiveCard2);
            guideLabel.setText("CHOOSE YOUR SECRET OBJECTIVE");
            client.sendMessages("TERRAINCARDPLACED", client.getPlayer(), client.getPlayer().getCodex().getTerrain().isFlipped());
        } else
            changeScene("/fxml/ResultScreen.fxml", stage, "/css/MainGameScreen.css");
    }


    /**
     * Sets the properties of the specified ImageView card.
     *
     * @param card    The ImageView card to set the properties for.
     * @param width   The width to set for the card.
     * @param height  The height to set for the card.
     * @param layoutX The x-coordinate of the layout position for the card.
     */
    private void setCardProperties(@NotNull ImageView card, double width, double height, double layoutX) {
        card.setFitWidth(width);
        card.setFitHeight(height);
        card.setLayoutX(layoutX);
        card.setLayoutY(1395);
        card.setVisible(true);
    }


    /**
     * Shows the back side of the secret objectives for all players in the lobby.
     */
    public void showBackSecretObjectives() {
        for (int i = 0; i < client.getLobby().getPlayers().size(); i++) {
            playersGrid.get(i).secretObjectiveBack.setVisible(true);
            Image backSecretObjective = new Image(client.getLobby().getPlayers().get(i).getCodex().getSecretObjective().getBackUrl());
            playersGrid.get(i).secretObjectiveBack.setImage(backSecretObjective);
        }
    }


    /**
     * Prepares the flipped cards by populating the image views with the flipped resource and gold cards.
     */
    public void flippedCardsPreparation() {
        flippedResourceCards = new ArrayList<>(Arrays.asList(randomResourceCard0, randomResourceCard1));
        ArrayList<GameCard> flippedGameResourceCards = client.getBoard().getFlippedResourceCards();
        addImagesToImageViewArraylist(flippedResourceCards, flippedGameResourceCards);
        flippedGoldCards = new ArrayList<>(Arrays.asList(randomGoldCard0, randomGoldCard1));
        ArrayList<GameCard> flippedGameGoldCards = client.getBoard().getFlippedGoldCards();
        addImagesToImageViewArraylist(flippedGoldCards, flippedGameGoldCards);
    }


    /**
     * Prepares the decks by setting the images of the back of the top cards of the resource and gold decks.
     */
    public void deckPreparation() {
        ArrayList<GameCard> resourceGameDeck = client.getBoard().getResourceDeck();
        ArrayList<GameCard> goldGameDeck = client.getBoard().getGoldDeck();
        if (!resourceGameDeck.isEmpty()) {
            Image backResourceDeck = new Image(resourceGameDeck.getFirst().getBackUrl());
            resourceDeck.setImage(backResourceDeck);
        }
        if (!goldGameDeck.isEmpty()) {
            Image backGoldDeck = new Image(goldGameDeck.getFirst().getBackUrl());
            goldDeck.setImage(backGoldDeck);
        }
    }


    /**
     * Prepares the player's hand by setting the images of the cards in the hand.
     */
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


    /**
     * Prepares the grid layout for displaying player information.
     */
    public void gridPlayersPreparation() {
        ArrayList<GridPane> gridPlayers = new ArrayList<>(Arrays.asList(gridPlayerOne, gridPlayerTwo, gridPlayerThree, gridPlayerFour));
        ArrayList<Label> namePlayers = new ArrayList<>(Arrays.asList(namePlayerOne, namePlayerTwo, namePlayerThree, namePlayerFour));
        String currentUsername = client.getPlayer().getUsername();

        for (int i = 0; i < client.getLobby().getNumOfPlayers(); i++) {
            String username = client.getLobby().getPlayers().get(i).getUsername();
            if (username.equals(currentUsername)) {
                namePlayers.get(i).setText(username + " (You)");
            } else {
                namePlayers.get(i).setText(username);
            }
            gridPlayers.get(i).setVisible(true);
        }
    }


    /**
     * Prepares the common objective cards for display.
     */
    public void commonObjectiveCardsPreparation() {
        ArrayList<ImageView> commonObjectives = new ArrayList<>();
        commonObjectives.add(commonObjectiveOne);
        commonObjectives.add(commonObjectiveTwo);
        ObjectiveCard[] flippedGameObjectiveCards = client.getBoard().getObjectives();
        for (int i = 0; i < flippedGameObjectiveCards.length; i++) {
            Image goldCard = new Image(flippedGameObjectiveCards[i].getFrontUrl());
            commonObjectives.get(i).setImage(goldCard);
        }
    }


    /**
     * Prepares the secret objective cards for display.
     */
    public void secretObjectiveCardsPreparation() {
        ArrayList<ObjectiveCard> secretGameObjectiveCards = client.getPlayer().getCodex().getSecretObjectiveCards();
        for (int i = 0; i < secretGameObjectiveCards.size(); i++) {
            Image secretObjectiveCard = new Image(secretGameObjectiveCards.get(i).getFrontUrl());
            secretObjectiveCards.get(i).setImage(secretObjectiveCard);
        }
    }


    /**
     * Adds images of game cards to the image views in the specified array list.
     *
     * @param arrayListImageView The array list of image views to which the images will be added.
     * @param arrayListCards     The array list of game cards from which images will be retrieved.
     */
    public void addImagesToImageViewArraylist(ArrayList<ImageView> arrayListImageView, @NotNull ArrayList<GameCard> arrayListCards) {
        for (int i = 0; i < arrayListCards.size(); i++) {
            Image goldCard = new Image(arrayListCards.get(i).getFrontUrl());
            arrayListImageView.get(i).setImage(goldCard);
        }
    }


    /**
     * Prepares the back side of cards for each player's hand and sets them on the corresponding image views.
     */
    public void backCardsPreparation() {
        ArrayList<User> lobbyPlayers = client.getLobby().getPlayers();
        for (int i = 0; i < client.getLobby().getNumOfPlayers(); i++) {
            for (int j = 0; j < lobbyPlayers.get(i).getHand().size(); j++) {
                Image backCard = new Image(lobbyPlayers.get(i).getHand().get(j).getBackUrl());
                playersGrid.get(i).handCardsBack.get(j).setImage(backCard);
            }
        }
    }


    /**
     * Updates the UI to indicate the player's turn and enables/disables the hand pane and draw decks pane accordingly.
     *
     * @param isEnding Indicates if it's the last turn.
     */
    public void myTurn(boolean isEnding) {
        Platform.runLater(() -> {
            if (isEnding)
                guideLabel.setText("IT'S YOUR TURN! (LAST TURN)");
            else
                guideLabel.setText("IT'S YOUR TURN!");
            if (client.getPlayer().getHand().size() >= 3) {
                if (client.getPlayer().getIsAbleToPlace())
                    handPane.setDisable(false);
                drawDecksPane.setDisable(true);
            } else {
                drawDecksPane.setDisable(false);
                handPane.setDisable(true);
                client.sendMessages("CARDALREADYPLACED");
            }
        });
    }


    /**
     * Updates the UI to indicate that it's another player's turn and disables the hand pane and draw decks pane.
     *
     * @param username The username of the player whose turn it is.
     */
    public void waitYourTurn(String username) {
        Platform.runLater(() -> {
            guideLabel.setText("IT'S " + username + "'S TURN");
            handPane.setDisable(true);
            drawDecksPane.setDisable(true);
        });
    }


    /**
     * Calculates the layout coordinates based on the provided x and y positions.
     *
     * @param x The x position.
     * @param y The y position.
     * @return An array containing the calculated layout coordinates.
     */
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
        client.sendMessages("CARDPLACED", cardHandSelected, position);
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
        Alert alert = new Alert(Alert.AlertType.NONE);
        alert.setHeaderText("QUIT");
        alert.setTitle("Quit Game");
        alert.setContentText("Do you want to quit the game?");
        ButtonType buttonTypeStartScreen = new ButtonType("Quit and go to Start screen");
        ButtonType buttonTypeResultScreen = new ButtonType("Quit and end the Game");
        ButtonType buttonTypeCancel = new ButtonType("Cancel");
        if (client.getLobby().isInGame()) {
            alert.getButtonTypes().setAll(buttonTypeStartScreen, buttonTypeResultScreen, buttonTypeCancel);
        } else {
            alert.getButtonTypes().setAll(buttonTypeStartScreen, buttonTypeCancel);
        }

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent()) {
            if (result.get() == buttonTypeStartScreen) {
                returnToStartScreen(event);
            } else if (result.get() == buttonTypeResultScreen) {
                goToResultScreen();
            }
        }
    }

    public void goToResultScreen() {
        client.sendMessages("STOPGAME");
    }

    public void aboutGame() {
        Alert alert = new Alert(Alert.AlertType.NONE);
        alert.setTitle("RULEBOOK");
        alert.setHeaderText(null);
        alert.setContentText("Choose a rulebook:");

        ButtonType buttonTypeEN = new ButtonType("RulebookEN");
        ButtonType buttonTypeIT = new ButtonType("RulebookIT");
        ButtonType buttonTypeCancel = new ButtonType("Cancel");


        alert.getButtonTypes().setAll(buttonTypeEN, buttonTypeIT, buttonTypeCancel);

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent())
            if (result.get() == buttonTypeEN)
                openPDF("CodexRulebookEN.pdf");
            else if (result.get() == buttonTypeIT)
                openPDF("CodexRulebookIT.pdf"); // check
    }

    private void openPDF(String fileName) {
        try {
            URL resource = getClass().getResource("/rulebooks/" + fileName);
            if (resource != null) {
                HostServices hostServices = getHostServices();
                hostServices.showDocument(resource.toExternalForm());
            } else {
                System.err.println("File not found: " + fileName);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void returnToStartScreen(@NotNull ActionEvent event) throws IOException {
        client.sendMessages("STOPGAME");
        client.sendMessages("QUIT", client.getPlayer());
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/fxml/StartScreen.fxml")));
        configureStage(stage, root, 800, 1500, stage.isFullScreen());
    }


    public void saveGame() {
        Alert alert = new Alert(Alert.AlertType.NONE);
        alert.setHeaderText("SAVE");
        alert.setTitle("Save Game");
        alert.setContentText("Are you sure you want to save the game?");
        ButtonType buttonTypeYes = new ButtonType("Yes");
        alert.getButtonTypes().setAll(buttonTypeYes);
        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent())
            if (result.get() == buttonTypeYes) {
                client.sendMessages("SAVEGAME");
                showAlert("Game saved successfully !");
            }
    }


    public void showPlateauScreen() throws IOException {
        if (plateauStage != null && plateauStage.isShowing()) {
            return;
        }

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/PlateauScoreScreen.fxml"));
        Parent root = loader.load();

        plateauStage = new Stage();

        Scene newScene = new Scene(root);
        newScene.getStylesheets().add("/css/PlateauScreen.css");
        plateauStage.setScene(newScene);

        plateauStage.setMinHeight(850);
        plateauStage.setMinWidth(400);
        plateauStage.setMaxHeight(850);
        plateauStage.setMaxWidth(400);

        plateauStage.show();
    }


    public void setUpSpyEye(@NotNull ImageView spyEye, String username) {
        spyEye.setOpacity(1.0);
        User spiedPlayer = null;
        ArrayList<User> players = client.getLobby().getPlayers();
        int positionSpiedPlayerInLobby = 0;
        for (int i = 0; i < players.size(); i++)
            if (Objects.equals(players.get(i).getUsername(), username)) {
                spiedPlayer = players.get(i);
                positionSpiedPlayerInLobby = i;
            }
        User finalSpiedPlayer = spiedPlayer;
        int finalPositionSpiedPlayerInLobby = positionSpiedPlayerInLobby;
        spyEye.setOnMouseClicked(event -> {
            if (client.getLobby().isPreGameEnded()) {
                if (client.getPlayer().getTurnStartToken()) {
                    handPane.setDisable(!Objects.equals(username, client.getPlayer().getUsername()));
                    client.sendMessages("ISABLETOPLACE", Objects.equals(username, client.getPlayer().getUsername()), finalSpiedPlayer, finalPositionSpiedPlayerInLobby);
                } else {
                    handPane.setDisable(true);
                    client.sendMessages("ISABLETOPLACE", false, finalSpiedPlayer, finalPositionSpiedPlayerInLobby);
                }
                gameScreenPane.getChildren().clear();
                if (spyEye.getOpacity() == 1.0) {
                    closeAllSpyEyes();
                    spyEye.setDisable(true);
                    spyEye.setOpacity(0.3);
                    for (User user : client.getLobby().getPlayers()) {
                        if (Objects.equals(user.getUsername(), username))
                            drawCodexNaturalis(user.getCodex());
                    }
                } else {
                    spyEye.setOpacity(1.0);
                    spyEye.setDisable(false);
                }
            }
        });
    }

    private void closeAllSpyEyes() {
        for (ImageView spyEye : spyEyes) {
            spyEye.setOpacity(1.0);
            spyEye.setDisable(false);
        }
    }

    public ArrayList<ImageView> getFlippedResourceCards() {
        return this.flippedResourceCards;
    }

    public ArrayList<ImageView> getFlippedGoldCards() {
        return this.flippedGoldCards;
    }

    public static class PlayerGrid {
        private final Label gameScore;
        private final Label leafPoints;
        private final Label mushroomPoints;
        private final Label wolfPoints;
        private final Label butterflyPoints;
        private final Label goldenJarPoints;
        private final Label goldenPaperPoints;
        private final Label goldenFeatherPoints;
        private final ImageView secretObjectiveBack;
        private final ArrayList<ImageView> handCardsBack;

        public PlayerGrid(Label gameScore, Label leafPoints, Label mushroomPoints, Label wolfPoints, Label butterflyPoints, Label goldenJarPoints, Label goldenPaperPoints, Label goldenFeatherPoints, ImageView handCard0Back, ImageView handCard1Back, ImageView handCard2Back, ImageView secretObjectiveBack) {
            this.gameScore = gameScore;
            this.leafPoints = leafPoints;
            this.mushroomPoints = mushroomPoints;
            this.wolfPoints = wolfPoints;
            this.butterflyPoints = butterflyPoints;
            this.goldenJarPoints = goldenJarPoints;
            this.goldenPaperPoints = goldenPaperPoints;
            this.goldenFeatherPoints = goldenFeatherPoints;
            this.secretObjectiveBack = secretObjectiveBack;
            this.handCardsBack = new ArrayList<>(Arrays.asList(handCard0Back, handCard1Back, handCard2Back));
        }
    }

}
