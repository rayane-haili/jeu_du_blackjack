package cartes.players;
import cartes.cards.*;
import cartes.token.*;

public abstract class Player {
    protected String name;
    protected Hand hand;
    protected Token betToken;
    protected Wallet wallet;

    //constructeur 
    public Player(String name, Hand hand){
        this.name = name;
        this.hand = hand;
        this.betToken = null;
        this.wallet = null;//aucun wallet

    }

    //methode abstraite a redefinir dans les sous classes
    public abstract int chooseMove();
    
    //
    public String getName(){
        return this.name;
    }

    public void setName(String name){
        this.name = name;
    }


    public Hand getHand(){
        return this.hand;
    }

    public Token getBetToken(){
        return this.betToken;
    }

    public void setBetToken(Token token){
        this.betToken = token;
    }

    public void clearBetToken(){
        this.betToken = null;
    }

    public Wallet getWallet(){
        return this.wallet;
    }

    @Override
    public String toString(){
        return "Joueur : "+this.name +",main : "+ hand.toString();
    }


}