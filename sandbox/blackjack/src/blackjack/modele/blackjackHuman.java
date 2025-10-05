package cartes.cards;
import java.util.LinkedList;
import java.util.Scanner;


public class BlackJackHuman extends AbstractPlayer{
    //constructeur
    public blackjackHuman(String nom,Hand hand){
        super(nom,hand);
    }

    //methode qui retourne le coup , 1 = hit(piocher) , 0 = stand(rester) 
    @Override 
    public int chooseMove(){
        Scanner sc = new Scanner(System.in);
        do{
            System.out.println("veux tu (1) piocher (hit) ou (0) rester (stand)");
            int coup = sc.nextInt();
        } while(coups != 0 || coups != 1);
        
        return coup; 
    }
}