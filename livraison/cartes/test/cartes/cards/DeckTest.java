package cartes.cards;

import static org.junit.Assert.*;
import org.junit.Test;

public class DeckTest {

    @Test
    public void testInitializationSize() {
        Deck d = new Deck();
        assertEquals(52, d.getSize());
    }

    @Test
    public void testDrawCard() {
        Deck d = new Deck();
        Carte c = d.DrawCard();
        assertNotNull(c);
        assertEquals(51, d.getSize());
    }

    @Test
    public void testDrawFromEmptyDeck() {
        Deck d = new Deck();
        for(int i = 0; i < 52; i++)
            d.DrawCard();

        assertNull(d.DrawCard());
    }

    @Test
    public void testAddCard() {
        Deck d = new Deck();
        Carte c = new Carte("AS","♠");
        d.addCard(c);
        assertEquals(53, d.getSize());
        assertTrue(d.getCards().contains(c));
    }

    @Test
    public void testReinitialize() {
        Deck d = new Deck();
        d.DrawCard();
        d.reinitialize();
        assertEquals(52, d.getSize());
    }
}
