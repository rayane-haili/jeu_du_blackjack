
package blackjack.vue;

public class PlayerTokenFlatView extends View {
    private Wallet wallet;
    public PlayerTokenFlatView(TableBlackJack model,Player player){
        super(model,player);
        this.wallet = player.getWallet();
    }
    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        
    }

    
}
