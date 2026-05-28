package Review.Practice.P5OverrideToString;

public class Projectile {
    private int id;
    private double velocity;

    // 重写 toString 方法
//    重写toString 是修改了java原来的string 转变方式，从hash转化到字符串的时候又加上了文字说明
    public String toString() {
        // 使用字符串拼接 (Concatenation)
        return "Projectile #" + id + " has velocity: " + velocity + " m/s";
    }

    public static void main(String[] args) {
        Projectile p1 = new Projectile();
        p1.id=1;
        p1.velocity=12.0;
        System.out.println(p1);
        Projectile b = new Projectile();
        b.id=2;
        b.velocity=14.0;
        String a="hello";

//        a和b输出结果不同的原因是a引用的是java原本的toString 而b是由Projecttile类重写出来的toString输出
        System.out.println(a);
        System.out.println(b);
    }
}
