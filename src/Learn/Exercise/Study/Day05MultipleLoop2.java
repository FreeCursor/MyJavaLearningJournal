package Learn.Exercise.Study;

public class Day05MultipleLoop2 {
    public static void main(String[] args) {
        // 数字三角形
        int num=0;
        for(int i = 1; i<=4; i++){
            for(int j = 1; j<=i; j++){
                System.out.print(num);
                num++;
            }
            System.out.println();
        }
    }
}
