package blackjack;
import java.util.*;
import frameworkcard.cartes.*;
public class BlackJack {
    List<Carte> partie;
    public BlackJack(){
        this.partie = new ArrayList<>();
        partie.add(new Carte("as","pique"));
        partie.add(new Carte("7","pique"));
        partie.add(new Carte("8","pique"));
        partie.add(new Carte("dame","pique"));

    }
    public List<Carte> getCarte(){
        return this.partie;
    }
}