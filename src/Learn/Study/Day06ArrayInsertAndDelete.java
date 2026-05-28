package Learn.Study;

import java.util.Scanner;

public class Day06ArrayInsertAndDelete {
    public  static void main(String[] args) {
        // 插入元素要把插入位置后的元素后移
        // 1.找位置
        // 2.元素后移
        // 3.重新赋值
        int []scores=new int[6];
        scores[0]=78;
        scores[1]=87;
        scores[2]=95;
        scores[3]=98;
        scores[4]=100;
        // 定义新元素
        System.out.println("输入插入的成绩");
        Scanner input =new Scanner(System.in);
        int score= input.nextInt();
        // length的值就是方括号中指定的值
        // 数组的length属性直接反映了初始化时分配的元素空间总量。
        int index=scores.length-1;
        for(int i=0;i<scores.length;i++){
            // 找位置
            if(score<scores[i]){
                index=i;
                break;
            }
        }
        // 元素后移
        for (int j=scores.length-1;j>index;j--){
            // 前一项覆盖后一项
            scores[j]=scores[j-1];
        }
        // 对index 重新赋值
        scores[index]=score;
        for(int i:scores) {
            System.out.print(i+" ");
        }
    }
}
