package comp296.caravan;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import java.net.URL;

import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.KeyCode;

import comp296.caravan.LogicObject.Card;

public class DeckBuilder_test extends Application { //FUBAR atm.
    public static void main(String[] args) {
        launch(args);
    }
    @Override public void start(Stage primaryStage) {
        DeckBuilder deckBuilder = new DeckBuilder();
        deckBuilder.randomize();

        VBox vBox = new VBox();

        HBox deckBox = new HBox();
        deckBox.setSpacing(10);
        ImageView D1 = new ImageView();
        ImageView D2 = new ImageView();
        ImageView D3 = new ImageView();
        deckBox.getChildren().add(D1);
        deckBox.getChildren().add(D2);
        deckBox.getChildren().add(D3);

        HBox poolBox = new HBox();
        poolBox.setSpacing(10);
        ImageView P1 = new ImageView();
        ImageView P2 = new ImageView();
        ImageView P3 = new ImageView();
        poolBox.getChildren().add(P1);
        poolBox.getChildren().add(P2);
        poolBox.getChildren().add(P3);

        vBox.getChildren().add(deckBox);
        vBox.getChildren().add(poolBox);
        Scene scene = new Scene(vBox, 800, 600);

        scene.setOnKeyPressed((KeyEvent e) -> {
            KeyCode keyCode = e.getCode();
            if((keyCode == KeyCode.LEFT)||(keyCode == KeyCode.A)) {

                Card cardP3 = deckBuilder.getPoolSelected();
                String path = getClass().getResource("/images/"+cardP3.getImage()).toString();
                Image imgP3 = new Image(path, 200, 400, true, true);
                P3.setImage(imgP3);

                deckBuilder.parseLeft();
                Card cardP2 = deckBuilder.getPoolSelected();
                path = getClass().getResource("/images/"+cardP2.getImage()).toString();
                Image imgP2 = new Image(path, 200, 400, true, true);
                P2.setImage(imgP2);

                deckBuilder.parseLeft();
                Card cardP1 = deckBuilder.getPoolSelected();
                path = getClass().getResource("/images/"+cardP1.getImage()).toString();
                Image imgP1 = new Image(path, 200, 400, true, true);
                P1.setImage(imgP1);
                
                deckBuilder.parseRight();
            } else if((keyCode == KeyCode.RIGHT)||(keyCode == KeyCode.D)) {

                Card cardP1 = deckBuilder.getPoolSelected();
                String path = getClass().getResource("/images/"+cardP1.getImage()).toString();
                Image imgP1 = new Image(path, 200, 400, true, true);
                P1.setImage(imgP1);

                deckBuilder.parseLeft();
                Card cardP2 = deckBuilder.getPoolSelected();
                path = getClass().getResource("/images/"+cardP2.getImage()).toString();
                Image imgP2 = new Image(path, 200, 400, true, true);
                P2.setImage(imgP2);

                deckBuilder.parseLeft();
                Card cardP3 = deckBuilder.getPoolSelected();
                path = getClass().getResource("/images/"+cardP3.getImage()).toString();
                Image imgP3 = new Image(path, 200, 400, true, true);
                P3.setImage(imgP3);
                
                deckBuilder.parseRight();
            }
        });

        primaryStage.setScene(scene);
        primaryStage.setTitle("Deck Builder Test");
        primaryStage.show();
    }
}