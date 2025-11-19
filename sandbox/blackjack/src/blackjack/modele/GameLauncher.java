package blackjack.modele;


import java.util.*;
import cartes.token.*;
import blackjack.modele.*;
import cartes.players.Player;
import blackjack.util.observer.*;

/**
 * Classe principale pour lancer le jeu de BlackJack.
 * Elle gère l'initialisation du jeu, la boucle principale du jeu, 
 * la gestion des entrées utilisateur et l'affichage des résultats.
 * Elle utilise la classe TableBlackJack pour gérer la logique du jeu.
 * Elle interagit avec l'utilisateur via la console pour obtenir son nom,
 * gérer les mises et afficher les résultats.
 */
public class GameLauncher {
   public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char reponse;
        TableBlackJack model = new TableBlackJack();
        System.out.println("Veuillez entrer votre nom : ");
        String pName = scanner.nextLine().trim();
        if(!pName.isEmpty()){
            model.getHuman().setName(pName);
        }
        System.out.println("Bienvenue " + model.getHuman().getName() + " au BlackJack !\n");

        //System.out.println("Bienvenue au jeu de BlackJack\n");
        System.out.println("--- RÈGLES DU JEU ---\n");
        System.out.println("- Les gagnants sont affichés à la fin de chaque partie\n");
        System.out.println("- Si le dealer n'est pas affiché comme gagnant, cela signifie qu'il a perdu\n");
        System.out.println("- Blackjack = 21 points avec 2 cartes\n");
        System.out.println("- Le dealer doit piocher jusqu'à atteindre 17 points minimum\n");
        do {
            model.reboot();
            System.out.println("-------------------Placement des mises ----------------:\n");
            Wallet bank = model.getBank();
            System.out.println("La Banque : " +  "(Total : "+  bank.getSum() + "k)\n");
            
            //on verifie que le joueur humain a des jetons pour miser
            Wallet humanWallet = model.getHuman().getWallet();
            Wallet aiWallet = model.getAIPlayer().getWallet();
            
            if(model.isPlayerBroke(model.getHuman())){
                System.out.println("Vous n'avez plus de jetons. Game Over !");
                System.out.println("Voulez-vous recommencer une nouvelle partie avec plus de jetons ? choisir 1 pou oui et 2 pour non");
                int continueChoice = Integer.parseInt(scanner.nextLine());
                if(continueChoice == 1){
                    model.resetPlayersWallet();
                    continue; 
                }else{
                    System.out.println("Merci d'avoir joué !");
                    break;
                }


            }
            if(model.isPlayerBroke(model.getAIPlayer())){
                System.out.println("L'IA n'a plus de jetons! Initialisation de nouveaux jetons pour l'IA.\n");
                model.resetPlayersWallet();
                continue;
            }

            boolean humanValidBet = false;
    
            while(!humanValidBet) {
                System.out.println("Veuillez placer vos mises\n");
                System.out.println("jetons disponibles de joueur humain: " + humanWallet.toString() + "(Total : "+  humanWallet.getSum() + "k)\n");
                System.out.println("Entrez la valeur de votre mise (ex:1, 2, 3, 5, 10) : ");
                try{
                    
                    int betVal = scanner.nextInt();
                    scanner.nextLine();
                    humanValidBet = model.humanPlaceBet(betVal);
                    if(humanValidBet){
                        System.out.println("Vous misez " + betVal + "k\n");
                    }
                    else{
                        System.out.println("Vous n'avez pas ce jeton dans ton portefeuille. Réssayez\n");
                    }
                }catch(InputMismatchException e){
                    System.out.println("Entrée invalide. Veuillez entrer un nombre entier.\n");
                    scanner.nextLine();
                }

            }
            
            // IA mise automatique
            boolean isPlace = model.AIPlaceBet();
            if(isPlace){
                System.out.println("L'IA mise " + model.getAIPlayer().getBetToken());

            }
            else{
                System.out.println("L'IA n'a plus de jetons pour miser\n");
            }
           
            model.distributeTwoCards();
            System.out.println("-----------Nouvelle partie commencée---------\n");
            BlackjackHand humanHand = (BlackjackHand)model.getHuman().getHand();
            BlackjackHand dealerHand = (BlackjackHand )model.getDealer().getHand();
            BlackjackHand aiHand = (BlackjackHand)model.getAIPlayer().getHand();

            System.out.println("Dealer : " + dealerHand +  " (points : " + dealerHand.getPoints() + ")");
            System.out.println(model.getHuman().getName() + " : " + humanHand + " (points : " + humanHand.getPoints() + ")");
            System.out.println("IA : " + aiHand + " (points : " + aiHand.getPoints() + ")");
            System.out.println("L'IA utilise la stratégie : "+ model.getAIPlayer().getStrategy().toString() + " dans cette partie \n" );

            model.play(); 
                        
            System.out.println("-----------------------------------------------");
           
            List<Player> winners = model.getWinners();
            if(winners != null){
                for(Player p : winners){
                    String name = p.getName();
                    int score = ((BlackjackHand) p.getHand()).getPoints();
                    System.out.println(name + " a gagné avec : " + score + " points !");

                }
                if(!winners.contains(model.getHuman())){
                     if(humanHand.getPoints() == dealerHand.getPoints() && humanHand.getPoints() <= 21){
                        System.out.println("Egalité entre human et dealer !");
                    } else {
                        System.out.println("Human a perdu !");
                    }
                }

                if(!winners.contains(model.getAIPlayer())){
                    if(aiHand.getPoints() == dealerHand.getPoints() && aiHand.getPoints() <= 21){
                        System.out.println("Egalité entre IA et dealer !");
                    }else {
                        System.out.println("IA a perdu !");
                    }
                    
                }
                
           }
           else {
                System.out.println("Aucun n'a gagné !!!");
           }


           model.finalizeBets();  
           for(String message : model.getGameMessages()){
                System.out.println(message);
           }

           System.out.println("\nla banque: " + "(Total : "+  bank.getSum() + "k)");
           System.out.println("Wallet de " + model.getHuman().getName() + " : " + humanWallet.toString() + "(Total : " + humanWallet.getSum() + "k)");
           System.out.println("Wallet de IA : "+ aiWallet.toString() + "(Total : " + aiWallet.getSum() + "k)");

            

            System.out.println("Refaire une partie ? O/N");
            String input = scanner.nextLine();
            if(input.length() == 1){
                reponse = input.charAt(0);
                if(reponse == 'N'){
                    System.out.println("Merci d'avoir joué, et si c'est toi qui a perdu bien fait pour toi");
                    break;

                } else if(reponse != 'O'){
                    System.out.println("Lis bien la consigne");
                    break;
                }
            } else {
                System.out.println("Lis bien la consigne");
                break;
            }
        } while(true);
        scanner.close();
    }
}
