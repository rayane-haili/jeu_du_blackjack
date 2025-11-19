package cartes.cards;

/**
 * Classe principale pour tester le deck de cartes.
 */
public class MainClass {
    public static void main(String[] args){
        Deck paquet = new Deck();
        for(Carte c : paquet.getCards()){
            System.out.println(c);
        }
    }
}