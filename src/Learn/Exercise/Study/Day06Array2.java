package Learn.Exercise.Study;

import java.util.Scanner;

public class Day06Array2 {
    // 在输入的数中找最小
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int []a=new int[5];
        for(int i=0;i<a.length;i++){
            a[i]=input.nextInt();
        }
        int min=a[0];
        for(int i:a){
            if(i<min){
                min=i;
            }
        }
        System.out.println(min);
    }
}
