package blackjack.vue;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import blackjack.modele.TableBlackJack;
import cartes.cards.Carte;
import cartes.cards.Deck;

/**
 * Vue représentant le deck de cartes dans le jeu de BlackJack.
 */
public class DeckView extends View {
    private Deck deck;
    
    public DeckView(TableBlackJack model){
        super(model, null);
        this.deck = model.getDeck();
        setOpaque(false);
        setSize(getPreferredSize());
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(200, 250);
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
     * Dessine la représentation visuelle du deck de cartes.
     */
    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        int cardWidth = 80;   
        int cardHeight = 120;  
        LinkedList<Carte> cards = this.deck.getCards();
        
        int startX = 10;
        int startY = 10;
        
        // Dessiner la pile de cartes avec un effet d'empilement
        for(int i = 0; i < Math.min(cards.size(), 10); i++) {
            // Dessiner le rectangle de la carte avec décalage
            g2d.setColor(Color.WHITE);
            g2d.fillRoundRect(startX + i, startY + i, cardWidth, cardHeight, 8, 8);
            
            // Bordure
            g2d.setColor(Color.WHITE);
            g2d.drawRoundRect(startX + i, startY + i, cardWidth, cardHeight, 8, 8);
            
            // Dessin de la carte face cachée
            g2d.setColor(Color.RED);
            g2d.fillRoundRect(startX + i + 3, startY + i + 3, cardWidth - 6, cardHeight - 6, 5, 5);
            
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Arial", Font.BOLD, 10));
            g2d.drawString("BACK", startX + i + 25, startY + i + cardHeight / 2);
        }
        
        // Afficher le nombre de cartes restantes
        g2d.setFont(new Font("Arial", Font.BOLD, 16));
        g2d.setColor(Color.YELLOW);
        String countText = "Cartes: " + cards.size();
        g2d.drawString(countText, startX, startY + cardHeight + 30);
    }
}