package Learn.Study;

public class Day04LoopFor {
    public static void main(String[] args) {
        // for 用于已知循环次数
        // while 用于未知循环次数
        for(int a=0;a<10;a++){
            System.out.println(a);
            // 0 to 9
            // 先输出0 说明循环语句先执行，再执行增值语句
        }
        for(int b=1;b<=100;b++){
            System.out.println("第"+b+"遍");
        }

        // 计算0-100 的奇数和 与 偶数和
        System.out.println();
        int even=0,odd=0;
        for(int i=1;i<=100;i++){
            if(i%2==0){
                even+=i;
            }
            else {
                odd+=i;
            }
        }
        System.out.println(even);
        System.out.println(odd+"\n");

        int sum=0;
        for(int a=1;a<=100;a++){
            sum+=a*(a+1);
        }
        System.out.println(sum);
    }
}
