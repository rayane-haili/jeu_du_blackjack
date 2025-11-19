package cartes.token;

/**
 * Représente un jeton avec une valeur et une visibilité
 */
public class Token {
    private int value;
    private boolean isVisible;
    public Token(int value,boolean isVisible){
        this.value = value;
        this.isVisible = isVisible;
    }

    /**
     * Retourne la valeur du jeton
     */
    public int getValue(){
       return this.value;
    }
    /**
     * Indique si le jeton est visible
     */
    public boolean getIsVisible(){
        return this.isVisible;
    }

    /**
     * Définit la visibilité du jeton
     */
    public void setIsVisible(boolean appearance){
        this.isVisible = appearance;
    }

    /**
     * Retourne une représentation textuelle du jeton
     */
    @Override
    public String toString(){
        return this.value + "k";
    }
}
