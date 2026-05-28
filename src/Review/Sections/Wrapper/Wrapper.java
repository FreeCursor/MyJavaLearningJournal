package Review.Sections.Wrapper;

public class Wrapper {
    public static void main(String[] args) {
//        1.Int 包装类
//        max
        int a=Integer.MAX_VALUE;
//        min
        int b=Integer.MIN_VALUE;
//        静态方法 parseInt
        String a1="123";
//        parseInt 就是把string转换成int，括号里要用string类型
        int b1=Integer.parseInt(a1);
        System.out.println(b1);
    }
}
