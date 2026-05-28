package Review.Practice;

import java.util.Scanner;

public class Reverse {
    public static void main(String[] args) {
//        通常用while来写reverse算法
        Scanner input = new Scanner(System.in);
        int num1 = input.nextInt();
        int revNum=0,rem=0;
        while(num1!=0){
            rem=num1%10;
            revNum=revNum*10+rem;
            num1/=10;
        }
        System.out.println(revNum);

    }
}
