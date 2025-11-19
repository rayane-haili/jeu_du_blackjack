package blackjack.vue;
import javax.swing.*;
import java.awt.*;
import java.util.*;
import cartes.token.*;
import cartes.players.*;
import blackjack.modele.*;

/**
 * Vue représentant la pile de jetons d'un joueur dans le jeu de BlackJack.
 */
public class PlayerTokenStackView extends View {
    private Wallet wallet;
    private static final int TOKEN_WIDTH = 60;
    private static final int TOKEN_HEIGHT = 60;
    private static final int TOKEN_SPACING = 10;

    public PlayerTokenStackView(TableBlackJack model, Player player) {
        super(model, player);
        this.wallet = player.getWallet();
        setOpaque(false);
        setSize(getPreferredSize());
        updateTokenAreas();
    }

    /**
     * Notifie la vue que quelque chose a changé dans le modèle.
     */
    @Override
    public void somethingHasChanged(Object source) {
        updateTokenAreas(); // Cette vue spécifique met à jour ses zones
        repaint();
    }
    
    @Override
    public Dimension getPreferredSize() {
        return new Dimension(500, 200);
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
     * Dessine la représentation visuelle de la pile de jetons du joueur.
     */
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        java.util.List<Token> tokens = player.getWallet().getTokens();
        if (tokens == null || tokens.isEmpty()) return;

        int x = 0;
        int y = 0 ; // Position X actuelle
        int startX = 0;
        int startY = 0; // Position Y fixe
        int space = 70; 
        


        java.util.List<Integer> valeursDejaDessinees = new java.util.ArrayList<>();
        // Dessiner des cercles colorés au lieu d'images
        for(int i = 0; i < tokens.size(); i++) {
            Token token = tokens.get(i);
            int valeur = token.getValue();
            if (valeursDejaDessinees.contains(valeur)) {
                continue;
            }
            
            // Sinon, on l'ajoute à la liste
            valeursDejaDessinees.add(valeur);
            
            // Compter combien il y a de jetons de cette valeur
            int compteur = 0;
            for(Token t : player.getWallet().getTokens()) {
                if (t.getValue() == valeur) {
                    compteur++;
                }
            }
            


            
            // Choisir la couleur selon la valeur
            Color tokenColor;
            switch(token.getValue()) {
                case 1: tokenColor = Color.ORANGE; break;
                case 2: tokenColor = Color.RED; break;
                case 3: tokenColor = Color.GREEN; break;
                case 5: tokenColor = Color.BLUE; break;
                case 10: tokenColor = Color.MAGENTA; break;
                default: tokenColor = Color.GRAY;
            }
            
            // Dessiner le jeton
            g2d.setColor(tokenColor);
            g2d.fillOval(x, y, TOKEN_WIDTH, TOKEN_HEIGHT);
            
            // Contour
            g2d.setColor(Color.WHITE);
            g2d.drawOval(x, y, TOKEN_WIDTH, TOKEN_HEIGHT);
            
            // Valeur au centre
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Arial", Font.BOLD, 14));
            String value = String.valueOf(token.getValue());
            int textWidth = g2d.getFontMetrics().stringWidth(value);
            int textX = x + (TOKEN_WIDTH - textWidth) / 2;
            int textY = y + TOKEN_HEIGHT / 2 + 5;
            g2d.drawString(value, textX, textY);


            // Afficher le nombre d'occurrences en bas du jeton
            g2d.setFont(new Font("Arial", Font.BOLD, 12));
            String countText = "x" + compteur;
            int countTextWidth = g2d.getFontMetrics().stringWidth(countText);
            int countTextX = x + (TOKEN_WIDTH - countTextWidth) / 2;
            int countTextY = startY + TOKEN_HEIGHT + 20;
            g2d.drawString(countText, countTextX, countTextY);
            x += space;

        }



        
        // Afficher le total
        if (!tokens.isEmpty()) {
            g2d.setFont(new Font("Arial", Font.BOLD, 16));
            g2d.setColor(new Color(0xFFD700));
            String totalText = "Total: " + player.getWallet().getSum() + "k";
            g2d.drawString(totalText, startX, startY + TOKEN_HEIGHT + 45);
        }
    }

    /**
     * Met à jour les zones de jetons pour la détection des clics.
     */
    protected void updateTokenAreas() {
        tokenArea.clear(); // vider les anciennes zones
        
        java.util.List<Token> tokens = player.getWallet().getTokens();
        int startX = 10;
        int startY = 10;
        
        for (int i = 0; i < tokens.size(); i++) {
            int x = startX + (i * 2 * (TOKEN_WIDTH / 2)) - 10;
            int y = startY;
            tokenArea.add(new Rectangle(x, y, TOKEN_WIDTH, TOKEN_HEIGHT));
        }
    }
}