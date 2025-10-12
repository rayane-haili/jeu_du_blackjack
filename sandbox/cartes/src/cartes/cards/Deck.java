package cartes.cards;
import java.util.*;


public class Deck {
    private LinkedList<Carte> deck;
    public Deck(){
        this.deck = new LinkedList<>();
        // les couleurs
        String[] colors = {"♠","♥","♦","♣"};
        //les valeurs
        String[] values = {"2","3","4","5","6","7","8","9","10","Valet","Reine","Roi","As"};
        // On remplit le paquet
        for(String color : colors){
            for(String value : values){
                deck.add(new Carte(value,color));
            }
        }

    }
    //couper le paquet
    public void cut(){
        Random rand = new Random();
        //seuil de coupe min 4 cartes
        if(deck.size()<4){
            return;
        }
        int cutIndex = rand.nextInt(deck.size()-4)+2;
        LinkedList<Carte> part1 = new LinkedList<>(deck.subList(0, cutIndex));
        LinkedList<Carte> part2 = new LinkedList<>(deck.subList(cutIndex, deck.size()));
        deck.clear();
        deck.addAll(part2);
        deck.addAll(part1);
    }       
    // melanger le paquet
    public void shuffle(){
        for(int i = 0; i< 5; i++){
            Collections.shuffle(deck);
        }
        cut();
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
    
    //methode pour retourner le deck
    public LinkedList<Carte> getDeck(){
        return this.deck;
    }

    // retourner la taille du paquet
    public int getSize(){
        return deck.size();
    }
    
    
}