package blackjack.modele.strategy;

import static org.junit.Assert.*;
import org.junit.Test;
import blackjack.modele.BlackjackHand;
import cartes.cards.Carte;

public class RiskyStrategyTest {

    @Test
    public void testHitUnder19() {
        BlackjackHand hand = new BlackjackHand();
        hand.addCard(new Carte("8","♠"), true);
        hand.addCard(new Carte("9","♣"), true); // 17

        AIStrategy s = new RiskyStrategy();

        assertEquals(AIStrategy.HIT, s.decideMove(hand));
    }

    @Test
    public void testStandAt19OrMore() {
        BlackjackHand hand = new BlackjackHand();
        hand.addCard(new Carte("10","♠"), true);
        hand.addCard(new Carte("9","♣"), true); // 19

        AIStrategy s = new RiskyStrategy();

        assertEquals(AIStrategy.STAND, s.decideMove(hand));
    }
}
