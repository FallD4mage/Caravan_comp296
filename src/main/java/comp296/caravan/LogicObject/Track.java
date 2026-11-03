package comp296.caravan.LogicObject;
import java.util.UUID;
import comp296.caravan.DataStructure.LinkedList;

public class Track {
    private final String ID;
    private final String gameID;
    private final int position;
    private LinkedList<Card> cards;
    private int count;
    private int value;

    public Track(String gameID, int position) { //Fresh Constructor.
        ID = UUID.randomUUID().toString().replace("-", "");
        this.gameID = gameID;
        this.position = position;
        cards = new LinkedList<Card>();
        count = 0;
        value = 0;
    }
    public Track(String ID, String gameID, int position) { //Load Constructor.
        this.ID = ID;
        this.gameID = gameID;
        this.position = position;
        cards = new LinkedList<Card>();
        count = 0;
        value = 0;
    }
    public String getID() {
        return ID;
    }
    public String getGameID() {
        return gameID;
    }
    public int getPosition() {
        return position;
    }
//Cards List:
    public LinkedList<Card> getCards() {
        return cards;
    }
    public void addCard(Card card) {
        cards.add(card);
        count++;
        value += card.getValue();
    }
    public int getValue() { //Needs revision to account for face cards.
        return value;
    }
    public int getCount() {
        return count;
    }
//Track Logic Methods:

}