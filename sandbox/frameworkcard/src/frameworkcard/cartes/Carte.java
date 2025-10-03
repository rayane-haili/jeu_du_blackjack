package frameworkcard.cartes;

public class Carte {
    String valeur;
    String couleur;
    public Carte(String valeur,String couleur){
        this.valeur = valeur;
        this.couleur = couleur;
    }
    @Override
    public String toString(){
        return this.valeur + " " + this.couleur;
    }
}