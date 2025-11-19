package blackjack.vue;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;
import cartes.token.*;
import cartes.players.*;
import blackjack.modele.*;


/**
 * Vue représentant la banque du casino dans le jeu de BlackJack.
 * Affiche les jetons de la banque avec leurs valeurs et quantités.
 */
public class BankView extends View {

    public BankView(TableBlackJack model){
        super(model,null);
        setOpaque(false);
        setSize(getPreferredSize());
    }
    
    /**
     * Définit la taille préférée de la vue de la banque.
     */
    @Override
    public Dimension getPreferredSize() {
        return new Dimension(500, 300);
    }

    /**
     * Définit la taille minimale de la vue de la banque.
     */
    @Override
    public Dimension getMinimumSize() {
        return getPreferredSize();
    }

    /**
     * Définit la taille maximale de la vue de la banque.
     */
    @Override
    public Dimension getMaximumSize() {
        return getPreferredSize();
    }

    /**
     * Dessine les jetons de la banque avec leurs valeurs et quantités.
     * Affiche également le total de la banque en bas de la vue.
     */
    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        int tokenWidth = 60;   
        int tokenHeight = 60;  
        int x = 0; // Position X actuelle
        int startY = 0; // Position Y fixe
        int space = 70; // Espace entre les jetons
        
        java.util.List<Integer> valeursDejaDessinees = new java.util.ArrayList<>();
        
        for(Token token : model.getBank().getTokens()) {
            int valeur = token.getValue();
            
            // Si cette valeur a déjà été dessinée, on passe au jeton suivant
            if (valeursDejaDessinees.contains(valeur)) {
                continue;
            }
            
            // Sinon, on l'ajoute à la liste
            valeursDejaDessinees.add(valeur);
            
            // Compter combien il y a de jetons de cette valeur
            int compteur = 0;
            for(Token t : model.getBank().getTokens()) {
                if (t.getValue() == valeur) {
                    compteur++;
                }
            }
            
            // Choisir la couleur selon la valeur
            Color tokenColor;      
            switch(valeur) {  
                case 1: tokenColor = Color.ORANGE; break;
                case 2: tokenColor = Color.RED; break;
                case 3: tokenColor = Color.GREEN; break;
                case 5: tokenColor = Color.BLUE; break;
                case 10: tokenColor = Color.MAGENTA; break;
                default: tokenColor = Color.GRAY;
            }
                        
            // Dessiner le jeton
            g2d.setColor(tokenColor);
            g2d.fillOval(x, startY, tokenWidth, tokenHeight);
                        
            // Contour
            g2d.setColor(Color.WHITE);
            g2d.drawOval(x, startY, tokenWidth, tokenHeight);
                        
            // Valeur au centre du jeton
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Arial", Font.BOLD, 14));
            String value = String.valueOf(valeur);  
            int textWidth = g2d.getFontMetrics().stringWidth(value);
            int textX = x + (tokenWidth - textWidth) / 2;
            int textY = startY + tokenHeight / 2 + 5;
            g2d.drawString(value, textX, textY);
                
            // Afficher le nombre d'occurrences en bas du jeton
            g2d.setFont(new Font("Arial", Font.BOLD, 12));
            String countText = "x" + compteur;
            int countTextWidth = g2d.getFontMetrics().stringWidth(countText);
            int countTextX = x + (tokenWidth - countTextWidth) / 2;
            int countTextY = startY + tokenHeight + 20;
            g2d.drawString(countText, countTextX, countTextY);
                
            // Passer au jeton suivant
            x += space;
        }
        
        // Afficher le total de la banque en bas 
        g2d.setFont(new Font("Arial", Font.BOLD, 16));
        g2d.setColor(new Color(0xFFD700));
        String betText = "Banque Casino : " + model.getBank().getSum() +"k";
        int totalTextWidth = g2d.getFontMetrics().stringWidth(betText);
        int totalTextX = (getWidth() - totalTextWidth) / 2; // Centré
        int totalTextY = startY + tokenHeight + 60;
        g2d.drawString(betText, totalTextX, totalTextY);
    }
}