package cartes.token;

import java.util.*;

public class Wallet {
    List<Token> wallet;

    public Wallet(){
        this.wallet = new ArrayList<>();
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


    public void addToken(Token t){
        this.wallet.add(t);
    }

    public void removeToken(Token t){
        this.wallet.remove(t);
    }

    public List<Token> getTokens(){
        return this.wallet;
    }

    public boolean giveToken(int sum){
        if(sum <= 0){
            return false;
        }
        Random random = new Random();
        int[] tokens = {1, 1, 1, 2, 2, 2, 5, 5, 5,10,10,10,20,20,20};  
        int totalSum = 0;  

        while(totalSum < sum) {
            int tokenIndex = random.nextInt(tokens.length); 
            int tokenValue = tokens[tokenIndex];
            if((totalSum + tokenValue)<= sum){
                totalSum += tokenValue;  
                this.addToken(new Token(tokenValue, true)); 
            }
             
        }
        return true;
    }

    
}
