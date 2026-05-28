package Review.Practice.P1;

public class DogMain {
    public static void main(String[] args) {
        Dog d1 = new Dog();
        Dog d2 = new Dog();
        Dog d3 = d1;
        System.out.println(Dog.getCount());
    }

}
