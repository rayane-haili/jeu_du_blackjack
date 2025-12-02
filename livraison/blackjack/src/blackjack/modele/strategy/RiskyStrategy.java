package blackjack.modele.strategy;
import cartes.players.Player;
import blackjack.modele.BlackjackHand;

/**
 * Stratégie risquée pour une IA au blackjack
 */
public class RiskyStrategy implements AIStrategy{

    /**
     * Décide de tirer une carte tant que les points sont inférieurs à 19
     */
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

    /**
     * Représentation textuelle de la stratégie
     */
    @Override
    public String toString(){
        return "Risky Strategy";
    }

}