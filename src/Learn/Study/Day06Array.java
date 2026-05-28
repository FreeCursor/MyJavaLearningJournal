package Learn.Study;

import java.util.Scanner;

public class Day06Array {
    public static void main(String[] args) {
        // 数组是从0开始的，所以下面的a[10]就是从a[0]到a[9]
        // 数组的length属性直接反映了初始化时分配的元素空间总量。
        int[] a = new int[10];
        // 数组定义↑
        a[0] = 23;
        // 边声明边赋值
        int[] b = new int[]{1, 23, 45};
//        System.out.println(b[1]);
        int[] c = {2, 3, 4};
//        System.out.println(c[0]);

        // 打印数组内容
        for (int i = 0; i < c.length; i++) {
            System.out.println(c[i]);
        }


        //数组动态赋值
        int[] d = new int[10];
        Scanner input = new Scanner(System.in);
        for(int j=0;j<d.length;j++){
            a[j] = input.nextInt();
        }
    }
}
