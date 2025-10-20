package cartes.token;

public class Token {
    private int value;
    private boolean isVisible;
    public Token(int value,boolean isVisible){
        this.value = value;
        this.isVisible = isVisible;
    }

    public int getValue(){
       return this.value;
    }
    public boolean getIsVisible(){
        return this.isVisible;
    }

    public void setIsVisible(boolean appearance){
        this.isVisible = appearance;
    }

    public String toString(){
        return this.value + "K";
    }
}
