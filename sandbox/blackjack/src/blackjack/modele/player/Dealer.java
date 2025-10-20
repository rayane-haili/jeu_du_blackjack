package blackjack.modele.player;

import blackjack.modele.BlackjackHand;
import cartes.cards.Carte;
import cartes.players.Player;
import cartes.token.Wallet;

public class Dealer extends Player{
    public static final int HIT = 1;
    public static final int STAND =2;
    
    
    public Dealer(BlackjackHand hand){
        super("Dealer",hand,new Wallet());
    }
    public void AllVisible(){
        for(Carte carte : this.getHand().getCards()){
            carte.setIsVisible(true);

        }
    }
    @Override
    public int chooseMove(){
        BlackjackHand hand = (BlackjackHand) this.getHand();
        int points = hand.getPoints();
        if(points <17){
            return HIT;
        }
        else{
            return STAND;
        }
    }
}