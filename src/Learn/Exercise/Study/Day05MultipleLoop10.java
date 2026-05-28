package Learn.Exercise.Study;

import java.util.Scanner;

public class Day05MultipleLoop10 {
    public static void main(String[] args) {
        // 求解第n小的质数
        Scanner input = new Scanner(System.in);
        int n=input.nextInt();  // n是输入的第几个质数
        int i=0;  // 找到了多少个质数
        int num=2; // 质数从2开始找
        while(true) {
            //num 是不是质数
            boolean flag = true;
            // 默认num是质数
            for (int j = 2; j < num; j++) {
                if (num % j == 0) {
                    flag = false;
                    // 证明不是质数
                    break;
                }
            }
            if (flag == true) {
                //证明num就是质数
                i++;
                if (i == n) {
                    System.out.println(num);
                    break;
                }
            }
            num++;
        }
    }
}
