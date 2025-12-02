package blackjack.modele.strategy;
import cartes.players.Player;
import blackjack.modele.BlackjackHand;
import java.util.Random;

/**
 * Stratégie aléatoire pour une IA au blackjack 
 */
public class RandomStrategy implements AIStrategy{
    private final Random random = new Random();

    /**
     * Décide aléatoirement de tirer une carte ou de rester
     * @param hand la main actuelle du joueur
     * @return HIT ou STAND
     */
    @Override
    public int decideMove(BlackjackHand hand){
        boolean choice = random.nextBoolean();
        //50% chance to hit or stand comme dans une piece lancée
        //face ou pile
        if(choice){
            return HIT;
        }
        else{
            return STAND;
        }
    }

    /**
     * Représentation textuelle de la stratégie
     */
    @Override
    public String toString(){
        return "Random Strategy";
    }

}