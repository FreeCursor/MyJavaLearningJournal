package Learn.Study;

public class Day04LoopContinue {
    // continue 的用法  逢7必过
    static void main(String[] args) {
        for(int i = 1; i <=20; i++){
            // if(i%7==0||i==7||i==17) i%10=7 即可判断尾数是7
            if(i%7==0||i%10==7) {
                System.out.println("pass");
                continue;
            }
            System.out.println(i);
//                System.out.println("pass");
//            }
//            else{
//                System.out.println(i);
//            }

        }
    }
}
