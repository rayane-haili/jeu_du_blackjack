package blackjack.vue;

import javax.swing.*;
import java.awt.*;
import blackjack.modele.*;

public class Gui extends JFrame {
    TableBlackJack model;
    public Gui() {
        super("BlackJack");
        this.model = new TableBlackJack();
        Color tableGreen = new Color(0, 70, 0);
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(tableGreen);
        mainPanel.setLayout(null); // pour la prochaine fois quand on aura fint les vues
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
