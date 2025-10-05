package blackjack.modele;

import cartes.players.AbstractPlayer;

public class HumanPlayer extends AbstractPlayer{
    
    public HumanPlayer(String name, HandBlackJack hand){
        super(name,hand);
    }

    @Override
    public int chooseMove(){
    }
}