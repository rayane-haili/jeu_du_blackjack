package blackjack.modele;
import java.util.*;

import blackjack.modele.player.Dealer;
import blackjack.modele.player.Human;
import cartes.cards.*;
import cartes.players.Player;

public class TableBlackJack {
    private Deck deck;
    private Human human;
    private Dealer dealer;
    private Player currentPlayer;
    private int hPoints = 0;
    private int dPoints = 0;


    public TableBlackJack(){
        this.deck = new Deck();
        this.deck.shuffle();
        this.human = new Human("humain",new BlackjackHand());
        this.dealer = new Dealer(new BlackjackHand());
        this.currentPlayer = this.human;
        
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

    public boolean distributeCards(Player player,boolean visibility){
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
            this.getHuman().getHand().clearHand();
            this.getDealer().getHand().clearHand(); 
            this.deck.shuffle();
            this.currentPlayer = this.human;
            this.hPoints = 0;
            this.dPoints = 0;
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
      
        if(this.hPoints > 21)
            return this.dealer;
        if(this.dPoints > 21)
            return this.human;
        if(this.hPoints > this.dPoints){
            return this.human;
        }else if(this.dPoints > this.hPoints){
            return this.dealer;
        }

        return null;
    }

    public boolean isOver(){ 
        BlackjackHand dealerHand = (BlackjackHand) this.getDealer().getHand();
        BlackjackHand huamnHand = (BlackjackHand) this.getHuman().getHand();
        this.hPoints =  huamnHand.getPoints();
        this.dPoints =  dealerHand.getPoints();

        if(this.hPoints >=21 || this.dPoints >=21){
            return true;
        }
        if(this.getCurrentPlayer() == this.dealer && this.dPoints >=17){
            return true;
        }

        return false;
    }

   
}