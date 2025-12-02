package blackjack.modele;

import cartes.cards.*;

/**
 * Classe représentant une main de blackjack où les cartes ont des valeurs spécifiques pour le jeu de blackjack.
 * Elle hérite de la classe Hand.
 */
public class BlackjackHand extends Hand {

    public BlackjackHand(){
        super();
    }

    /**
     *une méthode pour calculer le total des points d'une main de blackjack
     * en tenant compte des règles spécifiques du blackjack pour les valeurs des cartes
     */
    public int getPoints(){
        int total = 0;
        int AsNb = 0;
        for(Carte card : this.getCards()){
            if(!card.getIsVisible()) continue;
            String value = card.getValue();
            if(value.equals("AS")){
                total += 11;
                AsNb++;
            }
            else if(value.equals("J") || value.equals("Q") || value.equals("K")){
                total += 10;
            }
            else{
                total += Integer.parseInt(value);
            }

        }

        /*
         * l'As peut valoir 1 ou 11 selon ce qui est plus avantageux sans depasser 21
         * si la somme depasse 21 on transforme un As de 11 en 1 et on répète tant que la main est >21 et qu'il reste des As comptés en 11
         */
        while(total > 21 && AsNb >0){
            total -=10;
            AsNb--;
        }
        return total;
    }

}