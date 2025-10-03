package com.pluralsight;

import java.util.Arrays;
import java.util.Scanner;

public class TestStatistics {
    public static void main(String[] args) {
        Scanner scanner = new Scanner ( System.in);
        /*
    Create a Java application named TestStatistics.  Create an array of 10 test scores.
    Print out the following statistics of your test scores: - average - high score - low score
    BONUS:  Calculate and display the median value (what is the difference
    between the average and the median)
         */

        int [] testScores = {12,34,55,67,89,98,98,48,88,567,55,65,77};
        int i = 0;
        double sum = 0;
        for(i = 0; i < testScores.length; i++){
            sum += testScores[i];
        }
        System.out.println(sum);
        double average = sum/testScores.length;
        System.out.printf("the average of the array is: %.2f\n",average);
        //sort the list from highest to lowest
        Arrays.sort(testScores);
        System.out.println("Min value: "+testScores[0]);
        System.out.println("Max value: "+testScores[testScores.length-1]);

        //initialize a number as a max
        //go through all the values to get the max
        //int max = testScores[0];
       // for()


    }
}
