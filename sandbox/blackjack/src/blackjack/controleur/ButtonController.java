package blackjack.controleur;


import blackjack.vue.Gui;
import blackjack.modele.*;
import cartes.players.*;
import cartes.cards.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ButtonController {

    private Gui gui;
    private TableBlackJack model;

    public ButtonController(Gui gui, TableBlackJack model) {
        this.gui = gui;
        this.model = model;
        
        // Ajout des listeners pour les boutons
        gui.getHitButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                onHit();
            }
        });
        
        gui.getStandButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                onStand();
            }
        });
    }

   
    private void onHit() {
        Player currentPlayer = model.getCurrentPlayer();
        
        if (currentPlayer != null) {
            model.distributeCards(currentPlayer, true);
        }
    }

    
    private void disableButtons() {
        gui.getHitButton().setEnabled(false);
        gui.getStandButton().setEnabled(false);
        
    }

    
    public void activateButtons() {
        gui.getHitButton().setEnabled(true);
        gui.getStandButton().setEnabled(true);
    }

    
    private void onStand() {
        disableButtons();
          
    }
    
    
    
}
