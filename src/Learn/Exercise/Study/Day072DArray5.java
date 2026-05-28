package Learn.Exercise.Study;

import java.util.Scanner;

public class Day072DArray5 {
    public static void main(String[] args) {
        /*//将输入图像进行顺时针旋转输出
        int n,m;
        Scanner sc=new Scanner(System.in);
        n=sc.nextInt();
        // row
        m=sc.nextInt();
        // col
        int [][]num=new int[101][101];
        int [][]result=new int[101][101];
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                num[i][j]=sc.nextInt();
            }
        }
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                result[i][j]=num[j][n-i+1];
            }
        }
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                System.out.print(result[i][j]+" ");
            }
            System.out.println();
        }*/

        int [][]nums=new int[101][101];
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();
        int m=input.nextInt();
        // n行m列的数组赋值
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                nums[i][j]=input.nextInt();
            }
        }
        // 旋转  n值需要从最大到最小开始回退
        for(int i=1;i<=m;i++){
            for(int j=n;j>=1;j--){
                System.out.print(nums[j][i]+"\t");
            }
            System.out.println();
        }
    }
}
