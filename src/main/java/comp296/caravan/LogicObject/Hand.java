package comp296.caravan.LogicObject;

import java.util.UUID;
import comp296.caravan.DataStructure.SortedLinkedList;

public class Hand { // Needs modification to account for size < 5!
    private final String ID;
    private final String gameID;
    private final boolean isPlayer;
    private SortedLinkedList<Card> cards = new SortedLinkedList<Card>();
    private Card cardSelected;
    private int cardIndex;
    private Card[] cardsArray = new Card[5];

    public Hand(String gameID, boolean isPlayer) { //Fresh Constructor.
        ID = UUID.randomUUID().toString().replace("-", "");
        this.gameID = gameID;
        this.isPlayer = isPlayer;
    }
    public Hand(String ID, String gameID, boolean isPlayer) { //Load Constructor.
        this.ID = ID;
        this.gameID = gameID;
        this.isPlayer = isPlayer;
    }
//Accessors:
    public String getID() { return ID; }

    public String getGameID() { return gameID; }

    public boolean isPlayer() { return isPlayer; }

    public Card[] getVisual() { return cardsArray; }

    public Card getSelected() { return cardSelected; }

//Cards List:
    public SortedLinkedList<Card> getCards() { return cards; }

    public int getCount() { return cards.size(); }

    public void addCard(Card card) {
        cards.add(card);
    }
//Logic Methods:
    public void setSelected(int index) {
        cardSelected = cards.get(index);
    }
    public void parseLeft() {
        cardIndex--;
        if(cardIndex < 0) {
            cardIndex = cards.size()-1;
        }
        refreshArray();
    }
    public void parseRight() {
        cardIndex++;
        if(cardIndex >= cards.size()) {
            cardIndex = 0;
        }
        refreshArray();
    }
    public void removeSelected() {
        cards.remove(cardSelected);
        refreshArray();
    }
    public void refreshArray() {
        cardIndex = Math.floorMod(cardIndex, cards.size());
        for(int offset = 0; offset < cardsArray.length; offset++) {
            int index = Math.floorMod(cardIndex + offset - (cardsArray.length - 1), cards.size());
            cardsArray[offset] = cards.get(index);
        }
        cardSelected = cards.get(cardIndex);
    }
}