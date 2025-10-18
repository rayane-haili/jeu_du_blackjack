package blackjack.vue;

import javax.swing.JPanel;

import blackjack.modele.TableBlackJack;
import util.observer.ModelListener;

public abstract class View extends JPanel implements ModelListener {
    protected TableBlackJack model;
    public View(TableBlackJack model){
        this.model = model;
        this.model.addModelListener(this);
    }
    @Override
    public void somethingHasChanged(Object source) {
        repaint();
        
    }
    
}
