package blackjack;
import java.util.*;
import cartes.Carte;
public class MainClass {
    public static void main(String[] args){
        BlackJack blackjack = new BlackJack();
        for(Carte c : blackjack.getCarte()){
            System.out.println(c);
        }
           
    }
}