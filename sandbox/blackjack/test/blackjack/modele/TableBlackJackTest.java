package blackjack.modele;

import static org.junit.Assert.*;
import org.junit.Test;
import cartes.cards.Carte;
import cartes.token.Token;

public class TableBlackJackTest {

    @Test
    public void testDistributeTwoCards() {
        TableBlackJack table = new TableBlackJack();

        boolean ok = table.distributeTwoCards();

        assertTrue(ok);
        assertEquals(2, table.getHuman().getHand().getCards().size());
        assertEquals(2, table.getAIPlayer().getHand().getCards().size());
        assertEquals(2, table.getDealer().getHand().getCards().size());
    }

    @Test
    public void testAIPlaceBet() {
        TableBlackJack table = new TableBlackJack();
        boolean ok = table.AIPlaceBet();

        assertTrue(ok);
        assertNotNull(table.getAIPlayer().getBetToken());
    }

    @Test
    public void testHumanPlaceBet() {
        TableBlackJack table = new TableBlackJack();

        boolean ok = table.humanPlaceBet(1);

        assertTrue(ok);
        assertNotNull(table.getHuman().getBetToken());
    }

    @Test
    public void testIsPlayerBroke() {
        TableBlackJack table = new TableBlackJack();
        table.getHuman().getWallet().getTokens().clear();

        assertTrue(table.isPlayerBroke(table.getHuman()));
    }

    @Test
    public void testResetPlayersWallet() {
        TableBlackJack table = new TableBlackJack();
        table.getHuman().getWallet().getTokens().clear();

        table.resetPlayersWallet();

        assertFalse(table.isPlayerBroke(table.getHuman()));
    }

    @Test
    public void testGetWinnersHumanWins() {
        TableBlackJack table = new TableBlackJack();

        table.getHuman().getHand().addCard(new Carte("10","♠"), true);
        table.getHuman().getHand().addCard(new Carte("10","♣"), true);

        table.getDealer().getHand().addCard(new Carte("5","♦"), true);
        table.getDealer().getHand().addCard(new Carte("5","♣"), true);

        assertTrue(table.getWinners().contains(table.getHuman()));
    }

    @Test
    public void testGetWinnersDealerWins() {
        TableBlackJack table = new TableBlackJack();

        table.getDealer().getHand().addCard(new Carte("10","♠"), true);
        table.getDealer().getHand().addCard(new Carte("10","♣"), true);

        assertTrue(table.getWinners().contains(table.getDealer()));
    }

    @Test
    public void testGetWinnersTie() {
        TableBlackJack table = new TableBlackJack();

        table.getHuman().getHand().addCard(new Carte("10","♠"), true);
        table.getHuman().getHand().addCard(new Carte("10","♣"), true);

        table.getDealer().getHand().addCard(new Carte("10","♦"), true);
        table.getDealer().getHand().addCard(new Carte("10","♥"), true);

        assertTrue(table.getWinners().contains(table.getDealer()));
    }

    @Test
    public void testFinalizeBetsWin() {
        TableBlackJack table = new TableBlackJack();
        table.humanPlaceBet(1);

        table.getHuman().getHand().addCard(new Carte("10","♠"), true);
        table.getHuman().getHand().addCard(new Carte("10","♣"), true);

        table.getDealer().getHand().addCard(new Carte("5","♦"), true);
        table.getDealer().getHand().addCard(new Carte("5","♣"), true);

        table.finalizeBets();

        assertFalse(table.getGameMessages().isEmpty());
        assertTrue(table.getGameMessages().get(0).contains("gagne"));
    }

    @Test
    public void testFinalizeBetsTie() {
        TableBlackJack table = new TableBlackJack();
        table.humanPlaceBet(1);

        table.getHuman().getHand().addCard(new Carte("10","♠"), true);
        table.getHuman().getHand().addCard(new Carte("10","♣"), true);

        table.getDealer().getHand().addCard(new Carte("10","♦"), true);
        table.getDealer().getHand().addCard(new Carte("10","♥"), true);

        table.finalizeBets();

        assertTrue(table.getGameMessages().get(0).contains("égalité"));
    }

    @Test
    public void testFinalizeBetsLose() {
        TableBlackJack table = new TableBlackJack();
        table.humanPlaceBet(1);

        table.getHuman().getHand().addCard(new Carte("5","♠"), true);
        table.getHuman().getHand().addCard(new Carte("5","♣"), true);

        table.getDealer().getHand().addCard(new Carte("10","♦"), true);
        table.getDealer().getHand().addCard(new Carte("10","♥"), true);

        table.finalizeBets();

        assertTrue(table.getGameMessages().get(0).contains("perd"));
    }

    @Test
    public void testFinalizeBetsWinWalletChanges() {
        TableBlackJack table = new TableBlackJack();
        int before = table.getHuman().getWallet().getSum();
        table.humanPlaceBet(1);

        table.getHuman().getHand().addCard(new Carte("10","♠"), true);
        table.getHuman().getHand().addCard(new Carte("10","♣"), true);
        table.getDealer().getHand().addCard(new Carte("5","♦"), true);
        table.getDealer().getHand().addCard(new Carte("5","♣"), true);

        table.finalizeBets();

        assertTrue(table.getHuman().getWallet().getSum() > before);
    }

    @Test
    public void testReboot() {
        TableBlackJack table = new TableBlackJack();
        table.distributeTwoCards();
        table.reboot();

        assertEquals(0, table.getHuman().getHand().getCards().size());
        assertEquals(0, table.getAIPlayer().getHand().getCards().size());
        assertEquals(0, table.getDealer().getHand().getCards().size());
    }
}
