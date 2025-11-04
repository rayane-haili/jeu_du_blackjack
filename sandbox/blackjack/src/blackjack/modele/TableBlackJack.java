package blackjack.modele;

import java.util.*;

import javax.swing.ListModel;

import blackjack.modele.player.*;
import cartes.cards.*;
import blackjack.modele.strategy.*;
import cartes.players.Player;
import blackjack.util.observer.*;
import cartes.token.*;


public class TableBlackJack extends AbstractListenableModel {
    private static final int INITIAL_BANK_CAPITAL = 300;
    private Deck deck;
    private Human human;
    private Dealer dealer;
    private AIPlayer aiPlayer;
    private Player currentPlayer;
    private Wallet bank;// banque du casino , capital
    private final List<String> gameMessages = new ArrayList<>();



    public TableBlackJack(){
        super();
        this.deck = new Deck();
        this.human = new Human("humain",new BlackjackHand());
        this.aiPlayer = new AIPlayer ( "IA", new BlackjackHand(), chooseRandomStrategies());//new SmartStrategy()
        this.dealer = new Dealer(new BlackjackHand());
        this.currentPlayer = this.human;
        this.bank = new Wallet(false);//banque vide au début
        initBankCapital(); 

    }

    private AIStrategy chooseRandomStrategies(){
        AIStrategy[] strategies = {new SmartStrategy(), new RiskyStrategy(), new RandomStrategy()};
        Random rand = new Random();
        return strategies[rand.nextInt(strategies.length)];
    }

    private void initBankCapital(){
        int[][] jetons = {{1,21},{2,17},{3,15},{5,16},{10,13}};
        for(int[] j : jetons){
            int val = j[0];
            int occurences = j[1];
            for(int i=0; i<occurences;i++){
                bank.addToken(new Token(val,true));
                if(bank.getSum() >= INITIAL_BANK_CAPITAL){
                    return;//on s'arrête une fois le capital atteint
                }
            }
        }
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

    public void bet(Token token, Player player){
        if(token != null && player.getWallet() != null){
            if(player.getWallet().getTokens().contains(token)){
                player.getWallet().removeToken(token);
                player.setBetToken(token);
                fireChange();

            }
        }
    }

    /*
     * L'IA place une mise aléatoire
     */
    public boolean AIPlaceBet(){
        Wallet aiWallet = aiPlayer.getWallet();
        if(aiWallet == null || aiWallet.getTokens().isEmpty()){
            return false;
        }
        Random rand = new Random();
        Token aiBetToken = aiWallet.getTokens().get(rand.nextInt(aiWallet.getTokens().size()));
        bet(aiBetToken, aiPlayer);
        fireChange();
        return true;
    }

    /*
     * Le joueur humain place une mise 
     */
    public boolean humanPlaceBet(int betVal){
        Wallet humanwallet = human.getWallet();
        if(humanwallet == null || humanwallet.getTokens().isEmpty()){
            return false;
        }
        for(Token t : humanwallet.getTokens()){
            if(t.getValue() == betVal){
                bet(t,human);
                return true;
            }
        }
        return false;
    }

    /*
     * on vérifie si le joueur est en faillite
     */
    public boolean isPlayerBroke(Player player){
        Wallet wallet = player.getWallet();
        return wallet == null || wallet.getTokens().isEmpty();
    }

    public void resetPlayersWallet(){
        if(isPlayerBroke(human)){
           human.getWallet().giveInitialToken(); 
        }
        if(isPlayerBroke(aiPlayer)){
            aiPlayer.getWallet().giveInitialToken();
        }
        fireChange();
    }



    public boolean distributeCards(Player player,boolean visibility){
        Carte carte = this.deck.DrawCard();
        if(carte != null){
           player.getHand().addCard(carte,visibility);
           fireChange();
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
            this.deck.reinitialize();
            this.currentPlayer = this.human;
            this.gameMessages.clear();
            aiPlayer.setStrategy(chooseRandomStrategies());
            fireChange();
        
    }

    public Wallet getBank(){
        return this.bank;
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
    public List<Player> getWinners(){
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

        if(dPoints <= 21 && winners.isEmpty() ) {
            winners.add(this.getDealer());
        }
        if (!winners.isEmpty()) {
            return winners;
        }
        return null;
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
                if(!distributeCards(player, true)) {
                    System.out.println("Impossible de piocher - deck vide!");
                    break;
                }
                System.out.println(player.getName() + " pioche une carte");
                System.out.println("Nouvelle main : " + hand + " (points :" + hand.getPoints() +")");
            }
            else if(choice == 2){
                System.out.println(player.getName() + " reste avec " + hand.getPoints() + " points");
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
        fireChange();
        System.out.println("Main du dealer : " + dHand + "(Points : " + dHand.getPoints() + ")\n");

        int choice = dealer.chooseMove();
        while(choice == Dealer.HIT ){//choice == Dealer.HIT && !model.isOver()
            //le dealer joue toujours son tour complet
            if(!distributeCards(dealer, true)) {
                System.out.println("Impossible de piocher - deck vide!");
                break;
            }
            System.out.println("Dealer pioche une carte ");
            System.out.println("Main du dealer : " + dHand + "(Points : " + dHand.getPoints() + ")\n");
            choice = dealer.chooseMove();
        }
        System.out.println("Le dealer reste avec " + dHand.getPoints() +" points\n");

    }
    public Deck getDeck(){
        return this.deck;
    }


    public void play(){
        execute(human);
        execute(aiPlayer);
        executeDealer();
    }

    /*
     * Retourne les messages de la partie en cours
     */
    public List<String> getGameMessages(){
        return this.gameMessages;
    }

    /*
     * Gère le paiement des joueurs en fonction du résultat
     */
    public String payPlayer(Player player, boolean won, boolean tie){
        Token betToken = player.getBetToken();
        if(betToken == null){
            return null; 
        }

        int val = betToken.getValue();
        String message ;
        if(won){//gagne 2x
            message = player.getName() + " gagne et reçoit " + (2*val) + "k";
            //System.out.println(player.getName() + " gagne et reçoit " + (2*val) + "k");
            bank.removeToken(betToken);
            bank.removeToken(betToken);
            player.getWallet().addToken(new Token(val,true));
            player.getWallet().addToken(new Token(val,true));
        }
        else if(tie){ // egalité donc remboursement
            message = player.getName() + " a une égalité . Remboursement de " + val + "k";
            //System.out.println(player.getName() + " a une égalité . Remboursement de " + val + "k");
            bank.removeToken(betToken);
            player.getWallet().addToken(new Token(val,true));
        }
        else{// perdu , la bank garde le jeton
            message = player.getName() + " perd et la banque garde " + val + "k";
            //System.out.println(player.getName() + " perd et la banque garde " + val + "k");
            bank.addToken(betToken);
        }
        player.clearBetToken();//on nettoie les jetons misés
        return message;
    }

    /*
     * Finalise les paris de tous les joueurs à la fin de la partie
     */
    public void finalizeBets(){
        gameMessages.clear();

        List<Player> winners = getWinners();
        int dPoints = ((BlackjackHand) this.getDealer().getHand()).getPoints();
        for(Player p : List.of(human,aiPlayer)){
            BlackjackHand pHand = (BlackjackHand) p.getHand();
            int pPoints = pHand.getPoints();
            Token betToken = p.getBetToken();
            if(betToken == null){//pas de mise 
                continue;
            }

            boolean won = winners != null && winners.contains(p);
            boolean tie = pPoints == dPoints && pPoints<=21;
            // on récupère le message et notifie les vues
            String res = payPlayer(p, won, tie);
            if(res != null){
                gameMessages.add(res);
            }


        }
        fireChange();
    }




   
}