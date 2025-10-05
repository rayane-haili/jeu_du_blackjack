package cartes.cards;
import java.util.LinkedList;


public class Hand {
    private LinkedList<Carte> myCards ;

    //constructeur 
    public Hand(Deck deck){
        this.myCards = new LinkedList<>();

        //on pioche deux cartes si notre paquets n'est pas vide 
        for(int i=0;i<2;i++){
            Carte c = deck.DrawCard();
            if(c != null){
                this.myCards.add(c);
            }
        }
    } 

    //methode pour ajouter une carte a la main 
    public void ajouter(Carte c){
        this.myCards.add(c);
    }

    //methode pour calculer les points de une main
    public int getPoints(){
        
        int somme = 0 ;
        for(Carte c : this.myCards){
            String valeur = c.getValeur();
            int valInt = 0;
            switch(valeur){
                case "Valet":
                case "Reine" :
                case "Roi" :
                    valInt = 10;
                    break;
                case "As" :
                    valInt = 1;
                    break;
                default :
                    valInt = Integer.parseInt(valeur); //pour les cartes de 2 vers 10
            }
            somme += valInt;
                
        }
        return somme;
    }


    //afficher les cartes de la main
    @Override 
    public String toString(){
        return this..myCards.toString();
    }
}