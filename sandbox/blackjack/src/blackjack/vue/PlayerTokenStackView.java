
package blackjack.vue;

public class PlayerTokenStackView extends View {
    private Wallet wallet;
    public PlayerTokenStackView(TableBlackJack model,Player player){
        super(model,player);
        this.wallet = player.getWallet();
    }
    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        
    }

    
}
