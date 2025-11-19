package blackjack.modele.player;
import blackjack.modele.strategy.AIStrategy;
import blackjack.modele.BlackjackHand;
import cartes.players.Player;
import cartes.token.Wallet;

/**
 * Classe représentant un joueur IA dans le jeu de BlackJack.
 * Elle hérite de la classe Player et utilise une stratégie d'IA pour décider de ses actions.
 */
public class AIPlayer extends Player{

    private AIStrategy strategy;
    public boolean stood = false;

    public AIPlayer(String name, BlackjackHand hand , AIStrategy strategy){
        super(name, hand);
        this.strategy = strategy;
        this.wallet = new Wallet(true);
    }
    
    /**
     * Définit la stratégie d'IA pour le joueur.
     */
    public void setStrategy(AIStrategy strategy){
        this.strategy = strategy;
    }

    /**
     * Retourne la stratégie d'IA actuelle du joueur.
     */
    public AIStrategy getStrategy(){
        return this.strategy;
    }

    /**
     * Décide du coup à jouer (tirer ou rester) en fonction de la stratégie d'IA.
     */
    public int chooseMove(){
        BlackjackHand hand = (BlackjackHand) this.getHand();
        return strategy.decideMove(hand);
    }

    /**
     * Indique si le joueur a choisi de rester.
     */
    public boolean hasStood(){
        return stood;
    }

    public void stand(){
        this.stood = true;
    }

}