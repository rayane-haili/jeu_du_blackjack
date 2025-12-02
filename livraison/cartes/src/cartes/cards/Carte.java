package cartes.cards;

/**
 * Classe représentant une carte dans un jeu de cartes.
 */
public class Carte {
    private String value;
    private String color;
    private boolean isVisible;

    /**
     * Constructeur de la classe Carte.
     */
    public Carte(String value,String color){
        this.value = value;
        this.color = color;
        this.isVisible = true;
    }

    /**
     * Getter pour la valeur de la carte.
     */
    public String getValue(){
        return this.value;
    }

    /**
     * Getter pour la couleur de la carte.
     */
    public String getColor(){
        return this.color;
    }

    /**
     * Retourne une représentation sous forme de chaîne de caractères de la carte.
     */
    @Override
    public String toString(){
        return this.value + " " + this.color;
    }

    /**
     * Setter pour la visibilité de la carte.
     */
    public void setIsVisible(boolean appearence){
        this.isVisible = appearence;
    }

    /**
     * Getter pour la visibilité de la carte.
     */
    public boolean getIsVisible(){
        return isVisible;
    }

    /**
     * Retourne le nom formaté de la carte.
     */
    public String getFormatName(){
        if(color.equals("♠")){
            return value + "S";
        }
        else if(color.equals("♥")){
            return value + "H";
        }
        else if(color.equals("♦")){
            return value + "D";
        }
        else if(color.equals("♣")){
            return value + "C";
        }
        return "back";
    }
}