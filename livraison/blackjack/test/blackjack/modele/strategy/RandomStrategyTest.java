package blackjack.modele.strategy;

import static org.junit.Assert.*;
import org.junit.Test;
import blackjack.modele.BlackjackHand;

public class RandomStrategyTest {

    @Test
    public void testRandomReturnsValidMove() {
        RandomStrategy s = new RandomStrategy();
        int res = s.decideMove(new BlackjackHand());

        assertTrue(res == AIStrategy.HIT || res == AIStrategy.STAND);
    }
}
