package Learn.Exercise.Study;

import java.util.Scanner;

public class Day072DArray3 {
    public static void main(String[] args) {
        // 行于行之间调换位置
        Scanner sc=new Scanner(System.in);
        int [][]nums=new int[6][6];
        // 给2D 数组赋值
        for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                nums[i][j]=sc.nextInt();
            }
        }
        // n和m行
        int m=sc.nextInt();
        int n=sc.nextInt();
        for(int i=1;i<=5;i++){
            // 变量交换
            int temp=nums[n][i];
            nums[n][i]=nums[m][i];
            nums[m][i]=temp;
        }
        for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                System.out.print(nums[i][j]+" ");
            }
            System.out.println();
        }
    }
}
