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
    private boolean standPressed ; 

    public ButtonController(Gui gui, TableBlackJack model) {
        this.gui = gui;
        this.model = model;
        this.standPressed = false;
        
        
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

    public void resetStandPressed() {
        this.standPressed = false;
    }
    public void onHit() {
        Player currentPlayer = model.getCurrentPlayer();
        
        if (currentPlayer != null) {
            model.distributeCards(currentPlayer, true);
        }
    }

    
    public void disableButtons() {
        gui.getHitButton().setEnabled(false);
        gui.getStandButton().setEnabled(false);
        
    }

    
    public void activateButtons() {
        gui.getHitButton().setEnabled(true);
        gui.getStandButton().setEnabled(true);
    }

    
    public void onStand() {
        disableButtons();
        this.standPressed = true;
          
    }

    public boolean getStandPressed(){
        return this.standPressed;
    }
    
    
    
}
