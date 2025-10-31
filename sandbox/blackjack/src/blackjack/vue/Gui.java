package blackjack.vue;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import blackjack.modele.*;
import cartes.players.*;
import blackjack.controleur.*;


public class Gui extends JFrame {
    TableBlackJack model;
    PlayerHandView humanView;
    PlayerHandView dealerView;
    DeckView deckView;
    BankView bankView;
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
    boolean isHumanTurn;
    private Runnable onHumanBetPlacedCallback;
    
    public Gui() {
        super("BlackJack");
        this.model = new TableBlackJack();
        this.isHumanTurn = false;
        initializeComponents();
        setupMainPanel();
        setMinimumSize(new Dimension(1200, 950));
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
        orchestrator();
    }


    private void initializeComponents() {
        // Initialisation des boutons
        this.hitButton = new JButton("Hit");
        this.standButton = new JButton("Stand");

        // Initialisation des vues
        this.deckView = new DeckView(this.model);
        this.humanView = new PlayerHandView(this.model, model.getHuman());
        this.dealerView = new PlayerHandView(this.model, model.getDealer());
        this.iaView = new PlayerHandView(this.model, model.getAIPlayer());
        this.humanStackView = new PlayerTokenStackView(model, model.getHuman());
        this.humanFlatView = new PlayerTokenFlatView(model, model.getHuman());
        this.iaStackView = new PlayerTokenStackView(model, model.getAIPlayer());
        this.iaFlatView = new PlayerTokenFlatView(model, model.getAIPlayer());
        this.bankView = new BankView(this.model);
        // Ajout du contrôleur ici pour lier les boutons
        this.buttonController = new ButtonController(this, model);
        this.buttonController.disableButtons();
        this.controllerBetHuman = new BettingAreaController(this,humanStackView,model.getHuman(),model);
    }

    private void setupMainPanel() {
        Color tableGreen = new Color(0, 70, 0);
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(tableGreen);

        // Panel du haut avec dealer, banque et paquet alignés
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 80, 10)); 
        topPanel.setOpaque(false);
        
        // Ajouter les composants dans l'ordre : dealer, banque, paquet
        topPanel.add(bankView);
        topPanel.add(dealerView);
        topPanel.add(deckView);
        
        mainPanel.add(topPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setOpaque(false);
        centerPanel.setPreferredSize(new Dimension(100, 100));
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


    public void playAITurn(Runnable onFinished) {
        BlackjackHand aiHand = (BlackjackHand)model.getAIPlayer().getHand();
        JOptionPane.showMessageDialog(this, "Tour de IA!");
        Timer timer = new Timer(3000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                model.execute(model.getAIPlayer());
                onFinished.run();
            }
        });
        timer.setRepeats(false);
        timer.start();
    }

    public void startHumanTurn(Runnable onFinished) {
        buttonController.startHumanTurn(onFinished);
    }

    public void startHumanBetting(Runnable onFinished) {
        JOptionPane.showMessageDialog(this, "Veuillez placer votre mise en cliquant sur un jeton de l'humain");
        BettingAreaController.placeBet(onFinished);
    }
    
    public void playDealerTurn(Runnable onFinished){
        BlackjackHand dealerHand = (BlackjackHand)model.getDealer().getHand();
        JOptionPane.showMessageDialog(this, "Tour de Dealer!");
        Timer timer = new Timer(3000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                model.executeDealer();
                onFinished.run();
            }
        });
        timer.setRepeats(false);
        timer.start();
    }

    public void getMoreTokensOrExit() {
        int choice = JOptionPane.showConfirmDialog(this,"Voulez-vous recommencer une nouvelle partie avec plus de jetons ?","Plus de jetons",JOptionPane.YES_NO_OPTION);
        if(choice == JOptionPane.YES_OPTION) {
            resetPlayersWallet();
            orchestrator();
        } else {
            JOptionPane.showMessageDialog(this, "Merci d'avoir joué !");
            System.exit(0);
        }
    }

    public void resetPlayersWallet(){
        model.getHuman().getWallet().getTokens().clear();
        model.getAIPlayer().getWallet().getTokens().clear();
        model.getHuman().getWallet().giveInitialToken(); 
        model.getAIPlayer().getWallet().giveInitialToken();
    }


    public void orchestrator(){
        model.reboot();

        //verifier si humain a encore des jetons
        if (model.getHuman().getWallet().getTokens().isEmpty()) {
            JOptionPane.showMessageDialog(this, "L'humain n'a plus de jetons !");
            getMoreTokensOrExit();
            return;
        }
    
        // verifier si IA a encore des jetons
        if (model.getAIPlayer().getWallet().getTokens().isEmpty()) {
            JOptionPane.showMessageDialog(this, "L'IA n'a plus de jetons !");
            getMoreTokensOrExit();
            return;
        }
        
        
        // nous devons attendre que l'humain mise
        this.startHumanBetting(new Runnable() {
            @Override
            public void run() {
                // Ia mise
                boolean isPlace = model.AIPlaceBet();
                if(!isPlace){
                    JOptionPane.showMessageDialog(Gui.this,"Ia s'est fait plumé");
                }
                 // Maintenant on peut distribuer
                model.distributeTwoCards();
                BlackjackHand humanHand = (BlackjackHand)model.getHuman().getHand();
                BlackjackHand dealerHand = (BlackjackHand )model.getDealer().getHand();
                BlackjackHand aiHand = (BlackjackHand)model.getAIPlayer().getHand();
                
                System.out.println("=== DEBUG CARTES ===");
                System.out.println("Humain: " + humanHand.getCards() + " = " + humanHand.getPoints() + " points");
                System.out.println("IA: " + aiHand.getCards() + " = " + aiHand.getPoints() + " points");
                System.out.println("Dealer: " + dealerHand.getCards() + " = " + dealerHand.getPoints() + " points");

                Gui.this.startHumanTurn(new Runnable() {
                    @Override
                    public void run() {
                        Gui.this.playAITurn(new Runnable() {
                            @Override
                            public void run() {
                                Gui.this.playDealerTurn(new Runnable() {
                                    @Override
                                    public void run() {
                                        Gui.this.model.finalizeBets();
                                        java.util.List<String> message = Gui.this.model.getGameMessages();
                                        Gui.this.showResultsAndAskForNewGame(message);

                                    }
                                });
                            }
                        });
                    }
                });
            }
        });     
    }

    public void showResultsAndAskForNewGame(java.util.List<String> message) { 
        String affichage = String.join("\n", message); 
    
        // Créer un JTextArea avec le message
        JTextArea textArea = new JTextArea(affichage);
        textArea.setEditable(false);
        textArea.setPreferredSize(new Dimension(500, 300)); 
        // Afficher directement dans JOptionPane 
        JOptionPane.showMessageDialog(this, textArea, "Résultats de la partie", JOptionPane.INFORMATION_MESSAGE);
        int choice = JOptionPane.showConfirmDialog(this, "Refaire une partie ?", "Confirmation", JOptionPane.YES_NO_OPTION);
        if(choice == JOptionPane.NO_OPTION){
            JOptionPane.showMessageDialog(this,"Merci d'avoir joué, et si c'est toi qui a perdu bien fait pour toi");
            System.exit(0);
        } else {
            controllerBetHuman.resetBet();
            orchestrator();
            
        }
        
    }


        public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new Gui();
            }
        });
    }
        
}
    


    

