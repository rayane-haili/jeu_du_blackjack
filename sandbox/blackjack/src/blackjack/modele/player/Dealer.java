package blackjack.modele.player;

import blackjack.modele.BlackjackHand;
import cartes.players.Player;

public class Dealer extends Player{
    public static final int HIT = 1;
    public static final int STAND =2;
    
    
    public Dealer(BlackjackHand hand){
        super("BotDealer",hand);
    }

    @Override
    public int chooseMove(){
        int points = this.getHand().getPoints();
        if(points <17){
            return HIT;
        }
        else{
            return STAND;
        }
    }
}