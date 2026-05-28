package Learn.Exercise.Study;

public class Day05MultipleLoop6 {
    public static void main(String[] args){
        /*for(int i=100;i<=999;i++){
            if(i%10>i/100&&i/100>(i%100)-i%10&&(i%10)+((i%100)-i%10)+){

            }
        }*/
        for(int ge=3;ge<=99;ge++){
            for(int bai=2;bai<=8;bai++){
                for(int shi=1;shi<=7;shi++){
                    if(ge+shi+bai==ge*shi*bai){
                        System.out.println(bai*100+shi*10+ge);
                        break;
                    }
                }
            }
        }
    }
}
