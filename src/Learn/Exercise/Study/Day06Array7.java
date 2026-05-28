package Learn.Exercise.Study;

import java.util.Scanner;

public class Day06Array7 {
    // 把数组的第一个元素移到最后
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int [] nums =new int[101];
        for(int i = 1; i <=num; i++){
            nums[i]=sc.nextInt();
        }
        int temp=nums[1];
        for(int i=1;i<=num;i++){
            nums[i]= nums[i+1];
        }
        nums[num]=temp;
        for(int i=1;i<=num;i++){
            System.out.println(nums[i]);
        }

    }
}
