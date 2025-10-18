package blackjack.modele.strategy;
import carte.players.Player;
import blackjack.modele.BlackjackHand;

public class SmartStrategy implements AIStrategy{

    @Override
    public int decideMove(BlackjackHand hand){
        int points = hand.getPoints();

        if(points < 17){
            return Player.HIT;
        }
        else if(points < 20){
            double chance = Math.random();
            if(chance < 0.3){
                return Player.HIT;
            }
            else{
                return Player.STAND;
            }
        }
        else{
            return Player.STAND;
        }
    }
}