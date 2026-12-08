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
    private int house;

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
    public String getID() { return ID; }

    public String getDeckID() { return deckID; }

    public int getMasterID() { return masterID; }

    public boolean isActive() { return isActive; }

    public void setActive(boolean isActive) {
        this.isActive = isActive;
    }
//Accessors:
    public String getName() { return name; }

    public String getImage() { return image; }

    public int getValue() { return value; }

    public int getSuit() { return suit; }

    public int getHouse() { return house; }

//Modifiers:
    public void setName(String name) {
        this.name = name;
    }
    public void setImage(String image) {
        this.image = image;
    }
    public void setValue(int value) {
        this.value = value;
    }
    public void setSuit(int suit) {
        this.suit = suit;
    }
    public void setHouse(int house) {
        this.house = house;
    }
//Logic Methods.
    public int compareTo(Card other) {
        if(this.value < other.value) {
            return -1;
        } else if(this.value > other.value) {
            return 1;
        } else {
            if(this.suit < other.suit) {
                return -1;
            } else if(this.suit > other.suit) {
                return 1;
            } else {
                return 0;
            }
        }
    }
    public boolean isCourt() { return (this.value < 1 || this.value > 10); }

    public boolean isJack() { return (this.value == 11); }

    public boolean isQueen() { return (this.value == 12); }

    public boolean isKing() { return (this.value == 13); }

    public boolean isJoker() { return (this.value == 0); }

    public String toString() { return ""+this.name+", "+this.value+", "+this.suit; } // For Debugging.
}