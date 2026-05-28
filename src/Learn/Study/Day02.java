package Learn.Study;

public class Day02 {
    public static void main(String[] args) {
        //define a variable
        //int 整数
        // -************int的取整是留整数位
        int num = 5;
        System.out.println(num);
        //
        int price = 15;
        int ticket = 20;
        int money = price * ticket;
        System.out.println(money);
        //变量命名：不能以数字开头
        //特殊符号只能是下划线_

        //各种定义
        int a = 10;
        //int 整数
        double b = 2.2;
        //double 小数 双精度
        float f = 10;
        //float 单精度
        char c = 'a';
        //char单个字符
        java.lang.String d = "new";
        boolean e = true;


        //constant
        final double pi = 3.14;
        System.out.println(pi);

        //+在sout输出中为连接作用
        int num1 = 5;
        int num2 = 2;
        int a1 = num1 % num2;
        int a2 = num1 / num2;
        System.out.println("\n" + num1 + "\n" + num2);

        //自增自减同c++
        int num3 = 5;
        num3++;
        System.out.println("num3=" + num3);
        //注意++在打印时位置
        int num4 = 7;
        System.out.println(num4++);
        System.out.println(++num4);


        //类型转换的前提是同类
        // 类型转换 强制类型转换
        double aa = 3.3;
        int ab = (int) aa;
        //自动转换
        double n1 = 1.2;
        int n2 = 2;
        double result = n1 + n2;
        System.out.println("result=" + result);
    }
}
