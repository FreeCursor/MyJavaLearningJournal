package Learn.Exercise.Study;
import java.util.Scanner;

public class Day05MultipleLoop7 {
    // 超市购物系统
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        // 超市开门
        int money,sumOne=0,sum=0,num=0;
        // sumOne 单人的金额和
        // sum 总金额
        boolean flag=true;
        while(flag){
            sumOne=0;
            // 超市开门顾客购物
            do{
                money=input.nextInt();
                if(money==-1){
                    // 超市关门
                    flag=false;
                    break;
                }
                sumOne+=money;
            }while(money!=0);
            if(money==0) {
                num++;
                System.out.println("当前消费：" + sumOne);
            }
            sum+=sumOne;
        }
        // 超市关门
        System.out.println("customer"+num);
        System.out.println("Total sold"+sum);
    }
}
