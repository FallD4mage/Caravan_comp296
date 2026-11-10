package comp296.caravan.LogicObject;

import java.util.UUID;

public class Card implements Comparable<Card> {
    private final String ID;
    private final String deckID;
    private final int masterID;
    private boolean isActive;
    private String name;
    private String image;
    private int value;
    private int suit;
    private Card attached;

    public Card(String deckID, int masterID){ //Fresh Constructor.
        ID = UUID.randomUUID().toString().replace("-", "");
        this.deckID = deckID;
        this.masterID = masterID;
        isActive = false;
        
    }
    public Card(String ID, String deckID, int masterID){ //Load Constructor.
        this.ID = ID;
        this.deckID = deckID;
        this.masterID = masterID;
        isActive = false;
    }
    public String getID() {
        return ID;
    }
    public String getDeckID() {
        return deckID;
    }
    public int getMasterID() {
        return masterID;
    }
    public boolean isActive() {
        return isActive;
    }
    public void setActive(boolean isActive) {
        this.isActive = isActive;
    }
//Card Accesors and Modifiers.
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getImage() {
        return image;
    }
    public void setImage(String image) {
        this.image = image;
    }
    public int getValue() {
        return value;
    }
    public void setValue(int value) {
        this.value = value;
    }
    public int getSuit() {
        return suit;
    }
    public void setSuit(int suit) {
        this.suit = suit;
    }
    public Card getAttached() {
        return attached;
    }
    public void setAttached(Card attached) {
        this.attached = attached;
    }
//Card Logic Methods.
    public int compareTo(Card other) {
        if(this.value < other.value) {
            return -1;
        }else if(this.value > other.value) {
            return 1;
        }else{
            if(this.suit < other.suit) {
                return -1;
            }else if(this.suit > other.suit) {
                return 1;
            }else{
                return 0;
            }
        }
    }
    public String toString() {
        return ""+this.name+", "+this.value+", "+this.suit;
    }
}