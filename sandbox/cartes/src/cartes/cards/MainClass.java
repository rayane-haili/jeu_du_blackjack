package cartes.cards;

public class MainClass {
    public static void main(String[] args){
        Deck paquet = new Deck();
        for(Carte c : paquet.getCards()){
            System.out.println(c);
        }
    }
}