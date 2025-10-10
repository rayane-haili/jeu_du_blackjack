package blackjack.modele.player;

import blackjack.modele.BlackjackHand;
import cartes.players.AbstractPlayer;

public class Dealer extends AbstractPlayer{
    
    public Dealer(BlackjackHand hand){
        super("BotDealer",hand);
    }

    @Override
    public int chooseMove(){
        return 0;
    }
}