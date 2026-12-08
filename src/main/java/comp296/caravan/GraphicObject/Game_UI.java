package comp296.caravan.GraphicObject;

import java.io.IOException;

import comp296.caravan.LogicObject.*;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.layout.Pane;
import javafx.scene.layout.AnchorPane;
import javafx.scene.control.Label;

import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.Node;

public class Game_UI {
    private Game game;
    private RivalActor rivalActor;
    @FXML private ToggleGroup trackGroup;
    //North Legion:
    @FXML private Pane NL;
        @FXML private Track_UI NLController;
        @FXML private Label NLLabel;
        @FXML private RadioButton NLSelect;
    //North Mojave:
    @FXML private Pane NM;
        @FXML private Track_UI NMController;
        @FXML private Label NMLabel;
        @FXML private RadioButton NMSelect;
    //North Rangers:
    @FXML private Pane NR;
        @FXML private Track_UI NRController;
        @FXML private Label NRLabel;
        @FXML private RadioButton NRSelect;
    //South Legion:
    @FXML private Pane SL;
        @FXML private Track_UI SLController;
        @FXML private Label SLLabel;
        @FXML private RadioButton SLSelect;
    //South Mojave:
    @FXML private Pane SM;
        @FXML private Track_UI SMController;
        @FXML private Label SMLabel;
        @FXML private RadioButton SMSelect;
    //South Rangers:
    @FXML private Pane SR;
        @FXML private Track_UI SRController;
        @FXML private Label SRLabel;
        @FXML private RadioButton SRSelect;
    //Enemy Hand:
    @FXML private ImageView TH1;
    @FXML private ImageView TH2;
    @FXML private ImageView TH3;
    @FXML private ImageView TH4;
    @FXML private ImageView TH5;
    //Player Hand:
    @FXML private ImageView BH1;
    @FXML private ImageView BH2;
    @FXML private ImageView BH3;
    @FXML private ImageView BH4;
    @FXML private ImageView BH5;
    //Labels:
    @FXML private ImageView EnemyTopDeck;
    @FXML private Label EnemyDeckLabel;
    @FXML private ImageView PlayerTopDeck;
    @FXML private Label PlayerDeckLabel;
    //@FXML private Button BtnDiscard;

    @FXML private void initialize() {
        
    }
    public void initData(Game game) {
        this.game = game;
        this.rivalActor = new RivalActor(game);
        this.game.beginGame();

        NLController.initData(game.getTracks()[0]);
        NLSelect.selectedProperty().bindBidirectional(game.getTracks()[0].selectedProperty());

        NMController.initData(game.getTracks()[1]);
        NMSelect.selectedProperty().bindBidirectional(game.getTracks()[1].selectedProperty());

        NRController.initData(game.getTracks()[2]);
        NRSelect.selectedProperty().bindBidirectional(game.getTracks()[2].selectedProperty());

        SLController.initData(game.getTracks()[3]);
        SLSelect.selectedProperty().bindBidirectional(game.getTracks()[3].selectedProperty());

        SMController.initData(game.getTracks()[4]);
        SMSelect.selectedProperty().bindBidirectional(game.getTracks()[4].selectedProperty());

        SRController.initData(game.getTracks()[5]);
        SRSelect.selectedProperty().bindBidirectional(game.getTracks()[5].selectedProperty());

        populatePlayerHand();
        beginInitial();
    }
//Handlers:
    @FXML private void handleLeft() {
        game.getPlayerHand().parseLeft();
        populatePlayerHand();
    }
    @FXML private void handleRight() {
        game.getPlayerHand().parseRight();
        populatePlayerHand();
    }
    @FXML private void handlePlace() {
        if(game.playerPlaceCard()) {
            populatePlayerHand();
            populateTracks();

            if(game.isPlayerInitial()) {
                selectTrack(game.getNextPlayerInitial());
            } else {
                enableTrackSelect(true);
                //BtnDiscard.setDisable(false);
            }

            rivalActor.takeAction();
            populateRivalHand();
            populateTracks();

            checkWinConditions(); // Counts as a turn.
        }
    }
    @FXML private void handleDiscard() {
        game.discardCard(true);
        populatePlayerHand();

        rivalActor.takeAction();
        populateRivalHand();
        populateTracks();

        checkWinConditions(); // Counts as a turn.
    }
    @FXML private void handleSave() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/comp296/caravan/SaveMenu.fxml"));
            Parent root = loader.load();

            Stage newStage = new Stage();
            newStage.setTitle("Caravan: Save Menu");
            newStage.setScene(new Scene(root));
            newStage.show();
        } catch(IOException e) {
            e.printStackTrace();
        }
    }
    @FXML private void handleTutor() {
        //Implementation in progress!
    }
//Helpers:
    private void beginInitial() {
        enableTrackSelect(false);
        //BtnDiscard.setDisable(true);
        selectTrack(game.getNextPlayerInitial());
    }
    private void enableTrackSelect(Boolean enable) {
        trackGroup.getToggles().forEach(toggle -> {
            if(toggle instanceof Node) {
                Node node = (Node) toggle;
                node.setDisable(!enable);
            }
        });
    }
    private void selectTrack(int position) {
        RadioButton[] selections = { NLSelect, NMSelect, NRSelect, SLSelect, SMSelect, SRSelect };
        selections[position - 1].setSelected(true);
    }
    private void populateTracks() {
        NLController.populate();
        NLLabel.setText("" + game.getValues()[0]);

        NMController.populate();
        NMLabel.setText("" + game.getValues()[1]);

        NRController.populate();
        NRLabel.setText("" + game.getValues()[2]);

        SLController.populate();
        SLLabel.setText("" + game.getValues()[3]);

        SMController.populate();
        SMLabel.setText("" + game.getValues()[4]);

        SRController.populate();
        SRLabel.setText("" + game.getValues()[5]);
    }
    private Image getImageFront(Card card) {
        return new Image(getClass().getResource("/images/"+card.getImage()).toString());
    }
    private Image getImageBack(Card card) {
        return null; //!
    }
    private void populatePlayerHand() {
        Card[] array = game.getPlayerHand().getVisual();
        for(int nav = 0; nav < 5; nav++) {
            switch(nav) {
                case 0:
                    BH1.setImage(getImageFront(array[nav]));
                    break;
                case 1:
                    BH2.setImage(getImageFront(array[nav]));
                    break;
                case 2:
                    BH3.setImage(getImageFront(array[nav]));
                    break;
                case 3:
                    BH4.setImage(getImageFront(array[nav]));
                    break;
                case 4:
                    BH5.setImage(getImageFront(array[nav]));
                    break;
            }
        }
        System.out.println("Hand Selected: "+game.getPlayerHand().getSelected());
    }
    private void populateRivalHand() {
        Card[] array = game.getRivalHand().getVisual();
        for(int nav = 0; nav < 5; nav++) {
            switch(nav) {
                case 0:
                    TH1.setImage(getImageFront(array[nav])); // Temporary, will only see the backs of the cards in release version.
                    break;
                case 1:
                    TH2.setImage(getImageFront(array[nav]));
                    break;
                case 2:
                    TH3.setImage(getImageFront(array[nav]));
                    break;
                case 3:
                    TH4.setImage(getImageFront(array[nav]));
                    break;
                case 4:
                    TH5.setImage(getImageFront(array[nav]));
                    break;
            }
        }
    }
    private void checkWinConditions() {
        int result = game.endTurn();
        if(result != 0) {
            if(result == 1) { // Player Wins!
                playerVictory();
            } else { // Rival Wins!
                rivalVictory();
            }
        }
    }
    private void playerVictory() {
        //Implementation in progress!
    }
    private void rivalVictory() {
        //Implementation in progress!
    }
}