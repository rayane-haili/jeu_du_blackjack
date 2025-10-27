package blackjack.vue;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.io.IOException;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import cartes.token.*;
import cartes.players.*;
import blackjack.modele.*;

public class PlayerTokenFlatView extends View {
    private Wallet betWallet;// à remplacer par betToken

    public PlayerTokenFlatView(TableBlackJack model, Player player){
        super(model, player);
        this.betWallet = player.getBetWallet();
        setOpaque(false);
        setSize(getPreferredSize());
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

    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        List<Token> tokens = betWallet.getTokens();
        if (tokens == null || tokens.isEmpty()) return;

        int tokenWidth = 60;   
        int tokenHeight = 60;  
        
        int startX = 10;
        int startY = 10;
        
        // Dessiner des cercles colorés au lieu d'images
        for(int i = 0; i < tokens.size(); i++) {
            Token token = tokens.get(i);
            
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
            
            int x = startX + (i * (tokenWidth / 2));
            int y = startY;
            
            // Dessiner le jeton
            g2d.setColor(tokenColor);
            g2d.fillOval(x, y, tokenWidth, tokenHeight);
            
            // Contour
            g2d.setColor(Color.WHITE);
            g2d.drawOval(x, y, tokenWidth, tokenHeight);
            
            // Valeur au centre
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Arial", Font.BOLD, 14));
            String value = String.valueOf(token.getValue());
            int textWidth = g2d.getFontMetrics().stringWidth(value);
            int textX = x + (tokenWidth - textWidth) / 2;
            int textY = y + tokenHeight / 2 + 5;
            g2d.drawString(value, textX, textY);
        }
        
        // Afficher le total
        if (!tokens.isEmpty()) {
            int totalBet = 0;
            for (Token token : tokens) {
                totalBet += token.getValue();
            }
            g2d.setFont(new Font("Arial", Font.BOLD, 16));
            g2d.setColor(Color.YELLOW);
            String betText = "Mise: " + totalBet;
            g2d.drawString(betText, startX, startY + tokenHeight + 30);
        }
    }
}