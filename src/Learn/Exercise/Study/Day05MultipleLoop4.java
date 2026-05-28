package Learn.Exercise.Study;
import java.util.Scanner;

public class Day05MultipleLoop4 {
    public static void main(String[] args) {
        // 1*1*1*1+2*2*2*2+……+n*n*n*n
        Scanner input=new Scanner(System.in);
        int sum=0;
        int n=input.nextInt();
        for(int i=1;i<=n;i++){
            sum+=(int)Math.pow(i,4);
        }
        System.out.println(sum);
    }
}
