package Learn.Study;

import java.util.Scanner;

public class SequentialSearch {
    public static void main(String[] args) {
        // sequential search 只能统计，不能比较
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int count=0;
        int []scores=new int[100];
        for(int i=0;i<num;i++){
            scores[i]=sc.nextInt();
            if(scores[i]>90){
                count++;
            }
        }
        System.out.println("The score is "+count);

    }
}
