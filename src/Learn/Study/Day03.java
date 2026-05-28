package Learn.Study;
public class Day03 {
    // Day03是类，定义功能和属性
    // 写一个类就相当于创建了一个新的数据类型
    public int add(int a, int b) {
        return a + b;
    }
    //static不需要new来实例化
    public static int minus(int a, int b) {
        return a - b;
    }
    public static void main(String[] args) {
        Day03 tool = new Day03();
        //使用 new -- 实例化
        int result = tool.add(10, 20);
        System.out.println("结果是" + result);
        Day03 trial1 = new Day03();
        int try1 = trial1.add(20, 30);
        System.out.println(try1);

        int subtraction=Day03.minus(10,5);
        System.out.println(subtraction);
        System.out.println(Day03.minus(4,3));
    }
    //*****适用于 static的功能：工具类


    /*
    static void main() {

    Day03 result2 = new Day03();
    int result1 = result2.add(20, 50);
        System.out.println(result1);
    }*/


}
