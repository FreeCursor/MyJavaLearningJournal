package Learn.Exercise.Study;

import java.util.Scanner;

public class Day06Array4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Scanner input2 = new Scanner(System.in);
        int [] applesHeight =new int[10];
        for(int i = 0; i< applesHeight.length; i++){
            applesHeight[i]= input.nextInt();
        }
        int heightOfPeople=input2.nextInt();
        int num=0;
        for(int j: applesHeight){
            if(heightOfPeople+30>=j){
                num++;
            }
        }
        System.out.println(num);
    }
}
