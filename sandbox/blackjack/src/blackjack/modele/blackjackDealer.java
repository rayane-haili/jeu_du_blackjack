package cartes.cards;
import java.util.LinkedList;
import java.util.Scanner;
import cartes.cards.Hand;
import cartes.player.AbstractPlayer;


public class blackjackDealer extends AbstractPlayer{
    //constructeur
    public blackjackDealer(String nom,Hand hand){
        super(nom,hand);
    }


    //ici la methode chooseMove pour le croupier est implementée comme suit :
    //le croupier fait que des hits(poichier) automatiquement tant que le nombre de points est inf a 17
    // le croupier fait que des stands des qu'ils atteints 17 ou plus


    @Override 
    public int chooseMove(){
        int total = getPoints();
        if(total < 17){
            return 1; // hit(piocher)
        }
        return 0; // stand(rester)
    }

}
