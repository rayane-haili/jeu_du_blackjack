package blackjack.modele.player;

import static org.junit.Assert.*;
import org.junit.Test;
import blackjack.modele.BlackjackHand;
import cartes.token.Wallet;

public class HumanTest {

    @Test
    public void testConstructorInitializesWallet() {
        Human h = new Human("Bob", new BlackjackHand());

        assertNotNull(h.getWallet());
        assertTrue(h.getWallet() instanceof Wallet);
        assertTrue(h.getWallet().getSum() > 0); // jetons initiaux
    }

    @Test
    public void testConstants() {
        assertEquals(1, Human.HIT);
        assertEquals(2, Human.STAND);
    }

    @Test
    public void testNameIsStored() {
        Human h = new Human("Alice", new BlackjackHand());
        assertEquals("Alice", h.getName());
    }

    // chooseMove non testé : interaction utilisateur

    // à retirer si on ne veut pas tester l'interaction utilisateur
   @Test
    public void testChooseMoveHit() {
        // sauvegarde des flux
        java.io.InputStream originalIn = System.in;
        java.io.PrintStream originalOut = System.out;

        // simulation input
        System.setIn(new java.io.ByteArrayInputStream("1\n".getBytes()));

        // capture output (silencieux)
        System.setOut(new java.io.PrintStream(new java.io.ByteArrayOutputStream()));

        Human h = new Human("Bob", new BlackjackHand());
        assertEquals(Human.HIT, h.chooseMove());

        // restauration des flux
        System.setIn(originalIn);
        System.setOut(originalOut);
    }

    @Test
    public void testChooseMoveStand() {
        java.io.InputStream originalIn = System.in;
        java.io.PrintStream originalOut = System.out;

        System.setIn(new java.io.ByteArrayInputStream("2\n".getBytes()));
        System.setOut(new java.io.PrintStream(new java.io.ByteArrayOutputStream()));

        Human h = new Human("Bob", new BlackjackHand());
        assertEquals(Human.STAND, h.chooseMove());

        System.setIn(originalIn);
        System.setOut(originalOut);
    }

}
