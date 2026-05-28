package Learn.Exercise.Study;

import java.util.Scanner;

public class Day06ArrayDynamicAssignment {
    public static void main(String[] args) {
        int []a=new int[10];
        Scanner input = new Scanner(System.in);
        for(int i=0;i<a.length;i++){
            a[i]=input.nextInt();
        }
        // 输出值
        for (int j : a) {
//      增强循环,只能用在只读文件中
//      for (数据类型 变量名 : 数组或集合) {
//          循环体
//      }



//      for (int i = 0; i < scores.length; i++) {
//           int j = scores[i]; // 这一步是关键：它是把值复制给 j
//           // 然后执行你的循环体：scores[j] = input.nextInt();
//      }
//

            System.out.println(j);
        }
        int[] nums = {1, 10, 100, 1000};
        for (int x : nums) {
            System.out.println(x); // 直接拿到了元素 x，不需要 nums[i]
        }
    }
}
