package Learn.Study;

public class Day06Array7BubbleSort {
    public static void main(String[] args) {
        // 冒泡排序算法
        // 本质是一个二重循环
        // 外层控制比较的次数
        int []nums={126,80,98,158,204};
        for(int i=0;i<nums.length;i++){
            // j要作为下标，所以要先minus 1
            for(int j=0;j<nums.length-i-1;j++){
                if(nums[j]<nums[j+1]){
                    int temp=nums[j];
                    nums[j]=nums[j+1];
                    nums[j+1]=temp;
                }
            }
        }
        // print
        for(int i:nums){
            System.out.print(i+"\t");
        }
    }
}
