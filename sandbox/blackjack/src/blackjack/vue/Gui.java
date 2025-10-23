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
    JButton hitButton;
    JButton standButton;

    PlayerHandView iaView;
    PlayerTokenStackView iaStackView;
    PlayerTokenFlatView iaFlatView;

    PlayerTokenStackView dealerStackView;
    public Gui() {

        super("BlackJack");
        this.hitButton = new JButton("Hit");
        this.standButton = new JButton("Stand");
        JPanel buttonPanel = new JPanel(); 
        buttonPanel.setLayout(new FlowLayout()); 
        buttonPanel.add(hitButton);
        buttonPanel.add(standButton);
        this.model = new TableBlackJack();
        this.model.distributeTwoCards();

        this.humanView = new PlayerHandView(model, model.getHuman());
        this.dealerView = new PlayerHandView(model, model.getDealer());
        this.iaView = new PlayerHandView(model, model.getAIPlayer());

        this.deckView = new DeckView(model);
        this.humanStackView = new PlayerTokenStackView(model, model.getHuman());
        this.humanFlatView = new PlayerTokenFlatView(model, model.getHuman());

        this.dealerStackView = new PlayerTokenStackView(model, model.getDealer());
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        this.iaStackView = new PlayerTokenStackView(model, model.getAIPlayer());
        this.iaFlatView = new PlayerTokenFlatView(model, model.getAIPlayer());

        Color tableGreen = new Color(0, 70, 0);
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(tableGreen);

        // Utilisation du GridBagLayout
        mainPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        // Ajout de dealerView en haut (ligne 0, colonne 0)
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.NORTH;
        mainPanel.add(this.dealerView, gbc);

        // les boutons
        gbc.gridx = 2;
        gbc.gridy = 3;
        gbc.anchor = GridBagConstraints.SOUTHEAST;
        mainPanel.add(buttonPanel, gbc);

        // Jeton du dealer stack
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.NORTH;
        mainPanel.add(this.dealerStackView, gbc);

         // Jeton du ia stack
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.SOUTHWEST;
        mainPanel.add(this.iaStackView, gbc);

        // Human view (au centre-bas de la fenêtre)
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.SOUTHEAST;
        mainPanel.add(this.humanView, gbc);

        // Jeton du humain stack
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.SOUTHEAST;
        mainPanel.add(this.humanStackView, gbc);

        // Jeton du humain flat
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.anchor = GridBagConstraints.SOUTHEAST;
        mainPanel.add(this.humanFlatView, gbc);

        // Jeton du ia flat
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.anchor = GridBagConstraints.SOUTHWEST;
        mainPanel.add(this.iaFlatView, gbc);

        // IA view (en bas à gauche)
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.SOUTHWEST;
        mainPanel.add(this.iaView, gbc);

        // Deck view (à droite du tableau)
        gbc.gridx = 2; 
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.EAST;
        mainPanel.add(this.deckView, gbc);

        setContentPane(mainPanel);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Gui::new);
    }
}
