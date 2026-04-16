package com.pluralsight;

public class Dice {

    private int numberRolled;

    public Dice(){

    }

    public int getNumberRolled() {
        return numberRolled;
    }

    public void setNumberRolled(int numberRolled) {
        this.numberRolled = numberRolled;
    }

    public int roll(){
        int number = (int)(Math.random() * 6) + 1;
        return number;
    }
}
