package comp296.caravan.LogicObject;
import java.util.UUID;

public class Game {
    private final String ID;
    private final String saveID;
    private final int gameNumber;
    private final Deck deck_Player;
    private final Deck deck_Rival;
    private Hand hand_Player;
    private Hand hand_Rival;
    private Track track_NL;
    private Track track_NM;
    private Track track_NR;
    private Track track_SL;
    private Track track_SM;
    private Track track_SR;
    private boolean isActive;
    private boolean isVictory;

    public Game(String saveID, int gameNumber, Deck deck_Player, Deck deck_Rival) {
        ID = UUID.randomUUID().toString().replace("-", "");
        this.saveID = saveID;
        this.gameNumber = gameNumber;
        this.deck_Player = deck_Player;
        this.deck_Rival = deck_Rival;
        hand_Player = new Hand(ID, true);
        hand_Rival = new Hand(ID, false);
        track_NL = new Track(ID, 1);
        track_NM = new Track(ID, 2);
        track_NR = new Track(ID, 3);
        track_SL = new Track(ID, 4);
        track_SM = new Track(ID, 5);
        track_SR = new Track(ID, 6);
        isActive = true;
        isVictory = false;
    }
    public Game(String ID, String saveID, int gameNumber, Deck deck_Player, Deck deck_Rival) {
        this.ID = ID;
        this.saveID = saveID;
        this.gameNumber = gameNumber;
        this.deck_Player = deck_Player;
        this.deck_Rival = deck_Rival;
        hand_Player = new Hand(ID, true);
        hand_Rival = new Hand(ID, false);
        track_NL = new Track(ID, 1);
        track_NM = new Track(ID, 2);
        track_NR = new Track(ID, 3);
        track_SL = new Track(ID, 4);
        track_SM = new Track(ID, 5);
        track_SR = new Track(ID, 6);
        isActive = true;
        isVictory = false;
    }
    public String getID() {
        return ID;
    }
    public String getSaveID(){
        return saveID;
    }
//Game Logic Methods:

}