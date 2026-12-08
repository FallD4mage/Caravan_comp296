package comp296.caravan.LogicObject;

import javafx.beans.property.StringProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public class TrackRow {
    private Card primary;
    private Card secondary = null;
    private Card tertiary = null;
    private int value;
    //Table View Properties:
    private final StringProperty imagePrimary = new SimpleStringProperty();
    private final StringProperty details = new SimpleStringProperty();
    private final StringProperty imageSecondary = new SimpleStringProperty("/images/NullCard.png");
    private final StringProperty imageTertiary = new SimpleStringProperty("/images/NullCard.png");
    private final BooleanProperty selected = new SimpleBooleanProperty(false);

    public TrackRow(Card card){
        primary = card;
        value = card.getValue();
        this.imagePrimary.set("/images/"+card.getImage());
    }
//Accessors:
    public int getBaseValue() { return primary.getValue(); }

    public int getFinalValue() { return value; }
    
    //Properties:
    public StringProperty primaryProperty() { return imagePrimary; }

    public String getPrimaryImage() { return imagePrimary.get(); }

    public StringProperty detailsProperty() { return details; }

    public String getDetails() { return details.get(); }

    public StringProperty secondaryProperty() { return imageSecondary; }

    public String getSecondaryImage() { return imageSecondary.get(); }

    public StringProperty tertiaryProperty() { return imageTertiary; }

    public String getTertiaryImage() { return imageTertiary.get(); }

    public BooleanProperty selectedProperty() { return selected; }

    public boolean isSelected() { return selected.get(); }

//Modifiers:
    public void setSelected(boolean selected) {
        this.selected.set(selected);
    }
//Logic Methods:
    public void setDetails(Track track, boolean latest) {
        if(latest) {
            String a = "Value: "+this.getFinalValue();
            String b = "-"; //Direction.
            if(track.getSize() > 0) {
                if(track.getDirection() != null) {
                    if(track.getDirection()) {
                        b = "Asc.";
                    } else {
                        b = "Desc.";
                    }
                }
            }
            String c = "-"; //Suit.
            switch(track.getSuit()) {
                case 1:
                    c = "Spades";
                    break;
                case 2:
                    c = "Hearts";
                    break;
                case 3:
                    c = "Clubs";
                    break;
                case 4:
                    c = "Diamonds";
                    break;
            }
            this.details.set(a+" | "+b+" | "+c);
        } else {
            String a = "Value: "+this.getFinalValue();
            String details = this.getDetails();

            details = details.substring(details.indexOf(" | "));
            this.details.set(a+details);
        }
    }
    public boolean attachFace(Card card) {
        boolean valid = false;
        if(secondary == null) {
            secondary = card;
            if(card.isJack()) { //Jack.
                this.value = value*-1;
            } else if(card.isKing()) { //King.
                this.value = value*2;
            }
            this.imageSecondary.set("/images/"+card.getImage());
            valid = true;
        } else if(tertiary == null) {
            tertiary = card;
            if(card.isJack()) { //Jack.
                this.value = value*-1;
            } else if(card.isKing()) { //King.
                this.value = value*2;
            }
            this.imageTertiary.set("/images/"+card.getImage());
            valid = true;
        }
        return valid;
    }
}