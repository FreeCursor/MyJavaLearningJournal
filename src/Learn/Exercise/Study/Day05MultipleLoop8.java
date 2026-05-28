package Learn.Exercise.Study;

import java.util.Scanner;

public class Day05MultipleLoop8 {
    // 求阶乘！和
    public static void main(String[] args) {
        // 这里是求阶乘
        Scanner input = new Scanner(System.in);
        int num =input.nextInt();
        int sum=0;
        for(int i = 1; i<= num; i++){
            int temp=1;
            for(int j=1;j<=i;j++){
                temp*=j;
            }
            sum+=temp;
        }
        System.out.println(sum);
    }
}
