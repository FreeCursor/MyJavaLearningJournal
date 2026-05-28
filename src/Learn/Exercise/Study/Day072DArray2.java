package Learn.Exercise.Study;

import java.util.Scanner;

public class Day072DArray2 {
    public static void main(String[] args) {
        // 新矩阵对角线上的加10
        int [][]nums=new int[100][100];
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                nums[i][j]=sc.nextInt();
                if(i==j||i+j==n+1){
                    nums[i][j]+=10;
                }
            }
        }
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                System.out.print(nums[i][j]+"\t");
            }
            System.out.println();
        }
    }
}
