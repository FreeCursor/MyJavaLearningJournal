package Review.Practice.P3;

public class P3main {
    public static void main(String[] args) {
        P3 students=new P3();
        students.setStudentNum(52);
        students.minus(10);
        students.plus(15);
        students.show();
        double a =Math.random();
        double n=a*52+1;
        int num=(int)n;
        System.out.println(num);
    }
}
