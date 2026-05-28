package Learn.Exercise.Study;

public class Day05MultipleLoop3 {
    // 99乘法表
    public static void main(String[] args) {
        for(int row=1;row<=9;row++){
            //int rightValue =1;
            for(int colLeft = 1; colLeft <=row; colLeft++){
                System.out.print(row+"*");
                System.out.print(colLeft+"="+row*colLeft);
                System.out.print("  ");
//                rightValue++;
            }
            System.out.println();
        }
    }
}
