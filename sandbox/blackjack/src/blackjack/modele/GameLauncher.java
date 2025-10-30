package blackjack.modele;


import java.util.*;
import cartes.token.*;
import blackjack.modele.*;
import cartes.players.Player;
import blackjack.util.observer.*;

public class GameLauncher {
   public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char reponse;
        TableBlackJack model = new TableBlackJack();
        System.out.println("Bienvenue au jeu de BlackJack\n");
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
            if(humanWallet.getTokens().isEmpty()){
                System.out.println("Vous n'avez plus de jetons. Game Over !");
                break;
            }

            Token betToken = null;
            while(betToken == null) {
                System.out.println("Veuillez placer vos mises\n");
                System.out.println("jetons disponibles de joueur humain: " + humanWallet.toString() + "(Total : "+  humanWallet.getSum() + "k)\n");
                System.out.println("Entrez la valeur de votre mise (ex:1, 2, 3, 5, 10) : ");
                try{
                    int betVal = scanner.nextInt();
                    scanner.nextLine();
                    for(Token t : humanWallet.getTokens()){
                        if(t.getValue()==betVal){
                            betToken = t;
                            break;
                        }
                    }
                    
                    if(betToken != null){
                        model.bet(betToken, model.getHuman());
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
            Wallet aiWallet = model.getAIPlayer().getWallet();
            System.out.println("jetons disponibles de joueur IA: " + aiWallet.toString() + "(Total : "+  aiWallet.getSum() + "k)\n");
            if(!aiWallet.getTokens().isEmpty()){
                Random rand = new Random();
                Token aiBetToken = aiWallet.getTokens().get(rand.nextInt(aiWallet.getTokens().size()));
                model.bet(aiBetToken, model.getAIPlayer());
                System.out.println("L'IA mise " + aiBetToken.getValue() + "k\n");

            }
            else{
                System.out.println("L'IA n'a plus de jetons pour miser\n");

            }


            model.distributeTwoCards();
            System.out.println("-----------Nouvelle partie commencée---------\n");
            BlackjackHand humanHand = (BlackjackHand)model.getHuman().getHand();
            BlackjackHand dealerHand = (BlackjackHand )model.getDealer().getHand();
            BlackjackHand aiHand = (BlackjackHand)model.getAIPlayer().getHand();

            System.out.println("Dealer : " + dealerHand + "\n" + "Nombre de points :" + dealerHand.getPoints());
            System.out.println("Joueur : " + humanHand + "\n" + "Nombre de points :" + humanHand.getPoints());
            System.out.println("IA : " + aiHand + "\n" + "Nombre de points :" + aiHand.getPoints());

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
            System.out.println("la banque: " + "(Total : "+  bank.getSum() + "k)\n");

           System.out.println("Wallet de humain : "+ humanWallet.toString() + "(Total : " + humanWallet.getSum() + "k)");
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
