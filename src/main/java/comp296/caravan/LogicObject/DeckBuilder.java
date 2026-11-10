package comp296.caravan.LogicObject;

import comp296.caravan.DataStructure.LinkedListSorted;
import comp296.caravan.DataAccess.Card_DAO;
import comp296.caravan.DataAccess.Deck_DAO;

public class DeckBuilder {
    private Save saveResult;
    private Deck deckResult;
    private LinkedListSorted<Card> deck;
        private Card deck_3;
        private Card deck_2;
        private Card deck_1;
        private Card deckSelected;
        private Card deck1;
        private Card deck2;
        private Card deck3;
        private int deckSize;
    private LinkedListSorted<Card> pool;
        private Card pool_3;
        private Card pool_2;
        private Card pool_1;
        private Card poolSelected;
        private Card pool1;
        private Card pool2;
        private Card pool3;
        private int poolSize;
    private boolean mode; //True: Pool, False: Deck.
    private static Deck_DAO deckDAO = new Deck_DAO();

    public DeckBuilder() {
        saveResult = new Save();
        deckResult = new Deck(saveResult.getID(), true);
        deck = new LinkedListSorted<Card>();
        deckSize = 0;
        pool = new LinkedListSorted<Card>();
        poolSize = 0;
        mode = true;
    }
    public void randomize() {
        deck = new LinkedListSorted<Card>();
        deckSize = 0;
        pool = new LinkedListSorted<Card>();
        poolSize = 0;
        mode = true;

        int cardMasterID;
        Card card;
        Card_DAO cardDAO = new Card_DAO();

        for(int run=0; run<30; run++) { //Pool.
            cardMasterID = ((int)(Math.random()*54)+1);
            card = new Card(deckResult.getID(), cardMasterID);
            card = cardDAO.readMaster(card);
            pool.add(card);
            poolSize++;
        }
        pool.resetHead();
        pool_1 = pool.getPrev();
        pool_2 = pool.getPrev();
        pool_3 = pool.getPrev();
        pool.resetHead();
        pool1 = pool.getNext();
        pool2 = pool.getNext();
        pool3 = pool.getNext();
        pool.resetHead();
        poolSelected = pool.getCurrent();

        for(int run=0; run<30; run++) { //Deck.
            cardMasterID = ((int)(Math.random()*54)+1);
            card = new Card(deckResult.getID(), cardMasterID);
            card = cardDAO.readMaster(card);
            deck.add(card);
            deckSize++;
        }
        deck.resetHead();
        deck_1 = deck.getPrev();
        deck_2 = deck.getPrev();
        deck_3 = deck.getPrev();
        deck.resetHead();
        deck1 = deck.getNext();
        deck2 = deck.getNext();
        deck3 = deck.getNext();
        deck.resetHead();
        deckSelected = deck.getCurrent();
    }
//Deck Builder Logic Methods:
    public void parseLeft() {
        if(mode) { //Pool Selected.
            pool3 = pool2;
            pool2 = pool1;
            pool1 = poolSelected;
            poolSelected = pool.getPrev();
            pool_1 = pool.getPrev();
            pool_2 = pool.getPrev();
            pool_3 = pool.getPrev();
            for(int nav=0; nav<3; nav++) {
                pool.getNext();
            }
        } else { //Deck Selected.
            deck3 = deck2;
            deck2 = deck1;
            deck1 = deckSelected;
            deckSelected = deck.getPrev();
            deck_1 = deck.getPrev();
            deck_2 = deck.getPrev();
            deck_3 = deck.getPrev();
            for(int nav=0; nav<3; nav++) {
                deck.getNext();
            }
        }
    }
    public void parseRight() {
        if(mode) { //Pool Selected.
            pool_3 = pool_2;
            pool_2 = pool_1;
            pool_1 = poolSelected;
            poolSelected = pool.getNext();
            pool1 = pool.getNext();
            pool2 = pool.getNext();
            pool3 = pool.getNext();
            for(int nav=0; nav<3; nav++) {
                pool.getPrev();
            }
        } else { //Deck Selected.
            deck_3 = deck_2;
            deck_2 = deck_1;
            deck_1 = deckSelected;
            deckSelected = deck.getNext();
            deck1 = deck.getNext();
            deck2 = deck.getNext();
            deck3 = deck.getNext();
            for(int nav=0; nav<3; nav++) {
                deck.getPrev();
            }
        }
    }
    public void moveCard() {
        if(mode) { //Pool Selected.
            Card temp = poolSelected;
            parseRight();
            pool.remove(temp);
            poolSize--;
            deck.add(temp);
            deckSize++;
            parseLeft();
        } else { //Deck Selected.
            Card temp = deckSelected;
            parseRight();
            deck.remove(temp);
            deckSize--;
            pool.add(temp);
            poolSize++;
            parseLeft();
        }
    }
    public void switchMode() {
        mode = !mode;
    }
    public void finish() {
        deck.resetHead();
        for(int nav=0; nav<deckSize; nav++) {
            deckResult.addCardMaster(deck.getNext());
        }
        deckDAO.write(deckResult);
    }
//Accessors and Modifiers:
    public boolean isPoolFocus() {
        return mode;
    }
    public boolean isDeckFocus() {
        return !mode;
    }
    //Deck:
    public Card getDeck_1() {
        return deck_1;
    }
    public Card getDeck_2() {
        return deck_2;
    }
    public Card getDeck_3() {
        return deck_3;
    }
    public Card getDeckSelected() {
        return deckSelected;
    }
    public Card getDeck1() {
        return deck1;
    }
    public Card getDeck2() {
        return deck2;
    }
    public Card getDeck3() {
        return deck3;
    }
    public int getDeckSize() {
        return deckSize;
    }
    //Pool:
    public Card getPool_1() {
        return pool_1;
    }
    public Card getPool_2() {
        return pool_2;
    }
    public Card getPool_3() {
        return pool_3;
    }
    public Card getPoolSelected() {
        return poolSelected;
    }
    public Card getPool1() {
        return pool1;
    }
    public Card getPool2() {
        return pool2;
    }
    public Card getPool3() {
        return pool3;
    }
    public int getPoolSize() {
        return poolSize;
    }
}