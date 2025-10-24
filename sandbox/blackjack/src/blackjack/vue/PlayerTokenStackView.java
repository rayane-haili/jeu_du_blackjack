
package blackjack.vue;
import java.io.IOException;
import javax.swing.*;
import java.awt.*;
import java.util.*;
import cartes.token.*;
import cartes.players.*;
import blackjack.modele.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

public class PlayerTokenStackView extends View {
    private Wallet wallet;

    public PlayerTokenStackView(TableBlackJack model, Player player) {
        super(model, player);
        this.wallet = player.getWallet();
        setSize(getPreferredSize());
    }
    @Override
    public Dimension getPreferredSize() {
        return new Dimension(500, 200);
    }


    @Override
    public void paintComponent(Graphics g) {
        setBackground(new Color(0, 70, 0));
        super.paintComponent(g);
        int decalage = 4;
        int x = 10;
        int y = 10;
        int tokenWidth = 60;   
        int tokenHeight = 60;  
        java.util.List<Token> tokens = this.wallet.getTokens();
        Map<String, BufferedImage> imageCache = new HashMap<>();
        for(int i=0; i < tokens.size();i++){
            String fileName;
            fileName = tokens.get(i).toString() +".png";
            System.out.println(fileName);
            
            BufferedImage img;
            try {
                if(!imageCache.containsKey(fileName)){
                    img = ImageIO.read(getClass().getResource("/images/token/" + fileName));
                    imageCache.put(fileName,img);

                } else {
                    img = imageCache.get(fileName);
                }
                Image scaledImg = img.getScaledInstance(tokenWidth, tokenHeight, Image.SCALE_SMOOTH);
                x = x + (i * (tokenWidth / 3));
                g.drawImage(scaledImg,x , y, this);
            } catch (IOException e) {
               System.err.println("Erreur lors du chargement de l'image : " + fileName);
            }

        
        }
    }
}

