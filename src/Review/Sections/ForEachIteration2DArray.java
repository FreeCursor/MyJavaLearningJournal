package Review.Sections;

public class ForEachIteration2DArray {
    public static void main(String[] args) {
        int [][]num={
                {1,2,3},
                {4,5,6},
                {7,8,9},
                {10,11,12}
        };

//        一个int【】加一个int，比二维数组少一个[]·
        for(int[] p:num){
            for(int x:p){
                System.out.print(x);
          }
            System.out.println();
        }
    }
}
