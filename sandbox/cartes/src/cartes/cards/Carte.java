package cartes.cards;

public class Carte {
    private String valeur;
    private String couleur;
    private boolean isVisible;

    public Carte(String valeur,String couleur){
        this.valeur = valeur;
        this.couleur = couleur;
        this.isVisible = true;
    }

    //getters
    public String getValeur(){
        return this.valeur;
    }

    public String getCouleur(){
        return this.couleur;
    }

    @Override
    public String toString(){
        return this.valeur + " " + this.couleur;
    }

    public void setIsVisible(boolean appearence){
        this.isVisible = appearence;
    }
}