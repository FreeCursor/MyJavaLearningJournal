package Learn.Class.P1;

public class Dog {
    String name;
    int age;
    public void sayHello(){
//        this. 表示其后的variable是这个类里的private变量而不是这个括号里的variable
        System.out.println("hello"+this.name+this.age);
    }
}
