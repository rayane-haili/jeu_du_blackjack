package cartes.cards;
import java.util.*;

/**
 * Classe représentant un deck de cartes.
 */
public class Deck {
    private LinkedList<Carte> deck;
    
    public Deck(){
        this.deck = new LinkedList<>();
        initializeDeck();
    }
    
    /**
     * Initialise le deck avec un ensemble standard de 52 cartes.
     * Chaque carte est représentée par une valeur et une couleur.
     * Les couleurs sont : Pique (♠), Cœur (♥), Carreau (♦), Trèfle (♣).
     * Les valeurs sont : 2 à 10, Valet (J), Dame (Q), Roi (K), As (AS).
     * Chaque combinaison de valeur et de couleur est ajoutée au deck.
     */
    private void initializeDeck() {
        String[] colors = {"♠","♥","♦","♣"};
        String[] values = {"2","3","4","5","6","7","8","9","10","J","Q","K","AS"};
        
        deck.clear(); 
        for(String color : colors){
            for(String value : values){
                deck.add(new Carte(value, color));
            }
        }
    }
    
    /**
     * Réinitialise le deck en le remplissant à nouveau avec les cartes standard et en les mélangeant.
     */
    public void reinitialize() {
        initializeDeck();  
        shuffle();        
    }
    
    /**
     * Coupe le deck à un index aléatoire entre 2 et la taille du deck moins 2,
     * puis réorganise les cartes en plaçant la seconde moitié avant la première.
     */
    public void cut(){
        Random rand = new Random();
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
    
    /**
     * Mélange le deck en utilisant plusieurs passages de mélange aléatoire,
     * puis effectue une coupe du deck.
     */
    public void shuffle(){
        for(int i = 0; i< 5; i++){
            Collections.shuffle(deck);
        }
        cut();
    }
    
    /**
     * Tire une carte du dessus du deck.
     * @return La carte tirée, ou null si le deck est vide.
     */
    public Carte DrawCard(){
        if(!deck.isEmpty()){
            return deck.pop();
        }
        return null;
    }
    
    /**
     * Ajoute une carte au bas du deck.
     */
    public void addCard(Carte card){
        deck.add(card);
    }
    
    /**
     * Retourne la liste des cartes dans le deck.
     */
    public LinkedList<Carte> getCards(){
        return this.deck;
    }
    
    /**
     * Retourne la taille actuelle du deck.
     */
    public int getSize(){
        return deck.size();
    }
}