package blackjack.modele;

import cartes.players.AbstractPlayer;

public class Dealer extends AbstractPlayer{
    
    public Dealer(HandBlackJack hand){
        super("BotDealer",hand);
    }

    @Override
    public int chooseMove(){
    }
}