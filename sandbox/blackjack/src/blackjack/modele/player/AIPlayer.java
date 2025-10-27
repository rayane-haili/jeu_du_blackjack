package blackjack.modele.player;
import blackjack.modele.strategy.AIStrategy;
import blackjack.modele.BlackjackHand;
import cartes.players.Player;
import cartes.token.Wallet;


public class AIPlayer extends Player{
    private AIStrategy strategy;
    public boolean stood = false;
    private Wallet wallet;

    public AIPlayer(String name, BlackjackHand hand , AIStrategy strategy){
        super(name, hand);
        this.strategy = strategy;
        this.wallet = new Wallet(true);
    }

    public Wallet getWallet(){
        return this.wallet;
    }

    public void setStrategy(AIStrategy strategy){
        this.strategy = strategy;
    }

    public int chooseMove(){
        BlackjackHand hand = (BlackjackHand) this.getHand();
        return strategy.decideMove(hand);
    }

    public boolean hasStood(){
        return stood;
    }
    public void stand(){
        this.stood = true;
    }

}