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
    private boolean isHumanTurn;
    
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
        // Ajout du contrôleur ici pour lier les boutons
        this.buttonController = new ButtonController(this, model);
        this.buttonController.disableButtons();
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



    public void graphicHumanExecute(){
        this.buttonController.activateButtons();
        JOptionPane.showMessageDialog(this,"Humain c'est à ton tour de jouer : HIT or STAND");
        
        BlackjackHand hand = (BlackjackHand) model.getHuman().getHand();
        if(hand.getPoints()==21){
            JOptionPane.showMessageDialog(this,"humain a un BlackJack");
            return;
        }
        /*while(true){ 
            if(hand.getPoints() >= 21 || this.buttonController.getStandPressed() == true ) break; //le joueur arrete de piocher
        }*/
      /* while(!model.isOver()){
           if(hand.getPoints() >= 21 || this.buttonController.getStandPressed() == true ) break; //le joueur arrete de piocher
       }*/
       
    }

    public void graphicPlay(){
        model.execute(model.getAIPlayer());
        this.graphicHumanExecute();
        model.executeDealer();
    }


    public void orchestrator(){
        do{
            model.reboot();
            model.distributeTwoCards();
            BlackjackHand humanHand = (BlackjackHand)model.getHuman().getHand();
            BlackjackHand dealerHand = (BlackjackHand )model.getDealer().getHand();
            BlackjackHand aiHand = (BlackjackHand)model.getAIPlayer().getHand();

            this.graphicPlay();         
           
            java.util.List<Player> winners = model.getWinners();
            if(winners != null){
                for(Player p : winners){
                    String name = p.getName();
                    int score = ((BlackjackHand) p.getHand()).getPoints();
                    //System.out.println(name + " a gagné avec : " + score + " points !");
                    JOptionPane.showMessageDialog(this,name + " a gagné avec : " + score + " points !");

                }
                if(!winners.contains(model.getHuman())){
                     if(humanHand.getPoints() == dealerHand.getPoints() && humanHand.getPoints() <= 21){
                        //System.out.println("Egalité entre human et dealer !");
                        JOptionPane.showMessageDialog(this,"Egalité entre human et dealer !");
                    } else {
                        //System.out.println("Human a perdu !");
                        JOptionPane.showMessageDialog(this,"Human a perdu");
                    }
                }

                if(!winners.contains(model.getAIPlayer())){
                    if(aiHand.getPoints() == dealerHand.getPoints() && aiHand.getPoints() <= 21){
                        //System.out.println("Egalité entre IA et dealer !");
                        JOptionPane.showMessageDialog(this,"Egalité entre IA et dealer !");
                    }else {
                        //System.out.println("IA a perdu !");
                        JOptionPane.showMessageDialog(this,"IA a perdu !");
                    }
                    
                }
                
           }
           else {
                //System.out.println("Aucun n'a gagné !!!");
                JOptionPane.showMessageDialog(this,"Aucun n'a gagné !!!");
           }

            

            //System.out.println("Refaire une partie ? O/N");
            int choice = JOptionPane.showConfirmDialog(this, "Refaire une partie ?", "Confirmation", JOptionPane.YES_NO_OPTION);
                if(choice == JOptionPane.NO_OPTION){
                    //System.out.println("Merci d'avoir joué, et si c'est toi qui a perdu bien fait pour toi");
                    JOptionPane.showMessageDialog(this,"Merci d'avoir joué, et si c'est toi qui a perdu bien fait pour toi");
                    System.exit(0);
                   // break;

                }

            } while(true);

        }


        public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new Gui();
            }
        });
    }
        
}
    


    

