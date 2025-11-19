package blackjack.modele.player;
import blackjack.modele.BlackjackHand;
import cartes.players.Player;
import cartes.token.Wallet;

import java.util.Scanner;

/**
 * Classe représentant un joueur humain dans le jeu de BlackJack
 */
public class Human extends Player{

    public static final int HIT = 1;
    public static final int STAND = 2;

    public Human(String name, BlackjackHand hand){
        super(name,hand);
        this.wallet = new Wallet(true);//jetons initiaux
    }

    /**
     * Méthode pour choisir le coup à jouer (HIT ou STAND) via l'entrée utilisateur
     */
    @Override
    public int chooseMove(){
        Scanner scanner = new Scanner(System.in);
        int choice = 0;
        while(choice != HIT && choice !=STAND){
            System.out.println("Choose your move: 1 for HIT, 2 for STAND");
            try{
                choice = Integer.parseInt(scanner.nextLine());
                if(choice == HIT || choice == STAND){
                    return choice;
                }else{
                    System.out.println("Invalid choice. Please enter 1 or 2.");
                }
            }catch(NumberFormatException e){
                System.out.println("Invalid input. Please enter a number.");
            }
            
        }
        scanner.close();
        return choice;
        
    }


}