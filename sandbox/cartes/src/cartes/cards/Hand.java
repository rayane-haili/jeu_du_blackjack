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

    //getter
    public LinkedList<Carte> getHand(){
        return this.myCards;
    }

    //methode pour ajouter une carte a la main 
    public void ajouter(Carte c){
        this.myCards.add(c);
    }


    //afficher les cartes de la main
    @Override 
    public String toString(){
        return this..myCards.toString();
    }
}