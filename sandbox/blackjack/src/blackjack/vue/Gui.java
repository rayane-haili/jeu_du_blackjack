
package blackjack.vue;
import javax.swing.*;
import java.awt.*;

public class Gui extends JFrame {

    public Gui() {
        super("BlackJack");

        JLabel background = new JLabel();
        background.setBackground(new Color(0, 102, 51));
        background.setOpaque(true); // ← nécessaire pour que la couleur apparaisse
        setContentPane(background);

        setSize(1440, 750);
        setDefaultCloseOperation(EXIT_ON_CLOSE); // ← optionnel mais bon à ajouter
        setVisible(true);
    }

    public static void main(String[] args) {
        new Gui();
    }
}
