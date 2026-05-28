package Review.Sections;

import java.util.Scanner;

public class Random_1 {
    public static void main(String[] args) {
        double a1 = Math.random();
        int left=1,right=52;
        int rdm=(int)(Math.random()*(right-left+1)+left);
        System.out.println(rdm);
    }
}
