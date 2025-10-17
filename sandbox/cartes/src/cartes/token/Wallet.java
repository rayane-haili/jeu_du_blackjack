package cartes.token;

import java.util.List;

public class Wallet {
    List<Token> wallet;

    public Wallet(){
        
    }


    public boolean bet(){

    }


    public int getSum(){

    }


    public void addToken(Token t){
        this.wallet.add(t);
    }

    public void removeToken(Token t){
        this.wallet.remove(t);
    }
    
}
