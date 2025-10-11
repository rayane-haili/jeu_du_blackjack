package blackjack.modele.player;

import blackjack.modele.BlackjackHand;
import cartes.players.Player;

public class Dealer extends Player{
    
    public Dealer(BlackjackHand hand){
        super("BotDealer",hand);
    }

    @Override
    public int chooseMove(){
        return 0;
    }
}