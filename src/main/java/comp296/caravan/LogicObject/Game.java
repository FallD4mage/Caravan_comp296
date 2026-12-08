package comp296.caravan.LogicObject;

import java.util.UUID;

public class Game {
    private final String ID;
    private final String saveID;
    private final Deck playerDeck;
    private final Deck rivalDeck;
    private Hand playerHand;
    private Hand rivalHand;
    private Track[] tracks = new Track[6];
    private int[] values = new int[6];
    private int[] margins = new int[6];
    private int turn = 0;

    private Track trackSelected;
    private int playerInitialTrack = 3;
    private int rivalInitialTrack = -1;

    public Game(String saveID, Deck playerDeck, Deck rivalDeck) { //Fresh Constructor.
        ID = UUID.randomUUID().toString().replace("-", "");
        this.saveID = saveID;
        this.playerDeck = playerDeck;
        this.rivalDeck = rivalDeck;
        playerHand = new Hand(ID, true);
        rivalHand = new Hand(ID, false);

        for(int nav = 0; nav < 6; nav++) {
            tracks[nav] = new Track(ID, nav+1);
        }
    }
    public Game(String ID, String saveID, Deck playerDeck, Deck rivalDeck) { //Load Constructor.
        this.ID = ID;
        this.saveID = saveID;
        this.playerDeck = playerDeck;
        this.rivalDeck = rivalDeck;
        playerHand = new Hand(ID, true);
        rivalHand = new Hand(ID, false);

        for(int nav = 0; nav < 6; nav++) {
            tracks[nav] = new Track(ID, nav);
        }
    }
    public String getID() { return ID; }

    public String getSaveID() { return saveID; }
//Accessors:
    public Track[] getTracks() { return tracks; }

    public int[] getValues() { return values; }

    public Hand getPlayerHand() { return playerHand; }

    public Hand getRivalHand() { return rivalHand; }

    public int getTurn() { return turn; }

//Initial Track Methods:
    public boolean isPlayerInitial() { return playerInitialTrack < 6; }

    public boolean isRivalInitial() { return rivalInitialTrack < 2; }

    public int getNextPlayerInitial() { return isPlayerInitial() ? playerInitialTrack + 1 : -1; }

    public int getNextRivalInitial() { return isRivalInitial() ? rivalInitialTrack + 1 : -1; }

//Game Logic Methods:
    public void beginGame() { // Modify to ensure 3 numerical cards in each starting hand?
        playerDeck.realize();
        playerDeck.shuffle();
        for(int run = 0; run < 8; run++) {
            drawCard(true);
        }
        playerHand.refreshArray();
        rivalDeck.realize();
        rivalDeck.shuffle();
        for(int run = 0; run < 8; run++) {
            drawCard(false);
        }
        rivalHand.refreshArray();
    }
    public int endTurn() {
        turn ++;
        int playerScore = 0;
        int rivalScore = 0;
        // Legion Tracks:
        if(margins[0] != margins[3]) {
            int legion = Math.max(margins[0], margins[3]);
            if(legion == margins[3]) {
                playerScore++;
            } else {
                rivalScore++;
            }
        }
        // Mojave Tracks:
        if(margins[1] != margins[3]) {
            int mojave = Math.max(margins[1], margins[4]);
            if(mojave == margins[4]) {
                playerScore++;
            } else {
                rivalScore++;
            }
        }
        // Rangers Tracks:
        if(margins[2] != margins[5]) {
            int rangers = Math.max(margins[2], margins[5]);
            if(rangers == margins[5]) {
                playerScore++;
            } else {
                rivalScore++;
            }
        }
        int victorScore = Math.max(playerScore, rivalScore);
        if(victorScore > 1) {
            if(victorScore == playerScore) {
                return 1; // Player Wins!
            } else {
                return 2; // Rival Wins!
            }
        } else {
            if(rivalHand.getCount() == 0) {
                return 1; // Player Wins!
            } else if(playerHand.getCount() == 0) {
                return 2; // Rival Wins!
            } else {
                return 0; // Game Continues.
            }
        }
    }
    public void discardCard(boolean isPlayer) {
        if(isPlayer) {
            playerHand.removeSelected();
            drawCard(true);
        } else {
            rivalHand.removeSelected();
            drawCard(false);
        }
    }
    public boolean playerDiscardTrack() {
        int index = updateSelected();
        if(index < 3) {
            return false;
        } else {
            trackSelected.clear();
            drawCard(true);
        }
        updateValues();
        return true;
    }
    public boolean rivalDiscardTrack(int trackIndex) {
        if(trackIndex > 2) {
            return false;
        } else {
            tracks[trackIndex].clear();
            drawCard(false);
        }
        return true;
    }
    public boolean playerPlaceCard() {
        boolean success = false;
        int index = updateSelected();
        Card card = playerHand.getSelected();
        if(card.isCourt()) { // Check for face card.
            success = trackSelected.playerAttachFace(card);
        } else {
            if(index < 3) {
                return false;
            }
            success = trackSelected.addCard(card);
        }
        if(success) {
            playerHand.removeSelected();
            updateValues();
            if(isPlayerInitial()) {
                playerInitialTrack++;
            } else {
                drawCard(true);
            }
        }
        System.out.println(success);
        return success;
    }
    public boolean rivalPlaceCard(Track track, TrackRow row) {
        boolean success = false;
        Card card = rivalHand.getSelected();
        if(card.isCourt()) { // Check for face card.
            success = track.rivalAttachFace(card, row);
        } else {
            if(track.getPosition() > 2) {
                return false;
            }
            success = track.addCard(card);
        }
        if(success) {
            rivalHand.removeSelected();
            updateValues();
            if(isRivalInitial()) {
                rivalInitialTrack++;
            } else {
                drawCard(false);
            }
        }
        System.out.println(success);
        return success;
    }
    public boolean rivalPlaceCard(int trackIndex) {
        boolean success = false;
        Card card = rivalHand.getSelected();
        if(!card.isCourt()) { // Check for face card, this method should never recieve one.
            if(trackIndex > 2) {
                return false;
            }
            success = tracks[trackIndex].addCard(card);
        }
        if(success) {
            rivalHand.removeSelected();
            updateValues();
            if(isRivalInitial()) {
                rivalInitialTrack++;
            } else {
                drawCard(false);
            }
        }
        System.out.println(success);
        return success;
    }
    public void applyJoker(Card card) { // WIP.
        
        if(card.getValue() == 1) { // Aces.

        } else { // Other Numerical.

        }
    }
//Helpers:
    private void drawCard(boolean isPlayer) {
        if(isPlayer) {
            Card card = playerDeck.draw();
            if(card != null) {
                playerHand.addCard(card);
            }
        } else {
            Card card = rivalDeck.draw();
            if(card != null) {
                rivalHand.addCard(card);
            }
        }
    }
    private void updateValues() {
        for(int nav = 0; nav < tracks.length; nav++) {
            values[nav] = tracks[nav].getValue();
            if(values[nav] > 20) {
                margins[nav] = 26 - values[nav];
            } else {
                margins[nav] = -1;
            }
        }
    }
    private int updateSelected() {
        trackSelected = null;
        for(int nav = 0; nav < tracks.length; nav++) {
            if(tracks[nav].isSelected()) {
                trackSelected = tracks[nav];
                return nav;
            }
        }
        return -1;
    }
}