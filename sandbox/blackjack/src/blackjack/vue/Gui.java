
package blackjack.vue;
import javax.swing.*;
import java.awt.*;

public class Gui extends JFrame {
    TableBlackJack model;
    PlayerHandView hanHuman;
    public Gui() {
        super("BlackJack");
        JLabel background = new JLabel();
        background.setBackground(new Color(0, 102, 51));
        background.setOpaque(true);
        this.model = new TableBlackJack();
        handHuman = new PlayerHandView(model,model.getHuman());
        add(handHuman);
        setContentPane(background);
        setSize(1440, 750);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Gui();
    }
}
