package blackjack.modele.strategy;
import carte.players.Player;
import blackjack.modele.BlackjackHand;
import java.util.Random;

public class RandomStrategy implements AIStrategy{
    private final Random random = new Random();

    @Override
    public int decideMove(BlackjackHand hand){
        boolean choice = random.nextBoolean();
        //50% chance to hit or stand comme dans une piece lancée
        //face ou pile
        if(choice){
            return Player.HIT;
        }
        else{
            return Player.STAND;
        }
    }

}