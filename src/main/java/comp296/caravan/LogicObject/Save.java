package comp296.caravan.LogicObject;
import java.util.UUID;
import comp296.caravan.DataStructure.LinkedList;

public class Save {
    private final String ID;
    private final Deck deck;
    private Game activeGame;
    private LinkedList<Game> previousGames;
    private int countVictory;
    private int countDefeat;

    public Save(Deck deck){
        ID = UUID.randomUUID().toString().replace("-", "");
        this.deck = deck;
        previousGames = new LinkedList<Game>();
        countVictory = 0;
        countDefeat = 0;
    }
    public Save(String ID, Deck deck, LinkedList<Game> previous){
        this.ID = ID;
        this.deck = deck;
        previousGames = new LinkedList<Game>();
        countVictory = 0;
        countDefeat = 0;
    }
    public String getID() {
        return ID;
    }
    public Deck getDeck() {
        return deck;
    }
    public Game getActive() {
        return activeGame;
    }
    public void setActive(Game game) {
        activeGame = game;
    }
    public LinkedList<Game> getPrevious() {
        return previousGames;
    }
    public int getCountVictory() {
        return countVictory;
    }
    public int getCountDefeat() {
        return countDefeat;
    }
//Save Logic Methods:

}