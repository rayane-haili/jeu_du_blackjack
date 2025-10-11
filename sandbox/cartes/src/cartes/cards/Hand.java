package cartes.cards;
import java.util.ArrayList;
import java.util.List;


public class Hand {
    private List<Carte> myCards ;

    //constructeur 
    public Hand(){
        this.myCards = new ArrayList<>();
    } 

    //getter
    public List<Carte> getHand(){
        return this.myCards;
    }

    public void clearHand(){
        this.myCards.clear();
        
    }

    //methode pour ajouter une carte a la main 
    public void addCard(Carte c,boolean visibility){
        c.setIsVisible(visibility);
        this.myCards.add(c);
    }

    //methode pour retirer une carte a la main
    public void deleteCard(Carte c){
        this.myCards.remove(c);
    }

    //afficher les cartes de la main
    @Override 
    public String toString(){
        return this.myCards.toString();
    }
}