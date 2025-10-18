package blackjack.modele.strategy;
import blackjack.modele.BlackjackHand;

public interface AIStrategy{
    public int decideMove(BlackjackHand hand);
}