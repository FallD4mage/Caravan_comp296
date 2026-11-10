package comp296.caravan.LogicObject;
import java.util.UUID;
import comp296.caravan.DataStructure.LinkedList;

public class Save {
    private final String ID;
    private Game activeGame;
    private LinkedList<Game> previousGames;
    private int countVictory;
    private int countDefeat;

    public Save() {  //Fresh Constructor.
        ID = UUID.randomUUID().toString().replace("-", "");
        previousGames = new LinkedList<Game>();
        countVictory = 0;
        countDefeat = 0;
    }
    public Save(String ID) { //Load Constructor.
        this.ID = ID;
        previousGames = new LinkedList<Game>();
        countVictory = 0;
        countDefeat = 0;
    }
    public String getID() {
        return ID;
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
    public void addPrevious(Game game) {
        previousGames.add(game);
    }
    public int getCountVictory() {
        return countVictory;
    }
    public void incrementVictory() {
        countVictory++;
    }
    public int getCountDefeat() {
        return countDefeat;
    }
    public void incrementDefeat() {
        countDefeat++;
    }
//Save Logic Methods:

}