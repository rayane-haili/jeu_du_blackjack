
package blackjack.vue;

package blackjack.vue;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class PlayerTokenStackView extends View {
    private Wallet wallet;

    public PlayerTokenStackView(TableBlackJack model, Player player) {
        super(model, player);
        this.wallet = player.getWallet();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        List<Token> tokens = this.wallet.getTokens();
        int xPos = 50;
        int yPos = 50;  
        int radius = 40;  
        int spacing = 10;  
    
        g.setFont(new Font("Arial", Font.BOLD, 20));
        int charWidth = 10;  
        int tokenValueLength = 3;
        for (Token token : tokens) {
            
            g.setColor(Color.ORANGE); // a modifier 
            g.fillOval(xPos, yPos, radius * 2, radius * 2);  
            g.setColor(Color.BLACK);
            String tokenValue = token.toString();
            int textWidth = charWidth * tokenValue.length();  
            int textX = xPos + (radius * 2 - textWidth) / 2;  
            int textY = yPos + (radius * 2 + 20) / 2;  
            g.drawString(tokenValue, textX, textY);
            
            
            xPos += spacing;  
        }
    }
}

