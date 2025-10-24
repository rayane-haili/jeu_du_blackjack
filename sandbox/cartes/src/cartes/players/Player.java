package cartes.players;
import cartes.cards.*;
import cartes.token.Wallet;

public abstract class Player {
    String name;
    Hand hand;
    Wallet wallet;
    Wallet betWallet;


    //constructeur 
    public Player(String name, Hand hand,Wallet wallet){
        this.name = name;
        this.hand = hand;
        this.wallet = wallet;
        this.betWallet = new Wallet();
        this.betWallet.clearWallet();

    }

    //methode abstraite a redefinir dans les sous classes
    public abstract int chooseMove();
    
    //
    public String getName(){
        return this.name;
    }
    public Wallet getBetWallet(){
        return this.betWallet;
    }

    public Hand getHand(){
        return this.hand;
    }

    public Wallet getWallet(){
        return this.wallet;
    }

    @Override
    public String toString(){
        return "Joueur : "+this.name +",main : "+ hand.toString();
    }


}