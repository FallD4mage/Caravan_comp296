package comp296.caravan.LogicObject;
import java.util.UUID;
import comp296.caravan.DataStructure.LinkedListSorted;

public class Hand {
    private final String ID;
    private final String gameID;
    private final boolean isPlayer;
    private LinkedListSorted<Card> cards;
    private int count;

    public Hand(String gameID, boolean isPlayer) { //Fresh Constructor.
        ID = UUID.randomUUID().toString().replace("-", "");
        this.gameID = gameID;
        this.isPlayer = isPlayer;
        cards = new LinkedListSorted<Card>();
        count = 0;
    }
    public Hand(String ID, String gameID, boolean isPlayer) { //Load Constructor.
        this.ID = ID;
        this.gameID = gameID;
        this.isPlayer = isPlayer;
        cards = new LinkedListSorted<Card>();
        count = 0;
    }
    public String getID() {
        return ID;
    }
    public String getGameID() {
        return gameID;
    }
    public boolean isPlayer() {
        return isPlayer;
    }
//Cards List:
    public LinkedListSorted<Card> getCards() {
        return cards;
    }
    public void addCard(Card card) {
        cards.add(card);
        count++;
    }
    public int getCount() {
        return count;
    }
//Hand Logic Methods:

}