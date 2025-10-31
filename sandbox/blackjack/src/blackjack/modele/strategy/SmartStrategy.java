package blackjack.modele.strategy;
import cartes.players.Player;
import blackjack.modele.BlackjackHand;

public class SmartStrategy implements AIStrategy{

    @Override
    public int decideMove(BlackjackHand hand){
        int points = hand.getPoints();

        if(points < 17){
            return HIT;
        }
        else if(points < 20){
            double chance = Math.random();
            if(chance < 0.3){
                return HIT;
            }
            else{
                return STAND;
            }
        }
        else{
            return STAND;
        }
    }

    @Override
    public String toString(){
        return "Smart Strategy";
    }
}