package cartes.cards;

public class Carte {
    private String value;
    private String color;
    private boolean isVisible;

    public Carte(String value,String color){
        this.value = value;
        this.color = color;
        this.isVisible = true;
    }

    //getters
    public String getValue(){
        return this.value;
    }

    public String getColor(){
        return this.color;
    }

    @Override
    public String toString(){
        return this.value + " " + this.color;
    }

    public void setIsVisible(boolean appearence){
        this.isVisible = appearence;
    }

    public boolean getIsVisible(){
        return isVisible;
    }

    public String getFormatName(){
        if(color.equals("♠")){
            return value + "S";
        }
        else if(color.equals("♥")){
            return value + "H";
        }
        else if(color.equals("♦")){
            return value + "D";
        }
        else if(color.equals("♣")){
            return value + "C";
        }
        return "back";
    }
}