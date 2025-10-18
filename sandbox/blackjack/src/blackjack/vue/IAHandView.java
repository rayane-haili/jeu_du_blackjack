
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

public class IAHandView extends View {
    private BlackjackHand hand;
    public IAHandView(TableBlackJack model){
      super(model);
      this.hand = (BlackjackHand) model.getAIPlayer().gethand();
    }

    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        
    }






    
}
