package Review.Sections.Scanner;
import java.util.Scanner;

public class Scanner_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a =sc.nextInt();
//        hasNext是boolean
//        不知道有多少行，就用while循环加hasNext
        while(sc.hasNext()){
            if(a%2==0){
                System.out.println(1);
            }
            else
                break;
        }
        sc.close();
    }
}
