package cartes.players;
import cartes.cards.*;
import cartes.token.*;

public abstract class Player {
    protected String name;
    protected Hand hand;
    protected Token betToken;

    //constructeur 
    public Player(String name, Hand hand){
        this.name = name;
        this.hand = hand;
        this.betToken = null;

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

    public Token getBetToken(){
        return this.betToken;
    }

    public setBetToken(Token token){
        this.betToken = token;
    }

    @Override
    public String toString(){
        return "Joueur : "+this.name +",main : "+ hand.toString();
    }


}