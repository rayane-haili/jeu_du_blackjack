package blackjack.controleur;


import blackjack.vue.Gui;
import blackjack.modele.*;
import cartes.players.*;
import cartes.cards.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Contrôleur gérant les boutons "HIT" et "STAND" pour le joueur humain dans le jeu de BlackJack.
 */
public class ButtonController {

    private Gui gui;
    private TableBlackJack model;
    private boolean standPressed ; 
    private boolean humanTurn ; 
    private Runnable humanFinished;

    public ButtonController(Gui gui, TableBlackJack model) {
        this.gui = gui;
        this.model = model;
        this.standPressed = false;
        this.humanTurn = false;
        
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

    /**
     * Démarre le tour du joueur humain, activant les boutons et gérant les actions.
     * @param onFinished Callback à exécuter lorsque le tour est terminé.
     */
    public void startHumanTurn(Runnable onFinished) {
        this.humanTurn = true;
        this.standPressed = false;
        this.humanFinished = onFinished;
        activateButtons();
        
        BlackjackHand hand = (BlackjackHand) model.getHuman().getHand();
        if(hand.getPoints() == 21) {
            JOptionPane.showMessageDialog(gui, "Humain a un BlackJack!");
            Timer timer = new Timer(1000, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    endHumanTurn();
                }
            });
            timer.setRepeats(false);
            timer.start();
        } else {
            JOptionPane.showMessageDialog(gui, "Humain c'est à ton tour de jouer : HIT or STAND");
        }
}

    /**
     * Termine le tour du joueur humain, désactivant les boutons et exécutant le callback.
     */
    private void endHumanTurn() {
        disableButtons();
        this.humanTurn = false;
        this.standPressed = true;
        if(humanFinished != null){
            humanFinished.run();
        }
    }
    
    /**
     * Gère l'action du bouton "HIT" pour le joueur humain.
     */
    public void onHit() {
        if(!humanTurn) return ;
        Player human = model.getHuman();
        model.distributeCards(human, true);
        
        BlackjackHand hand = (BlackjackHand) human.getHand();
        if(hand.getPoints() >= 21) {
            endHumanTurn();
        }
    }
    public void onStand() {
        disableButtons();
        this.standPressed = true;
        endHumanTurn();
          
    }
    
    /**
     * Active les boutons "HIT" et "STAND" pour le joueur humain.
     */
    public void activateButtons() {
        gui.getHitButton().setEnabled(true);
        gui.getStandButton().setEnabled(true);
    }

    /**
     * Désactive les boutons "HIT" et "STAND" pour le joueur humain.
     */
    public void disableButtons() {
        gui.getHitButton().setEnabled(false);
        gui.getStandButton().setEnabled(false);
        
    }

    /**
     * Indique si le bouton "STAND" a été pressé.
     */
    public boolean getStandPressed(){
        return this.standPressed;
    }

    /**
     * Réinitialise l'état du bouton "STAND" pour une nouvelle partie.
     */
    public void resetStandPressed() {
        this.standPressed = false;
    }
    
    
    
}
