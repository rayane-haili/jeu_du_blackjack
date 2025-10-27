package cartes.token;

import java.util.*;

public class Wallet {
    List<Token> wallet;
    private boolean isPlayerWallet;
    
    
    public Wallet(){
        this(true); //wallet initiale d'un joueur
    }
    
    public Wallet(boolean isPlayerWallet){
        this.wallet = new ArrayList<>();//liste des jetons
        this.isPlayerWallet = isPlayerWallet;
        if(isPlayerWallet){
            this.giveInitialToken();
        }        
    }

    public boolean bet(int value){
        int total = getSum();
        if(value > total){
            return false;
        }
        int reste = value;
        Iterator<Token> it = wallet.iterator();
        while (it.hasNext() && reste > 0){
            Token t = it.next();
            if(t.getValue()<= reste){
                reste -= t.getValue();
                it.remove();
            }
        }
        return reste == 0 ;
    }

    public int getSum(){
        int total = 0;
        for(Token t : wallet){
            total+= t.getValue();
        }
        return total;
    }

    public void clearWallet(){
        this.wallet.clear();
    }


    public void addToken(Token t){
        this.wallet.add(t);
    }

    public void removeToken(Token t){
        this.wallet.remove(t);
    }

    public List<Token> getTokens(){
        return this.wallet;
    }

    public void giveInitialToken(){//token initiale
        this.addToken(new Token(1,true));
        this.addToken(new Token(2, true));
        this.addToken(new Token(3, true));
        this.addToken(new Token(5, true));
        this.addToken(new Token(10, true));

    }

}
