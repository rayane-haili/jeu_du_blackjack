package blackjack.modele;

import java.util.*;

import javax.swing.ListModel;

import blackjack.modele.player.*;
import cartes.cards.*;
import blackjack.modele.strategy.*;
import cartes.players.Player;
import blackjack.util.observer.*;
import cartes.token.*;

/**
 * Classe représentant une table de jeu de BlackJack.
 * Elle gère les joueurs, le dealer, le deck de cartes, la banque,
 * ainsi que la logique du jeu (distribution des cartes, gestion des mises, détermination des gagnants, etc.).
 * Elle hérite de AbstractListenableModel pour permettre l'observation des changements d'état.
 */
public class TableBlackJack extends AbstractListenableModel {
    private static final int INITIAL_BANK_CAPITAL = 300;
    private Deck deck;
    private Human human;
    private Dealer dealer;
    private AIPlayer aiPlayer;
    private Player currentPlayer;
    private Wallet bank;// banque du casino , capital
    private final List<String> gameMessages = new ArrayList<>();

    /**
     * Constructeur pour initialiser une table de jeu de BlackJack avec un deck, des joueurs et une banque.
     */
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

    /**
     * Choisit une stratégie aléatoire pour l'IA parmi les stratégies disponibles.
     * @return une instance de AIStrategy choisie aléatoirement
     */
    private AIStrategy chooseRandomStrategies(){
        AIStrategy[] strategies = {new SmartStrategy(), new RiskyStrategy(), new RandomStrategy()};
        Random rand = new Random();
        return strategies[rand.nextInt(strategies.length)];
    }

    /**
     * Initialise le capital de la banque avec un ensemble prédéfini de jetons.
     * Chaque jeton a une valeur spécifique et un nombre d'occurrences défini.
     * Le capital total de la banque est limité par INITIAL_BANK_CAPITAL.
     */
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



    /**
     * Distribue deux cartes à chaque joueur (humain, IA et dealer) au début d'une partie.
     * La première carte du dealer est visible, la seconde est cachée.
     * @return true si les cartes ont été distribuées avec succès, false sinon
     */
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

    /**
     * Permet à un joueur de placer une mise en retirant un jeton de son portefeuille.
     * @param token le jeton à miser
     * @param player le joueur qui place la mise
     */
    public void bet(Token token, Player player){
        if(token != null && player.getWallet() != null){
            if(player.getWallet().getTokens().contains(token)){
                player.getWallet().removeToken(token);
                player.setBetToken(token);
                fireChange();

            }
        }
    }

    
    /**
     * Le joueur IA place une mise aléatoire à partir de son portefeuille.
     * @return true si la mise a été placée avec succès, false sinon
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

    /**
     * Permet au joueur humain de placer une mise en fonction de la valeur spécifiée.
     * @param betVal la valeur du jeton à miser
     * @return true si la mise a été placée avec succès, false sinon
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

    /**
     * Vérifie si un joueur est à court de jetons dans son portefeuille.
     * @param player le joueur à vérifier
     */
    public boolean isPlayerBroke(Player player){
        Wallet wallet = player.getWallet();
        return wallet == null || wallet.getTokens().isEmpty();
    }

    /**
     * Réinitialise le portefeuille des joueurs s'ils sont à court de jetons en leur donnant un ensemble initial de jetons.
     */
    public void resetPlayersWallet(){
        if(isPlayerBroke(human)){
           human.getWallet().giveInitialToken(); 
        }
        if(isPlayerBroke(aiPlayer)){
            aiPlayer.getWallet().giveInitialToken();
        }
        fireChange();
    }


    /**
     * Distribue une carte au joueur spécifié avec la visibilité indiquée.
     * @param player le joueur qui reçoit la carte
     * @param visibility true si la carte doit être visible, false sinon
     */
    public boolean distributeCards(Player player,boolean visibility){
        Carte carte = this.deck.DrawCard();
        if(carte != null){
           player.getHand().addCard(carte,visibility);
           fireChange();
           return true;
        }
        return false;
    }


    
    /**
     * Réinitialise la table de jeu pour une nouvelle partie.
     * Vide les mains des joueurs, réinitialise le deck, remet le joueur courant à l'humain,
     * efface les messages de jeu et choisit une nouvelle stratégie pour l'IA.
     */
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

    /**
     * Retourne la banque du casino.
     */
    public Wallet getBank(){
        return this.bank;
    }

    /**
     * Retourne le joueur humain.
     */
    public Human getHuman(){
        return this.human;
    }
    
    /**
     * Retourne le dealer (croupier).
     */
    public Dealer getDealer(){
        return this.dealer;
    }

    /**
     * Retourne le joueur IA.
     */
    public AIPlayer getAIPlayer(){
        return this.aiPlayer;
    }

    /**
     * Retourne le joueur courant.
     */
    public Player getCurrentPlayer(){ 
        return this.currentPlayer;
    }

    /**
     * Permet de basculer le joueur courant entre l'humain et le dealer.
     */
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
    /**
     * Détermine les gagnants de la partie en fonction des points des joueurs et du dealer.
     * @return une liste des joueurs gagnants, ou null s'il n'y a pas de gagnant
     */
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


    
    

    /**
     * Vérifie si la partie est terminée en fonction des points des joueurs et du dealer.
     * @return true si la partie est terminée, false sinon
     */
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

    /**
     * Exécute le tour d'un joueur en lui permettant de choisir entre piocher une carte ou rester.
     * @param player le joueur dont c'est le tour
     */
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

    /**
     * Exécute le tour du dealer en lui permettant de piocher des cartes jusqu'à atteindre au moins 17 points.
     */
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

    /**
     * Retourne le deck de cartes utilisé dans la partie.
     */
    public Deck getDeck(){
        return this.deck;
    }

    /**
     * Exécute les tours de jeu pour le joueur humain, l'IA et le dealer.
     */
    public void play(){
        execute(human);
        execute(aiPlayer);
        executeDealer();
    }

    /**
     * Retourne les messages de la partie en cours
     */
    public List<String> getGameMessages(){
        return this.gameMessages;
    }

    /**
     * Gère le paiement des gains ou des pertes d'un joueur à la fin de la partie.
     * @param player le joueur à payer
     * @param won true si le joueur a gagné, false sinon
     * @param tie true si le joueur a fait une égalité, false sinon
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
            message = player.getName() + " a une égalité avec le dealer. Remboursement de " + val + "k";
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

    /**
     * Finalise les mises des joueurs à la fin de la partie en payant les gains ou en collectant les pertes.
     * Met à jour les messages de la partie en conséquence.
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