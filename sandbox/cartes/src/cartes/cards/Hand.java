package cartes.cards;
import java.util.ArrayList;


public class Hand {
    private ArrayList<Carte> myCards ;

    //constructeur 
    public Hand(){
        this.myCards = new ArrayList<>();
    } 

    //getter
    public ArrayList<Carte> getCards(){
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
        ArrayList<String> result = new ArrayList<>();
        for(Carte carte : this.myCards){
            if(carte.getIsVisible()){
                result.add(carte.toString());
            } else {
                result.add("******");
            }

        }
        return result.toString();
    }
}