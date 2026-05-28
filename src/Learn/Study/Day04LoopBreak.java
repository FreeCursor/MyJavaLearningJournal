package Learn.Study;
import  java.util.Scanner;
// 判断是否为质数

public class Day04LoopBreak {
    static void main(String[] args) {
        // break强制结束循环
        Scanner input=new Scanner(System.in);
        int num =input.nextInt();
        boolean flag=true;
        if(num==1)
            flag=false;
        for(int i = 2; i< num; i++){
            if(num %i==0){
                flag=false;
                break;
            }
        }
        if(flag)
            System.out.println("yes");
        else
            System.out.println("no");
    }
}
