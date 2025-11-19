package cartes.players;
import cartes.cards.*;
import cartes.token.*;

/**
 * Classe abstraite representant un joueur dans un jeu de cartes.
 */
public abstract class Player {
    protected String name;
    protected Hand hand;
    protected Token betToken;
    protected Wallet wallet;

    /**
     * Constructeur de la classe Player.
     * @param name Le nom du joueur.
     * @param hand La main du joueur.
     */
    public Player(String name, Hand hand){
        this.name = name;
        this.hand = hand;
        this.betToken = null;
        this.wallet = null;//aucun wallet

    }

    /**
     * Methode abstraite pour choisir un coup.
     */
    public abstract int chooseMove();
    
    /**
     * Getter pour le nom du joueur.
     */
    public String getName(){
        return this.name;
    }

    /**
     * Setter pour le nom du joueur.
     */
    public void setName(String name){
        this.name = name;
    }

    /**
     * Getter pour la main du joueur.
     */
    public Hand getHand(){
        return this.hand;
    }

    /**
     * Getter pour le jeton de mise du joueur.
     */
    public Token getBetToken(){
        return this.betToken;
    }

    /**
     * Setter pour le jeton de mise du joueur.
     */
    public void setBetToken(Token token){
        this.betToken = token;
    }

    /**
     * Methode pour retirer le jeton de mise du joueur.
     */
    public void clearBetToken(){
        this.betToken = null;
    }

    /**
     * getter pour le wallet du joueur.
     */
    public Wallet getWallet(){
        return this.wallet;
    }

    @Override
    public String toString(){
        return "Joueur : "+this.name +",main : "+ hand.toString();
    }


}