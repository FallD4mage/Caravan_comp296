package comp296.caravan.LogicObject;

import java.util.UUID;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javafx.beans.property.StringProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public class GameRecord implements Comparable<GameRecord> {
    private final static DateTimeFormatter time = DateTimeFormatter.ofPattern("HH:mm");
    private final static DateTimeFormatter day = DateTimeFormatter.ofPattern("MM-dd-yyyy");

    private final String ID;
    private final String saveID;
    private final LocalDateTime creation;
    //Table View Properties:
    private final IntegerProperty number = new SimpleIntegerProperty();
    private final StringProperty dateCreated = new SimpleStringProperty();
    private final IntegerProperty turnCount = new SimpleIntegerProperty();
    private final BooleanProperty outcome = new SimpleBooleanProperty();

    public GameRecord(String saveID, int number, int turnCount, boolean outcome) { //Fresh Constructor.
        ID = UUID.randomUUID().toString().replace("-", "");
        this.saveID = saveID;
        creation = LocalDateTime.now();
        this.number.set(number);
        this.dateCreated.set(creation.format(time)+", "+creation.format(day));
        this.turnCount.set(turnCount);
        this.outcome.set(outcome);
    }
    public GameRecord(String ID, LocalDateTime creation, String saveID, int number, int turnCount, boolean outcome) { //Load Constructor.
        this.ID = ID;
        this.saveID = saveID;
        this.creation = creation;
        this.number.set(number);
        this.dateCreated.set(creation.format(time)+", "+creation.format(day));
        this.turnCount.set(turnCount);
        this.outcome.set(outcome);
    }
    public String getID() { return ID; }

    public String getSaveID() { return saveID; }

    public LocalDateTime getDateCreated() { return creation; }
//Game Record Accessors:
    public IntegerProperty numberProperty() { return number; }

    public StringProperty dateProperty() { return dateCreated; }

    public IntegerProperty countProperty() { return turnCount; }

    public BooleanProperty outcomProperty() { return outcome; }

//Game Record Logic Methods:
    public int compareTo(GameRecord other) {
        return (this.creation).compareTo(other.creation);
    }
}