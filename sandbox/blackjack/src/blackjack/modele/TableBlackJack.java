package blackjack.modele;
import java.util.*;

import blackjack.modele.player.Dealer;
import blackjack.modele.player.Human;
import cartes.cards.*;
import cartes.players.Player;

public class TableBlackJack {
    Deck deck;
    Human human;
    Dealer dealer;
    Player currentPlayer;
    boolean isFinish;

    public TableBlackJack(){
        this.deck = new Deck();
        this.human = new Human("humain",new BlackjackHand());
        this.dealer = new Dealer(new BlackjackHand());
        this.currentPlayer = this.human;
        this.isFinish = false;
        
    }

    public boolean distributeTwoCards(){
        boolean response = true;
        for(int i=0;i<2;i++){
            if(!distributeCards(human,true)){
                response = false;
                break;
            }
            boolean visibility = (i==0);
            if(!distributeCards(dealer,visibility)){
                response = false;
                break;
            }
        }
        return response;
    }

    public boolean distributeCards(AbstractPlayer player,boolean visibility){
        Carte carte = deck.DrawCard();
        if(carte != null){
           player.getHand().addCard(carte,visibility);
           return true;
        }
        return false;
        
        
    }
    //initialiser les mains des players , clear 
     // , vider les mains, shuffle , cut puis   
    //human.gethand().getCarte().clear() , pareil pour le dealer, shuffle le paquet , on appel current player is human 
    public void reboot(){
        if(isOver()){
            this.getHuman().getHand().clear();
            this.getDealer().getHand().clear(); 
            this.getDeck().shuffle();
            this.currentPlayer = this.human;
            this.isFinish = false;
        }
    }
    
    public Human getHuman(){
        return this.human;
    }
    
    public Dealer getDealer(){
        return this.dealer;
    }


    public Player getCurrentPlayer(){ 
        return this.currentPlayer;
    }

    public void togglePlayer(){
        if(this.getCurrentPlayer() == this.human){
            this.currentPlayer = this.dealer ; 
        }
        else{
            this.currentPlayer = this.human;
        }
        
    }
    
    public Player getWinner(){
        if(!isOver()){
            return null;
        }
        int humanPoints = this.getHuman().getHand().getPoint();
        int dealerPoints = this.getDealer().getHand().getPoint();

        if(humanPoints > 21)
            return this.dealer;
        if(dealerPoints > 21)
            return this.human;
        if(humanPoints > dealerPoints){
            return this.human
        }else{
            return this.dealer;
        }

        return null;
    }

    public boolean isOver(){ // si on a pas encore le winner et human a choisie stand 
    //getPoint() à utiliser

    }


   
}