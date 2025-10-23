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
        return new Dimension(650, 250);
    }


    @Override
    public void paintComponent(Graphics g){
        setBackground(new Color(0, 10, 0));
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
                    img = ImageIO.read(getClass().getResource("/images/" + fileName));
                    imageCache.put(fileName,img);

                } else {
                    img = imageCache.get(fileName);
                }
                Image scaledImg = img.getScaledInstance(cardWidth, cardHeight, Image.SCALE_SMOOTH);
                g.drawImage(scaledImg, x + (i * (cardWidth / 3)), y, this);
            } catch (IOException e) {
               System.err.println("Erreur lors du chargement de l'image : " + fileName);
            }


        }
        
    }






    
}
