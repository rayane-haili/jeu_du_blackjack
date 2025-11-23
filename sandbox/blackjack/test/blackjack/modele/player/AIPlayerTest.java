package blackjack.modele.player;

import static org.junit.Assert.*;
import org.junit.Test;
import blackjack.modele.BlackjackHand;
import blackjack.modele.strategy.AIStrategy;

public class AIPlayerTest {

    @Test
    public void testChooseMoveDelegatesToStrategy() {
        BlackjackHand hand = new BlackjackHand();

        AIStrategy strategy = h -> AIStrategy.HIT;

        AIPlayer ai = new AIPlayer("IA", hand, strategy);

        assertEquals(AIStrategy.HIT, ai.chooseMove());
    }
}
