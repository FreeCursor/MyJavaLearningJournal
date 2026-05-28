package Review.Sections;

import java.util.Scanner;

public class ScannerUsage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a=sc.nextInt();
        System.out.println(a);
//        next只返回String类型
        String b=sc.next();
        System.out.println(b);
//        nextLine 也是String类型
        String c=sc.nextLine();
        System.out.println(c);

    }
}
