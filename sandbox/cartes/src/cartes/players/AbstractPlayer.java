package cartes.players;
import cartes.cards.Hand;

public abstract class AbstractPlayer {
    String nom;
    Hand hand;

    //constructeur 
    public AbstractPlayer(String nom, Hand hand){
        this.nom=nom;
        this.hand = hand;
    }

    //methode abstraite a redefinir dans les sous classes
    public abstract int chooseMove();
    
    //
    public String getNom(){
        return this.nom;
    }

    public Hand getHand(){
        return this.hand;
    }

    @Override
    public String toString(){
        return "Joueur : "+this.nom+",main : "+hand.toString();
    }
}