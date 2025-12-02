package cartes.token;

import static org.junit.Assert.*;
import org.junit.Test;

public class WalletTest {

    @Test
    public void testInitialTokens() {
        Wallet w = new Wallet(true);
        assertEquals(5, w.getTokens().size());
    }

    @Test
    public void testSum() {
        Wallet w = new Wallet(true);
        assertEquals(1+2+3+5+10, w.getSum());
    }

    @Test
    public void testAddToken() {
        Wallet w = new Wallet(false);
        Token t = new Token(7,true);
        w.addToken(t);
        assertTrue(w.getTokens().contains(t));
    }

    @Test
    public void testClearWallet() {
        Wallet w = new Wallet(true);
        w.clearWallet();
        assertTrue(w.getTokens().isEmpty());
    }
}
