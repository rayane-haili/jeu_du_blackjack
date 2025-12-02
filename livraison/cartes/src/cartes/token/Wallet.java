package cartes.token;

import java.util.*;

/**
 * Représente le portefeuille de jetons d'un joueur ou de la banque
 */
public class Wallet {
    List<Token> wallet;
    private boolean isPlayerWallet;
    
    /**
     * Constructeur par défaut pour un portefeuille de joueur
     */
    public Wallet(){
        this(true); //wallet initiale d'un joueur
    }
    
    /**
     * Constructeur pour un portefeuille de joueur ou de la banque
     * @param isPlayerWallet true si le portefeuille appartient à un joueur, false pour la banque
     */
    public Wallet(boolean isPlayerWallet){
        this.wallet = new ArrayList<>();//liste des jetons
        this.isPlayerWallet = isPlayerWallet;
        if(isPlayerWallet){
            this.giveInitialToken();
        }        
    }

    /**
     * Calcule la somme totale des valeurs des jetons dans le portefeuille
     */
    public int getSum(){
        int total = 0;
        for(Token t : wallet){
            total+= t.getValue();
        }
        return total;
    }

    /**
     * Vide le portefeuille de tous ses jetons
     */
    public void clearWallet(){
        this.wallet.clear();
    }

    /**
     * Ajoute un jeton au portefeuille
     */
    public void addToken(Token t){
        this.wallet.add(t);
    }

    /**
     * Retire un jeton du portefeuille
     */
    public void removeToken(Token t){
        this.wallet.remove(t);
    }

    /**
     * Retourne la liste des jetons dans le portefeuille
     */
    public List<Token> getTokens(){
        return this.wallet;
    }

    /**
     * Donne les jetons initiaux au portefeuille
     */
    public void giveInitialToken(){//token initiale
        this.addToken(new Token(1,true));
        this.addToken(new Token(2, true));
        this.addToken(new Token(3, true));
        this.addToken(new Token(5, true));
        this.addToken(new Token(10, true));

    }

    /**
     * Retourne une représentation textuelle du portefeuille
     */
    @Override
    public String toString(){
        if(this.wallet.isEmpty()){
            return "aucun jeton";
        }
        StringBuilder sb = new StringBuilder("[");
        int cpt = 0;
        for(Token t :wallet){
            sb.append(t.getValue()).append("k");
            cpt++;
            if(cpt<wallet.size()){
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

}
