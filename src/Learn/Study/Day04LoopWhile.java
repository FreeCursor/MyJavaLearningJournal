package Learn.Study;

public class Day04LoopWhile {
    public static void main(String[] args) {
        // while 先判断，再执行   当型循环
        // for 用于已知循环次数
        // while 用于未知循环次数
        int i=1;
        while(i<=100){
            System.out.println(i);
            i++;
        }
        for(int j=1;j<=100;j++){
            System.out.println(j);
        }
        System.out.println("\n");
        int num=6;
        int temp=0;
        while(num<=180){
            temp+=num;
            num+=6;
        }
        System.out.println("The sum is "+temp);
    }
}
