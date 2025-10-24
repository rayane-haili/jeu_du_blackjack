package blackjack.vue;

import java.io.IOException;
import java.util.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import javax.swing.JPanel;
import java.awt.*;
import blackjack.modele.BlackjackHand;
import blackjack.modele.TableBlackJack;
import blackjack.vue.View;
import cartes.cards.Carte;
import cartes.players.Player;
import blackjack.util.observer.ModelListener;

public class PlayerHandView extends View {
    private BlackjackHand hand;
    public  PlayerHandView(TableBlackJack model,Player player){
      super(model,player);
      this.hand = (BlackjackHand) player.getHand();
      setSize(getPreferredSize());
    }
    @Override
    public Dimension getPreferredSize() {
        return new Dimension(650, 270);
    }


    @Override
    public void paintComponent(Graphics g){
        setBackground(new Color(0, 70, 0));
        super.paintComponent(g);
        int decalage = 4;
        int x = 10;
        int y = 10;
        int cardWidth = 145;   
        int cardHeight = 190;  
        ArrayList<Carte> cards = hand.getCards();
        Map<String, BufferedImage> imageCache = new HashMap<>();
        for(int i=0; i < cards.size();i++){
            String fileName;
           
            if(cards.get(i).getIsVisible() == false){
                fileName = "back.png";
            } else {
                fileName = cards.get(i).getFormatName()+".png";
            }
            
            BufferedImage img;
            try {
                if(!imageCache.containsKey(fileName)){
                    img = ImageIO.read(getClass().getResource("/images/cards/" + fileName));
                    imageCache.put(fileName,img);

                } else {
                    img = imageCache.get(fileName);
                }
                Image scaledImg = img.getScaledInstance(cardWidth, cardHeight, Image.SCALE_SMOOTH);
                x = x + (i * (cardWidth / 3));
                g.drawImage(scaledImg,x , y, this);
            } catch (IOException e) {
               System.err.println("Erreur lors du chargement de l'image : " + fileName);
            }

        
        }
        int textX = x + cardWidth + 30;  
        int textY = y + cardHeight;
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.setColor(new Color(0xFFD700));
        String points = Integer.toString(this.hand.getPoints());
        g.drawString(points,textX,textY);
        textX = 10;
        textY = 40 + cardHeight ;
        g.drawString(player.getName(),textX,textY);

        
    }






    
}
