package blackjack.modele;


import java.util.*;

import blackjack.modele.player.*;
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
            model.distributeTwoCards();
            System.out.println("-----------Nouvelle partie commencée---------\n");
            BlackjackHand humanHand = (BlackjackHand)model.getHuman().getHand();
            BlackjackHand dealerHand = (BlackjackHand )model.getDealer().getHand();
            BlackjackHand aiHand = (BlackjackHand)model.getAIPlayer().getHand();

            System.out.println("Dealer : " + dealerHand + "\n" + "Nombre de points :" + dealerHand.getPoints());
            System.out.println("IA : " + aiHand + "\n" + "Nombre de points :" + aiHand.getPoints());
            System.out.println("Joueur : " + humanHand + "\n" + "Nombre de points :" + humanHand.getPoints());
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
