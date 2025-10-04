package cartes.cards;
import java.util.*;


public class Deck {
    private LinkedList<Carte> deck;
    public Deck(){
        this.deck = new LinkedList<>();
        // les couleurs
        String[] couleurs = {"Pique","Coeur","Carreau","Trèfle"};
        //les valeurs
        String[] valeurs = {"2","3","4","5","6","7","8","9","10","Valet","Reine","Roi","As"};
        // On remplit le paquet
        for(String couleur : couleurs){
            for(String valeur : valeurs){
                deck.add(new Carte(valeur,couleur));
            }
        }

    }
    // melanger le paquet
    public void shuffle(){
        Collections.shuffle(deck);
    }
    public LinkedList<Carte> getDeck(){
        return deck;
    }
    // piocher une carte
    public Carte DrawCard(){
        if(!deck.isEmpty()){
            return deck.pop();
        }
        return null;
    }
    // Ajouter une carte au paquet
    public void addCard(Carte card){
        deck.add(card);
    }
    // retourner la taille du paquet
    public int getSize(){
        return deck.size();
    }
    
    
}