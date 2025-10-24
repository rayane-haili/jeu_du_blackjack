package blackjack.vue;

import javax.swing.JPanel;

import blackjack.modele.TableBlackJack;
import cartes.players.Player;
import blackjack.util.observer.ModelListener;
import java.util.*;
import java.awt.*;

public abstract class View extends JPanel implements ModelListener {
    protected TableBlackJack model;
    protected Player player;
    protected ArrayList<Rectangle> tokenArea;
    public View(TableBlackJack model,Player player){
        this.model = model;
        this.player = player;
        this.tokenArea = new ArrayList<>();
        this.model.addModelListener(this);
    }
    @Override
    public void somethingHasChanged(Object source) {
        repaint();
        
    }

    public ArrayList<Rectangle> getTokenArea(){
        return this.tokenArea;
    }
    
}
