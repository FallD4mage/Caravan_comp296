package comp296.caravan.LogicObject;

import java.util.UUID;
import comp296.caravan.DataStructure.LinkedListSorted;
import comp296.caravan.DataStructure.LinkedList;

public class Deck {
    private final String ID;
    private final String saveID;
    private final boolean isPlayer;
    private boolean isActive;
    private LinkedListSorted<Card> cardsMaster;
    private int countTotal;
    private LinkedList<Card> cardsReal;
    private int countRemain;

    public Deck(String saveID, boolean isPlayer) { //Fresh Constructor.
        ID = UUID.randomUUID().toString().replace("-", "");
        this.saveID = saveID;
        this.isPlayer = isPlayer;
        isActive = true;
        cardsMaster = new LinkedListSorted<Card>();
        countTotal = 0;
        cardsReal = new LinkedList<Card>();
        countRemain = 0;
    }
    public Deck(String ID, String saveID, boolean isPlayer) { //Load Constructor.
        this.saveID = saveID;
        this.ID = ID;
        this.isPlayer = isPlayer;
        isActive = true;
        cardsMaster = new LinkedListSorted<Card>();
        countTotal = 0;
        cardsReal = new LinkedList<Card>();
        countRemain = 0;
    }
    public String getID() {
        return ID;
    }
    public String getSaveID() {
        return saveID;
    }
    public boolean isPlayer() {
        return isPlayer;
    }
    public boolean isActive() {
        return isActive;
    }
    public void setActive(boolean isActive) {
        this.isActive = isActive;
    }
//Cards Master List:
    public LinkedListSorted<Card> getCardsMaster() {
        return cardsMaster;
    }
    public void addCardMaster(Card card) {
        cardsMaster.add(card);
        countTotal++;
    }
    public int getTotal() {
        return countTotal;
    }
//Cards Real List:
    public LinkedList<Card> getCardsReal() {
        return cardsReal;
    }
    public void addCardReal(Card card) {
        cardsReal.add(card);
        countRemain++;
    }
    public int getRemaining() {
        return countRemain;
    }
//Deck Logic Methods:
/*
    public boolean shuffle() {
        To be implemented!
    }
    public Card draw() {
        To be implemented!
    }
*/
//Note: When a game ends, the enemy deck should have flag isActive set to false in database.
}