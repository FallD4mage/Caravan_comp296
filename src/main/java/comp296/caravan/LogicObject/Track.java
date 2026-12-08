package comp296.caravan.LogicObject;

import java.util.UUID;
import java.util.LinkedList;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public class Track {
    private final String ID;
    private final String gameID;
    private final int position; // 0:NL, 1:NM, 2:NR, 3:SL, 4:SM, 5:SL.
    private LinkedList<TrackRow> cards = new LinkedList<TrackRow>();
    private TrackRow selectedRow;
    private Boolean direction; // True: Ascending, False: Descending.
    private int suit; // 1:Spades, 2:Hearts, 3:Clubs, 4:Diamonds.

    private final BooleanProperty selected = new SimpleBooleanProperty(false);

    public Track(String gameID, int position) { //Fresh Constructor.
        ID = UUID.randomUUID().toString().replace("-", "");
        this.gameID = gameID;
        this.position = position;
    }
    public Track(String ID, String gameID, int position) { //Load Constructor.
        this.ID = ID;
        this.gameID = gameID;
        this.position = position;
    }
    public String getID() { return ID; }

    public String getGameID() { return gameID; }

    public int getPosition() { return position; }

//Accessors:
    public LinkedList<TrackRow> getCards() { return cards; }

    public int getLatest() { return cards.get(cards.size()-1).getBaseValue(); }

    public int getSize() { return cards.size(); }

    public Boolean getDirection() { return direction; }

    public int getSuit() { return suit; }

    public int getValue() {
        int value = 0;
        for(int nav = 0; nav < cards.size(); nav++) {
            value += cards.get(nav).getFinalValue();
        }
        return value;
    }
    //Properties:
    public BooleanProperty selectedProperty() { return selected; }

    public boolean isSelected() { return selected.get(); }

//Logic Methods:
    public boolean addCard(Card card) {
        boolean valid = false;
        if(cards.size() < 2) { //Set parameters for what is valid.
            if(cards.isEmpty()) {
              this.suit = card.getSuit();  
            } else {
                if(cards.get(0).getBaseValue() < card.getValue()) {
                    this.direction = true;
                } else {
                    this.direction = false;
                }
            }
            valid = true;
        } else { // Check validity.
            int index = cards.size()-1;
            if(direction && cards.get(index).getBaseValue() < card.getValue()) {
                valid = true;
            } else if(!direction && cards.get(index).getBaseValue() > card.getValue()) {
                valid = true;
            } else if(this.suit == card.getSuit()) {
                valid = true;
            }
        }
        if(valid) {
            TrackRow newRow = new TrackRow(card);
            newRow.setDetails(this, true);
            cards.add(newRow);
        }
        return valid;
    }
    public boolean playerAttachFace(Card card) {
        int index = updateSelected();
        if(selectedRow == null || index == -1) {
            return false;
        }
        boolean success = false;
        if(index != cards.size()-1) {
            if(card.isQueen()) { // Check for queen.
                return false; // Queens can only be attached to the last index in the track.
            }
            if(cards.get(index).attachFace(card)) {
                success = true;
                cards.get(index).setDetails(this, false);
            }
        } else {
            if(cards.get(index).attachFace(card)) {
                if(card.isQueen()) { // Check for queen.
                    this.direction = !direction;
                    this.suit = card.getSuit();
                }
                success = true;
                cards.get(index).setDetails(this, true);
            }
        }
        return success;
    }
    public boolean rivalAttachFace(Card card, TrackRow row) {
        boolean success = false;
        if(cards.indexOf(row) != cards.size()-1) {
            if(card.isQueen()) { // Check for queen.
                return false; // Queens can only be attached to the last index in the track.
            }
            if(row.attachFace(card)) {
                success = true;
                row.setDetails(this, false);
            }
        } else {
            if(row.attachFace(card)) {
                if(card.isQueen()) { //Check for queen.
                    this.direction = !direction;
                    this.suit = card.getSuit();
                }
                success = true;
                row.setDetails(this, true);
            }
        }
        return success;
    }
    public void clear() {
        cards = new LinkedList<TrackRow>();
    }
//Helpers:
    private int updateSelected() {
        selectedRow = null;
        for(int nav = 0; nav < cards.size(); nav++) {
            if(cards.get(nav).isSelected()) {
                selectedRow = cards.get(nav);
                return nav;
            }
        }
        return -1;
    }
}