package blackjack.vue;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import blackjack.modele.BlackjackHand;
import blackjack.modele.TableBlackJack;
import blackjack.vue.View;
import cartes.cards.Carte;
import cartes.players.Player;

/**
 * Vue représentant la main d'un joueur dans le jeu de BlackJack.
 */
public class PlayerHandView extends View {
    private BlackjackHand hand;
    
    public PlayerHandView(TableBlackJack model, Player player) {
        super(model, player);
        this.hand = (BlackjackHand) player.getHand();
        setOpaque(false);
        setSize(getPreferredSize());
    }
    
    @Override
    public Dimension getPreferredSize() {
        return new Dimension(650, 270);
    }

    @Override
    public Dimension getMinimumSize() {
        return getPreferredSize();
    }

    @Override
    public Dimension getMaximumSize() {
        return getPreferredSize();
    }

    /**
     * Dessine la représentation visuelle de la main du joueur.
     */
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        int cardWidth = 100;   
        int cardHeight = 140;  
        ArrayList<Carte> cards = hand.getCards();
        
        int startX = 10;
        int startY = 10;
        
        for(int i = 0; i < cards.size(); i++) {
            Carte carte = cards.get(i);
            
            // Dessiner le rectangle de la carte
            g2d.setColor(Color.WHITE);
            g2d.fillRoundRect(startX + (i * (cardWidth / 2)), startY, cardWidth, cardHeight, 10, 10);
            
            // Bordure
            g2d.setColor(Color.BLACK);
            g2d.drawRoundRect(startX + (i * (cardWidth / 2)), startY, cardWidth, cardHeight, 10, 10);
            
            if(!carte.getIsVisible()) {
                // Carte face cachée
                g2d.setColor(Color.RED);
                g2d.fillRoundRect(startX + (i * (cardWidth / 2)) + 5, startY + 5, cardWidth - 10, cardHeight - 10, 5, 5);
                g2d.setColor(Color.WHITE);
                g2d.setFont(new Font("Arial", Font.BOLD, 12));
                g2d.drawString("BACK", startX + (i * (cardWidth / 2)) + 35, startY + cardHeight / 2);
            } else {
                // Carte face visible
                g2d.setColor(Color.BLACK);
                g2d.setFont(new Font("Arial", Font.BOLD, 16));
                
                // Déterminer la couleur
                String couleur = carte.getFormatName();
                if (couleur.contains("H") || couleur.contains("D")) {
                    g2d.setColor(Color.RED);
                } else {
                    g2d.setColor(Color.BLACK);
                }
                
                // Afficher la valeur et couleur
                String valeur = carte.getValue();
                g2d.drawString(valeur, startX + (i * (cardWidth / 2)) + 10, startY + 20);
                
                // Dessiner un symbole simple au centre
                g2d.setFont(new Font("Arial", Font.BOLD, 24));
                if (couleur.contains("H")) {
                    g2d.drawString("♥", startX + (i * (cardWidth / 2)) + 40, startY + cardHeight / 2 + 10);
                } else if (couleur.contains("D")) {
                    g2d.drawString("♦", startX + (i * (cardWidth / 2)) + 40, startY + cardHeight / 2 + 10);
                } else if (couleur.contains("C")) {
                    g2d.drawString("♣", startX + (i * (cardWidth / 2)) + 40, startY + cardHeight / 2 + 10);
                } else if (couleur.contains("S")) {
                    g2d.drawString("♠", startX + (i * (cardWidth / 2)) + 40, startY + cardHeight / 2 + 10);
                }
            }
        }
        
        // Afficher les points
        g2d.setFont(new Font("Arial", Font.BOLD, 24));
        g2d.setColor(new Color(0xFFD700));
        String points = Integer.toString(this.hand.getPoints());
        
        int textX = startX + (cards.size() * (cardWidth / 2)) + 20;
        int textY = startY + cardHeight + 30;
        int start = Math.max(textX,150);
        g2d.drawString("Points: " + points, start, textY);
        
        // Afficher le nom du joueur
        g2d.drawString(player.getName(), 10, 40 + cardHeight);
    }
}