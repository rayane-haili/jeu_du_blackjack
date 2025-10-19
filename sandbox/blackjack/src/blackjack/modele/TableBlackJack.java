package blackjack.modele;
import java.util.*;

import blackjack.modele.player.*;
import cartes.cards.*;
import blackjack.modele.strategy.*;
import cartes.players.Player;
import util.observer.AbstractListenableModel;
import util.observer.ModelListener;

public class TableBlackJack extends AbstractListenableModel {
    private Deck deck;
    private Human human;
    private Dealer dealer;
    private AIPlayer aiPlayer;
    private Player currentPlayer;



    public TableBlackJack(List<ModelListener> listener){
        super();
        this.deck = new Deck();
        this.deck.shuffle();
        this.human = new Human("humain",new BlackjackHand());
        this.aiPlayer = new AIPlayer ( "IA", new BlackjackHand(), new SmartStrategy());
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
            if(!distributeCards(aiPlayer,true)){
                response = false;
                break;
            }
            boolean visibility = (i==0);
            if(!distributeCards(dealer,visibility)){
                response = false;
                break;
            }
        }
        fireChange();
        return response;
    }

    public boolean distributeCards(Player player,boolean visibility){
        Carte carte = deck.DrawCard();
        if(carte != null){
           fireChange();
           player.getHand().addCard(carte,visibility);
           return true;
        }
        return false;
        
        
    }
    //initialiser les mains des players , clear 
     // , vider les mains, shuffle , cut puis   
    //human.gethand().getCarte().clear() , pareil pour le dealer, shuffle le paquet , on appel current player is human 
    public void reboot(){
            this.getHuman().getHand().clearHand();
            this.getAIPlayer().getHand().clearHand();
            this.getDealer().getHand().clearHand(); 
            this.deck.shuffle();
            this.currentPlayer = this.human;
            fireChange();
        
    }
    
    public Human getHuman(){
        return this.human;
    }
    
    public Dealer getDealer(){
        return this.dealer;
    }

    public AIPlayer getAIPlayer(){
        return this.aiPlayer;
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
        fireChange();
        
    }
    


    // 1er version : human vs croupier(dealer)
    /*
    public Player getWinner(){    
        int hPoints = (BlackjackHand) this.getHuman().getHand().getPoints();
        int aiPoints = (BlackjackHand) this.getAIPlayer().getHand().getPoints();
        int dPoints = (BlackjackHand) this.getDealer().getHand().getPoints();
        
        if(hPoints > 21)
            return this.dealer;
        if(dPoints > 21)
            return this.human;
        if(hPoints > this.dPoints){
            return this.human;
        }else if(dPoints > hPoints){
            return this.dealer;
        }
        return null;
    }
    */

    // 2eme version : human et AI vs croupier(dealer)
    /*public List<Player> getWinners(){
        int hPoints = ((BlackjackHand) this.getHuman().getHand()).getPoints();
        int aiPoints = ((BlackjackHand) this.getAIPlayer().getHand()).getPoints();
        int dPoints = ((BlackjackHand) this.getDealer().getHand()).getPoints();
        List<Player> winners = new ArrayList<>();

        if(dPoints>21){
            if(hPoints<=21){
                winners.add(this.getHuman());
            }
            if(aiPoints<=21){
                winners.add(this.getAIPlayer());
            }
            return winners;
        }
        if(hPoints <=21 && hPoints > dPoints){
            winners.add(this.getHuman());
        }

        if(aiPoints <=21 && aiPoints > dPoints){
            winners.add(this.getAIPlayer());
        }

        if(winners.isEmpty()){
            winners.add(this.getDealer());
        }
        return winners;
    }*/

    public Map<Player, String> getWinners() {
        int dPoints = ((BlackjackHand) dealer.getHand()).getPoints();
        Map<Player,String> res = new LinkedHashMap<>();
        // liste des joueurs sauf le dealer
        List<Player> players = Arrays.asList(human, aiPlayer);
        for (Player player: players) {
            int pPoints = ((BlackjackHand) player.getHand()).getPoints();
            String status;
            if (pPoints > 21) {
                status = "perdu"; 
            } 
            else if (dPoints > 21) {
                status = "gagné"; // dealer a perdu
            } 
            else if (pPoints > dPoints) {
                status = "gagné";
            } 
            else if (pPoints == dPoints) {
                status = "égalité";
            } 
            else {
                status = "perdu";
            }
            res.put(player, status);
        }
        res.put(dealer, "dealer");
        return res;
    }
    
    

    public boolean isOver(){ 
        BlackjackHand dHand = (BlackjackHand) this.getDealer().getHand();
        BlackjackHand hHand = (BlackjackHand) this.getHuman().getHand();
        BlackjackHand aiHand = (BlackjackHand) this.getAIPlayer().getHand();
        int hPoints =  hHand.getPoints();
        int dPoints =  dHand.getPoints();
        int aiPoints = aiHand.getPoints();
        boolean hDone = false;
        boolean aiDone = false;
        boolean dDone = false;
        if(hPoints >=21){
            hDone = true;
        }
        if(aiPoints >=21){
            aiDone = true;
        }
        if(dPoints >=17 || dPoints >21){
            dDone = true;
        }
        if(hDone && aiDone && dDone){
            return true;
        }
        return false;
    }

    public void execute(Player player){
        BlackjackHand hand = (BlackjackHand) player.getHand();
        System.out.println("\n----------------------C'est au tour de " + player.getName() + "------------------");
        if(hand.getPoints()==21){
            System.out.println(player.getName() + " a un BlackJack !");
            return;
        }

        while(true){
            int choice = player.chooseMove();
            
            if(choice == 1){
                distributeCards(player,true);
                System.out.println(player.getName() + " pioche une carte");
                System.out.println("Nouvelle main : " + hand);
                System.out.println("Points : " + hand.getPoints());        
            }
            else if(choice == 2){
                System.out.println(player.getName() + " reste avec " + hand.getPoints() + "points");
                break;
            }
            if(hand.getPoints() >= 21) break; //le joueur arrete de piocher
        }
    }

    public void executeDealer(){
        Dealer dealer = getDealer();
        BlackjackHand dHand = (BlackjackHand) dealer.getHand();
        System.out.println("\n----------------------C'est au tour du dealer----------------");
        dealer.AllVisible();
        System.out.println("Main du dealer : " + dHand + "\nPoints : " + dHand.getPoints());

        int choice = dealer.chooseMove();
        while(choice == Dealer.HIT ){//choice == Dealer.HIT && !model.isOver()
            //le dealer joue toujours son tour complet
            distributeCards(dealer,true);
            System.out.println("Dealer pioche une carte ");
            System.out.println("Main du dealer : " + dHand);
            System.out.println("Points : "+ dHand.getPoints() +"\n");
            choice = dealer.chooseMove();
        }
        System.out.println("Le dealer reste avec " + dHand.getPoints() +"\n");

    }
    public Deck getDeck(){
        return this.deck;
    }


    public void play(){
        execute(aiPlayer);
        execute(human);
        executeDealer();
    }


   
}