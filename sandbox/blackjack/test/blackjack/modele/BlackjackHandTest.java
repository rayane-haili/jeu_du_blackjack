package blackjack.modele;

import static org.junit.Assert.*;
import org.junit.Test;
import cartes.cards.Carte;

public class BlackjackHandTest {

    @Test
    public void testPointsWithNoAce() {
        BlackjackHand hand = new BlackjackHand();
        hand.addCard(new Carte("10","♠"), true);
        hand.addCard(new Carte("9","♦"), true);

        assertEquals(19, hand.getPoints());
    }

    @Test
    public void testAceAs11() {
        BlackjackHand hand = new BlackjackHand();
        hand.addCard(new Carte("AS","♠"), true);
        hand.addCard(new Carte("8","♦"), true);

        assertEquals(19, hand.getPoints());
    }

    @Test
    public void testAceBecomes1() {
        BlackjackHand hand = new BlackjackHand();
        hand.addCard(new Carte("AS","♠"), true);
        hand.addCard(new Carte("9","♦"), true);
        hand.addCard(new Carte("5","♣"), true);

        assertEquals(15, hand.getPoints());
    }
}
