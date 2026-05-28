package Review.Sections.Scanner;

import java.util.Scanner;

public class Scanner_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a =sc.nextInt();
        double d =sc.nextDouble();
        boolean b =sc.nextBoolean();
//        next 会被空格逗号打断，断在空格前，但是接下来的代码会继续读取
//        int double 也是一样，会被空格打断
        String c =sc.next();
        System.out.println(c);
        String str =sc.nextLine();
        System.out.println(str);

    }
}
