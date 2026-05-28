package Learn.Exercise.Study;

import java.util.Scanner;

public class Day06Array8 {
    public static void main(String[] args) {
        // 输出数组中最大数和最小数的差值
        int []nums=new int[101];
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int j=1;j<=n;j++){
            nums[j]=sc.nextInt();
        }
        int max=nums[1];
        int min=nums[1];
        for(int i=2;i<=n;i++){
            if(nums[i]>max){
                max=i;
            }
        }
        for(int i:nums){
            if(nums[i]<min){
                min=i;
            }
        }
        System.out.println(nums[max]-nums[min]);
    }
}
