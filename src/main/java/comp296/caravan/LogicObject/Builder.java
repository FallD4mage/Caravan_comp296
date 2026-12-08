package comp296.caravan.LogicObject;

import comp296.caravan.DataStructure.SortedLinkedList;
import comp296.caravan.DataAccess.Card_DAO;
import comp296.caravan.DataAccess.Save_DAO;

public class Builder { // Needs modification to account for deck and pool size < 7!
    private static Card_DAO cardDAO = new Card_DAO();
    private static Save_DAO saveDAO = new Save_DAO();

    private Save saveResult;
    private Deck deckResult;
    private Game gameResult;
    private SortedLinkedList<Card> deck;
        private Card deckSelected;
        private int deckIndex;
        private Card[] deckArray = new Card[7];
    private SortedLinkedList<Card> pool;
        private Card poolSelected;
        private int poolIndex;
        private Card[] poolArray = new Card[7];
    private boolean mode; // True: Pool, False: Deck.

    public Builder() {
        saveResult = new Save();
        deckResult = new Deck(saveResult.getID(), true);
        mode = true;
    }
    public void randomize() {
        deck = new SortedLinkedList<Card>();
        deckArray = new Card[7];
        deckIndex = 3;
        pool = new SortedLinkedList<Card>();
        poolArray = new Card[7];
        poolIndex = 3;
        mode = true;

        for(int run = 0; run < 30; run++) { //Initial Populate Pool.
            int cardMasterID = ((int)(Math.random()*54)+1);
            Card card = cardDAO.readMaster(new Card(deckResult.getID(), cardMasterID));
            pool.add(card);
        }
        refreshPoolArray();
        for(int run = 0; run < 30; run++) { //Initial Populate Deck. WIP!
            int cardMasterID = ((int)(Math.random()*54)+1);
            Card card = cardDAO.readMaster(new Card(deckResult.getID(), cardMasterID));
            deck.add(card);
        }
        refreshDeckArray();
    }
//Accessors:
    public Game getGameResult() { return gameResult; }

    public Card[] getTop() { return deckArray; }

    public Card[] getBottom() { return poolArray; }

    public boolean isPoolFocus() { return mode; }

    public boolean isDeckFocus() { return !mode; }

    public Card getPoolSelected() { return poolSelected; }

    public Card getDeckSelected() { return deckSelected; }

    public int getPoolSize() { return pool.size(); }

    public int getDeckSize() { return deck.size(); }

//Logic Methods:
    public void parseLeft() {
        if(mode) { //Pool Selected.
            poolIndex--;
            if(poolIndex < 0) {
                poolIndex = pool.size()-1;
            }
            refreshPoolArray();
            deckIndex = nearestIndex(deck, poolSelected);
            refreshDeckArray();
        } else { //Deck Selected.
            deckIndex--;
            if(deckIndex < 0) {
                deckIndex = deck.size()-1;
            }
            refreshDeckArray();
            poolIndex = nearestIndex(pool, deckSelected);
            refreshPoolArray();
        }
    }
    public void parseRight() {
        if(mode) { //Pool Selected.
            poolIndex++;
            if(poolIndex >= pool.size()) {
                poolIndex = 0;
            }
            refreshPoolArray();
            deckIndex = nearestIndex(deck, poolSelected);
            refreshDeckArray();
        } else { //Deck Selected.
            deckIndex++;
            if(deckIndex >= deck.size()) {
                deckIndex = 0;
            }
            refreshDeckArray();
            poolIndex = nearestIndex(pool, deckSelected);
            refreshPoolArray();
        }
    }
    public void moveCard() {
        if(mode) { //Pool Selected.
            deck.add(poolSelected);
            pool.remove(poolIndex);
        } else { //Deck Selected.
            pool.add(deckSelected);
            deck.remove(deckIndex);
        }
        parseLeft();
        parseRight();
    }
    public void switchMode() {
        mode = !mode;
    }
    public void finish() { // WIP.
        for(int nav=0; nav<deck.size(); nav++) {
            deckResult.addCardMaster(deck.get(nav));
        }
        saveResult.setPlayerDeck(deckResult);
        saveResult.setRivalDeck(getRandomDeck(false));
        //saveDAO.write(saveResult);

        gameResult = new Game(saveResult.getID(), saveResult.getPlayerDeck() , saveResult.getRivalDeck());

    }
//Helpers:
    private int nearestIndex(SortedLinkedList<Card> cards, Card target) {
        int bestIndex = 0;
        int bestValueDif = Integer.MAX_VALUE;
        int bestSuitDif = Integer.MAX_VALUE;

        for(int nav = 0; nav < cards.size(); nav++) {
            Card candidate = cards.get(nav);
            int valueDif = Math.abs(candidate.getValue() - target.getValue());
            int suitDif = Math.abs(candidate.getSuit() - target.getSuit());
            if(valueDif < bestValueDif || ((valueDif == bestValueDif) && (suitDif < bestSuitDif))) {
                bestIndex = nav;
                bestValueDif = valueDif;
                bestSuitDif = suitDif;
            }
        }
        return bestIndex;
    }
    private void refreshDeckArray() {
        for(int offset = -3; offset <= 3; offset++) {
            int index = Math.floorMod(deckIndex + offset, deck.size());
            deckArray[offset + 3] = deck.get(index);
        }
        deckSelected = deck.get(deckIndex);
    }
    private void refreshPoolArray() {
        for(int offset = -3; offset <= 3; offset++) {
            int index = Math.floorMod(poolIndex + offset, pool.size());
            poolArray[offset + 3] = pool.get(index);
        }
        poolSelected = pool.get(poolIndex);
    }
    private Deck getRandomDeck(Boolean isPlayer) { // WIP.
        Deck result = new Deck(saveResult.getID(), isPlayer);
        for(int nav = 0; nav < 40; nav++) {
            int cardMasterID = ((int)(Math.random()*54)+1);
            Card card = cardDAO.readMaster(new Card(deckResult.getID(), cardMasterID));

            if(card.isCourt()) { // Only temporary until RivalActor can properly use face cards.
                nav--;
            } else {
                result.addCardMaster(card);
            }
        }
        return result;
    }
}