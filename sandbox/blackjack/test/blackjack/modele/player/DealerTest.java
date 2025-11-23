package blackjack.modele.player;

import static org.junit.Assert.*;
import org.junit.Test;
import blackjack.modele.BlackjackHand;
import cartes.cards.Carte;

public class DealerTest {

    @Test
    public void testDealerHitsBelow17() {
        BlackjackHand hand = new BlackjackHand();
        Dealer dealer = new Dealer(hand);

        hand.addCard(new Carte("8","♠"), true);
        hand.addCard(new Carte("7","♣"), true);

        assertEquals(Dealer.HIT, dealer.chooseMove());
    }

    @Test
    public void testDealerStandsAt17() {
        BlackjackHand hand = new BlackjackHand();
        Dealer dealer = new Dealer(hand);

        hand.addCard(new Carte("10","♠"), true);
        hand.addCard(new Carte("7","♣"), true);

        assertEquals(Dealer.STAND, dealer.chooseMove());
    }
}
