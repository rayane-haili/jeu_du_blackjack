package blackjack.modele;

import java.util.Scanner;

import blackjack.modele.player.Dealer;
import cartes.players.Player;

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
        System.out.println("Dealer : " + dealerHand + "\n" + "Nombre de points :" + dealerHand.getPoints());
        System.out.println("Joueur : " + humanHand + "\n" + "Nombre de points :" + humanHand.getPoints());
        System.out.println("-----------------------------------------------");
        Player human = model.getHuman();
        while (true) { //!model.isOver() 
            //le joueur joue librement mais le jeu continue aprés
            int choice = human.chooseMove();
            //si le joueur choisit HIT
            if(choice == 1 ) {
                model.distributeCards(human,true);
                System.out.println(human.getName() + " pioche une carte");
                System.out.println("Nouvelle main : " + humanHand);
                System.out.println("Points : " + humanHand.getPoints());        
            }
            else{
                System.out.println(human.getName() + " choisit de STAND avec " + humanHand.getPoints());
                break;
            }
            if(model.isOver()) break;    
        }
        model.togglePlayer();
        Dealer dealer = (Dealer) model.getDealer();
        System.out.println("\n----------------------C'est au tour du dealer----------------");
        dealer.AllVisible();
        System.out.println("Main du dealer : " + dealerHand + "\nPoints : " + dealerHand.getPoints());

        int dealerChoice = dealer.chooseMove();
        while(dealerChoice == Dealer.HIT ){//dealerChoice == Dealer.HIT && !model.isOver()
            //le dealer joue toujours son tour complet
            model.distributeCards(dealer,true);
            System.out.println("Dealer pioche une carte ");
            System.out.println("Main du dealer : " + dealerHand);
            System.out.println("Points : "+ dealerHand.getPoints() +"\n");
            dealerChoice = dealer.chooseMove();

        }
        if(dealerChoice == Dealer.STAND){
            System.out.println("Le dealer choisit de STAND avec " + dealerHand.getPoints() +"\n");
        }
        
        System.out.println(model.isOver());
        if(model.isOver()){

            Player winner = model.getWinner();
            if(winner == null ){
                System.out.println("Egalité");
            }
            else{
                System.out.println("Le gagnant est : " + winner.getName());
            }
        }
        
        System.out.println("---------------------------------------------------------------------");
        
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
