package blackjack.controleur;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import blackjack.modele.*;
import blackjack.vue.*;
import cartes.players.*;
import cartes.token.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Contrôleur gérant la zone de mise d'un joueur dans le jeu de BlackJack.
 */
public class BettingAreaController {
    Gui gui;
    PlayerTokenStackView sourceView;
    TableBlackJack model;
    Player player;
    public static Runnable onBetPlacedCallback;
    boolean betPlaced = false ;
    
    public BettingAreaController(Gui gui,PlayerTokenStackView sourceView, Player player, TableBlackJack model){
        this.gui = gui;
        this.sourceView = sourceView;
        this.player = player;
        this.model = model;
        
        this.sourceView.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if(betPlaced){
                    return ;
                }
                int clicX = e.getX();
                int clicY = e.getY();
                for(int i=0; i<sourceView.getTokenArea().size();i++){
                    Rectangle r = sourceView.getTokenArea().get(i);
                    if(r.contains(clicX,clicY)){
                        Token token = player.getWallet().getTokens().get(i);
                        System.out.println(token);
                        model.bet(token,player);
                        betPlaced = true;
                        
                        //la mise est placée
                        if (onBetPlacedCallback != null) {
                            onBetPlacedCallback.run();
                        }
                        break;
                    }
                }
            }
        });
    }

    /**
     * Réinitialise l'état de la mise pour permettre une nouvelle mise.
     */
    public void resetBet() {
        betPlaced = false;
        sourceView.repaint();
    }
    
    /**
     * Indique si une mise a été placée.
     */
    public boolean isBetPlaced() {
        return betPlaced;
    }


    
    /**
     * Configure le callback à exécuter lorsque la mise est placée.
     */
    public static void placeBet(Runnable onFinished) {
        onBetPlacedCallback = onFinished;
    }
}