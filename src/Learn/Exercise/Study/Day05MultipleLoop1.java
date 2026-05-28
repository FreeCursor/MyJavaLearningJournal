package Learn.Exercise.Study;

public class Day05MultipleLoop1 {
    public static void main(String[] args){
//        打印等腰三角形
        for(int a=1;a<5;a++){
            // row
            for(int b=1;b<=5-a;b++){
                // Space
                System.out.print(" ");
            }
            for(int c=1;c<=2*a-1;c++){
                // star
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
