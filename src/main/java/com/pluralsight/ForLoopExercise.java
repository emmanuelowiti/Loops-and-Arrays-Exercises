package com.pluralsight;

public class ForLoopExercise {
    public static void main(String[] args) throws InterruptedException{
        /*
        Add another class to your application. Name it ForLoop and add a main()
        method. Use a for loop to display a countdown from 10 to 1 and then ends by
        displaying the word "Launch!
         */
        int i = 0;
        for(i = 10; i <= 10 && i >0; i--){
            System.out.println(i);
            Thread.sleep(1000);
        }
        System.out.println("Launch");

    }
}
