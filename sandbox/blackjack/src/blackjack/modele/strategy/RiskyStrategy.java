package blackjack.modele.strategy;
import carte.players.Player;
import blackjack.modele.BlackjackHand;

public class RiskyStrategy implements AIStrategy{

    @Override
    public int decideMove(BlackjackHand hand){
        int points = hand.getPoints();

        if(points < 19){
            return Player.HIT;
        }
        else{
            return Player.STAND;
        }
    }

}