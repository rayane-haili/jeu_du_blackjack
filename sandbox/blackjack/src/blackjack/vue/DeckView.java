package blackjack.vue;

import javax.imageio.ImageIO;
import javax.swing.JPanel;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.awt.image.BufferedImage;

import blackjack.modele.TableBlackJack;
import blackjack.util.observer.ModelListener;
import blackjack.vue.View;
import cartes.cards.Carte;
import cartes.cards.Deck;

public class DeckView extends View{
    private Deck deck;
    public DeckView(TableBlackJack model){
        super(model,null);
        this.deck = this.model.getDeck();
        setSize(getPreferredSize());
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(300, 300);
    }

    @Override
    public void paintComponent(Graphics g){
        setBackground(new Color(0, 70, 0));
        super.paintComponent(g);
        int decalage = 1;
        int x = 10;
        int y = 10;
        int cardWidth = 145;   
        int cardHeight = 190;  
        LinkedList<Carte> cards = deck.getCards();
        Map<String, BufferedImage> imageCache = new HashMap<>();
        for(int i=0; i < cards.size();i++){
            String fileName = "back.png";
            BufferedImage img;
            try {
                if(!imageCache.containsKey(fileName)){
                    img = ImageIO.read(getClass().getResource("/images/cards/" + fileName));
                    imageCache.put(fileName,img);

                } else {
                    img = imageCache.get(fileName);
                }
                Image scaledImg = img.getScaledInstance(cardWidth, cardHeight, Image.SCALE_SMOOTH);
                g.drawImage(scaledImg, x, y, this);
                x += 1;
                y += 1;
            } catch (IOException e) {
                System.err.println("Erreur lors du chargement de l'image : " + fileName);
            }


        }
        
    }

    
}
