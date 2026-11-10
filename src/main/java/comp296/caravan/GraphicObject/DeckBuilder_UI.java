package comp296.caravan.GraphicObject;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.layout.AnchorPane;

import comp296.caravan.LogicObject.*;
//import java.net.URL;

public class DeckBuilder_UI {
    private DeckBuilder deckBuilder;
    //Focus Panes:
    @FXML private VBox TopControl;
    @FXML private AnchorPane TopView;
        @FXML private ImageView TopBack;
        @FXML private ImageView TopFront;
    @FXML private VBox BottomControl;
    @FXML private AnchorPane BottomView;
        @FXML private ImageView BottomBack;
        @FXML private ImageView BottomFront;
    //Left Deck View:
    @FXML private ImageView T_3;
    @FXML private ImageView T_2;
    @FXML private ImageView T_1;
    //Right Deck View:
    @FXML private ImageView T1;
    @FXML private ImageView T2;
    @FXML private ImageView T3;
    //Left Pool View:
    @FXML private ImageView B_3;
    @FXML private ImageView B_2;
    @FXML private ImageView B_1;
    //Right Pool View:
    @FXML private ImageView B1;
    @FXML private ImageView B2;
    @FXML private ImageView B3;
    //Labels:
    @FXML private Label Deck;
    @FXML private Label Pool;

    @FXML private void initialize() {
        deckBuilder = new DeckBuilder();
        deckBuilder.randomize();
        populateAll();

        TopControl.managedProperty().bind(TopControl.visibleProperty());
        TopView.managedProperty().bind(TopView.visibleProperty());
        
        BottomControl.managedProperty().bind(BottomControl.visibleProperty());
        BottomView.managedProperty().bind(BottomView.visibleProperty());

        TopView.setVisible(false);
        BottomControl.setVisible(false);
    }
    @FXML private void handleLeft() {
        deckBuilder.parseLeft();
        populateAll();
    }
    @FXML private void handleRight() {
        deckBuilder.parseRight();
        populateAll();
    }
    @FXML private void handleMove() {
        deckBuilder.moveCard();
        populateAll();
    }
    @FXML private void handleSwitch() {
        deckBuilder.switchMode();
        if(deckBuilder.isPoolFocus()) {
            TopView.setVisible(false);
            BottomControl.setVisible(false);

            BottomView.setVisible(true);
            TopControl.setVisible(true);
        } else {
            TopView.setVisible(true);
            BottomControl.setVisible(true);

            BottomView.setVisible(false);
            TopControl.setVisible(false);
        }
        populateAll();
    }
    @FXML private void handleSave() {
        //Implementation in progress.
    }
    @FXML private void handleTutor() {
        //Implementation in progress.
    }
    @FXML private void handleBegin() {
        deckBuilder.finish();
    }
    @FXML private void handleRandom() {
        deckBuilder.randomize();
        populateAll();
    }
    private String getImagePath(Card card) {
        return getClass().getResource("/images/"+card.getImage()).toString();
    }
    private void populateAll() {
        populateDeck();
        populatePool();
        System.out.println("-");
    }
    private void populateDeck() {
        Card card = deckBuilder.getDeck_3();
        T_3.setImage(new Image(getImagePath(card)));

        card = deckBuilder.getDeck_2();
        T_2.setImage(new Image(getImagePath(card)));

        card = deckBuilder.getDeck_1();
        T_1.setImage(new Image(getImagePath(card)));

        if(deckBuilder.isDeckFocus()){
            card = deckBuilder.getDeckSelected();
            TopFront.setImage(new Image(getImagePath(card))); //Image of Deck Focus Card.

            card = deckBuilder.getDeck1();
            T1.setImage(new Image(getImagePath(card)));

            card = deckBuilder.getDeck2();
            T2.setImage(new Image(getImagePath(card)));

            card = deckBuilder.getDeck3();
            T3.setImage(new Image(getImagePath(card)));
        } else {
            card = deckBuilder.getDeckSelected();
            T1.setImage(new Image(getImagePath(card)));

            card = deckBuilder.getDeck1();
            T2.setImage(new Image(getImagePath(card)));

            card = deckBuilder.getDeck2();
            T3.setImage(new Image(getImagePath(card)));
        }
        System.out.println("Deck Selected: "+deckBuilder.getDeckSelected());
    }
    private void populatePool() {
        Card card = deckBuilder.getPool_3();
        B_3.setImage(new Image(getImagePath(card)));

        card = deckBuilder.getPool_2();
        B_2.setImage(new Image(getImagePath(card)));

        card = deckBuilder.getPool_1();
        B_1.setImage(new Image(getImagePath(card)));

        if(deckBuilder.isPoolFocus()){
            card = deckBuilder.getPoolSelected();
            BottomFront.setImage(new Image(getImagePath(card))); //Image of Pool Focus Card.

            card = deckBuilder.getPool1();
            B1.setImage(new Image(getImagePath(card)));

            card = deckBuilder.getPool2();
            B2.setImage(new Image(getImagePath(card)));

            card = deckBuilder.getPool3();
            B3.setImage(new Image(getImagePath(card)));
        } else {
            card = deckBuilder.getPoolSelected();
            B1.setImage(new Image(getImagePath(card)));

            card = deckBuilder.getPool1();
            B2.setImage(new Image(getImagePath(card)));

            card = deckBuilder.getPool2();
            B3.setImage(new Image(getImagePath(card)));
        }
        System.out.println("Pool Selected: "+deckBuilder.getPoolSelected());
    }
}