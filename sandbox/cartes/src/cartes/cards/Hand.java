package cartes.cards;
import java.util.LinkedList;


public class Hand {
    private LinkedList<Carte> myCards ;

    //constructeur 
    public Hand(Deck deck){
        this.myCards = new LinkedList<>();

        //on pioche deux cartes si notre paquets n'est pas vide 
        for(int i=0;i<2;i++){
            Carte c = deck.DrawCard();
            if(c != null){
                this.myCards.add(c);
            }
        }
    } 

    //methode pour ajouter une carte a la main 
    public void ajouter(Carte c){
        this.myCards.add(c);
    }
    
}