package Learn.Exercise.Study;

import java.util.Scanner;

public class Day072DArray1 {
    public static void main(String[] args) {
        // 输出n行数字三角形
        Scanner sc=new Scanner(System.in);
        int [][]nums=new int[10][10];
        int n=sc.nextInt();
        int num=1;
        for(int i = 1; i <=n; i++){
            for(int j=1;j<=i;j++){
                nums[i][j]=num;
                num++;
            }
        }
        // 打印
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(nums[i][j]+"\t");
            }
            System.out.println();
        }
    }
}
