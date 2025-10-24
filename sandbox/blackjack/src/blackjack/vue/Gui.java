package blackjack.vue;

import javax.swing.*;
import java.awt.*;
import blackjack.modele.*;
import cartes.players.*;
import blackjack.controleur.*;


public class Gui extends JFrame {
    TableBlackJack model;
    PlayerHandView humanView;
    PlayerHandView dealerView;
    DeckView deckView;
    PlayerTokenStackView humanStackView;
    PlayerTokenFlatView humanFlatView;
    JButton hitButton;
    JButton standButton;
    BettingAreaController controllerBetHuman;
    PlayerHandView iaView;
    PlayerTokenStackView iaStackView;
    PlayerTokenFlatView iaFlatView;
    ButtonController buttonController;
    PlayerTokenStackView dealerStackView;
    
    public Gui() {
        super("BlackJack");
        initializeAsync();
    }

    private void initializeAsync() {
        setVisible(false);
        
        SwingWorker<Void, Void> worker = new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() throws Exception {
                model = new TableBlackJack();
                model.distributeTwoCards();
                return null;
            }
            
            @Override
            protected void done() {
                try {
                    initializeComponents();
                    setupMainPanel();
                    setMinimumSize(new Dimension(1200, 950));
                    setExtendedState(JFrame.MAXIMIZED_BOTH);
                    setLocationRelativeTo(null);
                    setDefaultCloseOperation(EXIT_ON_CLOSE);
                    setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        };
        worker.execute();
    }

    private void initializeComponents() {
        // Initialisation des boutons
        this.hitButton = new JButton("Hit");
        this.standButton = new JButton("Stand");

        // Initialisation des vues
        this.humanView = new PlayerHandView(model, model.getHuman());
        this.dealerView = new PlayerHandView(model, model.getDealer());
        this.iaView = new PlayerHandView(model, model.getAIPlayer());
        this.deckView = new DeckView(model);
        this.humanStackView = new PlayerTokenStackView(model, model.getHuman());
        this.humanFlatView = new PlayerTokenFlatView(model, model.getHuman());
        this.dealerStackView = new PlayerTokenStackView(model, model.getDealer());
        this.iaStackView = new PlayerTokenStackView(model, model.getAIPlayer());
        this.iaFlatView = new PlayerTokenFlatView(model, model.getAIPlayer());
        // Ajout du contrôleur ici pour lier les boutons
        this.buttonController = new ButtonController(this, model);
        this.controllerBetHuman = new BettingAreaController(humanStackView,model.getHuman(),model);
    }

    private void setupMainPanel() {
        Color tableGreen = new Color(0, 70, 0);
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(tableGreen);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.add(dealerView, BorderLayout.CENTER);
        
        JPanel topRightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        topRightPanel.setOpaque(false);
        topRightPanel.add(dealerStackView);
        topRightPanel.add(deckView);
        topPanel.add(topRightPanel, BorderLayout.EAST);
        
        mainPanel.add(topPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setOpaque(false);
        centerPanel.setPreferredSize(new Dimension(100, 200));
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setOpaque(false);

        JPanel leftPanel = new JPanel();
        leftPanel.setOpaque(false);
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.add(iaView);
        leftPanel.add(iaStackView);
        leftPanel.add(iaFlatView);

        JPanel rightPanel = new JPanel();
        rightPanel.setOpaque(false);
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.add(humanView);
        rightPanel.add(humanStackView);
        rightPanel.add(humanFlatView);

        bottomPanel.add(leftPanel, BorderLayout.WEST);
        bottomPanel.add(rightPanel, BorderLayout.EAST);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setOpaque(false);
        buttonPanel.add(hitButton);
        buttonPanel.add(standButton);
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        mainPanel.setMinimumSize(new Dimension(800, 600));

        setContentPane(mainPanel);
    }

    public JButton getHitButton() {
        return this.hitButton;
    }

    public JButton getStandButton() {
        return this.standButton;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new Gui();
            }
        });
    }
}
