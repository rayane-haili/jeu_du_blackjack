package cartes.token;

import static org.junit.Assert.*;
import org.junit.Test;

public class TokenTest {

    @Test
    public void testConstructorAndGetter() {
        Token t = new Token(5,true);
        assertEquals(5,t.getValue());
        assertTrue(t.getIsVisible());
    }

    @Test
    public void testVisibility() {
        Token t = new Token(2,false);
        t.setIsVisible(true);
        assertTrue(t.getIsVisible());
    }

    @Test
    public void testToString() {
        Token t = new Token(10,true);
        assertEquals("10k",t.toString());
    }
}
