package blackjack.modele.strategy;
import blackjack.modele.BlackjackHand;

/**
 * Interface representant une stratégie pour une IA au blackjack
 */
public interface AIStrategy{
    public static final int HIT = 1;
    public static final int STAND = 2;
    public int decideMove(BlackjackHand hand);
}