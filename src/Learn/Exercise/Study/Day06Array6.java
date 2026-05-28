package Learn.Exercise.Study;

import java.util.Scanner;

public class Day06Array6 {
    public static void main(String[] args) {
        // 顺序查找        找分数为90分的学生
        Scanner input = new Scanner(System.in);
        int num=input.nextInt();
        int[]scores=new int[100];
        for(int i = 1; i <=num; i++){
            scores[i]=input.nextInt();
        }
        int counter=0;
        // 查找，一个一个对比
        for(int i = 1; i <=num; i++){
            if(scores[i]==90){
                counter++;
            }
        }
        System.out.println(counter);
    }
}
