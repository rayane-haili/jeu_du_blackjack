package blackjack.vue;

import javax.swing.JPanel;

import blackjack.modele.TableBlackJack;
import cartes.players.Player;
import blackjack.util.observer.ModelListener;
import java.util.*;
import java.awt.*;

/**
 * Classe abstraite représentant une vue dans le jeu de BlackJack.
 * Elle étend JPanel et implémente ModelListener pour écouter les changements du modèle.
 * Chaque vue est associée à un modèle TableBlackJack et éventuellement à un joueur spécifique.
 */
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

    /**
     * Méthode appelée lorsque quelque chose a changé dans le modèle.
     */
    @Override
    public void somethingHasChanged(Object source) {
        repaint();
        
    }

    /**
     * Renvoie les zones de jetons pour la détection des clics.
     */
    public ArrayList<Rectangle> getTokenArea(){
        return this.tokenArea;
    }
    
}
