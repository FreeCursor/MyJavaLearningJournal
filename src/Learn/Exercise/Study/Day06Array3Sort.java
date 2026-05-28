package Learn.Exercise.Study;
import java.util.Arrays;

public class Day06Array3Sort {
    public static void main(String[] args) {
        // Array.sort() 给数组内快速排序（升序）
        int []a={3,2,54,21,5};
        Arrays.sort(a);
        for(int i:a){
            // 增强for 循环是把数组各项赋值给i
            System.out.print(i+" ");
        }
    }
}
