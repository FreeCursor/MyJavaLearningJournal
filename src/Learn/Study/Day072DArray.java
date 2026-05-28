package Learn.Study;

import java.util.Scanner;

public class Day072DArray {
    public static void main(String[] args) {
        // 二维数组   === 二维矩阵    就是一个table
        //  EG  int [][]scores=new int[1][2]; // 前面是row 后面是column  总共2个
        // 回型方阵
        int [][]nums=new int[10][10];
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i = 1; i <=(n+1)/2; i++){
            for(int j = 1; j <=(n+1)/2; j++){
                nums[i][j]=Math.min(i,j);   // 左上
                nums[i][n-j+1]=Math.min(i,j);  // 右上
                nums[n-i+1][j]=Math.min(i,j);  // 左下
                nums[n-i+1][n-j+1]=Math.min(i,j);
            }
        }
        for(int i = 1; i <=n; i++){
            for(int j = 1; j <=n; j++){
                System.out.print(nums[i][j]+" ");
            }
            System.out.println();
        }
    }
}
