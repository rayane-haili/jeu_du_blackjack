package blackjack.vue;

import javax.swing.*;
import java.awt.*;
import blackjack.modele.*;
import cartes.players.*;

public class Gui extends JFrame {
    TableBlackJack model;
    PlayerHandView humanView;
    PlayerHandView dealerView;
    DeckView deckView;
    PlayerTokenStackView humanStackView;
    PlayerTokenFlatView humanFlatView;

    PlayerHandView iaView;

    PlayerTokenStackView dealerStackView;
    PlayerTokenFlatView dealerFlatView;


    

    public Gui() {

        super("BlackJack");
        this.model = new TableBlackJack();
        this.model.distributeTwoCards();
        
        this.humanView = new PlayerHandView(model, model.getHuman());
        this.dealerView = new PlayerHandView(model, model.getDealer());
        this.iaView = new PlayerHandView(model, model.getAIPlayer());

        this.deckView = new DeckView(model);
        this.humanStackView = new PlayerTokenStackView(model, model.getHuman());
        this.humanFlatView = new PlayerTokenFlatView(model,model.getHuman());

        this.dealerStackView = new PlayerTokenStackView(model, model.getDealer());
        this.dealerFlatView = new PlayerTokenFlatView(model,model.getDealer());

        Color tableGreen = new Color(0, 70, 0);
        JPanel mainPanel = new JPanel();
        
        mainPanel.setBackground(tableGreen);
  
        mainPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        // Ajout de dealerView en haut (ligne 0, colonne 0)
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.NORTH;
        mainPanel.add(this.dealerView, gbc);

        
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.SOUTHEAST;
        mainPanel.add(this.humanView, gbc);

        
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.SOUTHWEST;
        mainPanel.add(this.iaView, gbc);


        gbc.gridx = 2; 
        gbc.gridy = 1; 
        gbc.anchor = GridBagConstraints.EAST;

        mainPanel.add(this.deckView, gbc);


        setContentPane(mainPanel);

        
        setSize(1000, 700); 
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
        
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Gui::new);
    }
}
