package Learn.Study;
import java.util.Scanner;

public class BinarySearch {
    public static void main(String[] args) {
        /*int []a=new int[8];
        Arrays.sort(a);
        a[0]=1;
        a[1]=2;
        a[2]=3;
        a[3]=3;
        a[4]=5;
        a[5]=5;
        a[6]=8;
        a[7]=9;
        int left,right;
        for(int i = 0; i <=8; i++){
            int mid =a.length/2;

        }*/
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int range=100;
        int left=1,right=100;
        int mid=range/2;
        while(left<=right){
            mid=(left+right)/2;
            if(mid==num){
                System.out.println(mid+"success");
                break;
            }
            else if(mid<num){
                System.out.println(mid+"big");
                left=mid;
            }
            else {
                System.out.println(mid+"small");
                right=mid;
            }
        }
    }
}
