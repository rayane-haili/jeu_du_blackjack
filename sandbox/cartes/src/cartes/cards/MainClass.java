package cartes.cards;

public class MainClass {
    public static void main(String[] args){
        Deck paquet = new Deck();
        for(Carte c : paquet.getDeck()){
            System.out.println(c);
        }
    }
}