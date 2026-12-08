package comp296.caravan.LogicObject;

import java.util.Collections;
import java.util.List;

import comp296.caravan.DataStructure.SortedLinkedList;

public class RivalActor {
    private Game game;
    private Hand hand;

    public RivalActor(Game game) {
        this.game = game;
        this.hand = game.getRivalHand();
    }
//Logic Methods:
    public void takeAction() {
        SortedLinkedList<Card> cards = hand.getCards();

        if(game.isRivalInitial()) {
            Card highest = getExtreme(true);
            Card lowest = getExtreme(false);
            if((10 - highest.getValue()) < lowest.getValue()) {
                hand.setSelected(cards.indexOf(highest));
            } else {
                hand.setSelected(cards.indexOf(lowest));
            }
            game.rivalPlaceCard(game.getNextRivalInitial());
        } else {
            Result NLResult = getBestPlacement(game.getTracks()[0]);
            Result NMResult = getBestPlacement(game.getTracks()[1]);
            Result NRResult = getBestPlacement(game.getTracks()[2]);

            Result resultPlacement = Collections.max(List.of(NLResult, NMResult, NRResult));
            if(resultPlacement.getCard() != null) {
                hand.setSelected(cards.indexOf(resultPlacement.getCard()));
                game.rivalPlaceCard(resultPlacement.getTrack(), null);
            }
        }
        //Needs modification to allow discarding if the weights of card placement aren't satisfactory.
        //Also needs modification to allow the use of face cards!
        //Also needs modification to resolve non-placement issue!
    }
//Helpers:
    private Card getExtreme(boolean polarity) {
        SortedLinkedList<Card> cards = hand.getCards();
        Card card = null;
        if(polarity) { // Highest.
           for(int nav = cards.size()-1; nav > -1; nav--) {
                card = cards.get(nav);
                if(!card.isCourt()) {
                    break;
                }
            } 
        } else { // Lowest.
            for(int nav = 0; nav < cards.size(); nav++) {
                card = cards.get(nav);
                if(!card.isCourt()) {
                    break;
                }
            }
        }
        return card;
    }
    private Result getBestPlacement(Track track) {
        Result result;
        SortedLinkedList<Card> cards = hand.getCards();

        int valueLatest = track.getLatest();
        int valueTotal = track.getValue();

        System.out.println(track.getDirection());
        if(track.getDirection() == null) { // Direction not established.
            Card cardAsc = null;
            int weightAsc = 0;
            if(valueLatest < 10) {
                for(int nav = 0; nav < cards.size(); nav++) {
                    Card cardNav = cards.get(nav);

                    if(cardNav.getValue() > valueLatest) {
                        if(!cardNav.isCourt()) {
                            cardAsc = cardNav;
                            weightAsc = 40 - (cardAsc.getValue() - valueLatest);
                        }
                        break;
                    }
                }
            }
            Card cardDesc = null;
            int weightDesc = 0;
            if(valueLatest > 1){
                for(int nav = cards.size()-1; nav > -1; nav--) {
                    Card cardNav = cards.get(nav);

                    if(cardNav.getValue() > valueLatest) {
                        if(!cardNav.isCourt()) {
                            cardDesc = cardNav;
                            weightDesc = 40 - (valueLatest - cardDesc.getValue());
                        }
                        break;
                    }
                }
            }
            if(weightAsc > weightDesc) {
                result = new Result(track, cardAsc, weightAsc);
            } else {
                result = new Result(track, cardDesc, weightDesc);
            }
        } else { // Direction established.
            Card cardBest = null;
            int weightBest = 0;
            if(track.getDirection()) { // Ascending.
                for(int nav = 0; nav < cards.size(); nav++) {
                    Card cardNav = cards.get(nav);

                    if(!cardNav.isCourt()) { // Not concerned with face cards.

                        if(cardNav.getSuit() == track.getSuit() || cardNav.getValue() > valueLatest) {
                            int marginTarget = 26 - (valueTotal + cardNav.getValue());
                            if(marginTarget < 0) { // Would overload the track, skip for consideration.
                                continue;
                            }
                            int marginLatest = cardNav.getValue() - valueLatest;
                            if(marginLatest < 0) { // Value of the card is less than the latest in the track, preferable since it creates space.
                                marginLatest *= 0.5;
                            }
                            int weightNav = 40 - (marginTarget + marginLatest);
                            if(weightNav > weightBest) {
                                cardBest = cardNav;
                                weightBest = weightNav;
                            }
                        } 
                    }
                }
            result = new Result(track, cardBest, weightBest);
            } else { // Descending.
                for(int nav = cards.size()-1; nav > -1; nav--) {
                    Card cardNav = cards.get(nav);

                    if(!cardNav.isCourt()) { // Not concerned with face cards.

                        if(cardNav.getSuit() == track.getSuit() || cardNav.getValue() < valueLatest) {
                            int marginTarget = 26 - (valueTotal + cardNav.getValue());
                            if(marginTarget < 0) { // Would overload the track, skip for consideration.
                                continue;
                            }
                            int marginLatest = cardNav.getValue() - valueLatest;
                            if(marginLatest < 0) { // Value of the card is greater than the latest in the track, preferable since it creates space.
                                marginLatest *= 0.5;
                            }
                            int weightNav = 40 - (marginTarget + marginLatest);
                            if(weightNav > weightBest) {
                                cardBest = cardNav;
                                weightBest = weightNav;
                            }
                        }
                    }
                }
            result = new Result(track, cardBest, weightBest);
            }
        }
        return result;
    }
// Nested Class:
    private static final class Result implements Comparable<Result> {
        private final Track track;
        private final Card card;
        private final int weight;

        private Result(Track track, Card card, int weight) {
            this.track = track;
            this.card = card;
            this.weight = weight;
        }
        private Track getTrack() { return track; }

        private Card getCard() { return card; }

        private int getWeight() { return weight; }

        public int compareTo(Result other) {
            if(this.weight < other.weight) {
                return -1;
            } else if(this.weight > other.weight) {
                return 1;
            } else {
                return 0;
            }
        }
    }
}