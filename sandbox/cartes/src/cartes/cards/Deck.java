package cartes.cards;
import java.util.*;


public class Deck {
    private LinkedList<Carte> deck;
    
    public Deck(){
        this.deck = new LinkedList<>();
        initializeDeck();
    }
    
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
    
    public void reinitialize() {
        initializeDeck();  
        shuffle();        
    }
    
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
    
    public void shuffle(){
        for(int i = 0; i< 5; i++){
            Collections.shuffle(deck);
        }
        cut();
    }
    
    public Carte DrawCard(){
        if(!deck.isEmpty()){
            return deck.pop();
        }
        return null;
    }
    
    public void addCard(Carte card){
        deck.add(card);
    }
    
    public LinkedList<Carte> getCards(){
        return this.deck;
    }
    
    public int getSize(){
        return deck.size();
    }
}