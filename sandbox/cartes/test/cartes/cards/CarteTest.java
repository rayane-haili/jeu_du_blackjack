package cartes.cards;

import static org.junit.Assert.*;
import org.junit.Test;

public class CarteTest {

    @Test
    public void testConstructorAndGetters() {
        Carte c = new Carte("AS", "♠");
        assertEquals("AS", c.getValue());
        assertEquals("♠", c.getColor());
        assertTrue(c.getIsVisible());
    }

    @Test
    public void testSetVisibility() {
        Carte c = new Carte("10", "♥");
        c.setIsVisible(false);
        assertFalse(c.getIsVisible());
    }

    @Test
    public void testToString() {
        Carte c = new Carte("K", "♦");
        assertEquals("K ♦", c.toString());
    }

    @Test
    public void testGetFormatName() {
        assertEquals("ASS", new Carte("AS","♠").getFormatName());
        assertEquals("10H", new Carte("10","♥").getFormatName());
        assertEquals("JD", new Carte("J","♦").getFormatName());
        assertEquals("QC", new Carte("Q","♣").getFormatName());
    }
}
