package Review.Practice.P6Method;

import java.util.Scanner;

public class P6 {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        String name1= sc.next();
        Function p1=new Function(name1);
        p1.showList();
    }
}
