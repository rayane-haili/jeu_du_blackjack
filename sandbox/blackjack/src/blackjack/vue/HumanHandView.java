package blackjack.vue;

import java.io.IOException;
import java.util.LinkedList;

import javax.imageio.ImageIO;
import javax.swing.JPanel;

import blackjack.modele.BlackjackHand;
import blackjack.modele.TableBlackJack;
import blackjack.vue.View;
import cartes.cards.Carte;
import util.observer.ModelListener;

public class HumanHandView extends View {
    private BlackjackHand hand;
    public HumanHandView(TableBlackJack model){
      super(model);
      this.hand = (BlackjackHand) model.getHuman().getHand();
    }

    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        
    }






    
}
