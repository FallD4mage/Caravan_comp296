package comp296.caravan.GraphicObject;

import comp296.caravan.LogicObject.*;

import java.io.IOException;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.event.ActionEvent;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.layout.AnchorPane;

public class Builder_UI {
    private Builder builder;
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
    @FXML private ImageView T1;
    @FXML private ImageView T2;
    @FXML private ImageView T3;
    //Right Deck View:
    @FXML private ImageView T4;
    @FXML private ImageView T5;
    @FXML private ImageView T6;
    //Left Pool View:
    @FXML private ImageView B1;
    @FXML private ImageView B2;
    @FXML private ImageView B3;
    //Right Pool View:
    @FXML private ImageView B4;
    @FXML private ImageView B5;
    @FXML private ImageView B6;
    //Labels:
    @FXML private Label Deck;
    @FXML private Label Pool;

    @FXML private void initialize() {
        builder = new Builder();
        builder.randomize();
        populate();

        TopControl.managedProperty().bind(TopControl.visibleProperty());
        TopView.managedProperty().bind(TopView.visibleProperty());
        
        BottomControl.managedProperty().bind(BottomControl.visibleProperty());
        BottomView.managedProperty().bind(BottomView.visibleProperty());

        TopView.setVisible(false);
        BottomControl.setVisible(false);
    }
//Handlers:
    @FXML private void handleLeft() {
        builder.parseLeft();
        populate();
    }
    @FXML private void handleRight() {
        builder.parseRight();
        populate();
    }
    @FXML private void handleMove() {
        builder.moveCard();
        populate();
    }
    @FXML private void handleSwitch() {
        builder.switchMode();
        if(builder.isPoolFocus()){
            TopView.setVisible(false);
            TopControl.setVisible(true);

            BottomView.setVisible(true);
            BottomControl.setVisible(false);
        } else {
            TopView.setVisible(true);
            TopControl.setVisible(false);

            BottomView.setVisible(false);
            BottomControl.setVisible(true);
        }
        populate();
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
    @FXML private void handleBegin(ActionEvent event) {
        builder.finish();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/comp296/caravan/Game.fxml"));
            Parent root = loader.load();

            Game_UI game_UI = loader.getController();
            game_UI.initData(builder.getGameResult());

            Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch(IOException e) {
            e.printStackTrace();
        }
    }
    @FXML private void handleRandom() {
        if(builder.isDeckFocus()){
            handleSwitch();
            System.out.println("Yes!");
        }
        builder.randomize();
        populate();
    }
//Helpers:
    private Image getImage(Card card) {
        Image image = new Image(getClass().getResource("/images/"+card.getImage()).toString());
        return image;
    }
    private void populate() {
        populateDeck();
        populatePool();
        populateLabels();
        System.out.println("-");
    }
    private void populateDeck() { // Needs modification to account for size < 7.
        Card[] array = builder.getTop();
        int nav = 0;
        T1.setImage(getImage(array[nav]));
        nav++;
        T2.setImage(getImage(array[nav]));
        nav++;
        T3.setImage(getImage(array[nav]));
        nav++;
        if(builder.isDeckFocus()) {
            TopFront.setImage(getImage(array[nav]));
            nav++;
        }
        T4.setImage(getImage(array[nav]));
        nav++;
        T5.setImage(getImage(array[nav]));
        nav++;
        T6.setImage(getImage(array[nav]));
        System.out.println("Deck Selected: "+builder.getDeckSelected());
    }
    private void populatePool() { // Needs modification to account for size < 7.
        Card[] array = builder.getBottom();
        int nav = 0;
        B1.setImage(getImage(array[nav]));
        nav++;
        B2.setImage(getImage(array[nav]));
        nav++;
        B3.setImage(getImage(array[nav]));
        nav++;
        if(builder.isPoolFocus()) {
            BottomFront.setImage(getImage(array[nav]));
            nav++;
        }
        B4.setImage(getImage(array[nav]));
        nav++;
        B5.setImage(getImage(array[nav]));
        nav++;
        B6.setImage(getImage(array[nav]));
        System.out.println("Pool Selected: "+builder.getPoolSelected());
    }
    private void populateLabels() {
        Deck.setText("Deck: "+builder.getDeckSize()+" Cards");
        Pool.setText("Pool: "+builder.getPoolSize()+" Cards");
    }
}