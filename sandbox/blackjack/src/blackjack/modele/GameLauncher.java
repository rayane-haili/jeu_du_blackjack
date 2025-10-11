package blackjack.modele;

import java.util.Scanner;

import blackjack.modele.player.Dealer;
import cartes.players.Player;

public class GameLauncher {
   public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    char reponse;
    TableBlackJack model = new TableBlackJack();
    do {
        model.reboot();
        model.distributeTwoCards();
        while (!model.isOver()) {
            Player currentPlayer = model.getCurrentPlayer();
            int playerChoice = currentPlayer.chooseMove();
            while (playerChoice == 1 && model.isOver()==false) {
                model.distributeCards(currentPlayer,true);
                playerChoice = currentPlayer.chooseMove();
                BlackjackHand current = (BlackjackHand) model.getCurrentPlayer().getHand();
                System.out.println("My current : " + currentPlayer.getHand() + "\n" + "Nombre de points :" + current.getPoints());
                
            }
            System.out.println("------------------------------------------------------------------------------------------------------------");
            if(currentPlayer instanceof Dealer){
                BlackjackHand dealerHand = (BlackjackHand )model.getDealer().getHand();
                System.out.println("Dealer : " + currentPlayer.getHand() + "\n" + "Nombre de points :" + dealerHand.getPoints());

            } else {
                BlackjackHand humanHand = (BlackjackHand)model.getHuman().getHand();
                System.out.println("Humain : " + currentPlayer.getHand() + "\n" + "Nombre de points :" + humanHand.getPoints());
            }
            System.out.println("------------------------------------------------------------------------------------------------------------");
            model.togglePlayer();
            
        }
        model.getDealer().AllVisible();
        BlackjackHand humanHand = (BlackjackHand)model.getHuman().getHand();
        BlackjackHand dealerHand = (BlackjackHand )model.getDealer().getHand();
        System.out.println("Dealer : " + model.getDealer().getHand() + "\n" + "Nombre de points :" + dealerHand.getPoints());
        System.out.println("//----------------------------------------------------------------------------------------------------------------//");
        System.out.println("Humain : " + model.getHuman().getHand() + "\n" + "Nombre de points :" + humanHand.getPoints());
        System.out.println("Le gagant est : " + model.getWinner());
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
