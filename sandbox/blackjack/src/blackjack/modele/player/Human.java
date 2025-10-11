package blackjack.modele.player;

import blackjack.modele.BlackjackHand;
import cartes.players.Player;

public class Human extends Player{
    
    public Human(String name, BlackjackHand hand){
        super(name,hand);
    }

    @Override
    public int chooseMove(){
        return 0;
    }
}