package comp296.caravan;
import comp296.caravan.DataStructure.LinkedListSorted;
import comp296.caravan.LogicObject.Card;
import comp296.caravan.DataAccess.Card_DAO;
import comp296.caravan.LogicObject.Deck;
import comp296.caravan.DataAccess.Deck_DAO;
import comp296.caravan.LogicObject.Save;
//import comp296.caravan.DataAccess.Save_DAO;

public class DeckBuilder {
    private Save saveResult;
    private Deck deckResult;
    private LinkedListSorted<Card> deck;
    private Card deckSelected;
    private int deckSize;
    private LinkedListSorted<Card> pool;
    private Card poolSelected;
    private int poolSize;

    public DeckBuilder() {
        saveResult = new Save(deckResult);
        deckResult = new Deck(saveResult.getID(), true);
        deck = new LinkedListSorted<Card>();
        deckSize = 0;
        pool = new LinkedListSorted<Card>();
        poolSize = 0;
    }
    public void randomize() {
        deck = new LinkedListSorted<Card>();
        deckSize = 0;
        pool = new LinkedListSorted<Card>();
        poolSize = 0;

        int cardMasterID;
        Card card;
        Card_DAO cardDAO = new Card_DAO();
        for(int run=0; run<60; run++) {
            cardMasterID = ((int)(Math.random()*54)+1);
            card = new Card(deckResult.getID(), cardMasterID);
            card = cardDAO.readMaster(card);
            pool.add(card);
            poolSize++;
        }
        System.out.println(pool);
        pool.resetHead();
        poolSelected = pool.getCurrent();
    }
    public Card getDeckSelected() {
        return deckSelected;
    }
    public int getDeckSize() {
        return deckSize;
    }
    public Card getPoolSelected() {
        return poolSelected;
    }
    public int getPoolSize() {
        return poolSize;
    }
    public void parseLeft() {
        poolSelected = pool.getPrev();
    }
    public void parseRight() {
        poolSelected = pool.getNext();
    }
/*
    public boolean addToDeck() {
        
    }
    public boolean removeFromDeck() {
        
    }
*/
    public static void main(String[] args) {
        DeckBuilder deckBuilder = new DeckBuilder();
        deckBuilder.randomize();
    }
}