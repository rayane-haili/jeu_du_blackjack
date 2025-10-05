package blackjack.modele;

import cartes.players.AbstractPlayer;

public class Dealer extends AbstractPlayer{
    
    public Dealer(String name, HandBlackJack hand){
        super(name,hand);
    }

    @Override
    public int chooseMove(){
    }
}