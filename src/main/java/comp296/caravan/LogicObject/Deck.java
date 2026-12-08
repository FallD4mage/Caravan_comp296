package comp296.caravan.LogicObject;

import comp296.caravan.DataStructure.SortedLinkedList;

import java.util.UUID;
import java.util.LinkedList;
import java.util.Collections;

public class Deck {
    private final String ID;
    private final String saveID;
    private final boolean isPlayer;
    private SortedLinkedList<Card> cardsMaster = new SortedLinkedList<Card>();
    private LinkedList<Card> cardsReal;

    public Deck(String saveID, boolean isPlayer) { //Fresh Constructor.
        ID = UUID.randomUUID().toString().replace("-", "");
        this.saveID = saveID;
        this.isPlayer = isPlayer;
    }
    public Deck(String ID, String saveID, boolean isPlayer) { //Load Constructor.
        this.saveID = saveID;
        this.ID = ID;
        this.isPlayer = isPlayer;
    }
    public String getID() { return ID; }

    public String getSaveID() { return saveID; }

    public boolean isPlayer() { return isPlayer; }

//Cards Master List:
    public int getMasterCount() { return cardsMaster.size(); }

    public SortedLinkedList<Card> getCardsMaster() { return cardsMaster; }

    public void addCardMaster(Card card) {
        cardsMaster.add(card);
    }
//Cards Real List:
    public int getRealCount() { return cardsReal.size(); }

    public LinkedList<Card> getCardsReal() { return cardsReal; }

    public void addCardReal(Card card) {
        cardsReal.add(card);
    }
    public void realize() {
        cardsReal = new LinkedList<Card>();
        for(int nav = 0; nav < cardsMaster.size(); nav++) {
            cardsReal.add(cardsMaster.get(nav));
        }
    }
//Deck Logic Methods:
    public void shuffle() {
        Collections.shuffle(cardsReal);
    }
    public Card draw() {
        if(!cardsReal.isEmpty()) {
            return cardsReal.removeFirst();
        } else {
            return null;
        }
    }
}