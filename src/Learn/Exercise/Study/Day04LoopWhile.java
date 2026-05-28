package Learn.Exercise.Study;
import java.util.Scanner;

public class Day04LoopWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int m=input.nextInt();
        int n=1,i=1;
        while(n<m){
            i++;
            n+=i;
            //n++;
        }
        if(n==m)
            System.out.println(i+1);
        else
            System.out.println(i);
    }
}
