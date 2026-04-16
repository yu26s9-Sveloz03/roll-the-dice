package com.pluralsight;

public class Main {
    static void main() {
        int roll1;
        int roll2;
        int numberOfTwos = 0;
        int numberOfFours = 0;
        int numberOfSixes = 0;
        int numberOfSevens = 0;

        Dice dice = new Dice();

        for (int i = 1; i <= 100; i++){
            roll1 = dice.roll();
            roll2 = dice.roll();
            int sum = roll1 + roll2;
            if (sum == 2){
                numberOfTwos ++;
            } else if (sum == 4){
                numberOfFours ++;
            } else if (sum == 6){
                numberOfSixes ++;
            } else if (sum == 7){
                numberOfSevens ++;
            }
            System.out.printf("Roll %d: %d - %d Sum: %d\n",i,roll1,roll2,sum);

        }

        System.out.printf("The sum was 2 %d times!\n",numberOfTwos);
        System.out.printf("The sum was 4 %d times!\n",numberOfFours);
        System.out.printf("The sum was 6 %d times!\n",numberOfSixes);
        System.out.printf("The sum was 7 %d times!\n",numberOfSevens);
    }



}
