package blackjack.modele.strategy;

import static org.junit.Assert.*;
import org.junit.Test;
import blackjack.modele.BlackjackHand;
import cartes.cards.Carte;

public class SmartStrategyTest {

    @Test
    public void testHitUnder17() {
        BlackjackHand hand = new BlackjackHand();
        hand.addCard(new Carte("8","♠"), true);
        hand.addCard(new Carte("8","♣"), true); // 16

        AIStrategy s = new SmartStrategy();

        assertEquals(AIStrategy.HIT, s.decideMove(hand));
    }

    @Test
    public void testStandAt20OrMore() {
        BlackjackHand hand = new BlackjackHand();
        hand.addCard(new Carte("10","♠"), true);
        hand.addCard(new Carte("K","♣"), true); // 20

        AIStrategy s = new SmartStrategy();

        assertEquals(AIStrategy.STAND, s.decideMove(hand));
    }
}
