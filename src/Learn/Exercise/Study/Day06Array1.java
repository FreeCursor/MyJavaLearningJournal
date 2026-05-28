package Learn.Exercise.Study;

import java.util.Scanner;

public class Day06Array1 {
    public static void main(String[] args) {
        // 找最大数字
        int [] scores =new int[5];
        Scanner input = new Scanner(System.in);
        for(int j=0;j<scores.length;j++){
              scores[j]=input.nextInt();
        }
        int max=scores[0];
        for(int i:scores){
            if(i>max){
                max=i;
            }
        }
        System.out.println(max);
    }
}
