package Learn.Class.P1;

public class DogMain {
    public static void main(String[] args) {
        Dog dogA= new Dog();
        dogA.name="小白";
        dogA.age=10;
        Dog dogB= new Dog();
        dogB.name="小黑";
        dogB.age=20;
        dogA.sayHello();
        dogB.sayHello();
    }
}
