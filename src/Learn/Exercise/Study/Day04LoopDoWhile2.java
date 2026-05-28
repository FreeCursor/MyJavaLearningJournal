package Learn.Exercise.Study;
import java.util.Scanner;

public class Day04LoopDoWhile2 {
    public static void main(String[] args) {
//        int string1=15;
//        int string2=18;
//        int i=0;
//        int j=0;
//        boolean flag1=false;
//        do{
//            i++;
//            if(string1%i==0&&string2%i==0){
//                flag1=true;
//            }
//        }while();
        //  求两个数字的最大公约数
        Scanner num1=new Scanner(System.in);
        Scanner num2=new Scanner(System.in);
        int m=num1.nextInt();
        int n=num2.nextInt();
        //int m=15,n=18;
        // 辗转相除 欧几里得算法
        int r=m%n;
        while(r!=0){
            //继续除
            m=n;
            n=r;
            r=m%n;
        }
        System.out.println(n);


        //        int n=11,m=12;
//        double quotient=(double)n/m;
//        System.out.println("quotient="+quotient);
        Scanner input1=new Scanner(System.in);
        int num=input1.nextInt();
        // 总年龄
        int sum=0;
        for(int i=1;i<=num;i++){
            int age=input1.nextInt();
            sum+=age;
        }
//        System.out.println(sum*1.0/num);
        double avg=sum*1.0/num;
        String result=String.format("%.2f",avg);
        System.out.println(result);
    }
}
