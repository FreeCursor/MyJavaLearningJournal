package Learn.Exercise.Study;

public class Day05MultipleLoop5 {
    // 类鸡兔同笼问题
     public static void main(String[] args) {
/*         这里是1单位钱能买多少个鸡
        int roosterValue=3,henValue=1;
         这是一个鸡多少个单位钱
        int chickNum=3;
        int money=100;
        int roosterNum,henNum;

        for(int i=1;i<=100;i++){}*/

         // 百钱买百鸡
         // 外层控制公鸡数量
        for(int i=1;i<=33;i++){
            // 控制母鸡数量
            for(int j=1;j<=50;j++){
                // 控制小鸡数量
                for(int k=1;k<=98;k++){
                    if(i+j+k==100&&3*i+2*j+k/3.0==100){
                        System.out.println(i+"\t"+j+"\t"+k);
                    }
                }
            }
        }

    }
}
