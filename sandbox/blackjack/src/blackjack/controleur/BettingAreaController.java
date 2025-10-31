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


public class BettingAreaController {
    PlayerTokenStackView sourceView;
    TableBlackJack model;
    Player player;
    public static Runnable onBetPlacedCallback;
    
    public BettingAreaController(PlayerTokenStackView sourceView, Player player, TableBlackJack model){
        this.sourceView = sourceView;
        this.player = player;
        this.model = model;
        
        this.sourceView.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int clicX = e.getX();
                int clicY = e.getY();
                for(int i=0; i<sourceView.getTokenArea().size();i++){
                    Rectangle r = sourceView.getTokenArea().get(i);
                    if(r.contains(clicX,clicY)){
                        Token token = player.getWallet().getTokens().get(i);
                        System.out.println(token);
                        model.bet(token,player);
                        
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
    
    //définir le callback
    public static void placeBet(Runnable onFinished) {
        onBetPlacedCallback = onFinished;
    }
}