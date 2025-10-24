package blackjack.vue;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import cartes.token.*;
import cartes.players.*;
import blackjack.modele.*;

public class PlayerTokenFlatView extends View {
    private Wallet betWallet;

    public PlayerTokenFlatView(TableBlackJack model, Player player){
        super(model, player);
        this.betWallet = player.getBetWallet();
        setSize(getPreferredSize());
    }
    @Override
    public Dimension getPreferredSize() {
        return new Dimension(500, 100);
    }

    @Override
    protected void paintComponent(Graphics g){
        setBackground(new Color(0, 70, 0));
        super.paintComponent(g);
        List<Token> tokens = betWallet.getTokens();
        if (tokens == null || tokens.isEmpty()) return;

        int radius = 40;
        int spacing = 10;  
        int totalWidth = tokens.size() * (radius * 2 + spacing);
        int xPos = (getWidth() - totalWidth) / 2; 
        int yPos = getHeight() - (radius * 4) - 50; 

        g.setFont(new Font("Arial", Font.BOLD, 20));
        int charWidth = 10;  
        int tokenValueLength = 3;
        for (Token token : tokens) {
            switch(token.getValue()){
                case 1:
                    g.setColor(Color.ORANGE);
                    break;
                case 2:
                    g.setColor(Color.BLUE);
                    break;
                case 5:
                    g.setColor(Color.RED);
                    break;
                case 10:
                    g.setColor(Color.GREEN);
                    break;
                default:
                    g.setColor(Color.GRAY);
            }
            
            g.fillOval(xPos, yPos, radius * 2, radius * 2);  
            g.setColor(Color.BLACK);
            String tokenValue = token.toString();
            int textWidth = charWidth * tokenValue.length();  
            int textX = xPos + (radius * 2 - textWidth) / 2;  
            int textY = yPos + (radius * 2 + 20) / 2;  
            g.drawString(tokenValue, textX, textY);

    
        }
    }
}
