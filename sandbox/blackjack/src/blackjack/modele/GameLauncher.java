package blackjack.modele;

import java.util.*;

import blackjack.modele.player.*;
import cartes.players.Player;
import util.observer.*;

public class GameLauncher {
   public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char reponse;
        TableBlackJack model = new TableBlackJack();
        System.out.println("Bienvenue au jeu de BlackJack\n");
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
           
            Map<Player, String> res = model.getWinners();
            for(Map.Entry<Player, String> entry : res.entrySet()){
                Player player = entry.getKey();
                String status = entry.getValue();
                if(status.equals("dealer")){
                    continue;
                } 
                System.out.println(player.getName() + " a " + status + " contre le dealer");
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
