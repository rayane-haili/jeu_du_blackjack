package blackjack.modele;
import java.util.*;

import blackjack.modele.player.Dealer;
import blackjack.modele.player.HumanPlayer;
import cartes.cards.*;
import cartes.players.AbstractPlayer;
public class TableBlackJack {
    Deck deck;
    HumanPlayer human;
    Dealer dealer;
    boolean isFinish;
    public TableBlackJack(){
        this.deck = new Deck();
        this.human = new HumanPlayer("humain",new BlackjackHand());
        this.dealer = new Dealer(new BlackjackHand());
        this.isFinish = false;
    }

    public boolean distributeTwoCards(){
        boolean response = true;
        for(int i =0;i<2;i++){
            if(!distributeCards(human,true)){
                response = false;
                break;
            }
            boolean visibility = (i!=1);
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
    

   
}