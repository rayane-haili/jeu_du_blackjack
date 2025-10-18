package blackjack.vue;

import javax.imageio.ImageIO;
import javax.swing.JPanel;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.LinkedList;

import blackjack.modele.TableBlackJack;
import blackjack.util.observer.ModelListener;
import blackjack.vue.View;
import cartes.cards.Carte;
import cartes.cards.Deck;

public class DeckView extends View{
    private Deck deck;
    public DeckView(TableBlackJack model){
        super(model);
        this.deck = this.model.getDeck();
    }

    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        int decalage = 2;
        int x = 10;
        int y = 10;
        LinkedList<Carte> cards = deck.getCards();
        for(int i=0; i < cards.size();i++){
            String fileName = "back.png";
            BufferedImage img;
            try {
                img = ImageIO.read(getClass().getResource("/images/" + fileName));
                g.drawImage(img, x, y + (i * decalage), this);
            } catch (IOException e) {
                e.printStackTrace();
            }


        }
        
    }

    
}
