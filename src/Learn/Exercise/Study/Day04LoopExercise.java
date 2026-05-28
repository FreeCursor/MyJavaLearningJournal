package Learn.Exercise.Study;

public class Day04LoopExercise {
    public static void main(String[] args) {
        //Scanner sc = new Scanner(System.in);
        //int num=sc.nextInt();
        for (int num=100;num<=999;num++) {
            int one = num % 10;
//        int ten=(num%100-one)/10;
//        因为int是整数的性质，可以用int省略小数点后的方法来写
            int ten = num / 10 % 10;
//        int hundred=(num%1000-ten-one)/100;
//        同理百位
            int hundred = num / 100;
            int sum = (int) Math.pow(one, 3) + (int) Math.pow(ten, 3) + (int) Math.pow(hundred, 3);
            if (sum == num) {
                System.out.println("Number is " + num);
            }
        }

        //解法2


    }
}
