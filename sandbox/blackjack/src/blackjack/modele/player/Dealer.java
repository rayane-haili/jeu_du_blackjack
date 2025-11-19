package blackjack.modele.player;

import blackjack.modele.BlackjackHand;
import cartes.cards.Carte;
import cartes.players.Player;
import cartes.token.Wallet;

/**
 * Classe représentant le dealer dans le jeu de BlackJack
 */
public class Dealer extends Player{

    public static final int HIT = 1;
    public static final int STAND =2;
    
    
    public Dealer(BlackjackHand hand){
        super("Dealer",hand);
    }

    /**
     * Rend toutes les cartes du dealer visibles
     */
    public void AllVisible(){
        for(Carte carte : this.getHand().getCards()){
            carte.setIsVisible(true);

        }
    }

    /**
     * Choisit le coup à jouer en fonction des règles du dealer
     * Le dealer doit piocher jusqu'à atteindre au moins 17 points
     */
    @Override
    public int chooseMove(){
        BlackjackHand hand = (BlackjackHand) this.getHand();
        int points = hand.getPoints();
        if(points <17){
            return HIT;
        }
        else{
            return STAND;
        }
    }
}