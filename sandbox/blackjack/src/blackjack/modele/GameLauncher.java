package blackjack.modele;

import java.util.Scanner;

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
            while (playerChoice == 1) {
                model.distributeCards(currentPlayer,true);
                playerChoice = currentPlayer.chooseMove();
                
            }
            model.togglePlayer();
            
        }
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
