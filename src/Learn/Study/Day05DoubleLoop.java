package Learn.Study;

public class Day05DoubleLoop {
    public static void main(String[] args) {
        // 二重循环
        // 打印* 3*5
        for(int i=1;i<=3;i++){
            for(int j=1;j<=5;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        //打印数字
        for(int a=1;a<=4;a++){
            for(int b=1;b<=5;b++){
                System.out.print(a);
            }
            System.out.println();
        }
        for(int m=1;m<=5;m++){
            for(int h=1;h<=m;h++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
