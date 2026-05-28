package Learn.Exercise.Study;

public class Day04LoopDoWhile {
    public static void main(String[] args) {
        int m=1,h=1;
        int sum=1;
        int times=1;
        do{
            m++;
            h++;
            if(m>20){
                m=1;
            }
            if(h>30){
                h=1;
            }
            if(m==h)
                sum++;
            times++;
//            times=0;
        }while(times<1000);
        System.out.println(sum);
    }
}
