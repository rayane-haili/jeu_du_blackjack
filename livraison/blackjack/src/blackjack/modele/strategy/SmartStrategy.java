package blackjack.modele.strategy;
import cartes.players.Player;
import blackjack.modele.BlackjackHand;

/**
 * Stratégie intelligente pour une IA au blackjack
 */
public class SmartStrategy implements AIStrategy{

    /**
     * Décide du coup à jouer en fonction des points actuels
     * c'est à dire : - Tirer si les points sont inférieurs à 17
     *                - Tirer avec une probabilité de 30% si les points sont entre 17 et 19
     *                - Rester si les points sont 20 ou plus
     */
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

    /**
     * Représentation textuelle de la stratégie
     */
    @Override
    public String toString(){
        return "Smart Strategy";
    }
}