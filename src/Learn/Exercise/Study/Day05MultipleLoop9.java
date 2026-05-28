package Learn.Exercise.Study;

import java.util.Scanner;

public class Day05MultipleLoop9 {
    public static void main(String[] args) {
        // 求1的出现次数
        /*Scanner input = new Scanner(System.in);
        int num =input.nextInt();
        int sumOf1=0;*/
        /*for(int i = 1; i<= num; i++){
            if(i%10==1){
                sumOf1++;
            }
            if((int)(i%100)/10==1){
                sumOf1++;
            }
            if((int)(i%1000)/100==1){
                sumOf1++;
            }
            if((int)(i%10000)/1000==1){
                sumOf1++;
            }
            if((int)(i%100000)/10000==1){
                sumOf1++;
            }
        }
        System.out.println(sumOf1);*/
        // 以上代码可以运行，在0<=x<=10000范围内成功运行
        // 以下是更优解
        Scanner input1 = new Scanner(System.in);
        int num1 =input1.nextInt();
        int sum=0;
        for(int i = 1; i<= num1; i++){
            // 分离数位，统计1的出现次数
            int temp=i;
            while(temp>0){
                if(temp%10==1){
                    sum++;
                }
                temp/=10;
            }
        }
        System.out.println(sum);
    }
}
