package cartes.cards;
import java.util.ArrayList;

/**
 * Classe représentant la main d'un joueur, contenant ses cartes.
 */
public class Hand {
    private ArrayList<Carte> myCards ;

    //constructeur 
    public Hand(){
        this.myCards = new ArrayList<>();
    } 

    /**
     * Retourne la liste des cartes dans la main.
     */
    public ArrayList<Carte> getCards(){
        return this.myCards;
    }

    /**
     * Vide la main en retirant toutes les cartes.
     */
    public void clearHand(){
        this.myCards.clear();
        
    }

    /**
     * Ajoute une carte à la main avec une visibilité spécifiée.
     * @param c La carte à ajouter.
     * @param visibility La visibilité de la carte (true pour visible, false pour cachée
     */
    public void addCard(Carte c,boolean visibility){
        c.setIsVisible(visibility);
        this.myCards.add(c);
    }

    /**
     * Supprime une carte spécifique de la main.
     * @param c La carte à supprimer.
     */
    public void deleteCard(Carte c){
        this.myCards.remove(c);
    }

    /**
     * Retourne une représentation sous forme de chaîne de caractères de la main.
     */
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