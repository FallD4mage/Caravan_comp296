package comp296.caravan.LogicObject;

import comp296.caravan.DataStructure.SortedLinkedList;

import java.util.UUID;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javafx.beans.property.StringProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public class Save implements Comparable<Save> {
    private final static DateTimeFormatter time = DateTimeFormatter.ofPattern("HH:mm");
    private final static DateTimeFormatter day = DateTimeFormatter.ofPattern("MM-dd-yyyy");
    
    private final String ID;
    private final LocalDateTime creation;
    private Deck playerDeck;
    private Deck rivalDeck;
    private Game activeGame;
    private SortedLinkedList<GameRecord> previousGames = new SortedLinkedList<GameRecord>();
    //Table View Properties:
    private final StringProperty name = new SimpleStringProperty();
    private final StringProperty dateCreated = new SimpleStringProperty();
    private final IntegerProperty gameCount = new SimpleIntegerProperty();
    private final BooleanProperty active = new SimpleBooleanProperty(false);
    private final BooleanProperty selected = new SimpleBooleanProperty(false);

    public Save() {  //Fresh Constructor.
        ID = UUID.randomUUID().toString().replace("-", "");
        creation = LocalDateTime.now();
        this.name.set("[No Name]");
        this.dateCreated.set(creation.format(time)+", "+creation.format(day));
        this.gameCount.set(0);
    }
    public Save(String ID, String name, LocalDateTime creation, int count) { //Load Constructor.
        this.ID = ID;
        this.creation = creation;
        this.name.set(name);
        this.dateCreated.set(creation.format(time)+", "+creation.format(day));
        this.gameCount.set(count);
    }
    public String getID() { return ID; }

    public LocalDateTime getDateCreated() { return creation; }

//Save Accessors:
    public Deck getPlayerDeck() { return playerDeck; }

    public Deck getRivalDeck() { return rivalDeck; }

    public Game getActive() { return activeGame; }

    public SortedLinkedList<GameRecord> getPrevious() { return previousGames; }

    public StringProperty nameProperty() { return name; }

    public String getName() { return name.get(); }

    public StringProperty dateProperty() { return dateCreated; }

    public IntegerProperty countProperty() { return gameCount; }

    public BooleanProperty activeProperty() { return active; }

    public boolean isActive() { return active.get(); }

    public BooleanProperty selectedProperty() { return selected; }

    public boolean isSelected() { return selected.get(); }

//Save Modifiers:
    public void setPlayerDeck(Deck deck) {
        playerDeck = deck;
    }
    public void setRivalDeck(Deck deck) {
        rivalDeck = deck;
    }
    public void setActive(Game game) {
        activeGame = game; 
    }
    public void addGame(GameRecord game) {
        previousGames.add(game);
    }
    public void setName(String name) {
        this.name.set(name);
    }
    public void incrementCount() {
        this.gameCount.set(gameCount.get()+1);
    }
    public void setActive(boolean active) {
        this.active.set(active);
    }
    public void setSelected(boolean selected) {
        this.selected.set(selected);
    }
//Save Logic Methods:
    public int compareTo(Save other) {
        return (this.creation).compareTo(other.creation);
    }
}