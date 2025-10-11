package cartes.players;
import cartes.cards.Hand;

public abstract class Player {
    String name;
    Hand hand;

    //constructeur 
    public Player(String name, Hand hand){
        this.name = name;
        this.hand = hand;
    }

    //methode abstraite a redefinir dans les sous classes
    public abstract int chooseMove();
    
    //
    public String getName(){
        return this.name;
    }

    public Hand getHand(){
        return this.hand;
    }

    @Override
    public String toString(){
        return "Joueur : "+this.name +",main : "+ hand.toString();
    }
}