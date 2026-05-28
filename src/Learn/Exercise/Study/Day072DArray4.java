package Learn.Exercise.Study;

import java.util.Scanner;

public class Day072DArray4 {
    // 输入n行m列的的矩阵，然后输出相加的矩阵
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int [][] nums1 =new int[100][100];
        int [][]nums2=new int[100][100];
        int[][]numsResult=new int[100][100];
        int n=sc.nextInt();
        int m=sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                nums1[i][j] = sc.nextInt();
            }
        }
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                nums2[i][j] = sc.nextInt();
            }
        }

        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                numsResult[i][j]= nums1[i][j]+nums2[i][j];
            }
        }
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                System.out.print(numsResult[i][j]+"\t");
            }
            System.out.println();
        }
    }
}
