package Learn.Exercise.Study;

import java.util.Scanner;

public class Day06Array5 {
    public static void main(String[] args) {
        // 删除元素
        // 1.找删除位置
        // 2.往前移一位
        // 3.覆盖赋值
        Scanner input = new Scanner(System.in);
        int size=input.nextInt();    // 总人数
        int[]a=new int[101];
        for(int i=1;i<size;i++){
            a[i]=input.nextInt();
        }
        int num=input.nextInt();
        // 删除元素
        for(int i=1;i<size;i++){
            a[i]=a[i+1];
        }
        size--;
        for(int i=1;i<size;i++){
            System.out.println(a[i]+" ");
        }

        /*int[] arr = {10, 20, 30, 40, 50};
        int removeIndex = 2; // 想要删除索引为 2 的元素（即 30）

        // 从删除位置开始，后面的元素依次往前挪
        for (int i = removeIndex; i < arr.length - 1; i++) {
            arr[i] = arr[i + 1];
        }

        // 此时数组变成了 {10, 20, 40, 50, 50}
        // 注意：数组长度依然是 5，最后一位通常需要手动置 0 或记录有效长度*/
    }
}
