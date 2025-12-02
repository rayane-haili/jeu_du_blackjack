package cartes.cards;

import static org.junit.Assert.*;
import org.junit.Test;

public class HandTest {

    @Test
    public void testAddCardVisible() {
        Hand h = new Hand();
        Carte c = new Carte("AS","♠");
        h.addCard(c,true);
        assertEquals(1,h.getCards().size());
        assertTrue(c.getIsVisible());
    }

    @Test
    public void testAddCardHidden() {
        Hand h = new Hand();
        Carte c = new Carte("10","♥");
        h.addCard(c,false);
        assertFalse(c.getIsVisible());
    }

    @Test
    public void testDeleteCard() {
        Hand h = new Hand();
        Carte c = new Carte("5","♣");
        h.addCard(c,true);
        h.deleteCard(c);
        assertEquals(0,h.getCards().size());
    }

    @Test
    public void testClearHand() {
        Hand h = new Hand();
        h.addCard(new Carte("K","♦"),true);
        h.clearHand();
        assertTrue(h.getCards().isEmpty());
    }

    @Test
    public void testToStringHidden() {
        Hand h = new Hand();
        Carte c = new Carte("Q","♣");
        h.addCard(c,false);
        assertEquals("[******]", h.toString());
    }
}
