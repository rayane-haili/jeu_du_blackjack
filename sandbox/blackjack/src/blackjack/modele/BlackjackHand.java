package blackjack.modele;

import cartes.cards.*;

public class BlackjackHand extends Hand{

    /*
     * Constructeur pour initialiser une main de blackjack avec 2 cartes tirées d'un deck 
     */
    public BlackjackHand(Deck deck){
        super();
        for(int i = 0; i < 2; i++){
            Carte card = deck.DrawCard(); 
            if(card != null){//on vérifie quee la carte n'est pas vide
                this.addCard(card);
            }
        }
    }

    /* 
     *une méthode pour calculer le total des points d'une main de blackjack
     */
    public int getPoint(){
        int total = 0;
        int AsNb = 0;
        for(Carte card : this.getHand()){
            String value = card.getValeur();
            if(value.equals("As")){
                total += 11;
                AsNb++;
            }
            else if(value.equals("Valet") || value.equals("Reine") || value.equals("Roi")){
                total += 10;
            }
            else{
                total += Integer.parseInt(value);
            }

        }

        /* l'As peut valoir 1 ou 11 selon ce qui est plus avantageux sans depasser 21
         * si la somme depasse 21 on transforme un As de 11 en 1 et on répète tant que la main est >21 et qu'il reste des As comptés en 11
        */
        while(total > 21 && AsNb >0){
            total -=10;
            AsNb--;
        }
        return total;
    }

}