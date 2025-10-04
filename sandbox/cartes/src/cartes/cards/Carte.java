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
    @Override
    public String toString(){
        return this.valeur + " " + this.couleur;
    }

    public void setIsVisible(boolean appearence){
        this.isVisible = appearence;
    }
}