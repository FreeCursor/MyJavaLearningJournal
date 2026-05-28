package Review.Sections.UseMethodInClass;

public class Calculator {
    public void printResult() {
        int sum = addNumbers(5, 10); // 直接调用
        System.out.println("Result: " + sum);
    }

    public int addNumbers(int a, int b) {
        return a + b;
    }
}
