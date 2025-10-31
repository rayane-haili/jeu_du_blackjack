package blackjack.modele.strategy;
import cartes.players.Player;
import blackjack.modele.BlackjackHand;

public class RiskyStrategy implements AIStrategy{

    @Override
    public int decideMove(BlackjackHand hand){
        int points = hand.getPoints();

        if(points < 19){
            return HIT;
        }
        else{
            return STAND;
        }
    }

    @Override
    public String toString(){
        return "Risky Strategy";
    }

}